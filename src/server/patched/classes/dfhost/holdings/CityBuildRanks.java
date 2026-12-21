// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.holdings;

import dfhost.dbgate.AtomicFiles;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.io.Writer;
import java.nio.channels.FileLock;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;

public final class CityBuildRanks {
    public static final int RECRUIT = 1;
    public static final int LIEUTENANT = 5;
    public static final int GENERAL = 9;
    public static final int SUPREME_GENERAL = 10;
    public static final int DEFAULT_RANK = 5;
    public static final String[] NAMES = new String[]{"No Member", "Recruit", "Private", "Corporal", "Sergeant", "Lieutenant", "Captain", "Major", "Colonel", "General", "Supreme General"};
    private final File file;
    private final Map<String, Integer> ranks = new TreeMap<String, Integer>();
    private final Map<String, String> raw = new TreeMap<String, String>();
    private long loadedStamp = Long.MIN_VALUE;
    private long nextCheck = 0L;

    public CityBuildRanks(File file) {
        this.file = file;
    }

    public File file() {
        return this.file;
    }

    public static String key(String string) {
        return string == null ? "" : string.trim().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT);
    }

    public static String name(int n) {
        return n >= 0 && n < NAMES.length ? NAMES[n] : "rank " + n;
    }

    public static String describe(int n) {
        return n >= 10 ? "only the leader (Supreme General)" : CityBuildRanks.name(n) + " and above";
    }

    public static int parse(String string) {
        if (string == null) {
            return -1;
        }
        String string2 = string.trim().toLowerCase(Locale.ROOT).replaceAll("[\\s_+-]+", "");
        if (string2.length() == 0) {
            return -1;
        }
        if (string2.matches("\\d{1,2}")) {
            int n = Integer.parseInt(string2);
            return n >= 1 && n <= 10 ? n : -1;
        }
        if (string2.equals("officer") || string2.equals("officers")) {
            return 5;
        }
        if (string2.equals("leader") || string2.equals("leaderonly")) {
            return 10;
        }
        if (string2.equals("all") || string2.equals("everyone") || string2.equals("members") || string2.equals("allmembers")) {
            return 1;
        }
        for (int i = 1; i < NAMES.length; ++i) {
            if (!NAMES[i].toLowerCase(Locale.ROOT).replace(" ", "").equals(string2)) continue;
            return i;
        }
        return -1;
    }

    public synchronized int minRank(String string) {
        this.reload(false);
        Integer n = this.ranks.get(CityBuildRanks.key(string));
        return n == null ? 5 : n;
    }

    public synchronized boolean isSet(String string) {
        this.reload(false);
        return this.ranks.containsKey(CityBuildRanks.key(string));
    }

    public boolean canBuild(String string, int n) {
        return n >= 10 || n >= 1 && n >= this.minRank(string);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public synchronized int set(String string, int n, String string2) throws IOException {
        if (n < 1 || n > 10) {
            throw new IllegalArgumentException("rank " + n);
        }
        if (string == null || CityBuildRanks.key(string).length() == 0) {
            throw new IllegalArgumentException("no clan name");
        }
        File file = this.file.getAbsoluteFile().getParentFile();
        if (file != null) {
            file.mkdirs();
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(new File(this.file.getPath() + ".lock"), "rw");
        try {
            int n2;
            FileLock fileLock = randomAccessFile.getChannel().lock();
            try {
                this.reload(true);
                Integer n3 = this.ranks.get(CityBuildRanks.key(string));
                String string3 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ROOT).format(new Date());
                this.raw.put(CityBuildRanks.key(string), n + "|" + CityBuildRanks.clean(string.trim()) + "|" + CityBuildRanks.clean(string2 == null ? "?" : string2) + "|" + string3);
                this.ranks.put(CityBuildRanks.key(string), n);
                this.write();
                n2 = n3 == null ? 5 : n3;
            }
            catch (Throwable throwable) {
                fileLock.release();
                throw throwable;
            }
            fileLock.release();
            return n2;
        }
        finally {
            randomAccessFile.close();
        }
    }

    public synchronized Map<String, String> entries() {
        this.reload(false);
        return new TreeMap<String, String>(this.raw);
    }

    private static String clean(String string) {
        return string.replace('|', '/').replace('\n', ' ').replace('\r', ' ');
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void reload(boolean bl) {
        long l;
        long l2 = System.currentTimeMillis();
        if (!bl && l2 < this.nextCheck) {
            return;
        }
        this.nextCheck = l2 + 1000L;
        long l3 = l = this.file.isFile() ? this.file.lastModified() ^ this.file.length() << 40 : -1L;
        if (!bl && l == this.loadedStamp) {
            return;
        }
        this.loadedStamp = l;
        this.ranks.clear();
        this.raw.clear();
        if (l == -1L) {
            return;
        }
        Properties properties = new Properties();
        try {
            InputStreamReader inputStreamReader = new InputStreamReader((InputStream)new FileInputStream(this.file), "UTF-8");
            try {
                properties.load(inputStreamReader);
            }
            finally {
                inputStreamReader.close();
            }
        }
        catch (IOException iOException) {
            this.nextCheck = 0L;
            return;
        }
        for (Map.Entry entry : properties.entrySet()) {
            String string = CityBuildRanks.key(String.valueOf(entry.getKey()));
            String string2 = String.valueOf(entry.getValue()).trim();
            int n = string2.indexOf(124);
            int n2 = CityBuildRanks.parse(n < 0 ? string2 : string2.substring(0, n));
            if (string.length() == 0 || n2 < 0) continue;
            this.ranks.put(string, n2);
            this.raw.put(string, string2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void write() throws IOException {
        File file = new File(this.file.getPath() + ".tmp");
        Properties properties = new Properties();
        for (Map.Entry<String, String> object : this.raw.entrySet()) {
            properties.setProperty(object.getKey(), object.getValue());
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter((OutputStream)fileOutputStream, "UTF-8");
            properties.store(outputStreamWriter, " Darkfall Infinite: minimum clan rank that may build in the clan's cities (notes/holdings_impl.md 9).\n clan name (lower case) = rank|Clan Name|set by|time ; rank 1 Recruit .. 5 Lieutenant .. 9 General .. 10 Supreme General\n Without an entry: 5 (Lieutenant and above). The leader can always build. Written by the GL and the clan web host.");
            ((Writer)outputStreamWriter).flush();
            try {
                fileOutputStream.getFD().sync();
            }
            catch (IOException iOException) {
                // empty catch block
            }
        }
        finally {
            fileOutputStream.close();
        }
        AtomicFiles.replace(file, this.file);
        this.loadedStamp = this.file.lastModified() ^ this.file.length() << 40;
    }

    public static void main(String[] stringArray) throws Exception {
        int n;
        Object object2;
        if (stringArray.length == 1 && stringArray[0].equals("selftest")) {
            object2 = File.createTempFile("cbr", ".properties");
            ((File)object2).delete();
            CityBuildRanks cityBuildRanks = new CityBuildRanks((File)object2);
            CityBuildRanks object3 = new CityBuildRanks((File)object2);
            n = 0;
            n += CityBuildRanks.expect("default", cityBuildRanks.minRank("Iron Wolves"), 5);
            n += CityBuildRanks.expect("parse officer", CityBuildRanks.parse("officers"), 5);
            n += CityBuildRanks.expect("parse supreme general", CityBuildRanks.parse("Supreme General"), 10);
            n += CityBuildRanks.expect("parse SupremeGeneral", CityBuildRanks.parse("SupremeGeneral"), 10);
            n += CityBuildRanks.expect("parse 3", CityBuildRanks.parse("3"), 3);
            n += CityBuildRanks.expect("parse 0", CityBuildRanks.parse("0"), -1);
            n += CityBuildRanks.expect("parse nonsense", CityBuildRanks.parse("king"), -1);
            n += CityBuildRanks.expect("parse all", CityBuildRanks.parse("all"), 1);
            cityBuildRanks.set("Iron  Wolves", 4, "test");
            Thread.sleep(1100L);
            n += CityBuildRanks.expect("other instance sees the change", object3.minRank("iron wolves"), 4);
            n += CityBuildRanks.expect("sergeant can", object3.canBuild("Iron Wolves", 4) ? 1 : 0, 1);
            n += CityBuildRanks.expect("corporal cannot", object3.canBuild("Iron Wolves", 3) ? 1 : 0, 0);
            n += CityBuildRanks.expect("leader always", object3.canBuild("Iron Wolves", 10) ? 1 : 0, 1);
            object3.set("Stone Wardens", 10, "test2");
            n += CityBuildRanks.expect("first entry kept", cityBuildRanks.minRank("Iron Wolves"), 4);
            Thread.sleep(1100L);
            n += CityBuildRanks.expect("second entry seen", cityBuildRanks.minRank("STONE WARDENS"), 10);
            System.out.println((n += CityBuildRanks.expect("general cannot when leader only", cityBuildRanks.canBuild("Stone Wardens", 9) ? 1 : 0, 0)) == 0 ? "CityBuildRanks selftest ALL OK" : "CityBuildRanks selftest " + n + " FAILED");
            ((File)object2).delete();
            new File(((File)object2).getPath() + ".lock").delete();
            System.exit(n == 0 ? 0 : 1);
        }
        object2 = new CityBuildRanks(new File(stringArray.length > 0 ? stringArray[0] : "data/clan_build_ranks.properties"));
        if (stringArray.length >= 3) {
            int n2 = CityBuildRanks.parse(stringArray[stringArray.length - 1]);
            StringBuilder stringBuilder = new StringBuilder();
            for (n = 1; n < stringArray.length - 1; ++n) {
                stringBuilder.append(n > 1 ? " " : "").append(stringArray[n]);
            }
            n = ((CityBuildRanks)object2).set(stringBuilder.toString(), n2, "console");
            System.out.println(stringBuilder + ": " + CityBuildRanks.describe(n) + " -> " + CityBuildRanks.describe(n2));
        }
        for (Map.Entry entry : ((CityBuildRanks)object2).entries().entrySet()) {
            System.out.println((String)entry.getKey() + " = " + (String)entry.getValue());
        }
        System.out.println("(default for clans without an entry: " + CityBuildRanks.describe(5) + ")");
    }

    private static int expect(String string, int n, int n2) {
        System.out.println((n == n2 ? "ok   " : "FAIL ") + string + ": " + n + (n == n2 ? "" : " (want " + n2 + ")"));
        return n == n2 ? 0 : 1;
    }
}

