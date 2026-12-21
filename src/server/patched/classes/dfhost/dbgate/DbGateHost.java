// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.dbgate;

import dfhost.Home;
import dfhost.cluster.NodeLink;
import dfhost.dbgate.AccountBans;
import dfhost.dbgate.ClanProcedures;
import dfhost.dbgate.CraftingProcedures;
import dfhost.dbgate.ObjectStore;
import dfhost.dbgate.PetCollectionProcedures;
import dfhost.dbgate.PlayerPersistenceProcedures;
import dfhost.dbgate.SqlEngine;
import dfhost.dbgate.StatsProcedures;
import dfhost.frontend.Guid;
import dfhost.frontend.Msgs;
import dfhost.proxy.ProxyCodec;
import dfhost.proxy.ProxyTable;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

public final class DbGateHost {
    static final int P_BCK = 423;
    static final int P_EKN = 433;
    static final int P_LPS = 424;
    static final int P_CZN = 425;
    static final int P_BAK = 426;
    static final int P_CWA = 427;
    static final int P_EDJ = 428;
    static final int P_CSW = 429;
    static final int P_KMB = 430;
    static final int P_HIU = 431;
    static final int P_HSY = 432;
    static final int P_BRO = 493;
    static final int P_ISQ = 494;
    static final int P_LGJ = 496;
    static final int P_EWN = 497;
    static final int P_CKF = 498;
    static final int P_GKS = 499;
    static final int P_JLR = 436;
    private final Properties cfg;
    private final File dir;
    private final ProxyCodec codec;
    private final ProxyTable table;
    private final Msgs msgs;
    private final SqlEngine sql;
    private final ObjectStore store;
    private final PrintWriter log;
    private final PrintWriter events;
    private final boolean verbose;
    private final File accountsFile;
    private long accountsStamp = -1L;
    private final Map<String, Integer> unsupported = new ConcurrentHashMap<String, Integer>();
    private final Map<String, Long> counters = new TreeMap<String, Long>();
    private final List<Conn> conns = new ArrayList<Conn>();
    private boolean inOrphanFill;
    private volatile boolean shutDown;
    static final boolean LOG_CONSOLE = !"false".equalsIgnoreCase(System.getProperty("dfhost.log.console", "true"));

    public static void main(String[] stringArray) throws Exception {
        Properties properties = new Properties();
        for (String string : System.getProperties().stringPropertyNames()) {
            if (!string.startsWith("dbgate.") && !string.startsWith("dfhost.")) continue;
            properties.setProperty(string, System.getProperty(string));
        }
        for (String string : stringArray) {
            int n = string.indexOf(61);
            if (n <= 0) continue;
            String string2 = string.substring(0, n).trim();
            properties.setProperty(string2.startsWith("dbgate.") ? string2 : "dbgate." + string2, string.substring(n + 1).trim());
        }
        final DbGateHost dbGateHost = new DbGateHost(properties);
        Runtime.getRuntime().addShutdownHook(new Thread(new Runnable(){

            @Override
            public void run() {
                dbGateHost.shutdown();
            }
        }));
        super.run();
    }

