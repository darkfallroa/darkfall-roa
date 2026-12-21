// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.webgate;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpsExchange;
import dfhost.Home;
import dfhost.frontend.AccountStore;
import dfhost.webgate.ClanHtml;
import dfhost.webgate.ClanWebHost;
import dfhost.webgate.DownloadGate;
import dfhost.webgate.Json;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

public final class AccountWeb {
    static final Pattern USERNAME = Pattern.compile("[A-Za-z0-9_]{3,16}");
    static final Pattern EMAIL = Pattern.compile("[^@\\s<>\"]{1,64}@[^@\\s<>\"]+\\.[^@\\s<>\"]+");
    static final Set<String> RESERVED = new LinkedHashSet<String>(Arrays.asList("admin", "administrator", "gm", "gamemaster", "root", "system", "server", "support", "moderator", "mod", "darkfall", "aventurine", "null", "guest"));
    public static final int PASSWORD_MIN = 8;
    public static final int PASSWORD_MAX = 64;
    private final Options o;
    private final AccountStore store;
    private final AccountStore.Log log;
    final RateLimiter loginIp;
    final RateLimiter registerIp;
    final RateLimiter registerGlobal;
    final RateLimiter accountFail;
    final RateLimiter accountFailAll;
    static volatile DownloadGate gate;
    private final DownloadGate downloads;
    final AtomicLong registered = new AtomicLong();
    final AtomicLong logins = new AtomicLong();
    final AtomicLong loginFailures = new AtomicLong();
    final AtomicLong limited = new AtomicLong();
    final AtomicLong patchFiles = new AtomicLong();
    final AtomicLong passwordChanges = new AtomicLong();
    static final Pattern HOST_HEADER;
    static final String GENERIC_LOGIN = "Wrong username or password.";
    static final String SHARED_NO_CHANGE = "This account has no password of its own yet. Ask the server staff to set one.";
    static final String TOO_MANY = "Too many attempts. Wait a minute and try again.";
    private final CharTable charTable = new CharTable();
    private volatile String listingKey;
    private long manifestStamp = Long.MIN_VALUE;
    private String manifestVersion;
    private String manifestSha;
    private String manifestClientType;
    private long manifestProtocol;
    private List<String> manifestVariants = new ArrayList<String>();
    private Set<String> manifestFiles = new HashSet<String>();
    public static final int CLIENT_PROTOCOL = 1048;
    public static final int DELIVERY = 2;
    private long newsStamp = Long.MIN_VALUE;
    private News newsCache = new News(new ArrayList<Object>(), null);
    static final Pattern PACK_NAME;
    private static DownloadGate fallback;
    static final String PAGE_CSS = "<style>body{min-height:100vh;}#main{max-width:440px;margin:0 auto;padding:18px 16px 30px 16px;}.card{border-radius:8px;box-shadow:0 4px 14px rgba(0,0,0,0.35);margin-bottom:14px;}.in{border-radius:4px;padding:8px 9px;font-size:14px;}input.btn{padding:8px 18px;font-size:13px;border-radius:5px;cursor:pointer;}.banner{border-radius:6px;}.hero img{max-width:80%;height:auto;}.links{text-align:center;color:#6b7483;font-size:12px;margin-top:6px;}.links a{color:#9cc3ff;}.rules{margin:0 0 10px 18px;padding:0;color:#9aa4b1;font-size:12px;}</style>";
    static final int MAX_BODY = 16384;

    public static String checkUsername(String string) {
        if (string == null || string.length() == 0) {
            return "Choose a username.";
        }
        if (!USERNAME.matcher(string).matches()) {
            return "Usernames are 3 to 16 characters: letters, digits and underscore.";
        }
        String string2 = string.toLowerCase(Locale.ROOT);
        if (RESERVED.contains(string2) || string2.matches("account[0-9]+")) {
            return "That username is reserved. Choose another.";
        }
        return null;
    }

