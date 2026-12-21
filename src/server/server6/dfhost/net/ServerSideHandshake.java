package dfhost.net;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;



























public final class ServerSideHandshake implements Runnable {

    static final boolean NO_PING_IN_AUTH = Boolean.getBoolean("dfhost.handshake.noPingInAuth");


    public interface Listener {
        void onRecordIn(ServerSideHandshake c, Record r);

        void onRecordOut(ServerSideHandshake c, Record r);

        void onApplicationRecord(ServerSideHandshake c, Record r);

        void onEvent(ServerSideHandshake c, String message);

        void onClosed(ServerSideHandshake c, Throwable cause);
    }


    public interface SecretProvider {
        List<String> secretsFor(String accountName);
    }









    public interface SetupHook {
        SetupValues beforeSetupResponse(ServerSideHandshake c, String accountName);

        void afterSetupResponse(ServerSideHandshake c);
    }






    public interface AuthGuard {
        String beforeAuth(String ip, String accountName);

        long failed(String ip, String accountName);

        boolean ipBlocked(String ip);
    }


    public static final class SetupValues {

        public int clientNodeId;

        public int value34;

        public int value38;

        public String text = "";

        public String refuseReason;

        public static SetupValues refuse(String reason) {
            SetupValues v = new SetupValues();
            v.refuseReason = reason;
            return v;
        }
    }








    public static final class Stats {
        public static final int RTT_WINDOW = 180;
        public volatile long bytesIn, bytesOut;
        public volatile long lastRttMs = -1, minRttMs = -1, rttSamples;

        public volatile long pingSentAt;

        public volatile int peerExtra;
        private final long[] window = new long[RTT_WINDOW];
        private int count, pos;
        private long sum;

        synchronized void addRtt(long rtt) {
            lastRttMs = rtt;
            minRttMs = minRttMs < 0 ? rtt : Math.min(minRttMs, rtt);
            rttSamples++;
            if (count == RTT_WINDOW) {
                sum -= window[pos];
            } else {
                count++;
            }
            window[pos] = rtt;
            sum += rtt;
            pos = (pos + 1) % RTT_WINDOW;
        }


        public synchronized long stabilizedRttMs() {
            return count == 0 ? -1 : sum / count;
        }


        public long immediateRttMs(long now) {
            long last = Math.max(0, lastRttMs);
            long sent = pingSentAt;
            return sent != 0 ? Math.max(last, now - sent) : last;
        }
    }

    private final Stats stats = new Stats();


    public Stats stats() {
        return stats;
    }


    public static final class Config {

        public int appVersion = configuredAppVersion();
        public int serverNodeId = 1;
        public int appType = TransportPackets.AT_FRONTEND;
        public int appState = TransportPackets.AS_RUN;
        public boolean rabbit = false;
        public int clientNodeId = 1024;
        public String setupText = "";
        public int setupValue34 = 0;
        public int setupValue38 = 0x10;
        public List<TransportPackets.FileKey> fileKeys = new ArrayList<TransportPackets.FileKey>();
        public SecretProvider secrets = new SecretProvider() {
            public List<String> secretsFor(String accountName) {
                return Collections.singletonList(Handshake.secretFromPassword(""));
            }
        };
        public boolean acceptUnverified = false;
        public Handshake.Order order = Handshake.Order.OBSERVED;
        public long fileKeyDelayMs = 300;
        public int pongExtra = 0;



        public long serverPingIntervalMs = 200;
        public int readTimeoutMs = 50;
        public RecordCodec codec = RecordCodec.permissive();

        public SetupHook setupHook;





        public long setupDeadlineMs = 15000, authDeadlineMs = 30000;

        public AuthGuard authGuard;
    }

    public static int configuredAppVersion() {
        String profile = System.getProperty("dfhost.clientProfile", "infinite");
        if ("infinite".equals(profile)) return TransportPackets.APP_VERSION;
        if ("roa64".equals(profile)) {
            String instance = System.getProperty("dfhost.df64instance", "live");
            if (!"1".equals(System.getProperty("dfhost.df64private")) || "live".equals(instance)) {
                throw new IllegalArgumentException("roa64 transport profile requires a separate private test instance");
            }
            return 0x29;
        }
        throw new IllegalArgumentException("Unknown client transport profile: " + profile);
    }