    public DbGateHost(Properties properties) throws IOException {
        this.cfg = properties;
        this.dir = new File(properties.getProperty("dbgate.dir", Home.path("Source/server_host/dbgate")));
        this.dir.mkdirs();
        File file = new File(properties.getProperty("dbgate.log", Home.path("data/dbgate.log")));
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs();
        }
        this.log = new PrintWriter(new OutputStreamWriter((OutputStream)new FileOutputStream(file, false), "UTF-8"), true);
        this.events = new PrintWriter(new OutputStreamWriter((OutputStream)new FileOutputStream(new File(this.dir, "events.log"), true), "UTF-8"), true);
        this.verbose = !"false".equalsIgnoreCase(properties.getProperty("dbgate.verbose", "true"));
        this.accountsFile = new File(properties.getProperty("dbgate.accounts", Home.path("Source/server_host/accounts/accounts.properties")));
        this.codec = new ProxyCodec(ProxyTable.loadDefault());
        this.table = this.codec.table();
        this.msgs = new Msgs(this.codec);
        this.sql = new SqlEngine(new File(this.dir, "sql"));
        this.sql.loadSchemaFile(new File(this.dir, "schema.txt"));
        this.sql.setHook(new SqlEngine.TableHook(){

            @Override
            public void beforeUse(SqlEngine sqlEngine, String string) {
                if (string.equals("login_accounts") || string.equals("user")) {
                    DbGateHost.this.syncAccounts();
                    DbGateHost.this.fillOrphanAccounts();
                }
                StatsProcedures.beforeUse(sqlEngine, string);
            }
        });
        this.sql.setLog(new SqlEngine.Log(){

            @Override
            public void log(String string) {
                if (string != null && string.contains("SAVE FAILED")) {
                    DbGateHost.this.count("sql save failed");
                }
                DbGateHost.this.log(string);
            }
        });
        this.log(this.sql.transactionMode());
        this.registerProcedures();
        this.store = new ObjectStore(new File(this.dir, "storage/objects.dat"));
        this.store.setLog(new ObjectStore.Log(){

            @Override
            public void log(String string) {
                DbGateHost.this.log(string);
            }
        });
        this.syncAccounts();
        this.log("dbgate: data dir " + this.dir.getAbsolutePath() + ", sql tables " + this.sql.tableNames() + ", storage objects " + this.store.size());
        for (String string : this.sql.recoveryNotes) {
            this.log("dbgate: RECOVERY " + string);
        }
        for (String string : this.store.startupNotes()) {
            this.log("dbgate: RECOVERY storage " + string);
        }
    }

    private void registerProcedures() {
        String[] stringArray;
        SqlEngine.Procedure procedure = new SqlEngine.Procedure(){

            @Override
            public SqlEngine.Result call(SqlEngine sqlEngine, List<Object> list) {
                return new SqlEngine.Result();
            }
        };
        this.sql.register("characterLoggedIn", procedure);
        PlayerPersistenceProcedures.register(this.sql);
        if ("roa64".equals(System.getProperty("dfhost.clientProfile"))) {
            PetCollectionProcedures.register(this.sql);
        }
        AccountBans.register(this.sql, this.accountsFile, new AccountBans.Logger(){

            @Override
            public void log(String string) {
                DbGateHost.this.log(string);
            }
        });
        ClanProcedures.register(this.sql);
        CraftingProcedures.register(this.sql);
        StatsProcedures.register(this.sql);
        for (String string : stringArray = new String[]{"expireCharacter", "restoreHistoricID"}) {
            if (this.sql.hasProcedure(string)) continue;
            this.sql.register(string, procedure);
        }
    }

    private void syncAccounts() {
        if (!this.accountsFile.isFile() || this.accountsFile.lastModified() + this.accountsFile.length() == this.accountsStamp) {
            return;
        }
        this.accountsStamp = this.accountsFile.lastModified() + this.accountsFile.length();
        Properties properties = new Properties();
        try (FileInputStream fileInputStream = new FileInputStream(this.accountsFile);){
            properties.load(fileInputStream);
        }
        catch (IOException iOException) {
            this.log("dbgate: cannot read " + this.accountsFile + ": " + iOException);
            return;
        }
        int n = 0;
        for (String string : properties.stringPropertyNames()) {
            long l;
            if (!string.startsWith("account.") || !string.endsWith(".id")) continue;
            String string2 = string.substring("account.".length(), string.length() - 3);
            try {
                l = Long.parseLong(properties.getProperty(string).trim());
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            this.sql.upsertRow("login_accounts", new String[]{"AccountID", "Username"}, new Object[]{l, string2}, new String[]{"AccountID"}, true);
            this.sql.upsertRow("User", new String[]{"AccountID", "login"}, new Object[]{l, string2}, new String[]{"AccountID"}, true);
            ++n;
        }
        this.log("dbgate: synced " + n + " account(s) from " + this.accountsFile);
    }

    SqlEngine sqlEngine() {
        return this.sql;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void fillOrphanAccounts() {
        if (this.inOrphanFill) {
            return;
        }
        this.inOrphanFill = true;
        try {
            HashSet<Object> hashSet = new HashSet<Object>();
            for (Object[] objectArray : this.sql.execute((String)"SELECT AccountID FROM login_accounts").rows) {
                hashSet.add(objectArray[0]);
            }
            for (Object[] objectArray : this.sql.execute((String)"SELECT AccountID FROM login_characters").rows) {
                Object object = objectArray[0];
                if (object == null || hashSet.contains(object)) continue;
                hashSet.add(object);
                String string = "account" + object;
                this.sql.upsertRow("login_accounts", new String[]{"AccountID", "Username"}, new Object[]{object, string}, new String[]{"AccountID"}, true);
                this.sql.upsertRow("User", new String[]{"AccountID", "login"}, new Object[]{object, string}, new String[]{"AccountID"}, true);
                this.log("dbgate: no login_accounts row for AccountID " + object + " (owns characters): created placeholder '" + string + "'");
            }
        }
        catch (RuntimeException runtimeException) {
            this.log("dbgate: fillOrphanAccounts failed: " + runtimeException);
        }
        finally {
            this.inOrphanFill = false;
        }
    }

    private void run() throws Exception {
        this.listen();
        this.loop();
    }

    void listen() throws IOException {
        String string = this.cfg.getProperty("dbgate.listen", "31104");
        for (String string2 : string.split(",")) {
            if ((string2 = string2.trim()).length() == 0) continue;
            final int n = Integer.parseInt(string2.substring(string2.indexOf(64) + 1).trim());
            String string3 = this.cfg.getProperty("dfhost.bindAddress", System.getProperty("dfhost.bindAddress", "127.0.0.1")).trim();
            boolean bl = string3.length() == 0 || string3.equals("0.0.0.0") || string3.equals("*");
            final ServerSocket serverSocket = new ServerSocket();
            serverSocket.bind(bl ? new InetSocketAddress(n) : new InetSocketAddress(string3, n));
            this.log("dbgate: listening on " + (bl ? "*" : string3) + ":" + n + " (nodes 104 sql + 103 storage)");
            Thread thread = new Thread(new Runnable(){

                /*
                 * WARNING - Removed try catching itself - possible behaviour change.
                 */
                @Override
                public void run() {
                    try {
                        while (true) {
                            Socket socket = serverSocket.accept();
                            socket.setTcpNoDelay(true);
                            Conn conn = new Conn(socket);
                            Object object = DbGateHost.this.conns;
                            synchronized (object) {
                                DbGateHost.this.conns.add(conn);
                            }
                            object = new Thread((Runnable)conn, "dbgate-conn-" + socket.getRemoteSocketAddress());
                            ((Thread)object).setDaemon(true);
                            ((Thread)object).start();
                        }
                    }
                    catch (IOException iOException) {
                        DbGateHost.this.log("dbgate: accept on " + n + " failed: " + iOException);
                        return;
                    }
                }
            }, "dbgate-accept-" + n);
            thread.setDaemon(true);
            thread.start();
        }
    }

    private void loop() throws Exception {
        long l;
        long l2 = Long.parseLong(this.cfg.getProperty("dbgate.maxSeconds", "0"));
        long l3 = l = System.currentTimeMillis();
        long l4 = l;
        while (l2 <= 0L || System.currentTimeMillis() - l < l2 * 1000L) {
            Thread.sleep(500L);
            if (System.currentTimeMillis() - l4 >= 5000L) {
                l4 = System.currentTimeMillis();
                try {
                    this.sql.retryDirty();
                }
                catch (Throwable throwable) {
                    this.log("dbgate: table save retry failed: " + throwable);
                }
            }
            if (System.currentTimeMillis() - l3 < 60000L) continue;
            l3 = System.currentTimeMillis();
            this.log(this.report());
        }
        this.log("dbgate: maxSeconds reached");
        System.exit(0);
    }

    private synchronized void shutdown() {
        if (this.shutDown) {
            return;
        }
        this.shutDown = true;
        try {
            int n = this.sql.retryDirty();
            if (n > 0) {
                this.log("dbgate: shutdown with " + n + " table(s) still NOT saved (see SAVE FAILED lines)");
            }
        }
        catch (Throwable throwable) {
            this.log("dbgate: shutdown table save failed: " + throwable);
        }
        try {
            this.store.close();
        }
        catch (Throwable throwable) {
            this.log("dbgate: shutdown: storage close FAILED: " + throwable);
        }
        this.log(this.report());
        this.log("dbgate: shut down");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public String report() {
        StringBuilder stringBuilder = new StringBuilder("dbgate report: ");
        Object object = this.counters;
        synchronized (object) {
            stringBuilder.append(this.counters);
        }
        stringBuilder.append(" storage objects=").append(this.store.size()).append(" reads=").append(this.store.reads).append(" writes=").append(this.store.writes).append(" deletes=").append(this.store.deletes).append(" ranges=").append(this.store.rangeQueries);
        stringBuilder.append(" commitFailures=").append(this.store.commitFailures).append(" compactFailures=").append(this.store.compactFailures).append(" sqlSaveFailures=").append(this.sql.saveFailures).append(" dirtyTables=").append(this.sql.dirtyCount());
        stringBuilder.append(" txCommits=").append(this.sql.txCommits).append(" txRollbacks=").append(this.sql.txRollbacks).append(" txGroupCommits=").append(this.sql.txGroupCommits);
        object = this.store.failure();
        if (object != null) {
            stringBuilder.append(" STORAGE FAILED: ").append((String)object);
        }
        stringBuilder.append("\n   tables ").append(this.sql.tableNames());
        for (Map.Entry<String, Integer> entry : this.unsupported.entrySet()) {
            stringBuilder.append("\n   unsupported x").append(entry.getValue()).append("  ").append(entry.getKey());
        }
        return stringBuilder.toString();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void count(String string) {
        Map<String, Long> map2 = this.counters;
        synchronized (map2) {
            Long l = this.counters.get(string);
            this.counters.put(string, l == null ? 1L : l + 1L);
        }
    }

    private void handle(Conn conn, NodeLink.Frame frame) {
        try {
            switch (frame.proxyId) {
                case 423: {
                    this.onSql(conn, frame);
                    break;
                }
                case 496: {
                    this.onRange(conn, frame);
                    break;
                }
                case 498: {
                    this.onOps(conn, frame);
                    break;
                }
                case 436: {
                    this.count("278 log");
                    Object object = this.msgs.decode(frame.proxyId, frame.payload, frame.src, frame.dst);
                    this.events.println(DbGateHost.stamp() + " " + Guid.str(frame.src) + " " + this.msgs.describe(object));
                    break;
                }
                default: {
                    String string;
                    this.count("other proxy " + frame.proxyId);
                    try {
                        string = this.msgs.describe(this.msgs.decode(frame.proxyId, frame.payload, frame.src, frame.dst));
                    }
                    catch (Exception exception) {
                        string = this.msgs.name(frame.proxyId) + " (" + frame.payload.length + " bytes, undecodable: " + exception + ")";
                    }
                    this.log("dbgate: unhandled " + string + " " + Guid.str(frame.src) + " -> " + Guid.str(frame.dst) + " (no answer)");
                    break;
                }
            }
        }
        catch (Throwable throwable) {
            this.count("errors");
            this.log("dbgate: handling proxy " + frame.proxyId + " from " + Guid.str(frame.src) + " failed" + (frame.proxyId == 498 || frame.proxyId == 423 ? " BEFORE A REPLY COULD BE BUILT (request undecodable or link down; the sender gets no answer)" : "") + ": " + throwable);
            StackTraceElement[] stackTraceElementArray = throwable.getStackTrace();
            for (int i = 0; i < Math.min(6, stackTraceElementArray.length); ++i) {
                this.log("      at " + stackTraceElementArray[i]);
            }
        }
    }

    private void onSql(Conn conn, NodeLink.Frame frame) throws Exception {
        Object object;
        Object object2;
        Object object3;
        String string;
        SqlEngine.Result result;
        Object object4 = this.msgs.decode(frame.proxyId, frame.payload, frame.src, frame.dst);
        String string2 = (String)this.msgs.get(object4, "bxM");
        int n = this.msgs.getInt(object4, "bxN");
        String string3 = (String)this.msgs.get(object4, "aeO");
        long l = System.nanoTime();
        try {
            result = this.sql.execute(string3 == null ? "" : string3);
            string = result.summary + (result.errorCode != 0 ? " ERROR " + result.errorCode : "");
            this.count("259 sql");
            if (result.failure != null) {
                string = "FAILED " + result.failure + " -> ERROR " + result.errorCode;
                this.count("259 sql failed write");
                object3 = DbGateHost.normalize(string3) + "  [ERROR " + result.errorCode + ": " + DbGateHost.clip(result.failure, 120) + "]";
                object2 = this.unsupported.get(object3);
                this.unsupported.put((String)object3, object2 == null ? 1 : (Integer)object2 + 1);
            }
        }
        catch (SqlEngine.Unsupported unsupported) {
            result = new SqlEngine.Result();
            string = "UNSUPPORTED (" + unsupported.getMessage() + ") -> empty result";
            object2 = DbGateHost.normalize(string3) + "  [" + unsupported.getMessage() + "]";
            object = this.unsupported.get(object2);
            this.unsupported.put((String)object2, object == null ? 1 : (Integer)object + 1);
            this.count("259 sql unsupported");
        }
        catch (RuntimeException runtimeException) {
            result = new SqlEngine.Result();
            string = "ENGINE ERROR " + runtimeException + " -> empty result";
            this.count("259 sql engine error");
        }
        try {
            object3 = this.buildResultSet(result);
        }
        catch (Exception exception) {
            object = new SqlEngine.Result();
            ((SqlEngine.Result)object).errorCode = 1105;
            object3 = this.buildResultSet((SqlEngine.Result)object);
            string = "RESULT ENCODING FAILED " + exception + " -> ERROR 1105";
            this.count("259 sql result encoding failed");
        }
        object2 = this.msgs.create(433, frame.dst, frame.src);
        this.msgs.set(object2, "bxM", string2);
        this.msgs.set(object2, "bxN", n);
        this.msgs.set(object2, "fqe", object3);
        conn.send(object2);
        if (this.verbose || string.startsWith("UNSUPPORTED") || string.startsWith("ENGINE") || string.startsWith("FAILED") || string.startsWith("RESULT")) {
            this.log("sql " + Guid.str(frame.src) + " [" + string2 + " #" + n + "] " + DbGateHost.clip(string3, 400) + "  => " + string + (result.rows.isEmpty() || result.rows.size() > 3 ? "" : " " + DbGateHost.rowsText(result)) + String.format(Locale.ROOT, " (%.1f ms)", (double)(System.nanoTime() - l) / 1000000.0));
        }
    }

    private static String rowsText(SqlEngine.Result result) {
        StringBuilder stringBuilder = new StringBuilder();
        for (Object[] objectArray : result.rows) {
            stringBuilder.append('[');
            for (int i = 0; i < objectArray.length; ++i) {
                stringBuilder.append(i == 0 ? "" : ", ").append(result.names[i]).append('=').append(objectArray[i]);
            }
            stringBuilder.append(']');
        }
        return DbGateHost.clip(stringBuilder.toString(), 300);
    }

    private Object buildResultSet(SqlEngine.Result result) throws Exception {
        Object object = this.newObj(432);
        DbGateHost.set(object, "pq", result.errorCode);
        DbGateHost.set(object, "iyS", result.rowsAffected);
        Object object2 = Array.newInstance(this.cls(424), result.names.length);
        for (int i = 0; i < result.names.length; ++i) {
            Object object3 = this.newObj(424);
            DbGateHost.set(object3, "Type", result.types[i].code);
            DbGateHost.set(object3, "Name", result.names[i]);
            DbGateHost.set(object3, "lqH", result.types[i] == SqlEngine.Type.STRING ? 255 : 0);
            Array.set(object2, i, object3);
        }
        DbGateHost.set(object, "iyQ", object2);
        Object object4 = Array.newInstance(this.cls(431), result.rows.size());
        for (int i = 0; i < result.rows.size(); ++i) {
            Object[] objectArray = result.rows.get(i);
            Object object5 = this.newObj(431);
            Object object6 = Array.newInstance(this.cls(425), objectArray.length);
            for (int j = 0; j < objectArray.length; ++j) {
                Array.set(object6, j, this.value(result.types[j], objectArray[j]));
            }
            DbGateHost.set(object5, "ily", object6);
            Array.set(object4, i, object5);
        }
        DbGateHost.set(object, "iyR", object4);
        return object;
    }

    private Object value(SqlEngine.Type type, Object object) throws Exception {
        Object object2;
        switch (type) {
            case INT: {
                object2 = this.newObj(427);
                DbGateHost.set(object2, "Value", object == null ? 0 : (int)((Number)SqlEngine.coerce(object, type)).longValue());
                break;
            }
            case BIGINT: {
                object2 = this.newObj(430);
                DbGateHost.set(object2, "hFI", object == null ? 0L : ((Number)SqlEngine.coerce(object, type)).longValue());
                break;
            }
            case FLOAT: {
                object2 = this.newObj(428);
                DbGateHost.set(object2, "ake", Float.valueOf(object == null ? 0.0f : ((Number)SqlEngine.coerce(object, type)).floatValue()));
                break;
            }
            case DOUBLE: {
                object2 = this.newObj(429);
                DbGateHost.set(object2, "iX", object == null ? 0.0 : ((Number)SqlEngine.coerce(object, type)).doubleValue());
                break;
            }
            default: {
                object2 = this.newObj(426);
                DbGateHost.set(object2, "Value", object == null ? null : SqlEngine.asString(object));
            }
        }
        DbGateHost.set(object2, "eiG", object == null);
        return object2;
    }

    private void onRange(Conn conn, NodeLink.Frame frame) throws Exception {
        this.count("515 range");
        Object object = this.msgs.decode(frame.proxyId, frame.payload, frame.src, frame.dst);
        int n = this.msgs.getInt(object, "bxN");
        long l = this.msgs.getGuid(object, "lip");
        long l2 = this.msgs.getGuid(object, "liq");
        List<Long> list = this.store.range(l, l2);
        int n2 = 0;
        do {
            int n3 = Math.min(8192, list.size() - n2);
            Object object2 = Array.newInstance(this.table.guidClass().javaClass(), n3);
            for (int i = 0; i < n3; ++i) {
                Array.set(object2, i, this.table.newGuid(list.get(n2 + i)));
            }
            Object object3 = this.msgs.create(497, frame.dst, frame.src);
            this.msgs.set(object3, "bxN", n);
            this.msgs.set(object3, "aCu", object2);
            this.msgs.set(object3, "fFW", (n2 += n3) >= list.size());
            conn.send(object3);
        } while (n2 < list.size());
        if (this.verbose) {
            this.log("storage " + Guid.str(frame.src) + " range #" + n + " " + Guid.str(l) + ".." + Guid.str(l2) + " => " + list.size() + " guid(s)");
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void onOps(Conn conn, NodeLink.Frame frame) throws Exception {
        this.count("513 ops");
        Object object = this.msgs.decode(frame.proxyId, frame.payload, frame.src, frame.dst);
        int n = this.msgs.getInt(object, "bxN");
        Object object2 = null;
        int n2 = 0;
        String string = null;
        try {
            object2 = this.msgs.get(object, "dHo");
            n2 = object2 == null ? 0 : Array.getLength(object2);
        }
        catch (Throwable throwable) {
            string = "ops array unreadable: " + throwable;
        }
        int[] nArray = new int[n2];
        long[] lArray = new long[n2];
        int[] nArray2 = new int[n2];
        Object[] objectArray = new Object[n2];
        String[] stringArray = new String[n2];
        int[] nArray3 = new int[4];
        int n3 = 0;
        String string2 = string;
        Object object3 = this.store;
        synchronized (object3) {
            for (int i = 0; i < n2; ++i) {
                block26: {
                    nArray2[i] = 1;
                    try {
                        Object object4 = Array.get(object2, i);
                        nArray[i] = (Integer)DbGateHost.get(object4, "FO");
                        lArray[i] = this.table.guidValue(DbGateHost.get(object4, "bT"));
                        Object object5 = DbGateHost.get(object4, "cNM");
                        String string3 = stringArray[i] = object5 != null ? object5.getClass().getName() : null;
                        if (nArray[i] == 1) {
                            byte[] byArray = this.store.get(lArray[i]);
                            if (byArray == null) {
                                nArray2[i] = 2;
                            } else {
                                objectArray[i] = this.codec.decodeNested(byArray);
                                nArray2[i] = 0;
                            }
                        } else if (nArray[i] == 2) {
                            if (object5 != null) {
                                this.store.put(lArray[i], this.codec.encodeNested(object5));
                                nArray2[i] = 0;
                            }
                        } else if (nArray[i] == 3) {
                            nArray2[i] = this.store.delete(lArray[i]) ? 0 : 2;
                        }
                    }
                    catch (Throwable throwable) {
                        nArray2[i] = 1;
                        objectArray[i] = null;
                        ++n3;
                        this.count("513 op failed");
                        if (string2 != null) break block26;
                        string2 = "op " + i + " (" + DbGateHost.opName(nArray[i]) + Guid.str(lArray[i]) + "): " + throwable;
                    }
                }
                if (nArray[i] < 1 || nArray[i] > 3) continue;
                int n4 = nArray[i];
                nArray3[n4] = nArray3[n4] + 1;
            }
            try {
                this.store.flush();
            }
            catch (Throwable throwable) {
                this.count("513 commit failed");
                int n5 = 0;
                for (int i = 0; i < n2; ++i) {
                    if (nArray[i] != 2 && nArray[i] != 3 || nArray2[i] != 0) continue;
                    nArray2[i] = 1;
                    ++n5;
                }
                n3 += n5;
                if (string2 == null) {
                    string2 = "commit: " + throwable;
                }
                this.log("dbgate: STORAGE COMMIT FAILED for ops #" + n + " from " + Guid.str(frame.src) + " (" + n5 + " write/delete op(s) answered as failed, nothing of the batch stored): " + throwable);
            }
        }
        try {
            object3 = Array.newInstance(this.cls(494), n2);
            for (int i = 0; i < n2; ++i) {
                Object object6 = this.newObj(494);
                DbGateHost.set(object6, "FO", nArray[i]);
                DbGateHost.set(object6, "bT", this.table.newGuid(lArray[i]));
                DbGateHost.set(object6, "cW", nArray2[i]);
                DbGateHost.set(object6, "cNM", objectArray[i]);
                Array.set(object3, i, object6);
            }
        }
        catch (Throwable throwable) {
            this.log("dbgate: building the 514 for ops #" + n + " failed: " + throwable + " - answering with no results");
            object3 = Array.newInstance(this.cls(494), 0);
            this.count("513 reply degraded");
        }
        Object object7 = this.msgs.create(499, frame.dst, frame.src);
        this.msgs.set(object7, "bxN", n);
        this.msgs.set(object7, "hqH", object3);
        conn.send(object7);
        if (n3 > 0) {
            this.log("dbgate: storage ops #" + n + " from " + Guid.str(frame.src) + ": " + n3 + " of " + n2 + " op(s) FAILED (cW=1); first: " + string2);
        }
        if (this.verbose) {
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < Math.min(6, n2); ++i) {
                stringBuilder.append(i == 0 ? "" : ", ").append(DbGateHost.opName(nArray[i])).append(Guid.str(lArray[i])).append(stringArray[i] != null ? " " + stringArray[i] : (objectArray[i] != null ? " " + objectArray[i].getClass().getName() : "")).append(" -> ").append(nArray2[i]);
            }
            this.log("storage " + Guid.str(frame.src) + " ops #" + n + " read=" + nArray3[1] + " write=" + nArray3[2] + " delete=" + nArray3[3] + ": " + stringBuilder + (n2 > 6 ? " ..." : ""));
        }
    }

    private static String opName(int n) {
        return n == 1 ? "read " : (n == 2 ? "write " : (n == 3 ? "delete " : "op" + n + " "));
    }

    ObjectStore objectStore() {
        return this.store;
    }

    private Class<?> cls(int n) throws Exception {
        ProxyTable.ProxyClass proxyClass = this.table.byId(n);
        if (proxyClass == null || proxyClass.javaClass() == null) {
            throw new IllegalStateException("proxy " + n + " has no Java class");
        }
        return proxyClass.javaClass();
    }

    private Object newObj(int n) throws Exception {
        return this.table.byId(n).newInstance();
    }

    private static Field field(Class<?> clazz, String string) {
        for (Class<?> clazz2 = clazz; clazz2 != null; clazz2 = clazz2.getSuperclass()) {
            try {
                Field field = clazz2.getDeclaredField(string);
                field.setAccessible(true);
                return field;
            }
            catch (NoSuchFieldException noSuchFieldException) {
                continue;
            }
        }
        throw new IllegalArgumentException(clazz.getName() + " has no field " + string);
    }

    static void set(Object object, String string, Object object2) throws Exception {
        DbGateHost.field(object.getClass(), string).set(object, object2);
    }

    static Object get(Object object, String string) throws Exception {
        return DbGateHost.field(object.getClass(), string).get(object);
    }

    private static String stamp() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.ROOT).format(new Date());
    }

    synchronized void log(String string) {
        String string2 = DbGateHost.stamp() + " " + string;
        this.log.println(string2);
        if (LOG_CONSOLE) {
            System.out.println(string2);
        }
    }

    static String clip(String string, int n) {
        if (string == null) {
            return "null";
        }
        return (string = string.replace('\n', ' ').replace('\r', ' ')).length() <= n ? string : string.substring(0, n) + "..(" + string.length() + ")";
    }

    static String normalize(String string) {
        if (string == null) {
            return "null";
        }
        String string2 = string.replaceAll("'(?:[^'\\\\]|\\\\.)*'", "?").replaceAll("\"(?:[^\"\\\\]|\\\\.)*\"", "?").replaceAll("\\b\\d+(\\.\\d+)?\\b", "?");
        return DbGateHost.clip(string2.replaceAll("\\s+", " ").trim(), 300);
    }

    private final class Conn
    implements Runnable {
        final Socket so;
        final DataOutputStream out;
        int peerNode = -1;

        Conn(Socket socket) throws IOException {
            this.so = socket;
            this.out = new DataOutputStream(new BufferedOutputStream(socket.getOutputStream(), 65536));
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        @Override
        public void run() {
            DbGateHost.this.log("dbgate: link up " + this.so.getRemoteSocketAddress());
            try {
                try {
                    DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(this.so.getInputStream(), 65536));
                    while (true) {
                        int n = dataInputStream.readUnsignedShort();
                        int n2 = dataInputStream.readUnsignedByte();
                        long l = dataInputStream.readLong();
                        long l2 = dataInputStream.readLong();
                        int n3 = dataInputStream.readInt();
                        if (n3 < 0 || n3 > 0x4000000) {
                            throw new IOException("bad frame length " + n3);
                        }
                        byte[] byArray = new byte[n3];
                        dataInputStream.readFully(byArray);
                        if (this.peerNode < 0 && !Guid.isClientNode(Guid.node(l)) && Guid.node(l) != 0) {
                            this.peerNode = Guid.node(l);
                            DbGateHost.this.log("dbgate: link " + this.so.getRemoteSocketAddress() + " identified as node" + this.peerNode);
                        }
                        DbGateHost.this.handle(this, new NodeLink.Frame(n, n2, l, l2, byArray));
                    }
                }
                catch (IOException iOException) {
                    DbGateHost.this.log("dbgate: link down " + this.so.getRemoteSocketAddress() + " (node" + this.peerNode + "): " + iOException);
                    List list = DbGateHost.this.conns;
                    synchronized (list) {
                        DbGateHost.this.conns.remove(this);
                    }
                    try {
                        this.so.close();
                    }
                    catch (IOException iOException2) {}
                }
            }
            catch (Throwable throwable) {
                List list = DbGateHost.this.conns;
                synchronized (list) {
                    DbGateHost.this.conns.remove(this);
                }
                try {
                    this.so.close();
                }
                catch (IOException iOException) {
                    // empty catch block
                }
                throw throwable;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        void send(Object object) throws Exception {
            NodeLink.Frame frame = DbGateHost.this.msgs.toFrame(object);
            DataOutputStream dataOutputStream = this.out;
            synchronized (dataOutputStream) {
                this.out.writeShort(frame.proxyId);
                this.out.writeByte(frame.flags);
                this.out.writeLong(frame.src);
                this.out.writeLong(frame.dst);
                this.out.writeInt(frame.payload.length);
                this.out.write(frame.payload);
                this.out.flush();
            }
        }
    }
}

