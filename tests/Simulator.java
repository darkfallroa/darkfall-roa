package dfhost.frontend;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.net.ServerSocket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import dfhost.cluster.NodeLink;
import dfhost.net.Handshake;
import dfhost.net.QuickLZ;
import dfhost.net.Record;
import dfhost.net.TransportPackets;
import dfhost.proxy.ProxyCodec;
import dfhost.proxy.ProxyTable;
final class Simulator {
    static boolean verbose;
    static int passed, failed;
    static final class Login {
        dfhost.net.SimulationTransport.SimClient c;
        TransportPackets.ConnectionSetupResponse resp;
        String fatal;
        int fileKeys;
    }
    static Login login(int port, String name, String password, int lobbyM) throws Exception {
        Login l = new Login();
        dfhost.net.SimulationTransport.SimClient c = new dfhost.net.SimulationTransport.SimClient(port);
        l.c = c;
        int appVersion = Integer.getInteger("dfhost.selfTest.appVersion", 0x25);
        c.send(new Record(TransportPackets.INITIALIZE, new TransportPackets.Initialize(3, appVersion, 0, 1, 1).toPayload()));
        c.expect(TransportPackets.INITIALIZE, 3000, null);
        c.send(new Record(TransportPackets.CONNECTION_SETUP_REQUEST,
                new TransportPackets.ConnectionSetupRequest(name, lobbyM,
                    System.getProperty("dfhost.selfTest.clientVersion", "TOKEN-A")).toPayload()));
        List<Record> early = new ArrayList<Record>();
        Record ar = c.expect(TransportPackets.AUTHENTICATION_REQUEST, 3000, early);
        if (ar == null) {
            return l;
        }
        for (Record e : early) {
            answerPing(c, e);   
        }
        early.clear();
        String secret = Handshake.secretFromPassword(password);
        byte[] d = Handshake.authDigest(ar.payload, secret, name, Handshake.Order.OBSERVED);
        c.send(TransportPackets.authenticationResponse(d));
        Record r;
        try {
            while ((r = c.next(4000)) != null) {
                if (r.type == TransportPackets.FATAL_ERROR) {
                    l.fatal = TransportPackets.parseFatalError(r.payload);
                    return l;
                }
                if (r.type == TransportPackets.CONNECTION_SETUP_RESPONSE) {
                    l.resp = TransportPackets.ConnectionSetupResponse.parse(r.payload);
                    break;
                }
                if (r.type == TransportPackets.PING_PONG) {
                    early.add(r);   
                }
            }
        } catch (EOFException e) {
            return l;
        }
        if (l.resp == null) {
            return l;
        }
        Handshake.SessionKeys k = Handshake.deriveKeys(l.resp.head16, name, secret, ar.payload, d, Handshake.Order.OBSERVED);
        c.send.install(new QuickLZ.Compressor(), Handshake.newCipher(false, k.clientSendKey));
        c.recv.install(new QuickLZ.Decompressor(), Handshake.newCipher(false, k.clientRecvKey));
        c.send(new TransportPackets.PingPong(true, 7, 100, 0).toRecord());
        for (Record e : early) {
            answerPing(c, e);
        }
        List<Record> other = new ArrayList<Record>();
        while (l.fileKeys < 4 && (r = c.next(3000)) != null) {
            if (r.type == TransportPackets.FILE_KEY) {
                l.fileKeys++;
            } else if (r.type != TransportPackets.PING_PONG) {
                other.add(r);
            } else {
                answerPing(c, r);
            }
        }
        c.inbox.addAll(0, other);
        return l;
    }
    static Record nextApp(dfhost.net.SimulationTransport.SimClient c, long timeoutMs) throws IOException {
        long end = System.currentTimeMillis() + timeoutMs;
        while (true) {
            long left = end - System.currentTimeMillis();
            if (left <= 0) {
                return null;
            }
            Record r = c.next(left);
            if (r == null || r.type < TransportPackets.INITIALIZE || r.type > TransportPackets.DELIVERY_ERROR) {
                return r;
            }
            answerPing(c, r);
        }
    }
    static void answerPing(dfhost.net.SimulationTransport.SimClient c, Record r) throws IOException {
        if (r.type == TransportPackets.PING_PONG && r.payload.length >= 17 && r.payload[0] != 0) {
            TransportPackets.PingPong p = TransportPackets.PingPong.parse(r.payload);
            c.send(new TransportPackets.PingPong(false, p.id, p.time, CLIENT_FPS).toRecord());
        }
    }
    static final int CLIENT_FPS = 61;
    static NodeLink.Frame bsu(Msgs msgs, long src, long dst, int action, int nodeId, long pt, long ab, int interval)
            throws Exception {
        Object m = msgs.create(Msgs.P_BSU, src, dst);
        msgs.set(m, "awN", action);
        msgs.set(m, "NodeID", nodeId);
        msgs.set(m, "pt", pt);
        msgs.set(m, "ab", ab);
        msgs.set(m, "cOK", interval);
        return msgs.toFrame(m);
    }
    static Record toRecord(NodeLink.Frame f) {
        return new Record(f.proxyId, f.payload, f.src, f.dst);
    }
    static final class LiveClient {
        final String name;
        Login login;
        int node;
        long systemOs, session;
        int characterId;
        final java.util.Map<String, Integer> got = new java.util.TreeMap<String, Integer>();
        int groupCopies;
        final List<Record> parked = new ArrayList<Record>();
        LiveClient(String name) {
            this.name = name;
        }
        void note(Msgs msgs, Record r) {
            String k = msgs.name(r.type);
            Integer n = got.get(k);
            got.put(k, n == null ? 1 : n + 1);
        }
    }
    static Record liveAwait(Msgs msgs, LiveClient lc, int type, long ms) throws Exception {
        long end = System.currentTimeMillis() + ms;
        Record r;
        while ((r = nextApp(lc.login.c, Math.max(1, end - System.currentTimeMillis()))) != null) {
            lc.note(msgs, r);
            if("1".equals(System.getenv("ROA_SCHOOL_TEST")))WorldProof.note(msgs,lc,r);
            if (r.type == type) {
                return r;
            }
            if (System.currentTimeMillis() >= end) {
                break;
            }
        }
        return null;
    }
    static String characterSheet(String first, String last) {
        try {
            spenefett.gamelogic.darkfall.charactercreator.SFCharacterSheet s =
                    new spenefett.gamelogic.darkfall.charactercreator.SFCharacterSheet();
            s.setFirstName(first);
            s.setLastName(last);
            s.setRace(3);
            s.setGender(1);
            s.setFeatures(new ArrayList<Object>());
            s.setBindstoneName("");
            s.setSkinToneValue(0f);
            s.setHairColorValue(0f);
            return (String) Class.forName("jcl").getMethod("a", spenefett.gamelogic.darkfall.charactercreator.SFCharacterSheet.class)
                    .invoke(null, s);
        } catch (Throwable t) {
            throw new RuntimeException("jcl.a: " + t, t);
        }
    }
    static String randomName(Random rnd) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) ('A' + rnd.nextInt(26)));
        for (int i = 0; i < 6; i++) {
            sb.append((char) ('a' + rnd.nextInt(26)));
        }
        return sb.toString();
    }
    static Object dec(Msgs msgs, Record r) throws Exception {
        return r == null ? null : msgs.decode(r.type, r.payload, r.src, r.dst);
    }
    static Object dec(Msgs msgs, NodeLink.Frame f) throws Exception {
        return f == null ? null : msgs.decode(f.proxyId, f.payload, f.src, f.dst);
    }
}