    public enum Phase {
        WAIT_INITIALIZE, WAIT_SETUP_REQUEST, WAIT_AUTH_RESPONSE, SETUP_SENT, RUNNING, CLOSED
    }

    private final Socket socket;
    private final Config cfg;
    private final Listener listener;
    private final RecordCodec codec;
    private final RecordCodec.StreamDecoder decoder;
    private final Mangler.Send sendMangler = new Mangler.Send();
    private final Mangler.Recv recvMangler = new Mangler.Recv();
    private final Object sendLock = new Object();
    private final SecureRandom random = new SecureRandom();
    private final List<Record> queued = new ArrayList<Record>();
    private final long startMillis = System.currentTimeMillis();
    private OutputStream out;

    private volatile Phase phase = Phase.WAIT_INITIALIZE;
    private TransportPackets.Initialize peerInit;
    private TransportPackets.ConnectionSetupRequest setupRequest;
    private byte[] nonce;
    private String secret;
    private long setupSentAt;
    private boolean trafficAfterSetup;
    private int serverPingId;
    private long serverPingSentAt;
    private long serverPingTime;
    private int serverPingsAnswered;
    private long lastServerPing;
    private volatile boolean closed;
    private boolean closeNotified;

    public ServerSideHandshake(Socket socket, Config cfg, Listener listener) {
        this.socket = socket;
        this.cfg = cfg;
        this.listener = listener;
        this.codec = cfg.codec;
        this.decoder = codec.newDecoder();
    }

    public Phase phase() {
        return phase;
    }

    public Socket socket() {
        return socket;
    }

    public RecordCodec codec() {
        return codec;
    }

    public TransportPackets.ConnectionSetupRequest setupRequest() {
        return setupRequest;
    }

    public TransportPackets.Initialize peerInitialize() {
        return peerInit;
    }

    public int clientNodeId() {
        return cfg.clientNodeId;
    }





    public long clientGuid() {
        return ((long) (cfg.clientNodeId & 0xffff) << 48) | 0x70a00001L;
    }

    public String peer() {
        return String.valueOf(socket.getRemoteSocketAddress());
    }


    static String deadlineProblem(Phase phase, boolean setupSeen, long ageMs, long setupDeadlineMs, long authDeadlineMs) {
        if (phase.ordinal() >= Phase.SETUP_SENT.ordinal()) return null;
        if (!setupSeen && setupDeadlineMs > 0 && ageMs > setupDeadlineMs) return "no ConnectionSetupRequest within " + setupDeadlineMs + " ms";
        if (authDeadlineMs > 0 && ageMs > authDeadlineMs) return "not authenticated within " + authDeadlineMs + " ms (phase " + phase + ")";
        return null;
    }


    public String peerIp() {
        return ipOf(socket);
    }


    public static String ipOf(Socket s) {
        java.net.SocketAddress a = s.getRemoteSocketAddress();
        return a instanceof java.net.InetSocketAddress && ((java.net.InetSocketAddress) a).getAddress() != null
                ? ((java.net.InetSocketAddress) a).getAddress().getHostAddress() : null;
    }


    public boolean preAuth() {
        return !closed && phase.ordinal() < Phase.SETUP_SENT.ordinal();
    }








    public long clockMillis() {
        return System.currentTimeMillis() - startMillis;
    }