    public static String checkPassword(String string, String string2) {
        if (string == null || string.length() < 8) {
            return "Passwords need at least 8 characters.";
        }
        if (string.length() > 64) {
            return "Passwords can have at most 64 characters.";
        }
        for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            if (c >= ' ' && c <= '~') continue;
            return "Passwords may use letters, digits, spaces and the symbols on a US keyboard only.";
        }
        if (string2 != null && string.equalsIgnoreCase(string2)) {
            return "The password must not be the username.";
        }
        return null;
    }

    public static String checkEmail(String string, boolean bl) {
        if (string == null || string.length() == 0) {
            return bl ? "Enter an e-mail address." : null;
        }
        if (string.length() > 254 || !EMAIL.matcher(string).matches()) {
            return "That e-mail address does not look right.";
        }
        return null;
    }

    public AccountWeb(Options options, AccountStore.Log log2) throws IOException {
        this.o = options;
        this.log = log2;
        this.store = new AccountStore(options.accounts, 0);
        this.store.setLog(log2);
        this.loginIp = new RateLimiter(options.loginPerMinute, 60000L);
        this.registerIp = new RateLimiter(options.registerPerMinute, 60000L);
        this.registerGlobal = new RateLimiter(options.registerPerHour, 3600000L);
        this.accountFail = new RateLimiter(options.accountFailures, 900000L);
        this.accountFailAll = new RateLimiter(options.accountFailures <= 0 ? 0 : options.accountFailures * 5, 900000L);
        gate = this.downloads = new DownloadGate(options.maxPatchDownloads, options.maxPatchDownloadsPerIp, options.downloadStallSeconds, log2);
        this.log("accounts: web API on, accounts " + options.accounts + " (" + this.store.size() + "), registration " + (options.registration ? "open" : "closed") + ", limits login " + options.loginPerMinute + "/min/IP, register " + options.registerPerMinute + "/min/IP + " + options.registerPerHour + "/h, patch root " + (options.patchRoot == null ? "none" : options.patchRoot.getPath()) + ", news " + options.newsFile + ", shared password " + (options.sharedPassword == null ? "none" : "set") + (options.httpsPort > 0 ? ", https " + options.httpsPort + (options.secureAccountsOnly ? " (passwords https only)" : " (passwords also on http)") : ", no https"));
    }

    public AccountStore store() {
        return this.store;
    }

    void log(String string) {
        if (this.log != null) {
            this.log.log(string);
        }
    }

    public String report() {
        return "accounts: registered=" + this.registered + " logins=" + this.logins + " loginFailures=" + this.loginFailures + " passwordChanges=" + this.passwordChanges + " rateLimited=" + this.limited + " patchFiles=" + this.patchFiles + "; " + this.downloads.report();
    }

    public static boolean handles(String string) {
        return string.startsWith("/api/") || string.startsWith("/patch/") || string.equals("/register") || string.equals("/account") || string.equals("/register/") || string.equals("/account/");
    }

    public void serve(HttpExchange httpExchange) throws IOException {
        String string = httpExchange.getRequestURI().getPath();
        String string2 = httpExchange.getRequestMethod().toUpperCase(Locale.ROOT);
        String string3 = httpExchange.getRemoteAddress().getAddress().getHostAddress();
        try {
            if (this.needsSecure(httpExchange, string)) {
                this.refuseInsecure(httpExchange, string, string2);
                return;
            }
            if (string.startsWith("/patch/")) {
                this.servePatch(httpExchange, string.substring("/patch/".length()), string2, string3);
                return;
            }
            if (string.equals("/register") || string.equals("/register/")) {
                this.servePage(httpExchange, string2, string3, true);
                return;
            }
            if (string.equals("/account") || string.equals("/account/")) {
                this.servePage(httpExchange, string2, string3, false);
                return;
            }
            if (string.equals("/api/status")) {
                if (!string2.equals("GET") && !string2.equals("HEAD")) {
                    AccountWeb.json(httpExchange, 405, AccountWeb.err("Use GET."));
                    return;
                }
                AccountWeb.json(httpExchange, 200, this.status());
                return;
            }
            if (string.equals("/api/news")) {
                if (!string2.equals("GET") && !string2.equals("HEAD")) {
                    AccountWeb.json(httpExchange, 405, AccountWeb.err("Use GET."));
                    return;
                }
                AccountWeb.json(httpExchange, 200, Json.obj("ok", Boolean.TRUE, "items", this.news().items));
                return;
            }
            if (string.equals("/api/account/register") || string.equals("/api/account/login") || string.equals("/api/account/password")) {
                Map<String, String> map2;
                if (!string2.equals("POST")) {
                    AccountWeb.json(httpExchange, 405, AccountWeb.err("Use POST."));
                    return;
                }
                try {
                    map2 = AccountWeb.readInput(httpExchange);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    AccountWeb.json(httpExchange, 400, AccountWeb.err("Send a JSON object."));
                    return;
                }
                Result result = string.endsWith("/register") ? this.register(string3, map2.get("username"), map2.get("password"), map2.get("email")) : (string.endsWith("/login") ? this.login(string3, map2.get("username"), map2.get("password")) : this.changePassword(string3, map2.get("username"), map2.get("password"), map2.get("newPassword")));
                AccountWeb.json(httpExchange, result.limited ? 429 : 200, result.body);
                return;
            }
            AccountWeb.json(httpExchange, 404, AccountWeb.err("Unknown API call."));
        }
        catch (BodyTooLarge bodyTooLarge) {
            AccountWeb.json(httpExchange, 413, AccountWeb.err("Request too large."));
        }
        catch (IOException iOException) {
            this.log("accounts: error serving " + string + ": " + iOException);
            throw iOException;
        }
        catch (RuntimeException runtimeException) {
            this.log("accounts: error serving " + string + ": " + runtimeException);
            AccountWeb.json(httpExchange, 500, AccountWeb.err("Server error."));
        }
    }

    static Map<String, Object> err(String string) {
        return Json.obj("ok", Boolean.FALSE, "error", string);
    }

    static boolean isPasswordPath(String string) {
        return string.startsWith("/api/account/") || string.equals("/register") || string.equals("/register/") || string.equals("/account") || string.equals("/account/");
    }

    boolean needsSecure(HttpExchange httpExchange, String string) {
        return this.o.httpsPort > 0 && this.o.secureAccountsOnly && !(httpExchange instanceof HttpsExchange) && AccountWeb.isPasswordPath(string);
    }

    static String requestHost(HttpExchange httpExchange) {
        String string = httpExchange.getRequestHeaders().getFirst("Host");
        if (string == null) {
            return null;
        }
        int n = (string = string.trim()).lastIndexOf(58);
        if (n > 0 && string.indexOf(93) < 0) {
            string = string.substring(0, n);
        }
        return HOST_HEADER.matcher(string).matches() ? string : null;
    }

    String secureUrl(HttpExchange httpExchange, String string) {
        String string2 = AccountWeb.requestHost(httpExchange);
        return "https://" + (string2 == null ? "<server>" : string2) + ":" + this.o.httpsPort + string;
    }

    void refuseInsecure(HttpExchange httpExchange, String string, String string2) throws IOException {
        String string3 = this.secureUrl(httpExchange, string.endsWith("/") ? string.substring(0, string.length() - 1) : string);
        if (string.startsWith("/api/")) {
            AccountWeb.json(httpExchange, 403, Json.obj("ok", Boolean.FALSE, "error", "Account calls need the secure address (HTTPS port " + this.o.httpsPort + "). Update your launcher.", "https", this.o.httpsPort));
            return;
        }
        String string4 = string.startsWith("/register") ? "Create account" : "Change password";
        String string5 = this.frame(string4, ClanHtml.banner("warn", "This page only works over a secure connection.") + ClanHtml.card(string4, "<p>Use the " + ClanHtml.h(this.o.serverName) + " launcher (it uses the secure address by itself), or open <b>" + ClanHtml.h(string3) + "</b> in your browser. The server uses its own certificate, so the browser asks you to confirm it once.</p>" + (this.o.tlsFingerprint == null ? "" : "<p class='hint'>Certificate SHA-256: " + ClanHtml.h(this.o.tlsFingerprint) + "</p>"), null));
        byte[] byArray = string5.getBytes("UTF-8");
        httpExchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        AccountWeb.securityHeaders(httpExchange);
        boolean bl = string2.equals("HEAD");
        httpExchange.sendResponseHeaders(string2.equals("POST") ? 403 : 200, bl ? -1L : (long)byArray.length);
        if (bl) {
            httpExchange.close();
            return;
        }
        OutputStream outputStream = httpExchange.getResponseBody();
        outputStream.write(byArray);
        outputStream.close();
    }

    static String limitKey(String string) {
        if (string == null || string.indexOf(58) < 0) {
            return string;
        }
        try {
            String string2 = string.indexOf(37) >= 0 ? string.substring(0, string.indexOf(37)) : string;
            byte[] byArray = InetAddress.getByName(string2).getAddress();
            if (byArray.length != 16) {
                return string;
            }
            StringBuilder stringBuilder = new StringBuilder(24);
            for (int i = 0; i < 8; i += 2) {
                stringBuilder.append(Integer.toHexString((byArray[i] & 0xFF) << 8 | byArray[i + 1] & 0xFF)).append(':');
            }
            return stringBuilder.append(":/64").toString();
        }
        catch (Exception exception) {
            return string;
        }
    }

    static String failKey(String string, String string2) {
        return string + "|" + AccountWeb.limitKey(string2);
    }

    static boolean asciiName(String string) {
        for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            if (c >= '!' && c <= '~') continue;
            return false;
        }
        return true;
    }

    Result register(String string, String string2, String string3, String string4) throws IOException {
        long l = System.currentTimeMillis();
        if (!this.o.registration) {
            return new Result(AccountWeb.err("Registration is closed on this server."), false);
        }
        if (!this.registerIp.tryAcquire(AccountWeb.limitKey(string), l)) {
            this.limited.incrementAndGet();
            this.log("accounts: register rate limit for " + string);
            return new Result(AccountWeb.err(TOO_MANY), true);
        }
        string2 = string2 == null ? null : string2.trim();
        string4 = string4 == null ? null : string4.trim();
        String string5 = AccountWeb.checkUsername(string2);
        if (string5 == null) {
            string5 = AccountWeb.checkPassword(string3, string2);
        }
        if (string5 == null) {
            string5 = AccountWeb.checkEmail(string4, this.o.requireEmail);
        }
        if (string5 != null) {
            return new Result(AccountWeb.err(string5), false);
        }
        if (this.registerGlobal.blocked("all", l)) {
            this.limited.incrementAndGet();
            this.log("accounts: global registration limit reached (" + this.o.registerPerHour + "/h), refused " + string);
            return new Result(AccountWeb.err("Too many new accounts right now. Try again later."), true);
        }
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        if (string4 != null && string4.length() > 0) {
            linkedHashMap.put("email", string4);
        }
        linkedHashMap.put("created", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ROOT).format(new Date()));
        linkedHashMap.put("createdBy", "web " + string);
        AccountStore.Account account = this.store.register(string2, string3, linkedHashMap);
        if (account == null) {
            return new Result(AccountWeb.err("That username is taken."), false);
        }
        this.registerGlobal.record("all", l);
        this.registered.incrementAndGet();
        this.log("accounts: registered '" + account.name + "' (id " + account.accountId + ") from " + string);
        return new Result(Json.obj("ok", Boolean.TRUE, "account", account.name), false);
    }

    private AccountStore.Account authenticate(String string, String string2, String string3, long l) {
        boolean bl;
        String string4;
        String string5 = string4 = string2 == null ? "" : string2.trim().toLowerCase(Locale.ROOT);
        if (string2 == null || string3 == null || string2.length() > 64 || string3.length() > 256 || !AccountWeb.asciiName(string2.trim())) {
            return null;
        }
        String string6 = AccountWeb.failKey(string4, string);
        if (this.accountFail.blocked(string6, l) || this.accountFailAll.blocked(string4, l)) {
            return null;
        }
        AccountStore.Account account = this.store.get(string2.trim());
        if (account == null) {
            AccountStore.hashPassword(new byte[16], string3);
            bl = false;
        } else {
            bl = account.verifyLogin(string3, this.o.sharedPassword);
        }
        if (!bl) {
            this.accountFail.record(string6, l);
            this.accountFailAll.record(string4, l);
            return null;
        }
        return account;
    }

    Result login(String string, String string2, String string3) {
        long l = System.currentTimeMillis();
        if (!this.loginIp.tryAcquire(AccountWeb.limitKey(string), l)) {
            this.limited.incrementAndGet();
            this.log("accounts: login rate limit for " + string);
            return new Result(AccountWeb.err(TOO_MANY), true);
        }
        AccountStore.Account account = this.authenticate(string, string2, string3, l);
        if (account == null) {
            this.loginFailures.incrementAndGet();
            this.log("accounts: failed web login from " + string);
            return new Result(AccountWeb.err(GENERIC_LOGIN), false);
        }
        this.logins.incrementAndGet();
        this.log("accounts: web login '" + account.name + "' from " + string);
        int n = AccountStore.maxCharactersPerAccount();
        boolean bl = n <= 0 || account.characters().size() < n;
        return new Result(Json.obj("ok", Boolean.TRUE, "account", account.name, "characters", this.characters(account), "maxCharacters", n, "canCreate", bl), false);
    }

    Result changePassword(String string, String string2, String string3, String string4) throws IOException {
        long l = System.currentTimeMillis();
        if (!this.loginIp.tryAcquire(AccountWeb.limitKey(string), l)) {
            this.limited.incrementAndGet();
            this.log("accounts: password-change rate limit for " + string);
            return new Result(AccountWeb.err(TOO_MANY), true);
        }
        AccountStore.Account account = this.authenticate(string, string2, string3, l);
        if (account == null) {
            this.loginFailures.incrementAndGet();
            this.log("accounts: failed password change from " + string);
            return new Result(AccountWeb.err(GENERIC_LOGIN), false);
        }
        if (!account.hasPassword()) {
            this.log("accounts: password change for '" + account.name + "' from " + string + " refused (shared password, no own password)");
            return new Result(AccountWeb.err(SHARED_NO_CHANGE), false);
        }
        String string5 = AccountWeb.checkPassword(string4, account.name);
        if (string5 != null) {
            return new Result(AccountWeb.err(string5), false);
        }
        this.store.setPassword(account.name, string4);
        this.passwordChanges.incrementAndGet();
        this.log("accounts: password changed for '" + account.name + "' from " + string);
        return new Result(Json.obj("ok", Boolean.TRUE, "account", account.name), false);
    }

    List<Object> characters(AccountStore.Account account) {
        Map<Integer, CharRow> map2 = this.charTable.rows(new File(this.o.dbgateDir, "sql/login_characters.tsv"));
        LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<Integer, String>();
        for (Integer object : account.characters()) {
            CharRow charRow = map2.get(object);
            if (charRow != null && charRow.enabled != 1) continue;
            linkedHashMap.put(object, charRow == null ? "" : charRow.name);
        }
        for (CharRow charRow : map2.values()) {
            if (charRow.accountId != account.accountId || charRow.enabled != 1 || linkedHashMap.containsKey(charRow.characterId)) continue;
            linkedHashMap.put(charRow.characterId, charRow.name);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(Json.obj("id", (Integer)entry.getKey(), "name", entry.getValue()));
        }
        return arrayList;
    }

    void setListingKey(String string) {
        this.listingKey = string;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    Map<String, Object> status() {
        String string;
        Object object;
        Object object2;
        int n = 0;
        boolean bl = false;
        File file = this.o.statusFile;
        if (file != null && file.isFile()) {
            try {
                object2 = new Properties();
                object = new FileInputStream(file);
                try {
                    ((Properties)object2).load((InputStream)object);
                }
                finally {
                    ((InputStream)object).close();
                }
                long l = Long.parseLong(((Properties)object2).getProperty("time", "0").trim());
                long l2 = Long.parseLong(((Properties)object2).getProperty("intervalMs", "10000").trim());
                boolean bl2 = bl = "true".equals(((Properties)object2).getProperty("up", "false").trim()) && System.currentTimeMillis() - l <= 3L * l2 + 5000L;
                if (bl) {
                    n = Integer.parseInt(((Properties)object2).getProperty("online", "0").trim());
                }
            }
            catch (Exception exception) {
                bl = false;
            }
        }
        object2 = this.news();
        object = this.o.motd != null ? this.o.motd : ((News)object2).motd;
        Map<String, Object> map2 = Json.obj("ok", Boolean.TRUE, "name", this.o.serverName, "version", this.version(), "online", n, "motd", object == null ? "" : object, "frontend", bl ? "up" : "down");
        if (this.o.httpsPort > 0) {
            map2.put("https", this.o.httpsPort);
        }
        map2.put("mode", this.o.gameMode);
        Map<String, Object> map3 = this.clientRequirement();
        if (map3 != null) {
            map2.put("client", map3);
        }
        if ((string = this.listingKey) != null) {
            map2.put("listing", string);
        }
        return map2;
    }

    private void refreshManifest() {
        if (this.o.patchRoot == null) {
            return;
        }
        File file = new File(this.o.patchRoot, "manifest.json");
        if (!file.isFile()) {
            this.manifestStamp = Long.MIN_VALUE;
            this.manifestVersion = null;
            this.manifestFiles = new HashSet<String>();
            return;
        }
        long l = file.lastModified() * 31L + file.length();
        if (l == this.manifestStamp) {
            return;
        }
        this.manifestStamp = l;
        this.manifestVersion = null;
        this.manifestSha = null;
        this.manifestClientType = null;
        this.manifestProtocol = 0L;
        this.manifestVariants = new ArrayList<String>();
        HashSet<String> hashSet = new HashSet<String>();
        try {
            Map map2;
            byte[] byArray = AccountWeb.readAll(file);
            this.manifestSha = ClanWebHost.sha256Hex(byArray).toLowerCase(Locale.ROOT);
            String string = new String(byArray, "UTF-8");
            byArray = null;
            Object object = Json.parse(string);
            string = null;
            if (object instanceof Map && ((Map)object).get("version") != null) {
                this.manifestVersion = String.valueOf(((Map)object).get("version"));
            }
            if (object instanceof Map && "x64".equals(((Map)object).get("client_type"))) {
                Object var11_11;
                map2 = (Map)object;
                this.manifestClientType = "x64";
                Iterator<Object> iterator = map2.get("protocol");
                this.manifestProtocol = iterator instanceof Number ? ((Number)((Object)iterator)).longValue() : 64048L;
                Object object2 = map2.get("launch");
                Object v0 = var11_11 = object2 instanceof Map ? ((Map)object2).get("variants") : null;
                if (var11_11 instanceof Map) {
                    for (Object k2 : ((Map)var11_11).keySet()) {
                        this.manifestVariants.add(String.valueOf(k2));
                    }
                }
            }
            Map map3 = map2 = object instanceof Map ? (Map)((Map)object).get("files") : null;
            if (map2 instanceof Map) {
                for (Object object2 : map2.keySet()) {
                    hashSet.add(String.valueOf(object2));
                }
            }
            this.log("accounts: patch manifest " + this.manifestVersion + " with " + hashSet.size() + " file(s)");
        }
        catch (Exception exception) {
            this.log("accounts: cannot read the patch manifest " + file + ": " + exception);
        }
        this.manifestFiles = hashSet;
    }

    synchronized boolean inManifest(String string) {
        this.refreshManifest();
        return this.manifestFiles.contains(string);
    }

    synchronized Map<String, Object> clientRequirement() {
        String string;
        this.refreshManifest();
        String string2 = string = this.manifestVersion != null ? this.manifestVersion : this.o.clientBase;
        if (string == null) {
            return null;
        }
        Map<String, Object> map2 = Json.obj("protocol", 1048L, "delivery", 2L, "base", string);
        if (this.manifestVersion != null && this.manifestSha != null) {
            map2.put("base_sha256", this.manifestSha);
        }
        if ("x64".equals(this.manifestClientType) && this.manifestVersion != null) {
            map2.put("protocol", this.manifestProtocol);
            map2.put("type", "x64");
            ArrayList<String> arrayList = new ArrayList<String>();
            for (String string3 : new String[]{"modern", "classic"}) {
                if (!this.manifestVariants.contains(string3) || !Arrays.asList(this.o.clients64.split("[,; ]+")).contains(string3)) continue;
                arrayList.add(string3);
            }
            map2.put("clients", arrayList);
        }
        return map2;
    }

    synchronized String version() {
        if (this.o.version != null) {
            return this.o.version;
        }
        this.refreshManifest();
        return this.manifestVersion != null ? this.manifestVersion : "1048";
    }

    synchronized News news() {
        File file = this.o.newsFile;
        if (file == null || !file.isFile()) {
            this.newsCache = new News(new ArrayList<Object>(), null);
            return this.newsCache;
        }
        long l = file.lastModified() * 31L + file.length();
        if (l == this.newsStamp) {
            return this.newsCache;
        }
        this.newsStamp = l;
        try {
            this.newsCache = AccountWeb.parseNews(new String(AccountWeb.readAll(file), "UTF-8"));
        }
        catch (Exception exception) {
            this.log("accounts: news file " + file + " not valid JSON, serving no news until it is fixed: " + exception.getMessage());
            this.newsCache = new News(new ArrayList<Object>(), null);
        }
        return this.newsCache;
    }

    static News parseNews(String string) {
        Object object;
        Object object2;
        Object object3 = object2 = Json.parse(string);
        String string2 = null;
        if (object2 instanceof Map) {
            object = (Map)object2;
            object3 = object.get("items");
            if (object.get("motd") != null) {
                string2 = AccountWeb.clip(String.valueOf(object.get("motd")), 1000);
            }
        }
        object = new ArrayList();
        if (object3 instanceof List) {
            for (Object e : (List)object3) {
                if (!(e instanceof Map) || object.size() >= 50) continue;
                Map map2 = (Map)e;
                object.add(Json.obj("date", AccountWeb.str(map2.get("date"), 40), "title", AccountWeb.str(map2.get("title"), 200), "body", AccountWeb.str(map2.get("body"), 8000)));
            }
        }
        return new News((List<Object>)object, string2);
    }

    static String str(Object object, int n) {
        return object == null ? "" : AccountWeb.clip(String.valueOf(object), n);
    }

    static String clip(String string, int n) {
        return string.length() <= n ? string : string.substring(0, n);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void servePatch(HttpExchange httpExchange, String string, String string2, String string3) throws IOException {
        Object object;
        File file;
        if (!string2.equals("GET") && !string2.equals("HEAD")) {
            AccountWeb.plain(httpExchange, 405, "use GET or HEAD");
            return;
        }
        if (this.o.patchRoot == null || !this.o.patchRoot.isDirectory()) {
            AccountWeb.plain(httpExchange, 404, "no patches on this server (patch root not configured)");
            return;
        }
        boolean bl = false;
        if (string.equals("manifest.json") || string.equals("serverlist.json")) {
            file = new File(this.o.patchRoot, string);
            bl = true;
        } else if (PACK_NAME.matcher(string).matches()) {
            file = new File(new File(this.o.patchRoot, "packs"), string.substring("packs/".length()));
        } else if (string.startsWith("files/")) {
            object = this.o.patchFilesRoot != null ? this.o.patchFilesRoot : new File(this.o.patchRoot, "files");
            String string4 = string.substring("files/".length());
            file = this.inManifest(string4) ? AccountWeb.safeResolve((File)object, string4) : null;
        } else {
            file = null;
        }
        if (file == null || !file.isFile()) {
            AccountWeb.plain(httpExchange, 404, "not found");
            return;
        }
        if (string2.equals("HEAD") || string.equals("serverlist.json")) {
            AccountWeb.sendFile(httpExchange, file, bl, string2.equals("HEAD"));
            return;
        }
        object = this.downloads.acquire(string3, httpExchange);
        if (object == null) {
            DownloadGate.busy(httpExchange);
            return;
        }
        try {
            AccountWeb.sendFile(httpExchange, file, bl, false, (DownloadGate.Ticket)object);
            this.patchFiles.incrementAndGet();
        }
        finally {
            ((DownloadGate.Ticket)object).release();
        }
    }

    static File safeResolve(File file, String string) {
        if (file == null || string == null || string.length() == 0 || string.length() > 1024 || string.startsWith("/")) {
            return null;
        }
        for (int i = 0; i < string.length(); ++i) {
            int n = string.charAt(i);
            if (n >= 32 && n != 92 && n != 58 && n != 42 && n != 63 && n != 34 && n != 60 && n != 62 && n != 124) continue;
            return null;
        }
        for (String string2 : string.split("/", -1)) {
            if (string2.length() != 0 && !string2.equals(".") && !string2.equals("..") && !string2.endsWith(".") && !string2.endsWith(" ")) continue;
            return null;
        }
        try {
            File file2 = file.getCanonicalFile();
            File file3 = new File(file2, string.replace('/', File.separatorChar)).getCanonicalFile();
            if (!file3.getPath().startsWith(file2.getPath() + File.separator)) {
                return null;
            }
            return file3;
        }
        catch (IOException iOException) {
            return null;
        }
    }

    static long[] parseRange(String string, long l) {
        if (string == null || !string.startsWith("bytes=")) {
            return null;
        }
        String string2 = string.substring(6).split(",")[0].trim();
        int n = string2.indexOf(45);
        if (n < 0) {
            return new long[]{-1L};
        }
        try {
            long l2;
            long l3;
            String string3 = string2.substring(0, n).trim();
            String string4 = string2.substring(n + 1).trim();
            if (string3.length() == 0) {
                long l4 = Long.parseLong(string4);
                if (l4 <= 0L) {
                    return new long[]{-1L};
                }
                l3 = Math.max(0L, l - l4);
                l2 = l - 1L;
            } else {
                l3 = Long.parseLong(string3);
                long l5 = l2 = string4.length() == 0 ? l - 1L : Long.parseLong(string4);
            }
            if (l3 < 0L || l3 >= l || l2 < l3) {
                return new long[]{-1L};
            }
            return new long[]{l3, Math.min(l2, l - 1L)};
        }
        catch (NumberFormatException numberFormatException) {
            return new long[]{-1L};
        }
    }

    static void sendFile(HttpExchange httpExchange, File file, boolean bl, boolean bl2) throws IOException {
        AccountWeb.sendFile(httpExchange, file, bl, bl2, null);
    }

    static void sendFile(HttpExchange httpExchange, File file, boolean bl, boolean bl2, DownloadGate.Ticket ticket) throws IOException {
        int n;
        long l = file.length();
        long[] lArray = AccountWeb.parseRange(httpExchange.getRequestHeaders().getFirst("Range"), l);
        if (lArray != null && lArray.length == 1) {
            httpExchange.getResponseHeaders().set("Content-Range", "bytes */" + l);
            httpExchange.sendResponseHeaders(416, -1L);
            httpExchange.close();
            return;
        }
        long l2 = lArray == null ? 0L : lArray[0];
        long l3 = lArray == null ? l : lArray[1] - lArray[0] + 1L;
        httpExchange.getResponseHeaders().set("Content-Type", bl ? "application/json" : "application/octet-stream");
        httpExchange.getResponseHeaders().set("Accept-Ranges", "bytes");
        httpExchange.getResponseHeaders().set("Last-Modified", AccountWeb.httpDate(file.lastModified()));
        if (bl) {
            httpExchange.getResponseHeaders().set("Cache-Control", "no-cache");
        }
        if (lArray != null) {
            httpExchange.getResponseHeaders().set("Content-Range", "bytes " + lArray[0] + "-" + lArray[1] + "/" + l);
        }
        int n2 = n = lArray == null ? 200 : 206;
        if (bl2 || l3 == 0L) {
            httpExchange.getResponseHeaders().set("Content-Length", String.valueOf(l3));
            httpExchange.sendResponseHeaders(n, -1L);
            httpExchange.close();
            return;
        }
        httpExchange.sendResponseHeaders(n, l3);
        DownloadGate downloadGate = gate;
        if (downloadGate == null) {
            downloadGate = AccountWeb.fallbackGate();
        }
        downloadGate.stream(httpExchange, file, l2, l3, ticket);
    }

    private static synchronized DownloadGate fallbackGate() {
        if (fallback == null) {
            fallback = new DownloadGate(48, 12, 120, null);
        }
        return fallback;
    }

    static String httpDate(long l) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat.format(new Date(l));
    }

    void servePage(HttpExchange httpExchange, String string, String string2, boolean bl) throws IOException {
        Object object;
        Object object2;
        Object object3;
        String string3 = null;
        String string4 = null;
        Map<Object, Object> map2 = new HashMap();
        boolean bl2 = false;
        String string5 = null;
        int n = 200;
        if (string.equals("POST")) {
            try {
                map2 = AccountWeb.readInput(httpExchange);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                map2 = new HashMap();
            }
            if (bl) {
                object3 = (String)map2.get("password");
                object2 = (String)map2.get("confirm");
                object = object3 != null && object2 != null && !((String)object3).equals(object2) ? new Result(AccountWeb.err("The two passwords differ."), false) : this.register(string2, (String)map2.get("username"), (String)object3, (String)map2.get("email"));
            } else {
                object3 = (String)map2.get("newPassword");
                object2 = (String)map2.get("confirm");
                object = object3 != null && object2 != null && !((String)object3).equals(object2) ? new Result(AccountWeb.err("The two new passwords differ."), false) : this.changePassword(string2, (String)map2.get("username"), (String)map2.get("password"), (String)object3);
            }
            if (((Result)object).ok()) {
                bl2 = true;
                string5 = String.valueOf(((Result)object).body.get("account"));
            } else {
                string3 = ((Result)object).error();
                string4 = "err";
                n = ((Result)object).limited ? 429 : 200;
            }
        } else if (!string.equals("GET") && !string.equals("HEAD")) {
            AccountWeb.plain(httpExchange, 405, "use GET or POST");
            return;
        }
        object = bl ? this.registerHtml(map2, string3, string4, bl2, string5) : this.accountHtml(map2, string3, string4, bl2, string5);
        object3 = ((String)object).getBytes("UTF-8");
        httpExchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        AccountWeb.securityHeaders(httpExchange);
        httpExchange.sendResponseHeaders(n, string.equals("HEAD") ? -1L : (long)((Object)object3).length);
        if (!string.equals("HEAD")) {
            object2 = httpExchange.getResponseBody();
            ((OutputStream)object2).write((byte[])object3);
            ((OutputStream)object2).close();
        } else {
            httpExchange.close();
        }
    }

    static void securityHeaders(HttpExchange httpExchange) {
        httpExchange.getResponseHeaders().set("Cache-Control", "no-store");
        httpExchange.getResponseHeaders().set("X-Content-Type-Options", "nosniff");
        httpExchange.getResponseHeaders().set("X-Frame-Options", "DENY");
        httpExchange.getResponseHeaders().set("Referrer-Policy", "no-referrer");
        httpExchange.getResponseHeaders().set("Content-Security-Policy", "default-src 'none'; style-src 'self' 'unsafe-inline'; img-src 'self'; form-action 'self'; frame-ancestors 'none'; base-uri 'none'");
    }

    String frame(String string, String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(ClanHtml.head(this.o.serverName + " - " + string, null)).append(PAGE_CSS).append(ClanHtml.header("ACCOUNT"));
        stringBuilder.append("<div id='main'><div class='hero'><img src='/static/wordmark_512.png' width='256' height='64' alt='").append(ClanHtml.h(this.o.serverName)).append("'/></div>");
        stringBuilder.append(string2);
        stringBuilder.append("<div class='links'><a href='/register'>Create an account</a> &middot; <a href='/account'>Change password</a></div>");
        stringBuilder.append("</div>").append(ClanHtml.foot());
        return stringBuilder.toString();
    }

    static String input(String string, String string2, String string3, String string4) {
        return "<input class='in w100' type='" + string + "' name='" + string2 + "' id='" + string2 + "'" + (string3 == null ? "" : " value='" + ClanHtml.h(string3) + "'") + (string4 == null ? "" : " " + string4) + "/>";
    }

    String registerHtml(Map<String, String> map2, String string, String string2, boolean bl, String string3) {
        if (bl) {
            return this.frame("Account created", ClanHtml.banner("ok", "Account " + string3 + " created.") + ClanHtml.card("Next steps", "<p>Start the " + ClanHtml.h(this.o.serverName) + " launcher and log in with <b>" + ClanHtml.h(string3) + "</b> and the password you chose. Your first login takes you to character creation.</p><p class='hint'>Keep your password to yourself: staff will never ask for it.</p>", null));
        }
        if (!this.o.registration) {
            return this.frame("Registration closed", ClanHtml.banner("warn", "Registration is closed on this server right now."));
        }
        StringBuilder stringBuilder = new StringBuilder();
        if (string != null) {
            stringBuilder.append(ClanHtml.banner(string2, string));
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("<form method='post' action='/register' autocomplete='on'>");
        stringBuilder2.append(ClanHtml.field("Username", AccountWeb.input("text", "username", map2.get("username"), "maxlength='16' pattern='[A-Za-z0-9_]{3,16}' required autocomplete='username' autofocus")));
        stringBuilder2.append(ClanHtml.field("Password", AccountWeb.input("password", "password", null, "minlength='8' maxlength='64' required autocomplete='new-password'")));
        stringBuilder2.append(ClanHtml.field("Repeat password", AccountWeb.input("password", "confirm", null, "minlength='8' maxlength='64' required autocomplete='new-password'")));
        stringBuilder2.append(ClanHtml.field("E-mail" + (this.o.requireEmail ? "" : " (optional)"), AccountWeb.input("email", "email", map2.get("email"), "maxlength='254' autocomplete='email'" + (this.o.requireEmail ? " required" : ""))));
        stringBuilder2.append("<ul class='rules'><li>Username: 3 to 16 letters, digits or _ (not case sensitive).</li><li>Password: 8 to 64 characters, US keyboard characters only.</li></ul>");
        stringBuilder2.append("<div class='fa'><input class='btn' type='submit' value='Create account'/></div></form>");
        stringBuilder.append(ClanHtml.card("Create your account", stringBuilder2.toString(), null));
        return this.frame("Create account", stringBuilder.toString());
    }

    String accountHtml(Map<String, String> map2, String string, String string2, boolean bl, String string3) {
        if (bl) {
            return this.frame("Password changed", ClanHtml.banner("ok", "Password changed for " + string3 + ".") + ClanHtml.card("Done", "<p>Use the new password from your next login on. A game session that is already running stays connected.</p>", null));
        }
        StringBuilder stringBuilder = new StringBuilder();
        if (string != null) {
            stringBuilder.append(ClanHtml.banner(string2, string));
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("<form method='post' action='/account' autocomplete='on'>");
        stringBuilder2.append(ClanHtml.field("Username", AccountWeb.input("text", "username", map2.get("username"), "maxlength='64' required autocomplete='username' autofocus")));
        stringBuilder2.append(ClanHtml.field("Current password", AccountWeb.input("password", "password", null, "maxlength='256' required autocomplete='current-password'")));
        stringBuilder2.append(ClanHtml.field("New password", AccountWeb.input("password", "newPassword", null, "minlength='8' maxlength='64' required autocomplete='new-password'")));
        stringBuilder2.append(ClanHtml.field("Repeat new password", AccountWeb.input("password", "confirm", null, "minlength='8' maxlength='64' required autocomplete='new-password'")));
        stringBuilder2.append("<div class='fa'><input class='btn' type='submit' value='Change password'/></div></form>");
        stringBuilder.append(ClanHtml.card("Change your password", stringBuilder2.toString(), null));
        return this.frame("Change password", stringBuilder.toString());
    }

    static Map<String, String> readInput(HttpExchange httpExchange) throws IOException {
        String string = AccountWeb.readBody(httpExchange.getRequestBody());
        String string2 = httpExchange.getRequestHeaders().getFirst("Content-Type");
        return AccountWeb.parseInput(string, string2);
    }

    static Map<String, String> parseInput(String string, String string2) {
        String string3;
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        String string4 = string3 = string2 == null ? "" : string2.toLowerCase(Locale.ROOT);
        if (string3.startsWith("application/x-www-form-urlencoded")) {
            for (String string5 : string.split("&")) {
                if (string5.length() == 0) continue;
                int n = string5.indexOf(61);
                try {
                    String string6;
                    String string7 = URLDecoder.decode(n < 0 ? string5 : string5.substring(0, n), "UTF-8");
                    String string8 = string6 = n < 0 ? "" : URLDecoder.decode(string5.substring(n + 1), "UTF-8");
                    if (linkedHashMap.containsKey(string7)) continue;
                    linkedHashMap.put(string7, string6);
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            return linkedHashMap;
        }
        Object object = Json.parse(string);
        if (!(object instanceof Map)) {
            throw new IllegalArgumentException("object expected");
        }
        for (Map.Entry entry : ((Map)object).entrySet()) {
            Object v2 = entry.getValue();
            if (!(v2 instanceof String) && !(v2 instanceof Number) && !(v2 instanceof Boolean)) continue;
            linkedHashMap.put(String.valueOf(entry.getKey()), String.valueOf(v2));
        }
        return linkedHashMap;
    }

    static String readBody(InputStream inputStream) throws IOException {
        int n;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byArray = new byte[4096];
        while ((n = inputStream.read(byArray)) > 0) {
            byteArrayOutputStream.write(byArray, 0, n);
            if (byteArrayOutputStream.size() <= 16384) continue;
            throw new BodyTooLarge();
        }
        return new String(byteArrayOutputStream.toByteArray(), "UTF-8");
    }

    static void json(HttpExchange httpExchange, int n, Object object) throws IOException {
        byte[] byArray = Json.write(object).getBytes("UTF-8");
        httpExchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        httpExchange.getResponseHeaders().set("Cache-Control", "no-store");
        httpExchange.getResponseHeaders().set("X-Content-Type-Options", "nosniff");
        if ("HEAD".equalsIgnoreCase(httpExchange.getRequestMethod())) {
            httpExchange.getResponseHeaders().set("Content-Length", String.valueOf(byArray.length));
            httpExchange.sendResponseHeaders(n, -1L);
            httpExchange.close();
            return;
        }
        httpExchange.sendResponseHeaders(n, byArray.length);
        OutputStream outputStream = httpExchange.getResponseBody();
        outputStream.write(byArray);
        outputStream.close();
    }

    static void plain(HttpExchange httpExchange, int n, String string) throws IOException {
        byte[] byArray = (string + "\n").getBytes("UTF-8");
        httpExchange.getResponseHeaders().set("Content-Type", "text/plain; charset=UTF-8");
        httpExchange.getResponseHeaders().set("X-Content-Type-Options", "nosniff");
        if ("HEAD".equalsIgnoreCase(httpExchange.getRequestMethod())) {
            httpExchange.sendResponseHeaders(n, -1L);
            httpExchange.close();
            return;
        }
        httpExchange.sendResponseHeaders(n, byArray.length);
        OutputStream outputStream = httpExchange.getResponseBody();
        outputStream.write(byArray);
        outputStream.close();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static byte[] readAll(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int n;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int)Math.max(256L, Math.min(file.length(), 0x1000000L)));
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

    static {
        HOST_HEADER = Pattern.compile("^[A-Za-z0-9.-]{1,253}$");
        PACK_NAME = Pattern.compile("packs/([0-9a-f]{64}\\.pack|index-[0-9a-f]{64}\\.json)");
    }

    static final class BodyTooLarge
    extends IOException {
        private static final long serialVersionUID = 1L;

        BodyTooLarge() {
        }
    }

    static final class News {
        final List<Object> items;
        final String motd;

        News(List<Object> list, String string) {
            this.items = list;
            this.motd = string;
        }
    }

    static final class CharTable {
        private long stamp = Long.MIN_VALUE;
        private Map<Integer, CharRow> rows = new HashMap<Integer, CharRow>();

        CharTable() {
        }

        synchronized Map<Integer, CharRow> rows(File file) {
            if (!file.isFile()) {
                return this.rows;
            }
            long l = file.lastModified() * 31L + file.length();
            if (l == this.stamp) {
                return this.rows;
            }
            for (int i = 0; i < 3; ++i) {
                try {
                    this.rows = CharTable.parse(new String(AccountWeb.readAll(file), "UTF-8"));
                    this.stamp = l;
                    break;
                }
                catch (IOException iOException) {
                    try {
                        Thread.sleep(30L);
                        continue;
                    }
                    catch (InterruptedException interruptedException) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
            return this.rows;
        }

        static Map<Integer, CharRow> parse(String string) {
            LinkedHashMap<Integer, CharRow> linkedHashMap = new LinkedHashMap<Integer, CharRow>();
            int n = -1;
            int n2 = -1;
            int n3 = -1;
            int n4 = -1;
            int n5 = -1;
            for (String string2 : string.split("\n")) {
                String string3;
                if (string2.endsWith("\r")) {
                    string2 = string2.substring(0, string2.length() - 1);
                }
                if (string2.length() == 0) continue;
                String[] stringArray = string2.split("\t", -1);
                if (string2.startsWith("#cols")) {
                    for (int i = 1; i < stringArray.length; ++i) {
                        string3 = stringArray[i].indexOf(58) >= 0 ? stringArray[i].substring(0, stringArray[i].indexOf(58)) : stringArray[i];
                        string3 = string3.toLowerCase(Locale.ROOT);
                        int n6 = i - 1;
                        if (string3.equals("accountid")) {
                            n = n6;
                            continue;
                        }
                        if (string3.equals("characterid")) {
                            n2 = n6;
                            continue;
                        }
                        if (string3.equals("firstname")) {
                            n3 = n6;
                            continue;
                        }
                        if (string3.equals("lastname")) {
                            n4 = n6;
                            continue;
                        }
                        if (!string3.equals("enabled")) continue;
                        n5 = n6;
                    }
                    continue;
                }
                if (string2.startsWith("#") || n2 < 0) continue;
                try {
                    CharRow charRow = new CharRow();
                    charRow.characterId = Integer.parseInt(CharTable.unescape(stringArray[n2]));
                    charRow.accountId = n >= 0 && n < stringArray.length ? CharTable.parseIntOr(CharTable.unescape(stringArray[n]), -1) : -1;
                    charRow.enabled = n5 >= 0 && n5 < stringArray.length ? CharTable.parseIntOr(CharTable.unescape(stringArray[n5]), 1) : 1;
                    string3 = n3 >= 0 && n3 < stringArray.length ? CharTable.nz(CharTable.unescape(stringArray[n3])) : "";
                    String string4 = n4 >= 0 && n4 < stringArray.length ? CharTable.nz(CharTable.unescape(stringArray[n4])) : "";
                    charRow.name = (string3 + " " + string4).trim();
                    linkedHashMap.put(charRow.characterId, charRow);
                }
                catch (RuntimeException runtimeException) {
                    // empty catch block
                }
            }
            return linkedHashMap;
        }

        static int parseIntOr(String string, int n) {
            try {
                return string == null ? n : Integer.parseInt(string.trim());
            }
            catch (NumberFormatException numberFormatException) {
                return n;
            }
        }

        static String nz(String string) {
            return string == null ? "" : string;
        }

        static String unescape(String string) {
            if (string.equals("\\N")) {
                return null;
            }
            if (string.indexOf(92) < 0) {
                return string;
            }
            StringBuilder stringBuilder = new StringBuilder(string.length());
            for (int i = 0; i < string.length(); ++i) {
                char c = string.charAt(i);
                if (c == '\\' && i + 1 < string.length()) {
                    char c2;
                    stringBuilder.append((char)((c2 = string.charAt(++i)) == 't' ? 9 : (c2 == 'n' ? 10 : (c2 == 'r' ? 13 : (int)c2))));
                    continue;
                }
                stringBuilder.append(c);
            }
            return stringBuilder.toString();
        }
    }

    static final class CharRow {
        int accountId;
        int characterId;
        int enabled;
        String name;

        CharRow() {
        }
    }

    static final class Result {
        final Map<String, Object> body;
        final boolean limited;

        Result(Map<String, Object> map2, boolean bl) {
            this.body = map2;
            this.limited = bl;
        }

        boolean ok() {
            return Boolean.TRUE.equals(this.body.get("ok"));
        }

        String error() {
            Object object = this.body.get("error");
            return object == null ? null : object.toString();
        }
    }

    public static final class RateLimiter {
        private final int max;
        private final long windowMs;
        private final Map<String, ArrayDeque<Long>> hits = new HashMap<String, ArrayDeque<Long>>();
        private long lastSweep;

        public RateLimiter(int n, long l) {
            this.max = n;
            this.windowMs = l;
        }

        public synchronized boolean tryAcquire(String string, long l) {
            if (this.max <= 0) {
                return true;
            }
            this.sweep(l);
            ArrayDeque<Long> arrayDeque = this.hits.get(string);
            if (arrayDeque == null) {
                arrayDeque = new ArrayDeque();
                this.hits.put(string, arrayDeque);
            }
            while (!arrayDeque.isEmpty() && arrayDeque.peekFirst() <= l - this.windowMs) {
                arrayDeque.pollFirst();
            }
            if (arrayDeque.size() >= this.max) {
                return false;
            }
            arrayDeque.addLast(l);
            return true;
        }

        public synchronized boolean blocked(String string, long l) {
            if (this.max <= 0) {
                return false;
            }
            ArrayDeque<Long> arrayDeque = this.hits.get(string);
            if (arrayDeque == null) {
                return false;
            }
            while (!arrayDeque.isEmpty() && arrayDeque.peekFirst() <= l - this.windowMs) {
                arrayDeque.pollFirst();
            }
            return arrayDeque.size() >= this.max;
        }

        public synchronized void record(String string, long l) {
            this.sweep(l);
            ArrayDeque<Long> arrayDeque = this.hits.get(string);
            if (arrayDeque == null) {
                arrayDeque = new ArrayDeque();
                this.hits.put(string, arrayDeque);
            }
            arrayDeque.addLast(l);
            while (arrayDeque.size() > Math.max(1, this.max) * 2) {
                arrayDeque.pollFirst();
            }
        }

        public synchronized int keys() {
            return this.hits.size();
        }

        private void sweep(long l) {
            if (l - this.lastSweep < this.windowMs && this.hits.size() < 10000) {
                return;
            }
            this.lastSweep = l;
            Iterator<Map.Entry<String, ArrayDeque<Long>>> iterator = this.hits.entrySet().iterator();
            while (iterator.hasNext()) {
                ArrayDeque<Long> arrayDeque = iterator.next().getValue();
                while (!arrayDeque.isEmpty() && arrayDeque.peekFirst() <= l - this.windowMs) {
                    arrayDeque.pollFirst();
                }
                if (!arrayDeque.isEmpty()) continue;
                iterator.remove();
            }
        }
    }

    public static final class Options {
        public File accounts = new File(Home.path("Source/server_host/accounts/accounts.properties"));
        public String sharedPassword;
        public File dbgateDir = new File(Home.path("Source/server_host/dbgate"));
        public File statusFile = new File(Home.path("data/frontend_status.properties"));
        public File patchRoot;
        public File patchFilesRoot;
        public File newsFile = new File(Home.path("Source/server_host/news.json"));
        public String motd;
        public String serverName = "Darkfall Infinite";
        public String version;
        public boolean registration = true;
        public boolean requireEmail = false;
        public int loginPerMinute = 5;
        public int registerPerMinute = 5;
        public int registerPerHour = 60;
        public int accountFailures = 10;
        public int maxPatchDownloads = 48;
        public int maxPatchDownloadsPerIp = 12;
        public int downloadStallSeconds = 120;
        public String clientBase;
        public String clients64 = "modern";
        public String gameMode = "MMO";
        public int httpsPort;
        public boolean secureAccountsOnly = true;
        public String tlsFingerprint;

        public static Options from(Map<String, String> map2) {
            Options options = new Options();
            options.accounts = Options.file(map2, "accounts", options.accounts);
            options.sharedPassword = Options.opt(map2, "password", null);
            String string = Options.opt(map2, "passwordFile", null);
            if (string != null && string.trim().length() > 0) {
                options.sharedPassword = Options.readSecret(new File(string.trim()));
            }
            options.httpsPort = Options.num(map2, "https", 0);
            options.secureAccountsOnly = !"false".equalsIgnoreCase(Options.opt(map2, "secureAccountsOnly", "true"));
            options.dbgateDir = Options.file(map2, "dbgateDir", options.dbgateDir);
            options.statusFile = Options.file(map2, "statusFile", options.statusFile);
            options.patchRoot = Options.file(map2, "patchRoot", null);
            options.patchFilesRoot = Options.file(map2, "patchFilesRoot", null);
            options.newsFile = Options.file(map2, "news", options.newsFile);
            options.motd = Options.opt(map2, "motd", null);
            options.serverName = Options.opt(map2, "serverName", options.serverName);
            options.version = Options.opt(map2, "version", null);
            options.registration = !"false".equalsIgnoreCase(Options.opt(map2, "registration", "true"));
            options.requireEmail = "true".equalsIgnoreCase(Options.opt(map2, "requireEmail", "false"));
            options.loginPerMinute = Options.num(map2, "loginPerMinute", options.loginPerMinute);
            options.registerPerMinute = Options.num(map2, "registerPerMinute", options.registerPerMinute);
            options.registerPerHour = Options.num(map2, "registerPerHour", options.registerPerHour);
            options.accountFailures = Options.num(map2, "accountFailures", options.accountFailures);
            options.maxPatchDownloads = Options.num(map2, "maxPatchDownloads", options.maxPatchDownloads);
            options.maxPatchDownloadsPerIp = Options.num(map2, "maxPatchDownloadsPerIp", options.maxPatchDownloadsPerIp);
            options.downloadStallSeconds = Options.num(map2, "downloadStallSeconds", options.downloadStallSeconds);
            options.clientBase = Options.opt(map2, "clientBase", null);
            options.clients64 = Options.opt(map2, "clients64", options.clients64).trim().toLowerCase(Locale.ROOT);
            options.gameMode = AccountWeb.clip(Options.opt(map2, "gameMode", options.gameMode).trim(), 24);
            return options;
        }

        public static String readSecret(File file) {
            try {
                String string = new String(AccountWeb.readAll(file), "UTF-8");
                int n = string.indexOf(10);
                string = (n >= 0 ? string.substring(0, n) : string).trim();
                if (string.length() > 0 && string.charAt(0) == '\ufeff') {
                    string = string.substring(1).trim();
                }
                if (string.length() == 0) {
                    throw new IllegalArgumentException("secret file is empty: " + file);
                }
                return string;
            }
            catch (IOException iOException) {
                throw new IllegalArgumentException("cannot read secret file " + file + ": " + iOException);
            }
        }

        static String opt(Map<String, String> map2, String string, String string2) {
            if (map2 != null && map2.containsKey(string)) {
                return map2.get(string);
            }
            String string3 = System.getProperty("dfhost." + string);
            return string3 != null ? string3 : string2;
        }

        static File file(Map<String, String> map2, String string, File file) {
            String string2 = Options.opt(map2, string, null);
            if (string2 == null) {
                return file;
            }
            return string2.trim().length() == 0 ? null : new File(string2.trim());
        }

        static int num(Map<String, String> map2, String string, int n) {
            try {
                return Integer.parseInt(Options.opt(map2, string, String.valueOf(n)).trim());
            }
            catch (NumberFormatException numberFormatException) {
                return n;
            }
        }
    }
}

