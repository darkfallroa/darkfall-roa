package dfhost.frontend;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.CRC32;

public final class AccountStore {

    public interface Log {
        void log(String msg);
    }

    public static final class Account {
        public final String name;
        public final int accountId;

        public volatile String secret;

        public volatile String passwordHash;

        public volatile String salt;
        public volatile int accessLevel;

        public volatile String boardPassword;

        public volatile int newbieProtection;
        private final List<Integer> characters = new ArrayList<Integer>();

        private final Map<String, String> extra = new TreeMap<String, String>();

        Account(String name, int accountId) {
            this.name = name;
            this.accountId = accountId;
        }

        public synchronized List<Integer> characters() {
            return new ArrayList<Integer>(characters);
        }

        public synchronized boolean owns(int characterId) {
            return characters.contains(characterId);
        }

        public synchronized String extra(String key) {
            return extra.get(key);
        }

        synchronized void setExtra(String key, String value) {
            if (value == null) {
                extra.remove(key);
            } else {
                extra.put(key, value);
            }
        }

        synchronized Map<String, String> extras() {
            return new TreeMap<String, String>(extra);
        }

        public boolean hasPassword() {
            return secret != null || passwordHash != null;
        }

        public boolean verifyPassword(String plain) {
            String h = passwordHash, s = salt;
            if (h == null || s == null || plain == null) {
                return false;
            }
            try {
                return constantTimeEquals(hexToBytes(h), hexToBytes(hashPassword(hexToBytes(s), plain)));
            } catch (NumberFormatException e) {
                return false;
            }
        }

        public boolean verifyLogin(String plain, String sharedPassword) {
            if (plain == null) {
                return false;
            }
            if (passwordHash != null && salt != null) {
                return verifyPassword(plain);
            }
            String sec = secret;
            if (sec != null) {
                return constantTimeEquals(utf8(sec.toUpperCase(Locale.ROOT)), utf8(secretFromPassword(plain)));
            }
            return sharedPassword != null && constantTimeEquals(utf8(sharedPassword), utf8(plain));
        }

        void setPasswordDerived(String plain) {
            byte[] saltBytes = new byte[16];
            RANDOM.nextBytes(saltBytes);
            this.salt = bytesToHex(saltBytes);
            this.passwordHash = hashPassword(saltBytes, plain);
            this.secret = secretFromPassword(plain);
        }

        void copyFrom(Account o, boolean uniteCharacters) {
            secret = o.secret;
            passwordHash = o.passwordHash;
            salt = o.salt;
            accessLevel = o.accessLevel;
            boardPassword = o.boardPassword;
            newbieProtection = o.newbieProtection;
            List<Integer> theirs = o.characters();
            Map<String, String> ex = o.extras();
            synchronized (this) {
                if (uniteCharacters) {
                    for (Integer c : theirs) {
                        if (!characters.contains(c)) {
                            characters.add(c);
                        }
                    }
                } else {
                    characters.clear();
                    characters.addAll(theirs);
                }
                extra.clear();
                extra.putAll(ex);
            }
        }

        public String toString() {

            return "account '" + name + "' id " + accountId + " characters " + characters() + " access " + accessLevel
                    + (hasPassword() ? " (own password)" : "");
        }
    }

    private static final SecureRandom RANDOM = new SecureRandom();

    private static final Map<String, ReentrantLock> PATH_LOCKS = new ConcurrentHashMap<String, ReentrantLock>();

    private final File file;
    private final File lockFile;
    private final ReentrantLock pathLock;
    private final Map<String, Account> accounts = new LinkedHashMap<String, Account>();

    private final Map<String, String> topExtra = new TreeMap<String, String>();
    private int nextAccountId = 1;
    private final int defaultAccessLevel;

    private int migratedOnLoad = 0;

    private long stampTime = -1, stampLength = -1, stampCrc = -1;

    private boolean dirty;
    private int reloads;
    private volatile Log logSink;