    public void run() {
        Throwable cause = null;
        try {
            socket.setTcpNoDelay(true);
            socket.setSoTimeout(cfg.readTimeoutMs);
            out = socket.getOutputStream();
            InputStream in = socket.getInputStream();
            sendNow(new Record(TransportPackets.INITIALIZE,
                    new TransportPackets.Initialize(TransportPackets.PROTOCOL_VERSION, cfg.appVersion,
                            cfg.serverNodeId, cfg.appType, cfg.appState).toPayload()));
            byte[] buf = new byte[4096];
            while (!closed) {
                int n;
                try {
                    n = in.read(buf);
                } catch (SocketTimeoutException e) {
                    tick();
                    continue;
                }
                if (n < 0) {
                    event("peer closed the connection");
                    break;
                }
                stats.bytesIn += n;
                boolean viaCipher = recvMangler.isActive();
                byte[] plain = recvMangler.mangle(buf, 0, n);
                decoder.feed(plain, 0, plain.length);
                Record r;
                while (!closed && (r = decoder.next()) != null) {
                    if (viaCipher) {
                        trafficAfterSetup = true;
                    }
                    handle(r);
                }
                tick();
            }
        } catch (Throwable t) {
            if (!closed) {
                cause = t;
                event("connection error: " + t);
            }
        } finally {
            close(cause);
        }
    }

    private void tick() throws IOException {
        long now = System.currentTimeMillis();

        String late = deadlineProblem(phase, setupRequest != null, now - startMillis, cfg.setupDeadlineMs, cfg.authDeadlineMs);
        if (late != null) {
            event("handshake deadline: " + late + "; closing");
            closed = true;
            return;
        }
        if (phase == Phase.SETUP_SENT && (trafficAfterSetup || now - setupSentAt >= cfg.fileKeyDelayMs)) {
            List<Record> recs = new ArrayList<Record>();
            for (TransportPackets.FileKey k : cfg.fileKeys) {
                recs.add(k.toRecord());
            }
            synchronized (sendLock) {
                int pend = queued.size();
                recs.addAll(queued);
                queued.clear();
                phase = Phase.RUNNING;
                event("sending " + cfg.fileKeys.size() + " FileKey packets" + (pend == 0 ? "" : " and " + pend
                        + " queued records") + (trafficAfterSetup ? " (client traffic seen)" : " (after delay)"));
                if (!recs.isEmpty()) {
                    sendNow(recs);
                }
            }
        }







        if (cfg.serverPingIntervalMs > 0 && phase.ordinal() >= Phase.WAIT_SETUP_REQUEST.ordinal()
                && !(NO_PING_IN_AUTH && phase == Phase.WAIT_AUTH_RESPONSE) && phase != Phase.CLOSED
                && serverPingSentAt == 0 && now - lastServerPing >= cfg.serverPingIntervalMs) {
            serverPingId++;
            serverPingSentAt = now;
            lastServerPing = now;
            serverPingTime = now - startMillis;
            stats.pingSentAt = now;
            sendNow(new TransportPackets.PingPong(true, serverPingId, serverPingTime, cfg.pongExtra).toRecord());
        }
    }



    private void handle(Record r) throws IOException {
        listener.onRecordIn(this, r);
        switch (r.type) {
            case TransportPackets.INITIALIZE:
                onInitialize(r);
                return;
            case TransportPackets.PING_PONG:
                onPingPong(r);
                return;
            case TransportPackets.FATAL_ERROR:
                event("client FatalError: " + TransportPackets.parseFatalError(r.payload));
                closed = true;
                return;
            case TransportPackets.CONNECTION_SETUP_REQUEST:
                onSetupRequest(r);
                return;
            case TransportPackets.AUTHENTICATION_RESPONSE:
                onAuthResponse(r);
                return;
            case TransportPackets.AUTHENTICATION_REQUEST:
            case TransportPackets.CONNECTION_SETUP_RESPONSE:
            case TransportPackets.FILE_KEY:
                event("unexpected server-to-client packet " + TransportPackets.name(r.type) + " from the client; ignored");
                return;
            default:
                if (phase == Phase.SETUP_SENT || phase == Phase.RUNNING) {
                    listener.onApplicationRecord(this, r);
                } else {
                    event("record type " + r.type + " before the session is set up (phase " + phase + "); dropped");
                }
        }
    }

