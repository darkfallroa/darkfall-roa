// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.webgate;

import dfhost.frontend.AccountStore;
import dfhost.webgate.AccountWeb;
import dfhost.webgate.ClanWebHost;
import dfhost.webgate.Json;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Proxy;
import java.net.URL;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

public final class MasterAnnouncer
implements Runnable {
    static final int MIN_INTERVAL = 5;
    static final int MAX_INTERVAL = 600;
    private final File configFile;
    private final File secretFile;
    private final AccountWeb web;
    private final String fingerprint;
    private final int ownHttp;
    private final int ownHttps;
    private final AccountStore.Log log;
    private volatile boolean stop;
    private long configStamp = Long.MIN_VALUE;
    private Config config;
    private String configProblem;
    private String secret;
    private String listedId;
    private Config listedWith;
    private String lastError;
    private int failures;
    static final HostnameVerifier PINNED = new HostnameVerifier(){

        @Override
        public boolean verify(String string, SSLSession sSLSession) {
            return true;
        }
    };

    MasterAnnouncer(File file, File file2, AccountWeb accountWeb, String string, int n, int n2, AccountStore.Log log2) {
        this.configFile = file;
        this.secretFile = file2;
        this.web = accountWeb;
        this.fingerprint = string;
        this.ownHttp = n;
        this.ownHttps = n2;
        this.log = log2;
    }

    public static MasterAnnouncer start(File file, File file2, AccountWeb accountWeb, String string, int n, int n2, AccountStore.Log log2) {
        final MasterAnnouncer masterAnnouncer = new MasterAnnouncer(file, file2, accountWeb, string, n, n2, log2);
        Thread thread = new Thread((Runnable)masterAnnouncer, "listing-announcer");
        thread.setDaemon(true);
        thread.start();
        Runtime.getRuntime().addShutdownHook(new Thread("listing-remove"){

            @Override
            public void run() {
                masterAnnouncer.stop = true;
                masterAnnouncer.removeQuietly();
            }
        });
        log2.log("listing: announcer watching " + file + (file.isFile() ? "" : " (file missing = public listing off)"));
        return masterAnnouncer;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    Config readConfig() {
        Object object;
        if (!this.configFile.isFile()) {
            this.configProblem = null;
            return null;
        }
        long l = this.configFile.lastModified() ^ this.configFile.length();
        if (l == this.configStamp && this.config != null) {
            return this.config;
        }
        this.configStamp = l;
        Properties properties = new Properties();
        try {
            object = new FileInputStream(this.configFile);
            try {
                properties.load(new InputStreamReader((InputStream)object, "UTF-8"));
            }
            finally {
                ((InputStream)object).close();
            }
        }
        catch (IOException iOException) {
            this.note("cannot read " + this.configFile + ": " + iOException);
            this.config = null;
            return null;
        }
        object = new Config();
        ((Config)object).enabled = "true".equalsIgnoreCase(properties.getProperty("enabled", "false").trim());
        ((Config)object).master = properties.getProperty("master", "").trim();
        ((Config)object).masterPin = properties.getProperty("masterPin", "").replaceAll("[^0-9A-Fa-f]", "").toUpperCase(Locale.ROOT);
        ((Config)object).name = properties.getProperty("name", "").trim();
        ((Config)object).description = properties.getProperty("description", "").trim();
        ((Config)object).region = properties.getProperty("region", "").trim();
        ((Config)object).publicHost = properties.getProperty("publicHost", "").trim();
        ((Config)object).website = properties.getProperty("website", "").trim();
        ((Config)object).discord = properties.getProperty("discord", "").trim();
        ((Config)object).maxPlayers = MasterAnnouncer.intOpt(properties, "maxPlayers", 200);
        ((Config)object).httpsPort = MasterAnnouncer.intOpt(properties, "httpsPort", this.ownHttps);
        ((Config)object).webPort = MasterAnnouncer.intOpt(properties, "webPort", this.ownHttp);
        ((Config)object).gamePort = MasterAnnouncer.intOpt(properties, "gamePort", this.ownHttps > 443 ? this.ownHttps - 443 : 21000);
        ((Config)object).interval = MasterAnnouncer.intOpt(properties, "interval", 0);
        String string = null;
        if (((Config)object).enabled) {
            if (!((Config)object).master.startsWith("https://")) {
                string = "master must be an https:// URL";
            } else if (((Config)object).masterPin.length() != 0 && ((Config)object).masterPin.length() != 64) {
                string = "masterPin must be the 64 hex characters of the master's SHA-256 (or empty for a CA certificate)";
            } else if (((Config)object).name.length() < 3 || ((Config)object).name.length() > 40) {
                string = "name must be 3-40 characters";
            }
        }
        if (string != null) {
            this.note("listing.properties: " + string + " - public listing stays off");
            ((Config)object).enabled = false;
        } else {
            this.configProblem = null;
        }
        if (!((Config)object).master.endsWith("/")) {
            ((Config)object).master = ((Config)object).master + "/";
        }
        this.config = object;
        return this.config;
    }

    private static int intOpt(Properties properties, String string, int n) {
        String string2 = properties.getProperty(string, "").trim();
        try {
            return string2.length() == 0 ? n : Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            return n;
        }
    }

    private void note(String string) {
        if (!string.equals(this.configProblem)) {
            this.log.log("listing: " + string);
        }
        this.configProblem = string;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    String secret() throws IOException {
        Object object;
        if (this.secret != null) {
            return this.secret;
        }
        if (this.secretFile.isFile()) {
            object = new String(AccountWeb.readAll(this.secretFile), "UTF-8").trim();
            if (((String)object).matches("[0-9a-f]{64}")) {
                this.secret = object;
                return this.secret;
            }
            this.log.log("listing: " + this.secretFile + " is not a listing secret - making a new one");
        }
        object = new byte[32];
        new SecureRandom().nextBytes((byte[])object);
        StringBuilder stringBuilder = new StringBuilder();
        for (Object object2 : object) {
            stringBuilder.append(String.format("%02x", object2 & 0xFF));
        }
        File file = this.secretFile.getAbsoluteFile().getParentFile();
        if (file != null) {
            file.mkdirs();
        }
        File file2 = new File(this.secretFile.getPath() + ".tmp");
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            ((OutputStream)fileOutputStream).write((stringBuilder.toString() + "\n").getBytes("UTF-8"));
        }
        finally {
            ((OutputStream)fileOutputStream).close();
        }
        file2.setReadable(false, false);
        file2.setReadable(true, true);
        file2.setWritable(false, false);
        file2.setWritable(true, true);
        this.secretFile.delete();
        if (!file2.renameTo(this.secretFile)) {
            throw new IOException("cannot create " + this.secretFile);
        }
        this.log.log("listing: created a new listing secret in " + this.secretFile + " (keep it with the other secrets)");
        this.secret = stringBuilder.toString();
        return this.secret;
    }

    static String listingKey(String string) throws Exception {
        return ClanWebHost.sha256Hex(("dfi-listing:" + string).getBytes("US-ASCII")).toLowerCase(Locale.ROOT);
    }

    @Override
    public void run() {
        boolean bl = false;
        while (!this.stop) {
            long l;
            Config config = this.readConfig();
            if (config == null || !config.enabled) {
                if (bl || this.listedId != null) {
                    this.removeQuietly();
                    this.web.setListingKey(null);
                    this.log.log("listing: public listing switched OFF");
                }
                bl = false;
                l = 15000L;
            } else {
                if (!bl) {
                    this.log.log("listing: public listing ON - announcing \"" + config.name + "\" to " + config.master);
                }
                bl = true;
                l = this.beat(config);
            }
            this.pause(l);
        }
    }

    private void pause(long l) {
        long l2 = this.configFile.lastModified() ^ this.configFile.length();
        long l3 = System.currentTimeMillis() + l;
        while (!this.stop && System.currentTimeMillis() < l3) {
            try {
                Thread.sleep(1000L);
            }
            catch (InterruptedException interruptedException) {
                return;
            }
            if ((this.configFile.lastModified() ^ this.configFile.length()) == l2) continue;
            return;
        }
    }

    long beat(Config config) {
        int n = 60;
        try {
            Map map2;
            String string = this.secret();
            this.web.setListingKey(MasterAnnouncer.listingKey(string));
            Map<String, Object> map3 = this.web.status();
            Object object = map3.get("online");
            Map<String, Object> map4 = Json.obj("secret", string, "name", config.name, "description", config.description, "region", config.region, "max_players", config.maxPlayers, "online", object instanceof Number ? object : Long.valueOf(0L), "version", String.valueOf(map3.get("version")), "host", config.publicHost, "game_port", config.gamePort, "web_port", config.webPort, "https_port", config.httpsPort, "fingerprint", this.fingerprint, "website", config.website, "discord", config.discord);
            Object object2 = map3.get("client");
            map4.put("client", object2 instanceof Map && "x64".equals(((Map)object2).get("type")) ? "x64" : "x86");
            Object[] objectArray = this.post(config, "api/heartbeat", map4);
            int n2 = (Integer)objectArray[0];
            Map map5 = map2 = objectArray[1] instanceof Map ? (Map)objectArray[1] : null;
            if (n2 == 200 && map2 != null && Boolean.TRUE.equals(map2.get("ok"))) {
                String string2 = String.valueOf(map2.get("id"));
                if (!string2.equals(this.listedId)) {
                    this.log.log("listing: listed as " + string2 + " on " + config.master);
                }
                this.listedId = string2;
                this.listedWith = config;
                this.lastError = null;
                this.failures = 0;
                if (map2.get("interval") instanceof Number) {
                    n = ((Number)map2.get("interval")).intValue();
                }
            } else {
                String string3 = "master answered HTTP " + n2 + (map2 != null && map2.get("error") != null ? ": " + map2.get("error") : "");
                this.fail(string3);
                this.listedId = null;
                n = this.backoff();
            }
        }
        catch (Exception exception) {
            this.fail("heartbeat to " + config.master + " failed: " + exception);
            n = this.backoff();
        }
        if (config.interval > 0) {
            n = config.interval;
        }
        return (long)Math.max(5, Math.min(600, n)) * 1000L;
    }

    private int backoff() {
        ++this.failures;
        return Math.min(600, 60 << Math.min(4, this.failures - 1));
    }

    private void fail(String string) {
        if (!string.equals(this.lastError)) {
            this.log.log("listing: " + string);
        }
        this.lastError = string;
    }

    void removeQuietly() {
        Config config = this.listedWith;
        if (config == null || this.secret == null) {
            return;
        }
        try {
            Object[] objectArray = this.post(config, "api/remove", Json.obj("secret", this.secret, "host", config.publicHost, "game_port", config.gamePort));
            this.log.log("listing: removed from " + config.master + " (HTTP " + objectArray[0] + ")");
        }
        catch (Exception exception) {
            this.log.log("listing: removal failed (" + exception + "); the entry expires by itself in about 3 minutes");
        }
        this.listedId = null;
        this.listedWith = null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    Object[] post(Config config, String string, Map<String, Object> map2) throws Exception {
        Object object;
        URL uRL = new URL(config.master + string);
        if (!"https".equals(uRL.getProtocol())) {
            throw new IOException("the master must be https");
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection)uRL.openConnection(Proxy.NO_PROXY);
        if (config.masterPin.length() == 64) {
            object = SSLContext.getInstance("TLS");
            ((SSLContext)object).init(null, new TrustManager[]{new PinTrust(config.masterPin)}, new SecureRandom());
            httpsURLConnection.setSSLSocketFactory(((SSLContext)object).getSocketFactory());
            httpsURLConnection.setHostnameVerifier(PINNED);
        }
        object = Json.write(map2).getBytes("UTF-8");
        httpsURLConnection.setConnectTimeout(10000);
        httpsURLConnection.setReadTimeout(30000);
        httpsURLConnection.setInstanceFollowRedirects(false);
        httpsURLConnection.setUseCaches(false);
        httpsURLConnection.setDoOutput(true);
        httpsURLConnection.setRequestMethod("POST");
        httpsURLConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
        httpsURLConnection.setRequestProperty("User-Agent", "DFI-Gate-Listing/1");
        httpsURLConnection.setFixedLengthStreamingMode(((Object)object).length);
        try {
            Object[] objectArray;
            OutputStream outputStream = httpsURLConnection.getOutputStream();
            try {
                outputStream.write((byte[])object);
            }
            finally {
                outputStream.close();
            }
            int n = httpsURLConnection.getResponseCode();
            InputStream inputStream = n >= 400 ? httpsURLConnection.getErrorStream() : httpsURLConnection.getInputStream();
            Object object2 = null;
            if (inputStream != null) {
                try {
                    int n2;
                    objectArray = new ByteArrayOutputStream();
                    byte[] byArray = new byte[4096];
                    while ((n2 = inputStream.read(byArray)) > 0 && objectArray.size() < 65536) {
                        objectArray.write(byArray, 0, n2);
                    }
                    object2 = Json.parse(new String(objectArray.toByteArray(), "UTF-8"));
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    object2 = null;
                }
                finally {
                    inputStream.close();
                }
            }
            objectArray = new Object[]{n, object2};
            return objectArray;
        }
        finally {
            httpsURLConnection.disconnect();
        }
    }

    static final class PinTrust
    implements X509TrustManager {
        private final String pin;

        PinTrust(String string) {
            this.pin = string;
        }

        @Override
        public void checkServerTrusted(X509Certificate[] x509CertificateArray, String string) throws CertificateException {
            String string2;
            if (x509CertificateArray == null || x509CertificateArray.length == 0) {
                throw new CertificateException("the master sent no certificate");
            }
            try {
                string2 = ClanWebHost.sha256Hex(x509CertificateArray[0].getEncoded());
            }
            catch (Exception exception) {
                throw new CertificateException(exception.toString());
            }
            if (!string2.equals(this.pin)) {
                throw new CertificateException("the master's certificate " + string2.substring(0, 16) + "... is not the pinned " + this.pin.substring(0, 16) + "...");
            }
        }

        @Override
        public void checkClientTrusted(X509Certificate[] x509CertificateArray, String string) throws CertificateException {
            throw new CertificateException("not a server");
        }

        @Override
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    static final class Config {
        boolean enabled;
        String master;
        String masterPin;
        String name;
        String description;
        String region;
        String publicHost;
        String website;
        String discord;
        int maxPlayers;
        int gamePort;
        int webPort;
        int httpsPort;
        int interval;

        Config() {
        }
    }
}