    public AccountStore(File file, int defaultAccessLevel) throws IOException {
        this.file = file;
        this.lockFile = new File(file.getPath() + ".lock");
        this.defaultAccessLevel = defaultAccessLevel;
        this.pathLock = lockFor(file);
        synchronized (this) {
            FileLock fl = begin();
            try {
                if (file.isFile()) {
                    boolean migrate = loadInto(readFileBytes(file));
                    if (migrate) {
                        save0();
                    }
                }
            } finally {
                end(fl);
            }
        }
    }

    private static ReentrantLock lockFor(File f) {
        String key;
        try {
            key = f.getCanonicalPath().toLowerCase(Locale.ROOT);
        } catch (IOException e) {
            key = f.getAbsolutePath().toLowerCase(Locale.ROOT);
        }
        synchronized (PATH_LOCKS) {
            ReentrantLock m = PATH_LOCKS.get(key);
            if (m == null) {
                m = new ReentrantLock();
                PATH_LOCKS.put(key, m);
            }
            return m;
        }
    }

    public File file() {
        return file;
    }

    public void setLog(Log log) {
        this.logSink = log;
    }

    private void log(String msg) {
        Log l = logSink;
        if (l != null) {
            l.log(msg);
        }
    }

    public int migratedOnLoad() {
        return migratedOnLoad;
    }

    public synchronized int reloads() {
        return reloads;
    }

    private FileLock lockFileOrNull() throws IOException {
        if (lockFile.getParentFile() != null) {
            lockFile.getParentFile().mkdirs();
        }
        RandomAccessFile raf = new RandomAccessFile(lockFile, "rw");
        try {
            FileChannel ch = raf.getChannel();
            return ch.lock();
        } catch (IOException e) {
            raf.close();
            throw e;
        } catch (RuntimeException e) {
            raf.close();
            throw e;
        }
    }

    private static void release(FileLock fl) {
        if (fl == null) {
            return;
        }
        try {
            fl.release();
        } catch (IOException e) {

        }
        try {
            fl.channel().close();
        } catch (IOException e) {

        }
    }

    private FileLock begin() throws IOException {
        pathLock.lock();
        try {
            return lockFileOrNull();
        } catch (IOException e) {
            pathLock.unlock();
            throw e;
        } catch (RuntimeException e) {
            pathLock.unlock();
            throw e;
        }
    }

    private void end(FileLock fl) {
        try {
            release(fl);
        } finally {
            pathLock.unlock();
        }
    }

    private boolean changedOnDisk() {
        if (!file.isFile()) {
            return false;
        }
        long t = file.lastModified(), n = file.length();
        if (t != stampTime || n != stampLength) {
            return true;
        }

        try {
            return crc(readFileBytes(file)) != stampCrc;
        } catch (IOException e) {
            return false;
        }
    }

    public synchronized boolean reloadIfChanged() {
        if (!dirty && !changedOnDisk()) {
            return false;
        }
        try {
            FileLock fl = begin();
            try {
                return reloadIfChangedLocked();
            } finally {
                end(fl);
            }
        } catch (IOException e) {
            log("accounts: reload of " + file + " failed, keeping the in-memory accounts: " + e);
            return false;
        }
    }

    private boolean reloadIfChangedLocked() throws IOException {
        if (!changedOnDisk() && !dirty) {
            return false;
        }
        if (!file.isFile()) {
            if (dirty) {
                save0();
            }
            return false;
        }
        int before = accounts.size();
        boolean wasDirty = dirty;
        boolean migrate = loadInto(readFileBytes(file));
        reloads++;
        if (migrate || wasDirty) {
            save0();
        }
        log("accounts: re-read " + file.getName() + " (changed on disk): " + accounts.size() + " account(s), was " + before
                + (wasDirty ? "; merged unsaved in-memory changes back" : ""));
        return true;
    }