    private void onInitialize(Record r) {
        TransportPackets.Initialize init = TransportPackets.Initialize.parse(r.payload);
        if (peerInit != null) {
            event("multiple Initialize packets; ignored " + init);
            return;
        }
        peerInit = init;
        String warn = "";
        if (init.protocol != TransportPackets.PROTOCOL_VERSION || init.appVersion != cfg.appVersion) {
            warn = " (WARNING: expected protocol 3 / appVersion 0x" + Integer.toHexString(cfg.appVersion) + ")";
        }
        event("client " + init + warn);
        if (phase == Phase.WAIT_INITIALIZE) {
            phase = Phase.WAIT_SETUP_REQUEST;
        }
    }

    private void onPingPong(Record r) throws IOException {
        TransportPackets.PingPong p = TransportPackets.PingPong.parse(r.payload);
        stats.peerExtra = p.extra;
        if (p.ping) {
            long pongTime = System.currentTimeMillis() - startMillis;
            sendNow(new TransportPackets.PingPong(false, p.id, pongTime, cfg.pongExtra).toRecord());

        } else if (serverPingSentAt != 0 && p.id == serverPingId) {
            long rtt = System.currentTimeMillis() - serverPingSentAt;
            serverPingSentAt = 0;
            stats.addRtt(rtt);
            stats.pingSentAt = 0;
            if (serverPingsAnswered++ < 3 || serverPingsAnswered % 50 == 0) event("server ping " + p.id + " answered in " + rtt + " ms -> TimeSync");

            sendNow(new Record(TransportPackets.TIME_SYNC, new TransportPackets.TimeSync(p.id, (int) rtt, serverPingTime).toPayload()));
        } else {
            event("pong with unknown id " + p.id);
        }
    }

    private void onSetupRequest(Record r) throws IOException {
        TransportPackets.ConnectionSetupRequest req = TransportPackets.ConnectionSetupRequest.parse(r.payload);
        if (phase != Phase.WAIT_SETUP_REQUEST && phase != Phase.WAIT_INITIALIZE) {
            event("ConnectionSetupRequest in phase " + phase + "; ignored " + req);
            return;
        }
        if (phase == Phase.WAIT_INITIALIZE) {
            event("ConnectionSetupRequest before the client's Initialize; continuing");
        }
        setupRequest = req;
        nonce = new byte[16];
        random.nextBytes(nonce);
        event("client " + req + "; sending AuthenticationRequest nonce " + Record.hex(nonce));
        phase = Phase.WAIT_AUTH_RESPONSE;
        sendNow(TransportPackets.authenticationRequest(nonce));
    }

