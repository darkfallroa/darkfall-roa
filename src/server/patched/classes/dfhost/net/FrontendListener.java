// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.net;

import dfhost.AsyncLogStream;
import dfhost.Home;
import dfhost.net.Handshake;
import dfhost.net.Record;
import dfhost.net.RecordCodec;
import dfhost.net.ServerSideHandshake;
import dfhost.net.TransportPackets;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class FrontendListener {
    private final Options opt;
    private final RecordCodec codec;
    private final List<TransportPackets.FileKey> fileKeys;
    private final Map<String, List<String>> accountSecrets;
    private final List<ServerSideHandshake> connections = new CopyOnWriteArrayList<ServerSideHandshake>();
    private final PrintWriter logOut;
    private ServerSocket server;
    private Thread acceptThread;
    private volatile boolean stopping;
    private int nextClientNode;
    private volatile ApplicationHandler handler;
    private volatile CloseHandler closeHandler;
    private volatile long refusedAtAccept;
    private final ServerSideHandshake.Listener connectionListener = new ServerSideHandshake.Listener(){

        @Override
        public void onRecordIn(ServerSideHandshake serverSideHandshake, Record record) {
            if (((FrontendListener)FrontendListener.this).opt.logRecords) {
                FrontendListener.this.logRecord(serverSideHandshake, "<<", record);
            }
        }

        @Override
        public void onRecordOut(ServerSideHandshake serverSideHandshake, Record record) {
            if (((FrontendListener)FrontendListener.this).opt.logRecords) {
                FrontendListener.this.logRecord(serverSideHandshake, ">>", record);
            }
        }

        @Override
        public void onApplicationRecord(ServerSideHandshake serverSideHandshake, Record record) {
            ApplicationHandler applicationHandler = FrontendListener.this.handler;
            if (applicationHandler != null) {
                applicationHandler.onRecord(serverSideHandshake, record);
            }
        }

        @Override
        public void onEvent(ServerSideHandshake serverSideHandshake, String string) {
            FrontendListener.this.log("[" + serverSideHandshake.peer() + "] " + string);
        }

        @Override
        public void onClosed(ServerSideHandshake serverSideHandshake, Throwable throwable) {
            FrontendListener.this.connections.remove(serverSideHandshake);
            FrontendListener.this.log("[" + serverSideHandshake.peer() + "] closed" + (throwable == null ? "" : ": " + throwable));
            CloseHandler closeHandler = FrontendListener.this.closeHandler;
            if (closeHandler != null) {
                closeHandler.onClosed(serverSideHandshake, throwable);
            }
        }
    };
    private final SimpleDateFormat time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");

    public FrontendListener(Options options) throws IOException {
        Object object;
        this.opt = options;
        if (ServerSideHandshake.configuredAppVersion() == 41) {
            object = System.getProperty("dfhost.roa64.recordTypes", "");
            if (((String)object).length() == 0) {
                throw new IOException("RoA profile requires its audited native record registry");
            }
            this.codec = RecordCodec.strict(new File((String)object), 65535);
        } else {
            this.codec = options.proxyTable != null ? RecordCodec.strict(new File(options.proxyTable)) : RecordCodec.permissive();
        }
        this.fileKeys = options.fileKeysXml == null || options.fileKeysXml.length() == 0 ? new ArrayList<TransportPackets.FileKey>() : FrontendListener.loadFileKeys(new File(options.fileKeysXml));
        this.accountSecrets = options.accountsFile == null ? new LinkedHashMap<String, List<String>>() : FrontendListener.loadAccounts(new File(options.accountsFile));
        this.nextClientNode = options.clientNodeIdBase;
        object = null;
        if (options.logFile != null && options.logFile.length() > 0) {
            File file = new File(options.logFile);
            if (file.getParentFile() != null) {
                file.getParentFile().mkdirs();
            }
            OutputStream outputStream = new FileOutputStream(file, true);
            if (AsyncLogStream.enabled()) {
                outputStream = new AsyncLogStream(outputStream, "frontend");
                AsyncLogStream.installStdout();
            }
            object = new PrintWriter(new OutputStreamWriter(outputStream, "UTF-8"), true);
        }
        this.logOut = object;
    }

    public RecordCodec codec() {
        return this.codec;
    }

    public void setApplicationHandler(ApplicationHandler applicationHandler) {
        this.handler = applicationHandler;
    }

    public void setCloseHandler(CloseHandler closeHandler) {
        this.closeHandler = closeHandler;
    }

    public int localPort() {
        return this.server == null ? -1 : this.server.getLocalPort();
    }

    public List<ServerSideHandshake> connections() {
        return new ArrayList<ServerSideHandshake>(this.connections);
    }

    public static List<TransportPackets.FileKey> loadFileKeys(File file) throws IOException {
        String string = FrontendListener.readText(file);
        ArrayList<TransportPackets.FileKey> arrayList = new ArrayList<TransportPackets.FileKey>();
        Matcher matcher = Pattern.compile("<FileKeys>(.*?)</FileKeys>", 32).matcher(string);
        if (!matcher.find()) {
            throw new IOException("no <FileKeys> in " + file);
        }
        Matcher matcher2 = Pattern.compile("<Key\\s+Index\\s*=\\s*[\"'](\\d+)[\"']\\s+Value\\s*=\\s*[\"']([^\"']*)[\"']").matcher(matcher.group(1));
        while (matcher2.find()) {
            arrayList.add(new TransportPackets.FileKey(Integer.parseInt(matcher2.group(1)), matcher2.group(2)));
        }
        return arrayList;
    }

    static Map<String, List<String>> loadAccounts(File file) throws IOException {
        LinkedHashMap<String, List<String>> linkedHashMap = new LinkedHashMap<String, List<String>>();
        for (String string : FrontendListener.readText(file).split("\r?\n")) {
            int n;
            if ((string = string.trim()).length() == 0 || string.startsWith("#") || (n = string.indexOf(61)) <= 0) continue;
            String string2 = string.substring(0, n);
            String string3 = string.substring(n + 1);
            String string4 = string3.startsWith("#") ? string3.substring(1).toUpperCase() : Handshake.secretFromPassword(string3);
            ArrayList<String> arrayList = (ArrayList<String>)linkedHashMap.get(string2);
            if (arrayList == null) {
                arrayList = new ArrayList<String>();
                linkedHashMap.put(string2, arrayList);
            }
            arrayList.add(string4);
        }
        return linkedHashMap;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static String readText(File file) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((InputStream)new FileInputStream(file), "UTF-8"));
        try {
            int n;
            StringBuilder stringBuilder = new StringBuilder();
            char[] cArray = new char[8192];
            while ((n = bufferedReader.read(cArray)) > 0) {
                stringBuilder.append(cArray, 0, n);
            }
            String string = stringBuilder.toString();
            return string;
        }
        finally {
            bufferedReader.close();
        }
    }

    List<String> secretsFor(String string) {
        ArrayList<String> arrayList = new ArrayList<String>();
        List<String> list = this.accountSecrets.get(string);
        if (list != null) {
            arrayList.addAll(list);
        }
        for (String string2 : this.opt.passwords) {
            arrayList.add(Handshake.secretFromPassword(string2));
        }
        for (String string2 : this.opt.secrets) {
            arrayList.add(string2.toUpperCase());
        }
        if (this.opt.tryEmptyPassword) {
            arrayList.add(Handshake.secretFromPassword(""));
        }
        return arrayList;
    }

    public synchronized void start() throws IOException {
        this.server = new ServerSocket();
        this.server.setReuseAddress(true);
        this.server.bind(new InetSocketAddress(InetAddress.getByName(this.opt.bind), this.opt.port));
        this.log("listening on " + this.server.getLocalSocketAddress() + " (cipher " + (this.opt.rabbit ? "Rabbit" : "RC4") + ", node " + this.opt.serverNodeId + ", " + this.fileKeys.size() + " file keys from " + this.opt.fileKeysXml + ")");
        this.acceptThread = new Thread(new Runnable(){

            @Override
            public void run() {
                FrontendListener.this.acceptLoop();
            }
        }, "frontend-accept");
        this.acceptThread.start();
    }

    private void acceptLoop() {
        while (!this.stopping) {
            Socket socket;
            try {
                socket = this.server.accept();
            }
            catch (IOException iOException) {
                if (this.stopping) break;
                this.log("accept failed: " + iOException);
                break;
            }
            String string = this.admit(socket);
            if (string != null) {
                long l;
                if ((l = ++this.refusedAtAccept) <= 20L || l % 1000L == 0L) {
                    this.log("[" + socket.getRemoteSocketAddress() + "] refused at accept (#" + l + "): " + string);
                }
                try {
                    socket.close();
                }
                catch (IOException iOException) {}
                continue;
            }
            ServerSideHandshake serverSideHandshake = new ServerSideHandshake(socket, this.newConfig(), this.connectionListener);
            this.connections.add(serverSideHandshake);
            this.log("[" + serverSideHandshake.peer() + "] connected, client NodeID " + serverSideHandshake.clientNodeId());
            Thread thread = new Thread((Runnable)serverSideHandshake, "frontend-conn-" + serverSideHandshake.clientNodeId());
            thread.setDaemon(true);
            thread.start();
        }
    }

    private String admit(Socket socket) {
        String string = ServerSideHandshake.ipOf(socket);
        if (this.opt.authGuard != null && this.opt.authGuard.ipBlocked(string)) {
            return "too many failed logins from " + string;
        }
        int n = 0;
        int n2 = 0;
        for (ServerSideHandshake serverSideHandshake : this.connections) {
            if (!serverSideHandshake.preAuth()) continue;
            ++n;
            if (string == null || !string.equals(serverSideHandshake.peerIp())) continue;
            ++n2;
        }
        return FrontendListener.capProblem(string, n2, n, this.opt.preAuthPerIp, this.opt.preAuthTotal);
    }

    static String capProblem(String string, int n, int n2, int n3, int n4) {
        if (n3 > 0 && n >= n3) {
            return n + " connections from " + string + " still in the handshake (dfhost.net.preAuthPerIp " + n3 + ")";
        }
        if (n4 > 0 && n2 >= n4) {
            return n2 + " connections still in the handshake (dfhost.net.preAuthTotal " + n4 + ")";
        }
        return null;
    }

    public String guardReport() {
        int n = 0;
        for (ServerSideHandshake serverSideHandshake : this.connections) {
            if (!serverSideHandshake.preAuth()) continue;
            ++n;
        }
        return "connections " + this.connections.size() + " (" + n + " in the handshake), refused at accept " + this.refusedAtAccept;
    }

    private synchronized ServerSideHandshake.Config newConfig() {
        ServerSideHandshake.Config config = new ServerSideHandshake.Config();
        config.serverNodeId = this.opt.serverNodeId;
        config.rabbit = this.opt.rabbit;
        config.clientNodeId = this.nextClientNode++;
        config.setupText = this.opt.setupText;
        config.setupValue34 = this.opt.setup34;
        config.setupValue38 = this.opt.setup38;
        config.fileKeys = this.fileKeys;
        config.secrets = this.opt.secretProvider != null ? this.opt.secretProvider : new ServerSideHandshake.SecretProvider(){

            @Override
            public List<String> secretsFor(String string) {
                return FrontendListener.this.secretsFor(string);
            }
        };
        config.setupHook = this.opt.setupHook;
        config.acceptUnverified = this.opt.acceptUnverified;
        config.order = this.opt.order;
        config.fileKeyDelayMs = this.opt.fileKeyDelayMs;
        config.serverPingIntervalMs = this.opt.serverPingMs;
        config.pongExtra = this.opt.pongExtra;
        config.codec = this.codec;
        config.setupDeadlineMs = this.opt.setupDeadlineMs;
        config.authDeadlineMs = this.opt.authDeadlineMs;
        config.authGuard = this.opt.authGuard;
        return config;
    }

    public synchronized void stop() {
        if (this.stopping) {
            return;
        }
        this.stopping = true;
        try {
            if (this.server != null) {
                this.server.close();
            }
        }
        catch (IOException iOException) {
            // empty catch block
        }
        for (ServerSideHandshake serverSideHandshake : this.connections) {
            serverSideHandshake.close();
        }
        this.log("listener stopped");
    }

    public void send(ServerSideHandshake serverSideHandshake, Record record) throws IOException {
        serverSideHandshake.send(record);
    }

    public boolean send(Record record) throws IOException {
        for (int i = this.connections.size() - 1; i >= 0; --i) {
            ServerSideHandshake serverSideHandshake = this.connections.get(i);
            if (serverSideHandshake.isClosed()) continue;
            serverSideHandshake.send(record);
            return true;
        }
        return false;
    }

    public int broadcast(Record record) {
        int n = 0;
        for (ServerSideHandshake serverSideHandshake : this.connections) {
            if (serverSideHandshake.isClosed()) continue;
            try {
                serverSideHandshake.send(record);
                ++n;
            }
            catch (IOException iOException) {
                this.log("[" + serverSideHandshake.peer() + "] send failed: " + iOException);
            }
        }
        return n;
    }

    private void logRecord(ServerSideHandshake serverSideHandshake, String string, Record record) {
        String string2 = TransportPackets.describePayload(record);
        this.log("[" + serverSideHandshake.peer() + "] " + string + " " + record.describe(this.codec, this.opt.dumpBytes) + (string2 == null ? "" : "  " + string2));
    }

    public synchronized void log(String string) {
        String string2 = this.time.format(new Date()) + " " + string;
        if (this.opt.echoToStdout) {
            System.out.println(string2);
        }
        if (this.logOut != null) {
            this.logOut.println(string2);
        }
    }

    public static Options parseArgs(String[] stringArray) {
        Options options = new Options();
        for (int i = 0; i < stringArray.length; ++i) {
            String string = stringArray[i];
            if (string.equals("--port")) {
                options.port = Integer.parseInt(stringArray[++i]);
                continue;
            }
            if (string.equals("--bind")) {
                options.bind = stringArray[++i];
                continue;
            }
            if (string.equals("--log")) {
                options.logFile = stringArray[++i];
                continue;
            }
            if (string.equals("--filekeys")) {
                options.fileKeysXml = stringArray[++i];
                continue;
            }
            if (string.equals("--cipher")) {
                options.rabbit = stringArray[++i].equalsIgnoreCase("rabbit");
                continue;
            }
            if (string.equals("--node")) {
                options.serverNodeId = Integer.parseInt(stringArray[++i]);
                continue;
            }
            if (string.equals("--client-node-base")) {
                options.clientNodeIdBase = Integer.parseInt(stringArray[++i]);
                continue;
            }
            if (string.equals("--password")) {
                options.passwords.add(stringArray[++i]);
                continue;
            }
            if (string.equals("--secret")) {
                options.secrets.add(stringArray[++i]);
                continue;
            }
            if (string.equals("--accounts")) {
                options.accountsFile = stringArray[++i];
                continue;
            }
            if (string.equals("--no-empty-password")) {
                options.tryEmptyPassword = false;
                continue;
            }
            if (string.equals("--accept-unverified")) {
                options.acceptUnverified = true;
                continue;
            }
            if (string.equals("--key-order")) {
                options.order = stringArray[++i].equalsIgnoreCase("swapped") ? Handshake.Order.SWAPPED : Handshake.Order.OBSERVED;
                continue;
            }
            if (string.equals("--filekey-delay")) {
                options.fileKeyDelayMs = Long.parseLong(stringArray[++i]);
                continue;
            }
            if (string.equals("--server-ping")) {
                options.serverPingMs = Long.parseLong(stringArray[++i]);
                continue;
            }
            if (string.equals("--pong-extra")) {
                options.pongExtra = Integer.parseInt(stringArray[++i]);
                continue;
            }
            if (string.equals("--setup-text")) {
                options.setupText = stringArray[++i];
                continue;
            }
            if (string.equals("--setup-34")) {
                options.setup34 = Integer.parseInt(stringArray[++i]);
                continue;
            }
            if (string.equals("--setup-38")) {
                options.setup38 = Integer.parseInt(stringArray[++i]);
                continue;
            }
            if (string.equals("--proxy-table")) {
                options.proxyTable = stringArray[++i];
                continue;
            }
            if (string.equals("--dump")) {
                options.dumpBytes = Integer.parseInt(stringArray[++i]);
                continue;
            }
            if (string.equals("--max-seconds")) {
                options.maxSeconds = Integer.parseInt(stringArray[++i]);
                continue;
            }
            throw new IllegalArgumentException("unknown option " + string + " (see the FrontendListener javadoc)");
        }
        return options;
    }

    public static void main(String[] stringArray) throws Exception {
        Options options = FrontendListener.parseArgs(stringArray);
        final FrontendListener frontendListener = new FrontendListener(options);
        frontendListener.setApplicationHandler(new ApplicationHandler(){

            @Override
            public void onRecord(ServerSideHandshake serverSideHandshake, Record record) {
            }
        });
        Runtime.getRuntime().addShutdownHook(new Thread("frontend-shutdown"){

            @Override
            public void run() {
                frontendListener.stop();
            }
        });
        frontendListener.start();
        if (options.maxSeconds > 0) {
            Thread.sleep((long)options.maxSeconds * 1000L);
            frontendListener.stop();
            System.exit(0);
        }
        frontendListener.acceptThread.join();
    }

    public static interface CloseHandler {
        public void onClosed(ServerSideHandshake var1, Throwable var2);
    }

    public static interface ApplicationHandler {
        public void onRecord(ServerSideHandshake var1, Record var2);
    }

    public static final class Options {
        public int port = 21000;
        public String bind = "0.0.0.0";
        public String logFile = Home.path("data/frontend_net.log");
        public String fileKeysXml = Home.path("Build/All/Bin/standalone.xml");
        public boolean rabbit = false;
        public int serverNodeId = 1;
        public int clientNodeIdBase = 1024;
        public List<String> passwords = new ArrayList<String>();
        public List<String> secrets = new ArrayList<String>();
        public String accountsFile;
        public boolean tryEmptyPassword = true;
        public boolean acceptUnverified = false;
        public Handshake.Order order = Handshake.Order.OBSERVED;
        public long fileKeyDelayMs = 300L;
        public long serverPingMs = 200L;
        public int pongExtra = 0;
        public String setupText = "";
        public int setup34 = 0;
        public int setup38 = 16;
        public String proxyTable;
        public int dumpBytes = 32;
        public int maxSeconds = 0;
        public boolean echoToStdout = true;
        public boolean logRecords = true;
        public ServerSideHandshake.SecretProvider secretProvider;
        public ServerSideHandshake.SetupHook setupHook;
        public int preAuthPerIp = Integer.getInteger("dfhost.net.preAuthPerIp", 8);
        public int preAuthTotal = Integer.getInteger("dfhost.net.preAuthTotal", 256);
        public long setupDeadlineMs = Long.getLong("dfhost.net.setupDeadlineMs", 15000L);
        public long authDeadlineMs = Long.getLong("dfhost.net.authDeadlineMs", 30000L);
        public ServerSideHandshake.AuthGuard authGuard;
    }
}