    private boolean loadInto(byte[] bytes) throws IOException {
        Properties p = new Properties();
        Reader r = new InputStreamReader(new ByteArrayInputStream(bytes), "UTF-8");
        try {
            p.load(r);
        } finally {
            r.close();
        }
        boolean migrate = false;
        migratedOnLoad = 0;
        int fileNext = parseInt(p.getProperty("nextAccountId"), 1);
        Map<String, Account> fresh = new LinkedHashMap<String, Account>();
        TreeSet<String> keys = new TreeSet<String>(p.stringPropertyNames());
        for (String k : keys) {
            if (!k.startsWith("account.") || !k.endsWith(".id")) {
                continue;
            }
            String name = k.substring("account.".length(), k.length() - ".id".length());
            int id = parseInt(p.getProperty(k), -1);
            if (id <= 0 || name.length() == 0) {
                log("accounts: ignoring bad entry " + k);
                continue;
            }
            Account a = new Account(name, id);
            String pre = "account." + name + ".";
            a.secret = trimToNull(p.getProperty(pre + "secret"));
            a.passwordHash = trimToNull(p.getProperty(pre + "passwordHash"));
            a.salt = trimToNull(p.getProperty(pre + "salt"));
            String plain = p.getProperty(pre + "password");
            if (plain != null) {

                a.setPasswordDerived(plain);
                migratedOnLoad++;
                migrate = true;
            }
            a.accessLevel = parseInt(p.getProperty(pre + "accessLevel"), defaultAccessLevel);
            a.boardPassword = p.getProperty(pre + "boardPassword");
            a.newbieProtection = parseInt(p.getProperty(pre + "newbieProtection"), 0);
            String chars = p.getProperty(pre + "characters", "").trim();
            for (String c : chars.split(",")) {
                if (c.trim().length() > 0) {
                    try {
                        int m = Integer.parseInt(c.trim());
                        if (!a.characters.contains(m)) {
                            a.characters.add(m);
                        }
                    } catch (NumberFormatException e) {
                        log("accounts: ignoring bad character id '" + c.trim() + "' of " + name);
                    }
                }
            }
            fresh.put(name, a);
        }

        Map<String, String> top = new TreeMap<String, String>();
        List<String> names = new ArrayList<String>(fresh.keySet());
        Collections.sort(names, LONGEST_FIRST);
        for (String k : keys) {
            if (k.equals("nextAccountId")) {
                continue;
            }
            if (!k.startsWith("account.")) {
                top.put(k, p.getProperty(k));
                continue;
            }
            for (String n : names) {
                String pre = "account." + n + ".";
                if (k.startsWith(pre)) {
                    String field = k.substring(pre.length());
                    if (!KNOWN_FIELDS.contains(field)) {
                        fresh.get(n).extra.put(field, p.getProperty(k));
                    }
                    break;
                }
            }
        }

        Map<String, Account> merged = new LinkedHashMap<String, Account>();
        for (Account f : fresh.values()) {
            Account cur = accounts.get(f.name);
            if (cur != null && cur.accountId == f.accountId) {
                cur.copyFrom(f, dirty);
                merged.put(f.name, cur);
            } else {
                merged.put(f.name, f);
            }
        }
        if (dirty) {
            for (Account cur : accounts.values()) {
                if (!merged.containsKey(cur.name)) {
                    merged.put(cur.name, cur);
                }
            }
        }
        accounts.clear();
        accounts.putAll(merged);
        topExtra.clear();
        topExtra.putAll(top);
        int maxId = 0;
        for (Account a : accounts.values()) {
            maxId = Math.max(maxId, a.accountId);
        }

        nextAccountId = Math.max(Math.max(nextAccountId, fileNext), maxId + 1);
        stampTime = file.lastModified();
        stampLength = file.length();
        stampCrc = crc(bytes);
        return migrate;
    }

    private static final class LongestFirst implements java.util.Comparator<String> {
        public int compare(String x, String y) {
            return y.length() - x.length();
        }
    }

    private static final LongestFirst LONGEST_FIRST = new LongestFirst();

    private static final java.util.Set<String> KNOWN_FIELDS = new java.util.HashSet<String>(java.util.Arrays.asList(
            "id", "characters", "accessLevel", "secret", "passwordHash", "salt", "password", "boardPassword", "newbieProtection"));

    public synchronized Account get(String name) {
        reloadIfChanged();
        return find(name);
    }

