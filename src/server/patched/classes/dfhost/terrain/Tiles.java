// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.terrain;

import dfhost.terrain.Tiles;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Tiles {
    private static final String WATER_OVERLAY = "roa_dfuw_water_";
    public static final float TILE = 1024.0f;
    public final File root;
    public final List<Level> levels = new ArrayList<Level>();
    public final Map<Integer, Level> byId = new HashMap<Integer, Level>();
    public final Map<String, Level> byName = new HashMap<String, Level>();
    private final Map<Long, Level> grid = new HashMap<Long, Level>();
    private final List<Level> odd = new ArrayList<Level>();

    public Tiles(File file) throws IOException {
        this.root = file;
        String string = Tiles.readText(new File(file, "xml-files/zones/zones.xml"));
        Matcher matcher = Pattern.compile("<Level Filename=\"([^\"]+)\" LevelID=\"(\\d+)\" MaxBBoxX=\"([^\"]+)\" MaxBBoxY=\"([^\"]+)\" MaxBBoxZ=\"([^\"]+)\" MinBBoxX=\"([^\"]+)\" MinBBoxY=\"([^\"]+)\" MinBBoxZ=\"([^\"]+)\"").matcher(string);
        while (matcher.find()) {
            int n = Integer.parseInt(matcher.group(2));
            if (this.byId.containsKey(n)) continue;
            String string2 = matcher.group(1);
            String string3 = string2;
            int n2 = string3.lastIndexOf(47);
            if (n2 >= 0) {
                string3 = string3.substring(n2 + 1);
            }
            if (string3.toLowerCase(Locale.ROOT).endsWith(".lvl")) {
                string3 = string3.substring(0, string3.length() - 4);
            }
            Level level = new Level(string3.toLowerCase(Locale.ROOT), string2, n, Float.parseFloat(matcher.group(6)), Float.parseFloat(matcher.group(3)), Float.parseFloat(matcher.group(7)), Float.parseFloat(matcher.group(4)), Float.parseFloat(matcher.group(8)), Float.parseFloat(matcher.group(5)));
            this.levels.add(level);
            this.byId.put(n, level);
            this.byName.put(level.name, level);
            if (level.name.startsWith(WATER_OVERLAY)) continue;
            int n3 = Math.round(level.minX / 1024.0f);
            int n4 = Math.round(level.minZ / 1024.0f);
            if (Math.abs(level.maxX - level.minX - 1024.0f) < 0.01f && Math.abs(level.maxZ - level.minZ - 1024.0f) < 0.01f && Math.abs(level.minX - (float)n3 * 1024.0f) < 0.01f && Math.abs(level.minZ - (float)n4 * 1024.0f) < 0.01f) {
                this.grid.put(Tiles.key(n3, n4), level);
                continue;
            }
            this.odd.add(level);
        }
    }

    private static long key(int n, int n2) {
        return (long)n << 32 ^ (long)n2 & 0xFFFFFFFFL;
    }

    Level waterOverlay(Level level) {
        Level level2 = this.byName.get(WATER_OVERLAY + level.name);
        if (level2 == null || level2.minX != level.minX || level2.maxX != level.maxX || level2.minZ != level.minZ || level2.maxZ != level.maxZ) {
            return null;
        }
        return level2;
    }

    public Level levelAt(float f, float f2) {
        Level level = this.grid.get(Tiles.key((int)Math.floor(f / 1024.0f), (int)Math.floor(f2 / 1024.0f)));
        if (level != null) {
            return level;
        }
        for (Level level2 : this.odd) {
            if (!level2.contains(f, f2)) continue;
            return level2;
        }
        return null;
    }

    public Level levelAt(float f, float f2, float f3) {
        Level level = null;
        double d = Double.POSITIVE_INFINITY;
        for (Level level2 : this.odd) {
            double d2;
            if (!level2.name.contains("_dungeon") || !level2.contains(f, f3) || f2 < level2.minY || f2 > level2.maxY || !((d2 = (double)(level2.maxX - level2.minX) * (double)(level2.maxY - level2.minY) * (double)(level2.maxZ - level2.minZ)) < d) && (d2 != d || level == null || level2.id >= level.id)) continue;
            level = level2;
            d = d2;
        }
        if (level != null) {
            return level;
        }
        Level level3 = this.levelAt(f, f3);
        return level3 != null && f2 >= level3.minY && f2 <= level3.maxY ? level3 : null;
    }

    public File terrainFile(Level level) {
        String string = "mesh/terrain_" + level.name + ".ter";
        File file = this.terrainAsset(level, string);
        if (file != null) {
            return file;
        }
        File file2 = new File(this.root, string);
        return file2.isFile() ? file2 : null;
    }

    File terrainAsset(Level level, String string) {
        for (String string2 : new String[]{"dfhost.terrainPreview", "dfhost.terrainOverlay"}) {
            File file;
            String string3 = System.getProperty(string2);
            if (string3 == null || !level.name.matches("[a-z]{1,2}\\d{2}") || !(file = new File(string3, string)).isFile()) continue;
            return file;
        }
        return null;
    }

    public List<Spawnpoint> spawnpoints() throws IOException {
        String string = Tiles.readText(new File(this.root, "xml-files/zones/dynamic_objects_spawnpoints.xml"));
        ArrayList<Spawnpoint> arrayList = new ArrayList<Spawnpoint>();
        Matcher matcher = Pattern.compile("<Level>\\s*<Guid>\\s*<SFInteger Value=\"(\\d+)\"/>\\s*</Guid>(.*?)</Level>", 32).matcher(string);
        Pattern pattern = Pattern.compile("<SFVector3 X=\"([^\"]+)\" Y=\"([^\"]+)\" Z=\"([^\"]+)\"/>\\s*</Position>\\s*<DescriptionFilename>\\s*<SFString Value=\"([^\"]+)\"", 32);
        while (matcher.find()) {
            int n = Integer.parseInt(matcher.group(1));
            Matcher matcher2 = pattern.matcher(matcher.group(2));
            while (matcher2.find()) {
                Spawnpoint spawnpoint = new Spawnpoint(n, Float.parseFloat(matcher2.group(1)), Float.parseFloat(matcher2.group(2)), Float.parseFloat(matcher2.group(3)), matcher2.group(4));
                this.readDescription(spawnpoint);
                arrayList.add(spawnpoint);
            }
        }
        return arrayList;
    }

    void readDescription(Spawnpoint spawnpoint) {
        File file = new File(this.root, "xml-files/object/spawnpoint/" + spawnpoint.descriptionFile);
        if (!file.isFile()) {
            file = new File(this.root, "xml-files/object/spawnpoint/" + spawnpoint.descriptionFile.toLowerCase(Locale.ROOT));
        }
        if (!file.isFile()) {
            file = new File(this.root, "xml-files/object/spawntile/" + spawnpoint.descriptionFile);
        }
        if (!file.isFile()) {
            return;
        }
        try {
            String string = Tiles.readText(file);
            spawnpoint.descriptionFound = true;
            Matcher matcher = Pattern.compile("<SpawnPointName>\\s*<SFString Value=\"([^\"]+)\"").matcher(string);
            if (matcher.find()) {
                spawnpoint.name = matcher.group(1);
            }
            if ((matcher = Pattern.compile("<Radius>\\s*<SFFloat Value=\"([^\"]+)\"").matcher(string)).find()) {
                spawnpoint.radius = Float.parseFloat(matcher.group(1));
            }
            if ((matcher = Pattern.compile("<SpawnPointNavMeshName>\\s*<SFString Value=\"([^\"]+)\"").matcher(string)).find()) {
                spawnpoint.navMeshName = matcher.group(1);
            }
            if ((matcher = Pattern.compile("<SpawnPointNavMeshType>\\s*<SFString Value=\"([^\"]+)\"").matcher(string)).find()) {
                spawnpoint.navMeshType = matcher.group(1).trim().toUpperCase(Locale.ROOT);
            }
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public List<Bindstone> bindstones() throws IOException {
        File file = new File(this.root, "xml-files/zones/dynamic_objects_bindstones.xml");
        ArrayList<Bindstone> arrayList = new ArrayList<Bindstone>();
        if (!file.isFile()) {
            return arrayList;
        }
        String string = Tiles.readText(file);
        Matcher matcher = Pattern.compile("<Level>\\s*<Guid>\\s*<SFInteger Value=\"(\\d+)\"/>\\s*</Guid>(.*?)</Level>", 32).matcher(string);
        Pattern pattern = Pattern.compile("<SFLevelObjectBindstone>\\s*<Position>\\s*<SFVector3 X=\"([^\"]+)\" Y=\"([^\"]+)\" Z=\"([^\"]+)\"/>.*?<SFName>\\s*<SFString Value=\"([^\"]*)\"", 32);
        while (matcher.find()) {
            int n = Integer.parseInt(matcher.group(1));
            Matcher matcher2 = pattern.matcher(matcher.group(2));
            while (matcher2.find()) {
                arrayList.add(new Bindstone(n, Float.parseFloat(matcher2.group(1)), Float.parseFloat(matcher2.group(2)), Float.parseFloat(matcher2.group(3)), matcher2.group(4)));
            }
        }
        return arrayList;
    }

    static String readText(File file) throws IOException {
        return new String(Tiles.readBytes(file), "UTF-8");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static byte[] readBytes(File file) throws IOException {
        byte[] byArray = new byte[(int)file.length()];
        try (FileInputStream fileInputStream = new FileInputStream(file);){
            int n;
            for (int i = 0; i < byArray.length; i += n) {
                n = ((InputStream)fileInputStream).read(byArray, i, byArray.length - i);
                if (n >= 0) continue;
                throw new IOException("short read: " + file);
            }
        }
        return byArray;
    }
}

