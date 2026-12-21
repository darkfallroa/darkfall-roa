// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.world;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Base64;
import java.util.Locale;
import java.util.Properties;
import java.util.Set;
import java.util.TreeSet;

public final class WorldEditStore {
    public final Properties data = new Properties();
    public final File file;

    public WorldEditStore(File file) {
        this.file = file;
    }

    public void load() throws IOException {
        Properties properties = new Properties();
        if (this.file.isFile()) {
            if (this.file.length() > 0x100000L) {
                throw new IOException("World edit file exceeds 1 MiB");
            }
            FileInputStream fileInputStream = new FileInputStream(this.file);
            try {
                properties.load(fileInputStream);
            }
            finally {
                fileInputStream.close();
            }
            if (!"1".equals(properties.getProperty("version"))) {
                throw new IOException("Unsupported world edit version");
            }
        }
        this.data.clear();
        this.data.putAll(properties);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void save() throws IOException {
        this.data.setProperty("version", "1");
        File file = this.file.getCanonicalFile().getParentFile();
        if (!file.isDirectory() && !file.mkdirs()) {
            throw new IOException("Cannot create world edit folder");
        }
        Path path = Files.createTempFile(file.toPath(), "world-edits-", ".tmp", new FileAttribute[0]);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(path.toFile());
            try {
                this.data.store(fileOutputStream, "Local world edits; marks and placements, not account data");
                fileOutputStream.flush();
                fileOutputStream.getFD().sync();
            }
            finally {
                fileOutputStream.close();
            }
            Files.move(path, this.file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        }
        finally {
            Files.deleteIfExists(path);
        }
    }

    public static String id(String string) {
        if (string == null || !string.matches("[A-Za-z][A-Za-z0-9_-]{0,31}")) {
            throw new IllegalArgumentException("Use a name of 1-32 letters, digits, underscores or hyphens, beginning with a letter");
        }
        return string.toLowerCase(Locale.ROOT);
    }

    public static String label(String string) {
        if (string == null) {
            throw new IllegalArgumentException("Enter a portal name");
        }
        String string2 = string.trim().replaceAll(" +", " ");
        if (string2.length() == 0 || string2.length() > 64) {
            throw new IllegalArgumentException("Portal name must be 1-64 characters");
        }
        for (int i = 0; i < string2.length(); ++i) {
            if (!Character.isISOControl(string2.charAt(i)) && string2.charAt(i) != '|') continue;
            throw new IllegalArgumentException("Portal name contains an unsupported character");
        }
        return string2;
    }

    public static String decodeLabel(String string) throws Exception {
        if (string.length() > 512) {
            throw new IllegalArgumentException("Portal name is too long");
        }
        byte[] byArray = Base64.getUrlDecoder().decode(string);
        CharsetDecoder charsetDecoder = Charset.forName("UTF-8").newDecoder();
        charsetDecoder.onMalformedInput(CodingErrorAction.REPORT);
        return WorldEditStore.label(charsetDecoder.decode(ByteBuffer.wrap(byArray)).toString());
    }

    public static String position(float f, float f2, float f3) {
        if (Float.isNaN(f) || Float.isInfinite(f) || Float.isNaN(f2) || Float.isInfinite(f2) || Float.isNaN(f3) || Float.isInfinite(f3) || Math.abs(f) > 1000000.0f || Math.abs(f3) > 1000000.0f || Math.abs(f2) > 20000.0f) {
            throw new IllegalArgumentException("Invalid world coordinates");
        }
        return f + "," + f2 + "," + f3;
    }

    public static float[] coordinates(String string) {
        if (string == null) {
            throw new IllegalArgumentException("Unknown position mark");
        }
        String[] stringArray = string.split(",", -1);
        if (stringArray.length != 3) {
            throw new IllegalArgumentException("Invalid stored position");
        }
        float[] fArray = new float[]{Float.parseFloat(stringArray[0]), Float.parseFloat(stringArray[1]), Float.parseFloat(stringArray[2])};
        WorldEditStore.position(fArray[0], fArray[1], fArray[2]);
        return fArray;
    }

    public Set<String> ids(String string) {
        TreeSet<String> treeSet = new TreeSet<String>();
        for (Object k2 : this.data.keySet()) {
            String string2;
            String string3 = k2.toString();
            if (!string3.startsWith(string2 = string + ".")) continue;
            treeSet.add(WorldEditStore.id(string3.substring(string2.length())));
        }
        return treeSet;
    }

    public void put(String string, String string2, String string3) throws IOException {
        String string4 = string + "." + WorldEditStore.id(string2);
        String string5 = this.data.getProperty(string4);
        if (string5 == null && this.ids(string).size() >= 256) {
            throw new IllegalArgumentException("Limit of 256 " + string + " records reached");
        }
        this.data.setProperty(string4, string3);
        try {
            this.save();
        }
        catch (IOException iOException) {
            if (string5 == null) {
                this.data.remove(string4);
            } else {
                this.data.setProperty(string4, string5);
            }
            throw iOException;
        }
    }

    public void remove(String string, String string2) throws IOException {
        String string3 = string + "." + WorldEditStore.id(string2);
        String string4 = this.data.getProperty(string3);
        if (string4 == null) {
            throw new IllegalArgumentException("No " + string + " named " + string2);
        }
        this.data.remove(string3);
        try {
            this.save();
        }
        catch (IOException iOException) {
            this.data.setProperty(string3, string4);
            throw iOException;
        }
    }

    public void putPortalPair(String string, String string2, String string3) throws IOException {
        String string4 = WorldEditStore.id(string);
        String string5 = WorldEditStore.id(string + "-back");
        Properties properties = new Properties();
        properties.putAll(this.data);
        this.data.setProperty("portal." + string4, string2);
        this.data.setProperty("portal." + string5, string3);
        try {
            if (this.ids("portal").size() > 256) {
                throw new IOException("Portal record limit reached");
            }
            this.save();
        }
        catch (IOException iOException) {
            this.data.clear();
            this.data.putAll(properties);
            throw iOException;
        }
    }
}