    private Account find(String name) {
        if (name == null) {
            return null;
        }
        Account a = accounts.get(name);
        return a != null ? a : findIgnoreCase(name);
    }

    private Account findIgnoreCase(String name) {
        for (Account a : accounts.values()) {
            if (a.name.equalsIgnoreCase(name)) {
                return a;
            }
        }
        return null;
    }

    public synchronized Account getOrCreate(final String name, boolean create) throws IOException {
        if(!create)return get(name);
        String[] ids=TicketBridge.ask("?"+name).split(",");
        FileLock fl=begin();
        try {
            reloadIfChangedLocked();
            Account old=find(name);
            int id=Integer.parseInt(ids[0]);
            if(old!=null && old.accountId!=id)throw new IOException("Account identity mismatch");
            Account account=old==null?new Account(name,id):old;
            synchronized(account){
                account.characters.clear();
                for(int i=1;i<ids.length;i++)account.characters.add(Integer.valueOf(ids[i]));
            }
            nextAccountId=Math.max(nextAccountId,id+1);
            accounts.put(account.name,account);
            saveOrMarkDirty();
            return account;
        }finally{end(fl);}
    }

    public synchronized Account register(final String name, final String plain, final Map<String, String> extras)
            throws IOException {
        if (name == null || plain == null) {
            throw new IllegalArgumentException("name and password needed");
        }
        FileLock fl = begin();
        try {
            reloadIfChangedLocked();
            if (find(name) != null) {
                return null;
            }
            Account x = new Account(name, nextAccountId++);
            x.accessLevel = defaultAccessLevel;
            x.setPasswordDerived(plain);
            if (extras != null) {
                for (Map.Entry<String, String> e : extras.entrySet()) {
                    if (!KNOWN_FIELDS.contains(e.getKey()) && e.getValue() != null) {
                        x.setExtra(e.getKey(), e.getValue());
                    }
                }
            }
            accounts.put(name, x);
            try {
                save0();
            } catch (IOException e) {
                accounts.remove(name);
                throw e;
            }
            return x;
        } finally {
            end(fl);
        }
    }

    public synchronized boolean setAccessLevel(String name, int level) throws IOException {
        if (level < 0 || level > 16) throw new IllegalArgumentException("Access must be 0..16");
        FileLock fl = begin();
        try {
            reloadIfChangedLocked();
            Account a = find(name);
            if (a == null) return false;
            int previous = a.accessLevel;
            a.accessLevel = level;
            try { save0(); }
            catch (IOException e) { a.accessLevel = previous; throw e; }
            return true;
        } finally { end(fl); }
    }

    public synchronized boolean setPassword(final String name, final String plain) throws IOException {
        FileLock fl = begin();
        try {
            reloadIfChangedLocked();
            Account a = find(name);
            if (a == null) {
                return false;
            }
            String oldSecret = a.secret, oldHash = a.passwordHash, oldSalt = a.salt;
            if (plain == null) {
                a.secret = null;
                a.passwordHash = null;
                a.salt = null;
            } else {
                a.setPasswordDerived(plain);
            }
            try {
                save0();
            } catch (IOException e) {

                a.secret = oldSecret;
                a.passwordHash = oldHash;
                a.salt = oldSalt;
                throw e;
            }
            return true;
        } finally {
            end(fl);
        }
    }

    public synchronized boolean addCharacter(final String name, final int characterId) throws IOException {
        FileLock fl = begin();
        try {
            reloadIfChangedLocked();
            Account a = find(name);
            if (a == null || a.owns(characterId)) {
                return false;
            }
            for (Account o : accounts.values()) {
                if (o != a && o.owns(characterId)) {
                    log("accounts: REFUSED character " + characterId + " for '" + a.name + "': owned by '" + o.name + "' (id "
                            + o.accountId + ")");
                    return false;
                }
            }
            if(!"OK".equals(TicketBridge.ask("+"+name+":"+characterId)))return false;
            synchronized (a) {
                a.characters.add(characterId);
            }
            saveOrMarkDirty();
            return true;
        } finally {
            end(fl);
        }
    }