    private void onAuthResponse(Record r) throws IOException {
        if (phase != Phase.WAIT_AUTH_RESPONSE) {
            event("AuthenticationResponse in phase " + phase + "; ignored");
            return;
        }
        byte[] digest = r.payload;
        String name = setupRequest.name;
        if (cfg.authGuard != null) {
            String why = cfg.authGuard.beforeAuth(peerIp(), name);
            if (why != null) {
                event("login of account '" + name + "' refused by the back-off: " + why);
                sendNow(TransportPackets.fatalError(why));
                closed = true;
                return;
            }
        }
        List<String> candidates = cfg.secrets.secretsFor(name);
        String found = null;
        for (String s : candidates) {
            if (Arrays.equals(Handshake.authDigest(nonce, s, name, cfg.order), digest)) {
                found = s;
                break;
            }
        }
        if (found == null) {
            event("AuthenticationResponse does not match any of " + candidates.size() + " secret(s) for account '" + name
                    + "' (nonce " + Record.hex(nonce) + ", digest " + Record.hex(digest) + ", order " + cfg.order + ")");
            if (!cfg.acceptUnverified || candidates.isEmpty()) {
                if (cfg.authGuard != null) {
                    long delay = cfg.authGuard.failed(peerIp(), name);
                    if (delay > 0) {
                        try {
                            Thread.sleep(delay);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                }
                sendNow(TransportPackets.fatalError("Authentication failed"));
                closed = true;
                return;
            }
            found = candidates.get(0);
            event("acceptUnverified: continuing with the first candidate secret; the session keys will only match if it is right");
        } else {
            event("authentication ok for account '" + name + "'");
        }
        secret = found;

        if (cfg.setupHook != null) {
            SetupValues v;
            try {
                v = cfg.setupHook.beforeSetupResponse(this, name);
            } catch (RuntimeException e) {
                v = SetupValues.refuse("Login failed: " + e.getMessage());
            }
            if (v == null || v.refuseReason != null) {
                String why = v == null ? "Login refused" : v.refuseReason;
                event("setup hook refused the login: " + why);
                sendNow(TransportPackets.fatalError(why));
                closed = true;
                return;
            }
            cfg.clientNodeId = v.clientNodeId;
            cfg.setupValue34 = v.value34;
            cfg.setupValue38 = v.value38;
            cfg.setupText = v.text == null ? "" : v.text;
        }
        byte[] rnd = new byte[16];
        random.nextBytes(rnd);
        TransportPackets.ConnectionSetupResponse resp = new TransportPackets.ConnectionSetupResponse(
                TransportPackets.ConnectionSetupResponse.headFor(rnd, cfg.rabbit), cfg.setupText, cfg.clientNodeId,
                cfg.setupValue34, cfg.setupValue38);
        Handshake.SessionKeys keys = Handshake.deriveKeys(resp.head16, name, secret, nonce, digest, cfg.order);
        synchronized (sendLock) {
            sendNow(new Record(TransportPackets.CONNECTION_SETUP_RESPONSE, resp.toPayload()));
            sendMangler.install(new QuickLZ.Compressor(), Handshake.newCipher(cfg.rabbit, keys.clientRecvKey));
            recvMangler.install(new QuickLZ.Decompressor(), Handshake.newCipher(cfg.rabbit, keys.clientSendKey));
            setupSentAt = System.currentTimeMillis();
            phase = Phase.SETUP_SENT;
        }
        event("sent " + resp + "; QuickLZ + " + (cfg.rabbit ? "Rabbit" : "RC4") + " installed (send key "
                + Record.hex(keys.clientRecvKey) + ", recv key " + Record.hex(keys.clientSendKey) + ")");
        if (cfg.setupHook != null) {
            cfg.setupHook.afterSetupResponse(this);
        }
    }







    public void send(Record r) throws IOException {
        send(Collections.singletonList(r));
    }


    public void send(List<Record> records) throws IOException {
        List<Record> now = new ArrayList<Record>();
        synchronized (sendLock) {
            for (Record r : records) {
                boolean transport = r.type >= TransportPackets.INITIALIZE && r.type <= TransportPackets.DELIVERY_ERROR;
                if (phase != Phase.RUNNING && !transport) {
                    queued.add(r);
                } else {
                    now.add(r);
                }
            }
            if (!now.isEmpty()) {
                sendNow(now);
            }
        }
    }

    private void sendNow(Record r) throws IOException {
        sendNow(Collections.singletonList(r));
    }

    private void sendNow(List<Record> records) throws IOException {
        if (closed) {
            throw new IOException("connection closed");
        }
        synchronized (sendLock) {
            for (byte[] batch : codec.encodeBatches(records)) {
                byte[] wire = sendMangler.mangle(batch);
                out.write(wire);
                stats.bytesOut += wire.length;
            }
            out.flush();
        }
        for (Record r : records) {
            listener.onRecordOut(this, r);
        }
    }



    public void close() {
        closed = true;
        try {
            socket.close();
        } catch (IOException e) {

        }
    }

    private synchronized void close(Throwable cause) {
        closed = true;
        phase = Phase.CLOSED;
        try {
            socket.close();
        } catch (IOException e) {

        }
        if (!closeNotified) {
            closeNotified = true;
            listener.onClosed(this, cause);
        }
    }

    public boolean isClosed() {
        return closed;
    }

    private void event(String msg) {
        listener.onEvent(this, msg);
    }
}
