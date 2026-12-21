// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.webgate;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpsConfigurator;
import com.sun.net.httpserver.HttpsParameters;
import com.sun.net.httpserver.HttpsServer;
import dfhost.Home;
import dfhost.cluster.NodeLink;
import dfhost.frontend.AccountStore;
import dfhost.frontend.Guid;
import dfhost.frontend.Msgs;
import dfhost.frontend.NodeLinks;
import dfhost.holdings.CityBuildRanks;
import dfhost.proxy.ProxyCodec;
import dfhost.proxy.ProxyTable;
import dfhost.webgate.AccountWeb;
import dfhost.webgate.CityBuildPage;
import dfhost.webgate.ClanHtml;
import dfhost.webgate.ContentWeb;
import dfhost.webgate.DownloadGate;
import dfhost.webgate.Lzw;
import dfhost.webgate.MasterAnnouncer;
import dfhost.webgate.ServerKey;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Serializable;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public final class ClanWebHost
implements NodeLinks.Sink {
    static final int P_KHW = 434;
    static final int WEBGATE_NODE = 105;
    static final int WEBGATE_OS = 20;
    private final Msgs msgs;
    private final NodeLinks links;
    private final int ownNode;
    private final AtomicInteger seq = new AtomicInteger(1);
    private final Map<Long, LinkedBlockingQueue<String>> pending = new ConcurrentHashMap<Long, LinkedBlockingQueue<String>>();
    private final PrintWriter log;
    private final boolean rawDefault;
    private final long replyTimeoutMs;
    private final File staticDir;
    private final File xmlDir;
    private long requests;
    private long answered;
    private long timeouts;
    private long doubles;
    static final int MAX_CLAN_BODY = 65536;
    static final long ASK_GAP_MS = 250L;
    static final Pattern KEY_SHAPE = Pattern.compile("[A-Za-z0-9]{1,64}");
    static final String[] RESERVED = new String[]{"RemoteHost", "RequestID", "RequestURI"};
    static final Pattern DUMP_OWNER = Pattern.compile("QETUO|WRYIP|EXTBRM");
    private final ConcurrentHashMap<String, Boolean> inFlight = new ConcurrentHashMap();
    private final Map<String, Long> lastAsk = new ConcurrentHashMap<String, Long>();
    private volatile Semaphore clanSlots = new Semaphore(12);
    private long busyIp;
    private long busyAll;
    private long stripped;
    private long tooLarge;
    private volatile AccountWeb accountWeb;
    private volatile ContentWeb contentWeb;
    volatile CityBuildRanks cityRanks;

    /*
     * WARNING - void declaration
     */
    public static void main(String[] stringArray) throws Exception {
        long l;
        long l2;
        String string;
        void var5_10;
        Object object;
        Serializable serializable;
        String string2;
        Object object2;
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        for (String object42 : stringArray) {
            int n = object42.indexOf(61);
            if (n <= 0) continue;
            linkedHashMap.put(object42.substring(0, n), object42.substring(n + 1));
        }
        ClanWebHost.httpTimeouts(linkedHashMap);
        int n = Integer.parseInt(ClanWebHost.opt(linkedHashMap, "http", "21080"));
        final ClanWebHost clanWebHost = new ClanWebHost(Integer.parseInt(ClanWebHost.opt(linkedHashMap, "node", "106")), ClanWebHost.opt(linkedHashMap, "webgate", "127.0.0.1:31107"), ClanWebHost.opt(linkedHashMap, "log", Home.path("data/clanweb.log")), "true".equals(ClanWebHost.opt(linkedHashMap, "raw", "false")), Long.parseLong(ClanWebHost.opt(linkedHashMap, "replyTimeout", "5000")), ClanWebHost.opt(linkedHashMap, "static", Home.path("Source/server_host/webgate_static")), ClanWebHost.opt(linkedHashMap, "xmlDump", Home.path("data/webgate_xml")));
        clanWebHost.clanSlots = new Semaphore(Math.max(1, Integer.parseInt(ClanWebHost.opt(linkedHashMap, "clanThreads", "12"))));
        clanWebHost.log("clanweb: limits: clan pages " + ClanWebHost.opt(linkedHashMap, "clanThreads", "12") + " at a time, one per address, reply timeout " + ClanWebHost.opt(linkedHashMap, "replyTimeout", "5000") + " ms, POST body " + 65536 + " bytes, request time " + System.getProperty("sun.net.httpserver.maxReqTime") + " s, response time " + System.getProperty("sun.net.httpserver.maxRspTime") + " s");
        clanWebHost.cityRanks = new CityBuildRanks(new File(ClanWebHost.opt(linkedHashMap, "cityRights", new File(new File(ClanWebHost.opt(linkedHashMap, "log", Home.path("data/clanweb.log"))).getAbsoluteFile().getParentFile(), "clan_build_ranks.properties").getPath())));
        clanWebHost.log("clanweb: city building ranks in " + clanWebHost.cityRanks.file().getAbsolutePath());
        int n2 = Integer.parseInt(ClanWebHost.opt(linkedHashMap, "https", "0"));
        Object var5_8 = null;
        String string3 = null;
        if (n2 > 0) {
            object2 = ClanWebHost.opt(linkedHashMap, "tlsKeystore", null);
            string2 = ClanWebHost.opt(linkedHashMap, "tlsPasswordFile", null);
            if (object2 == null || string2 == null) {
                throw new IllegalArgumentException("https= needs tlsKeystore= and tlsPasswordFile=");
            }
            serializable = new StringBuilder();
            SSLContext sSLContext = ClanWebHost.loadTls(new File((String)object2), AccountWeb.Options.readSecret(new File(string2)).toCharArray(), serializable);
            string3 = serializable.toString();
        }
        if (!"false".equalsIgnoreCase(AccountWeb.Options.opt(linkedHashMap, "accountApi", "true"))) {
            try {
                object2 = AccountWeb.Options.from(linkedHashMap);
                ((AccountWeb.Options)object2).tlsFingerprint = string3;
                clanWebHost.accountWeb = new AccountWeb((AccountWeb.Options)object2, new AccountLog(clanWebHost));
            }
            catch (Exception exception) {
                clanWebHost.log("clanweb: account API NOT started: " + exception);
            }
        }
        object2 = ClanWebHost.opt(linkedHashMap, "patchRoot", null);
        clanWebHost.contentWeb = new ContentWeb(new File(ClanWebHost.opt(linkedHashMap, "content", Home.path("Source/server_host/server_content"))), new File(ClanWebHost.opt(linkedHashMap, "contentCache", Home.path("data/content_cache.tsv"))), object2 == null ? null : new File((String)object2), Integer.parseInt(ClanWebHost.opt(linkedHashMap, "contentScanSeconds", "0")), new AccountLog(clanWebHost));
        string2 = ClanWebHost.opt(linkedHashMap, "signingKey", null);
        Serializable serializable2 = string2 != null ? new File(string2) : (serializable = ClanWebHost.opt(linkedHashMap, "tlsPasswordFile", null) != null ? new File(new File(ClanWebHost.opt(linkedHashMap, "tlsPasswordFile", ".")).getAbsoluteFile().getParentFile(), "server_signing_key.json") : null);
        if (serializable != null && !"none".equals(string2)) {
            try {
                object = ServerKey.loadOrCreate((File)serializable);
                clanWebHost.contentWeb.setKey((ServerKey)object);
                clanWebHost.log("clanweb: server signing key " + ((ServerKey)object).publicHex().substring(0, 16) + "... (" + serializable + ")");
            }
            catch (Exception exception) {
                clanWebHost.log("clanweb: server signing key NOT available (" + exception + ") - content is published unsigned");
            }
        }
        clanWebHost.contentWeb.start();
        object = new HttpHandler(){

            @Override
            public void handle(HttpExchange httpExchange) throws IOException {
                clanWebHost.serve(httpExchange);
            }
        };
        String string4 = ClanWebHost.opt(linkedHashMap, "bind", "");
        InetSocketAddress inetSocketAddress = string4.length() == 0 ? new InetSocketAddress(n) : new InetSocketAddress(string4, n);
        HttpServer httpServer = HttpServer.create(inetSocketAddress, 256);
        httpServer.createContext("/", (HttpHandler)object);
        httpServer.setExecutor(Executors.newFixedThreadPool(32));
        httpServer.start();
        clanWebHost.log("clanweb: http on " + (string4.length() == 0 ? "port " + n : String.valueOf(inetSocketAddress)) + ", webgate node " + 105 + " at " + ClanWebHost.opt(linkedHashMap, "webgate", "127.0.0.1:31107") + ", own node " + clanWebHost.ownNode);
        HttpsServer httpsServer = null;
        if (var5_10 != null) {
            httpsServer = HttpsServer.create(string4.length() == 0 ? new InetSocketAddress(n2) : new InetSocketAddress(string4, n2), 256);
            string = var5_10;
            httpsServer.setHttpsConfigurator(new HttpsConfigurator((SSLContext)((Object)string), (SSLContext)((Object)string)){
                final /* synthetic */ SSLContext val$ctx;
                {
                    this.val$ctx = sSLContext2;
                    super(sSLContext);
                }

                @Override
                public void configure(HttpsParameters httpsParameters) {
                    SSLParameters sSLParameters = this.val$ctx.getDefaultSSLParameters();
                    sSLParameters.setProtocols(ClanWebHost.modernProtocols(this.val$ctx.getSupportedSSLParameters().getProtocols()));
                    sSLParameters.setNeedClientAuth(false);
                    httpsParameters.setSSLParameters(sSLParameters);
                }
            });
            httpsServer.createContext("/", (HttpHandler)object);
            httpsServer.setExecutor(Executors.newFixedThreadPool(Integer.parseInt(ClanWebHost.opt(linkedHashMap, "httpsThreads", "64"))));
            httpsServer.start();
            clanWebHost.log("clanweb: https on port " + n2 + ", certificate SHA-256 " + string3);
        }
        if ((string = ClanWebHost.opt(linkedHashMap, "listing", "")).length() > 0) {
            if (clanWebHost.accountWeb == null || httpsServer == null) {
                clanWebHost.log("clanweb: listing: needs the account API and https= - public listing NOT started");
            } else {
                String string5 = ClanWebHost.opt(linkedHashMap, "listingSecret", null);
                File file = string5 != null ? new File(string5) : new File(new File(ClanWebHost.opt(linkedHashMap, "tlsPasswordFile", ".")).getAbsoluteFile().getParentFile(), "listing_secret.txt");
                MasterAnnouncer.start(new File(string), file, clanWebHost.accountWeb, string3, n, n2, new AccountLog(clanWebHost));
            }
        }
        long l3 = l2 = (l = Long.parseLong(ClanWebHost.opt(linkedHashMap, "maxSeconds", "0"))) > 0L ? System.currentTimeMillis() + l * 1000L : Long.MAX_VALUE;
        while (System.currentTimeMillis() < l2) {
            Thread.sleep(60000L);
            clanWebHost.log("clanweb report: requests=" + clanWebHost.requests + " answered=" + clanWebHost.answered + " timeouts=" + clanWebHost.timeouts + " doubles=" + clanWebHost.doubles + " " + clanWebHost.limitsReport() + " links=" + clanWebHost.links.report() + (clanWebHost.accountWeb == null ? "" : "; " + clanWebHost.accountWeb.report()) + "; conns http=" + DownloadGate.trackedConnections(httpServer) + (httpsServer == null ? "" : " https=" + DownloadGate.trackedConnections(httpsServer)));
        }
        httpServer.stop(0);
        if (httpsServer != null) {
            httpsServer.stop(0);
        }
        clanWebHost.links.close();
    }

    static void httpTimeouts(Map<String, String> map2) {
        String[][] stringArrayArray;
        for (String[] stringArray : stringArrayArray = new String[][]{{"maxReqTime", "20"}, {"maxRspTime", "3600"}}) {
            String string = "sun.net.httpserver." + stringArray[0];
            if (System.getProperty(string) != null) continue;
            System.setProperty(string, ClanWebHost.opt(map2, stringArray[0], stringArray[1]));
        }
    }

    static String[] modernProtocols(String[] stringArray) {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string : stringArray) {
            if (!string.equals("TLSv1.2") && !string.equals("TLSv1.3")) continue;
            arrayList.add(string);
        }
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("this JVM supports neither TLSv1.2 nor TLSv1.3");
        }
        return arrayList.toArray(new String[arrayList.size()]);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static SSLContext loadTls(File file, char[] cArray, StringBuilder stringBuilder) throws Exception {
        Object object;
        KeyStore keyStore = KeyStore.getInstance("PKCS12");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            keyStore.load(fileInputStream, cArray);
        }
        finally {
            ((InputStream)fileInputStream).close();
        }
        String string = null;
        Object object2 = keyStore.aliases();
        while (object2.hasMoreElements()) {
            object = object2.nextElement();
            if (!keyStore.isKeyEntry((String)object)) continue;
            string = object;
            break;
        }
        if (string == null) {
            throw new IllegalArgumentException("no key entry in " + file);
        }
        object2 = keyStore.getCertificate(string);
        stringBuilder.append(ClanWebHost.sha256Hex(((Certificate)object2).getEncoded()));
        object = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        ((KeyManagerFactory)object).init(keyStore, cArray);
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(((KeyManagerFactory)object).getKeyManagers(), null, null);
        return sSLContext;
    }

    static String sha256Hex(byte[] byArray) throws Exception {
        byte[] byArray2 = MessageDigest.getInstance("SHA-256").digest(byArray);
        StringBuilder stringBuilder = new StringBuilder();
        for (byte by : byArray2) {
            stringBuilder.append(String.format("%02X", by & 0xFF));
        }
        return stringBuilder.toString();
    }

    public AccountWeb accountWeb() {
        return this.accountWeb;
    }

    static String opt(Map<String, String> map2, String string, String string2) {
        return map2.containsKey(string) ? map2.get(string) : string2;
    }

    public ClanWebHost(int n, String string, String string2, boolean bl, long l) throws Exception {
        this(n, string, string2, bl, l, null, null);
    }

    public ClanWebHost(int n, String string, String string2, boolean bl, long l, String string3, String string4) throws Exception {
        this.ownNode = n;
        this.staticDir = string3 == null || string3.length() == 0 ? null : new File(string3);
        this.xmlDir = string4 == null || string4.length() == 0 ? null : new File(string4);
        this.rawDefault = bl;
        this.replyTimeoutMs = l;
        File file = new File(string2);
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs();
        }
        this.log = new PrintWriter(new OutputStreamWriter((OutputStream)new FileOutputStream(file, true), "UTF-8"), true);
        this.msgs = new Msgs(new ProxyCodec(ProxyTable.loadDefault()));
        this.links = new NodeLinks(n, "105=" + string, null, this);
    }

    @Override
    public void onNodeFrame(int n, NodeLink nodeLink, NodeLink.Frame frame) {
        if (frame.proxyId != 434) {
            this.log("clanweb: ignoring frame proxy " + frame.proxyId + " " + Guid.str(frame.src) + " -> " + Guid.str(frame.dst));
            return;
        }
        try {
            Object object = this.msgs.decode(frame.proxyId, frame.payload, frame.src, frame.dst);
            String string = (String)this.msgs.get(object, "krX");
            LinkedBlockingQueue<String> linkedBlockingQueue = this.pending.get(frame.dst);
            if (linkedBlockingQueue == null) {
                this.log("clanweb: 261 for unknown request " + Guid.str(frame.dst) + " (" + (string == null ? -1 : string.length()) + " chars)");
                return;
            }
            linkedBlockingQueue.offer(string == null ? "" : string);
        }
        catch (Exception exception) {
            this.log("clanweb: cannot decode 261: " + exception);
        }
    }

    @Override
    public void log(String string) {
        this.log.println(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.ROOT).format(new Date()) + " " + string);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public String ask(String string, String string2, Map<String, String> map2) throws Exception {
        this.spaceAsk(string);
        int n = this.seq.getAndIncrement();
        long l = Guid.make(this.ownNode, 20, n);
        long l2 = Guid.make(105, 20, 1);
        String string3 = ClanWebHost.requestXml(string, n, string2, map2);
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.pending.put(l, linkedBlockingQueue);
        try {
            Object object;
            Object object2 = this.msgs.create(434, l, l2);
            this.msgs.set(object2, "krX", string3);
            NodeLink.Frame frame = this.msgs.toFrame(object2);
            if (!this.links.send(105, frame)) {
                this.log("clanweb: no link to the WebGate node");
                String string4 = null;
                return string4;
            }
            Object object3 = this;
            synchronized (object3) {
                ++this.requests;
            }
            object3 = (String)linkedBlockingQueue.poll(this.replyTimeoutMs, TimeUnit.MILLISECONDS);
            if (object3 != null && ((String)object3).length() < 4000) {
                while ((object = (String)linkedBlockingQueue.poll(200L, TimeUnit.MILLISECONDS)) != null) {
                    ClanWebHost clanWebHost = this;
                    synchronized (clanWebHost) {
                        ++this.doubles;
                    }
                    this.log("clanweb: request " + Guid.str(l) + " answered twice (" + ((String)object3).length() + " then " + ((String)object).length() + " chars), keeping the longer");
                    this.dumpXml(map2, "_short", ClanWebHost.unwrap((String)(((String)object3).length() >= ((String)object).length() ? object : object3)));
                    if (((String)object).length() <= ((String)object3).length()) continue;
                    object3 = object;
                }
            }
            object = this;
            synchronized (object) {
                if (object3 == null) {
                    ++this.timeouts;
                } else {
                    ++this.answered;
                }
            }
            object = object3;
            return object;
        }
        finally {
            this.pending.remove(l);
            if (string != null) {
                this.lastAsk.put(string, System.currentTimeMillis());
            }
        }
    }

    void spaceAsk(String string) throws InterruptedException {
        if (string == null) {
            return;
        }
        long l = System.currentTimeMillis();
        Long l2 = this.lastAsk.get(string);
        if (l2 != null && l - l2 < 250L) {
            Thread.sleep(250L - (l - l2));
            l = System.currentTimeMillis();
        }
        this.lastAsk.put(string, l);
        if (this.lastAsk.size() > 4096) {
            for (Map.Entry<String, Long> entry : this.lastAsk.entrySet()) {
                if (l - entry.getValue() <= 250L) continue;
                this.lastAsk.remove(entry.getKey());
            }
        }
    }

    static boolean reserved(String string) {
        for (String string2 : RESERVED) {
            if (!string2.equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    static int stripReserved(Map<String, String> map2) {
        int n = 0;
        Iterator<String> iterator = map2.keySet().iterator();
        while (iterator.hasNext()) {
            if (!ClanWebHost.reserved(iterator.next())) continue;
            iterator.remove();
            ++n;
        }
        return n;
    }

    static String requestXml(String string, int n, String string2, Map<String, String> map2) {
        StringBuilder stringBuilder = new StringBuilder(512);
        stringBuilder.append("<HTTPRequest>");
        stringBuilder.append("<RemoteHost Value=\"").append(ClanWebHost.esc(string)).append("\"/>");
        stringBuilder.append("<RequestID Value=\"").append(n).append("\"/>");
        stringBuilder.append("<RequestURI Value=\"").append(ClanWebHost.esc(string2)).append("\"/>");
        stringBuilder.append("<Parameters>");
        for (Map.Entry<String, String> entry : map2.entrySet()) {
            if (ClanWebHost.reserved(entry.getKey())) continue;
            stringBuilder.append("<Parameter Name=\"").append(ClanWebHost.esc(entry.getKey())).append("\" Value=\"").append(ClanWebHost.esc(entry.getValue())).append("\"/>");
        }
        stringBuilder.append("</Parameters></HTTPRequest>");
        return stringBuilder.toString();
    }

    static String esc(String string) {
        if (string == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder(string.length() + 8);
        block6: for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            switch (c) {
                case '&': {
                    stringBuilder.append("&amp;");
                    continue block6;
                }
                case '<': {
                    stringBuilder.append("&lt;");
                    continue block6;
                }
                case '>': {
                    stringBuilder.append("&gt;");
                    continue block6;
                }
                case '\"': {
                    stringBuilder.append("&quot;");
                    continue block6;
                }
                default: {
                    if (c < ' ' && c != '\t' && c != '\n' && c != '\r') {
                        stringBuilder.append(' ');
                        continue block6;
                    }
                    stringBuilder.append(c);
                }
            }
        }
        return stringBuilder.toString();
    }

    public static String unwrap(String string) {
        if (string == null) {
            return null;
        }
        Document document = ClanWebHost.parse(string);
        if (document == null) {
            return string;
        }
        Element element = document.getDocumentElement();
        for (Node node = element.getFirstChild(); node != null; node = node.getNextSibling()) {
            if (!(node instanceof Element) || !node.getNodeName().equals("Data")) continue;
            Element element2 = (Element)node;
            String string2 = element2.hasAttribute("Value") ? element2.getAttribute("Value") : element2.getTextContent();
            return Lzw.decode(string2);
        }
        return string;
    }

    public static Document parse(String string) {
        try {
            DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
            documentBuilderFactory.setNamespaceAware(false);
            documentBuilderFactory.setValidating(false);
            documentBuilderFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            documentBuilderFactory.setFeature("http://xml.org/sax/features/external-general-entities", false);
            documentBuilderFactory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            documentBuilderFactory.setXIncludeAware(false);
            documentBuilderFactory.setExpandEntityReferences(false);
            return documentBuilderFactory.newDocumentBuilder().parse(new ByteArrayInputStream(string.getBytes("UTF-8")));
        }
        catch (Exception exception) {
            return null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void serve(HttpExchange httpExchange) throws IOException {
        Object object;
        String string;
        int n;
        LinkedHashMap<String, String> linkedHashMap;
        block40: {
            Object object2;
            long l = System.currentTimeMillis();
            String string2 = httpExchange.getRequestURI().getPath();
            if (ContentWeb.handles(string2) && this.contentWeb != null) {
                try {
                    this.contentWeb.serve(httpExchange);
                }
                finally {
                    httpExchange.close();
                }
                return;
            }
            if (AccountWeb.handles(string2)) {
                AccountWeb accountWeb = this.accountWeb;
                if (accountWeb == null) {
                    httpExchange.sendResponseHeaders(503, -1L);
                    httpExchange.close();
                    return;
                }
                try {
                    accountWeb.serve(httpExchange);
                }
                finally {
                    httpExchange.close();
                }
                return;
            }
            linkedHashMap = new LinkedHashMap<String, String>();
            ClanWebHost.parseQuery(httpExchange.getRequestURI().getRawQuery(), linkedHashMap);
            String string3 = httpExchange.getRemoteAddress().getAddress().getHostAddress();
            if ("POST".equalsIgnoreCase(httpExchange.getRequestMethod())) {
                object2 = ClanWebHost.readClanBody(httpExchange.getRequestBody());
                if (object2 == null) {
                    ClanWebHost clanWebHost = this;
                    synchronized (clanWebHost) {
                        ++this.tooLarge;
                    }
                    this.log("clanweb: " + string3 + " POST " + string2 + ": body over " + 65536 + " bytes - 413");
                    ClanWebHost.sendText(httpExchange, 413, "Request too large.");
                    return;
                }
                ClanWebHost.parseQuery((String)object2, linkedHashMap);
            }
            if (ClanWebHost.stripReserved(linkedHashMap) > 0) {
                object2 = this;
                synchronized (object2) {
                    ++this.stripped;
                }
            }
            if ((object2 = (String)linkedHashMap.get("CharacterKey")) != null && !KEY_SHAPE.matcher((CharSequence)object2).matches()) {
                linkedHashMap.remove("CharacterKey");
            }
            String string4 = ClanWebHost.cookie(httpExchange.getRequestHeaders().getFirst("Cookie"), "dfclankey");
            if (!linkedHashMap.containsKey("CharacterKey") && string4 != null && KEY_SHAPE.matcher(string4).matches()) {
                linkedHashMap.put("CharacterKey", string4);
            }
            boolean bl = "true".equals(linkedHashMap.remove("raw")) || this.rawDefault;
            n = 200;
            try {
                int n2;
                if (string2.equals("/favicon.ico")) {
                    httpExchange.sendResponseHeaders(404, -1L);
                    httpExchange.close();
                    return;
                }
                if (string2.equals("/style.css")) {
                    ClanWebHost.sendBytes(httpExchange, ClanHtml.css().getBytes("UTF-8"), "text/css; charset=UTF-8", "public, max-age=31536000");
                    return;
                }
                if (string2.startsWith("/static/")) {
                    File file;
                    String string5 = string2.substring(8);
                    File file2 = file = this.staticDir == null || !string5.matches("[A-Za-z0-9_]+\\.png") ? null : new File(this.staticDir, string5);
                    if (file == null || !file.isFile()) {
                        httpExchange.sendResponseHeaders(404, -1L);
                        httpExchange.close();
                        return;
                    }
                    ClanWebHost.sendBytes(httpExchange, ClanWebHost.readFile(file), "image/png", "public, max-age=86400");
                    return;
                }
                int n3 = n2 = linkedHashMap.containsKey("CharacterKey") ? this.enterClan(string3) : 0;
                if (!linkedHashMap.containsKey("CharacterKey")) {
                    string = ClanHtml.noKeyPage();
                    break block40;
                }
                if (n2 != 0) {
                    string = ClanHtml.errorPage(n2 == 429 ? "Your previous clan page is still loading. Wait a moment and try again." : "The clan pages are busy right now. Try again in a few seconds.", linkedHashMap);
                    n = n2;
                    break block40;
                }
                try {
                    if (!linkedHashMap.containsKey("RequestOwner")) {
                        linkedHashMap.put("RequestOwner", "QETUO");
                    }
                    if (!linkedHashMap.containsKey("WebGateRequest")) {
                        linkedHashMap.put("WebGateRequest", "1");
                    }
                    if (String.valueOf(901).equals(linkedHashMap.get("WebGateRequest")) && !ClanHtml.isJournal(linkedHashMap)) {
                        string = CityBuildPage.render(this, this.cityRanks, string3, string2, linkedHashMap);
                        this.log("clanweb: " + string3 + " " + httpExchange.getRequestMethod() + " " + string2 + " " + ClanHtml.describe(linkedHashMap) + " -> city building page in " + (System.currentTimeMillis() - l) + " ms");
                    } else {
                        object = this.ask(string3, string2, linkedHashMap);
                        String string6 = ClanWebHost.unwrap((String)object);
                        this.log("clanweb: " + string3 + " " + httpExchange.getRequestMethod() + " " + string2 + " " + ClanHtml.describe(linkedHashMap) + " -> " + (object == null ? "TIMEOUT" : string6.length() + " chars" + (((String)object).length() != string6.length() ? " (lzw " + ((String)object).length() + ")" : "")) + " in " + (System.currentTimeMillis() - l) + " ms");
                        if (object == null) {
                            string = ClanHtml.errorPage("The clan server (WebGate node) did not answer within " + this.replyTimeoutMs / 1000L + " s.", linkedHashMap);
                            n = 504;
                        } else {
                            this.dumpXml(linkedHashMap, "", string6);
                            string = ClanHtml.render(string6, linkedHashMap, bl);
                        }
                    }
                }
                finally {
                    this.leaveClan(string3);
                }
            }
            catch (Exception exception) {
                this.log("clanweb: error serving " + string2 + ": " + exception);
                string = ClanHtml.errorPage("Error: " + exception, linkedHashMap);
                n = 500;
            }
        }
        byte[] byArray = string.getBytes("UTF-8");
        httpExchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        httpExchange.getResponseHeaders().set("Cache-Control", "no-cache");
        if (linkedHashMap.containsKey("CharacterKey")) {
            httpExchange.getResponseHeaders().set("Set-Cookie", "dfclankey=" + (String)linkedHashMap.get("CharacterKey") + "; Path=/; HttpOnly; SameSite=Strict");
        }
        httpExchange.sendResponseHeaders(n, byArray.length);
        object = httpExchange.getResponseBody();
        ((OutputStream)object).write(byArray);
        ((OutputStream)object).close();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    int enterClan(String string) {
        if (this.inFlight.putIfAbsent(string, Boolean.TRUE) != null) {
            ClanWebHost clanWebHost = this;
            synchronized (clanWebHost) {
                ++this.busyIp;
            }
            return 429;
        }
        if (!this.clanSlots.tryAcquire()) {
            this.inFlight.remove(string);
            ClanWebHost clanWebHost = this;
            synchronized (clanWebHost) {
                ++this.busyAll;
            }
            return 503;
        }
        return 0;
    }

    void leaveClan(String string) {
        this.clanSlots.release();
        this.inFlight.remove(string);
    }

    static String readClanBody(InputStream inputStream) throws IOException {
        int n;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byArray = new byte[4096];
        while ((n = inputStream.read(byArray)) > 0) {
            byteArrayOutputStream.write(byArray, 0, n);
            if (byteArrayOutputStream.size() <= 65536) continue;
            return null;
        }
        return new String(byteArrayOutputStream.toByteArray(), "UTF-8");
    }

    static void sendText(HttpExchange httpExchange, int n, String string) throws IOException {
        byte[] byArray = string.getBytes("UTF-8");
        httpExchange.getResponseHeaders().set("Content-Type", "text/plain; charset=UTF-8");
        httpExchange.getResponseHeaders().set("Connection", "close");
        httpExchange.sendResponseHeaders(n, byArray.length);
        OutputStream outputStream = httpExchange.getResponseBody();
        outputStream.write(byArray);
        outputStream.close();
    }

    synchronized String limitsReport() {
        return "busyIp=" + this.busyIp + " busyAll=" + this.busyAll + " stripped=" + this.stripped + " tooLarge=" + this.tooLarge;
    }

    static void sendBytes(HttpExchange httpExchange, byte[] byArray, String string, String string2) throws IOException {
        httpExchange.getResponseHeaders().set("Content-Type", string);
        httpExchange.getResponseHeaders().set("Cache-Control", string2);
        httpExchange.sendResponseHeaders(200, byArray.length);
        OutputStream outputStream = httpExchange.getResponseBody();
        outputStream.write(byArray);
        outputStream.close();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static byte[] readFile(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int n;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int)file.length());
            byte[] byArray = new byte[8192];
            while ((n = ((InputStream)fileInputStream).read(byArray)) > 0) {
                byteArrayOutputStream.write(byArray, 0, n);
            }
            byte[] byArray2 = byteArrayOutputStream.toByteArray();
            return byArray2;
        }
        finally {
            ((InputStream)fileInputStream).close();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void dumpXml(Map<String, String> map2, String string, String string2) {
        if (this.xmlDir == null || string2 == null) {
            return;
        }
        try {
            String string3 = map2.get("CharacterKey");
            String string4 = string2;
            if (string3 != null && string3.length() > 3) {
                string4 = string4.replace(string3, "MASKED");
            }
            LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>(map2);
            linkedHashMap.remove("CharacterKey");
            StringBuilder stringBuilder = new StringBuilder();
            for (Map.Entry object2 : linkedHashMap.entrySet()) {
                stringBuilder.append(stringBuilder.length() == 0 ? "" : "&").append((String)object2.getKey()).append('=').append(URLEncoder.encode((String)object2.getValue(), "UTF-8"));
            }
            int n = string4.startsWith("<?xml") ? string4.indexOf("?>") + 2 : 0;
            string4 = string4.substring(0, n) + "\n<!-- params: " + stringBuilder.toString().replace("--", "- -") + " -->\n" + string4.substring(n);
            String string5 = map2.get("RequestOwner");
            String string6 = map2.get("WebGateRequest");
            if (string5 == null || string6 == null || !DUMP_OWNER.matcher(string5).matches() || !string6.matches("[0-9]{1,3}")) {
                return;
            }
            this.xmlDir.mkdirs();
            String string7 = string5 + "_" + string6 + string + ".xml";
            FileOutputStream fileOutputStream = new FileOutputStream(new File(this.xmlDir, string7));
            try {
                ((OutputStream)fileOutputStream).write(string4.getBytes("UTF-8"));
            }
            finally {
                ((OutputStream)fileOutputStream).close();
            }
        }
        catch (Exception exception) {
            this.log("clanweb: cannot keep the XML: " + exception);
        }
    }

    static void parseQuery(String string, Map<String, String> map2) {
        if (string == null || string.length() == 0) {
            return;
        }
        for (String string2 : string.split("&")) {
            if (string2.length() == 0) continue;
            int n = string2.indexOf(61);
            try {
                String string3;
                String string4 = URLDecoder.decode(n < 0 ? string2 : string2.substring(0, n), "UTF-8");
                String string5 = string3 = n < 0 ? "" : URLDecoder.decode(string2.substring(n + 1), "UTF-8");
                if (string4.length() <= 0 || ClanWebHost.hasControl(string4)) continue;
                map2.put(string4, string3);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    static boolean hasControl(String string) {
        for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            if (c >= ' ' && c != '\u007f') continue;
            return true;
        }
        return false;
    }

    static String cookie(String string, String string2) {
        if (string == null) {
            return null;
        }
        for (String string3 : string.split(";")) {
            if (!(string3 = string3.trim()).startsWith(string2 + "=")) continue;
            return string3.substring(string2.length() + 1);
        }
        return null;
    }

    public NodeLinks links() {
        return this.links;
    }

    public List<Integer> connectedNodes() {
        return this.links.connectedNodes();
    }

    static final class AccountLog
    implements AccountStore.Log {
        private final ClanWebHost h;

        AccountLog(ClanWebHost clanWebHost) {
            this.h = clanWebHost;
        }

        @Override
        public void log(String string) {
            this.h.log("clanweb: " + string);
        }
    }
}