    public synchronized Account ownerOf(int characterId) {
        reloadIfChanged();
        for (Account a : accounts.values()) {
            if (a.owns(characterId)) {
                return a;
            }
        }
        return null;
    }

    public synchronized List<Account> all() {
        reloadIfChanged();
        return new ArrayList<Account>(accounts.values());
    }

    public synchronized int size() {
        return accounts.size();
    }

    public synchronized void save() throws IOException {
        FileLock fl = begin();
        try {
            reloadIfChangedLocked();
            save0();
        } finally {
            end(fl);
        }
    }

    private void saveOrMarkDirty() throws IOException {
        try {
            save0();
        } catch (IOException e) {
            dirty = true;
            throw e;
        }
    }

    private void save0() throws IOException {
        Properties p = new Properties() {
            private static final long serialVersionUID = 1L;

            public synchronized Enumeration<Object> keys() {
                return Collections.enumeration(new TreeSet<Object>(super.keySet()));
            }
        };
        for (Map.Entry<String, String> e : topExtra.entrySet()) {
            p.setProperty(e.getKey(), e.getValue());
        }
        p.setProperty("nextAccountId", String.valueOf(nextAccountId));
        for (Account a : accounts.values()) {
            String k = "account." + a.name;
            for (Map.Entry<String, String> e : a.extras().entrySet()) {
                p.setProperty(k + "." + e.getKey(), e.getValue());
            }
            p.setProperty(k + ".id", String.valueOf(a.accountId));
            StringBuilder sb = new StringBuilder();
            for (Integer c : a.characters()) {
                sb.append(sb.length() == 0 ? "" : ",").append(c);
            }
            p.setProperty(k + ".characters", sb.toString());
            p.setProperty(k + ".accessLevel", String.valueOf(a.accessLevel));

            if (a.secret != null) {
                p.setProperty(k + ".secret", a.secret);
            }
            if (a.passwordHash != null && a.salt != null) {
                p.setProperty(k + ".passwordHash", a.passwordHash);
                p.setProperty(k + ".salt", a.salt);
            }
            if (a.boardPassword != null) {
                p.setProperty(k + ".boardPassword", a.boardPassword);
            }
            if (a.newbieProtection != 0) {
                p.setProperty(k + ".newbieProtection", String.valueOf(a.newbieProtection));
            }
        }
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs();
        }
        java.io.ByteArrayOutputStream bo = new java.io.ByteArrayOutputStream();
        Writer w = new OutputStreamWriter(bo, "UTF-8");
        p.store(w, "dfhost accounts (account name -> AccountID gP, CharacterIDs M; passwords stored hashed:"
                + " passwordHash=SHA-256(salt||pw), secret=HEX(SHA1(pw)) wire verifier); shared by the Frontend, the web gate"
                + " and AccountTool under " + lockFile.getName());
        w.close();
        byte[] bytes = bo.toByteArray();
        File tmp = new File(file.getPath() + ".tmp");
        FileOutputStream out = new FileOutputStream(tmp);
        try {
            out.write(bytes);
            out.getFD().sync();
        } finally {
            out.close();
        }
        replace(tmp, file);
        stampTime = file.lastModified();
        stampLength = file.length();
        stampCrc = crc(bytes);
        dirty = false;
    }

    static void replace(File tmp, File target) throws IOException {
        IOException last = null;
        for (int attempt = 0; attempt < 40; attempt++) {
            try {
                if (atomicMove(tmp, target)) {
                    return;
                }
                if (target.exists() && !target.delete()) {
                    throw new IOException("cannot replace " + target);
                }
                if (!tmp.renameTo(target)) {
                    throw new IOException("cannot rename " + tmp + " to " + target);
                }
                return;
            } catch (IOException e) {
                last = e;
                try {
                    Thread.sleep(25);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
        throw last != null ? last : new IOException("cannot replace " + target);
    }

    private static volatile Boolean nioAvailable;
    private static Method toPath, move;
    private static Object copyOptions;

    private static boolean atomicMove(File tmp, File target) throws IOException {
        if (nioAvailable == null) {
            try {
                toPath = File.class.getMethod("toPath");
                Class<?> pathC = Class.forName("java.nio.file.Path");
                Class<?> optC = Class.forName("java.nio.file.CopyOption");
                Class<?> stdC = Class.forName("java.nio.file.StandardCopyOption");
                Object opts = Array.newInstance(optC, 2);
                Array.set(opts, 0, stdC.getField("REPLACE_EXISTING").get(null));
                Array.set(opts, 1, stdC.getField("ATOMIC_MOVE").get(null));
                copyOptions = opts;
                move = Class.forName("java.nio.file.Files").getMethod("move", pathC, pathC, opts.getClass());
                nioAvailable = Boolean.TRUE;
            } catch (Exception e) {
                nioAvailable = Boolean.FALSE;
            }
        }
        if (!nioAvailable.booleanValue()) {
            return false;
        }
        try {
            move.invoke(null, toPath.invoke(tmp), toPath.invoke(target), copyOptions);
            return true;
        } catch (java.lang.reflect.InvocationTargetException e) {
            Throwable c = e.getCause();
            throw c instanceof IOException ? (IOException) c : new IOException("move failed: " + c, c);
        } catch (IllegalAccessException e) {
            return false;
        }
    }

    public static final int DEFAULT_MAX_CHARACTERS = 4;

    public static int maxCharactersPerAccount() {
        Integer v = Integer.getInteger("dfhost.maxCharactersPerAccount");
        return v == null ? DEFAULT_MAX_CHARACTERS : (v.intValue() <= 0 ? 0 : v.intValue());
    }

    public static String characterLimitMessage(int have, int max) {
        return "Character limit reached: this account has " + have + " of " + max
                + " characters. Choose one of them in the launcher.";
    }

    public static String hashPassword(byte[] salt, String plain) {
        MessageDigest md = digest("SHA-256");
        md.update(salt);
        md.update(utf8(plain));
        return bytesToHex(md.digest());
    }

    public static String secretFromPassword(String plain) {
        return bytesToHex(digest("SHA-1").digest(utf8(plain))).toUpperCase();
    }

    static boolean constantTimeEquals(byte[] a, byte[] b) {
        if (a.length != b.length) {
            return false;
        }
        int diff = 0;
        for (int i = 0; i < a.length; i++) {
            diff |= a[i] ^ b[i];
        }
        return diff == 0;
    }

    private static MessageDigest digest(String alg) {
        try {
            return MessageDigest.getInstance(alg);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(alg + " missing", e);
        }
    }

    private static byte[] utf8(String s) {
        try {
            return s.getBytes("UTF-8");
        } catch (java.io.UnsupportedEncodingException e) {
            throw new IllegalStateException(e);
        }
    }

    private static String trimToNull(String s) {
        if (s == null) {
            return null;
        }
        s = s.trim();
        return s.length() == 0 ? null : s;
    }

    private static int parseInt(String s, int dflt) {
        if (s == null) {
            return dflt;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return dflt;
        }
    }

    private static long crc(byte[] b) {
        CRC32 c = new CRC32();
        c.update(b, 0, b.length);
        return c.getValue();
    }

    static byte[] readFileBytes(File f) throws IOException {
        InputStream in = new FileInputStream(f);
        try {
            java.io.ByteArrayOutputStream bo = new java.io.ByteArrayOutputStream((int) Math.max(256, f.length()));
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) {
                bo.write(buf, 0, n);
            }
            return bo.toByteArray();
        } finally {
            in.close();
        }
    }

    static String bytesToHex(byte[] b) {
        StringBuilder sb = new StringBuilder(b.length * 2);
        for (int i = 0; i < b.length; i++) {
            sb.append(Character.forDigit((b[i] >> 4) & 0xF, 16)).append(Character.forDigit(b[i] & 0xF, 16));
        }
        return sb.toString();
    }

    static byte[] hexToBytes(String hex) {
        int n = hex.length() / 2;
        byte[] out = new byte[n];
        for (int i = 0; i < n; i++) {
            out[i] = (byte) Integer.parseInt(hex.substring(2 * i, 2 * i + 2), 16);
        }
        return out;
    }
}
