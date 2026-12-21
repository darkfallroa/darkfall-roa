package dfhost.quests;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import dfhost.terrain.LevelObjects;
import dfhost.terrain.TerrainHeight;
import dfhost.terrain.TerrainTile;
import dfhost.terrain.Tiles;














public final class QuestTargetPlan {
    private QuestTargetPlan() {
    }

    public static void main(String[] args) throws Exception {
        String root = TerrainHeight.DEFAULT_ROOT, in = null, out = null, scan = null;
        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("-root")) root = args[++i];
            else if (args[i].equals("-scan")) scan = args[++i];
            else if (in == null) in = args[i];
            else out = args[i];
        }
        TerrainHeight th = new TerrainHeight(new File(root), true, 48);
        th.placed = new LevelObjects(new File(root));
        th.placedEverywhere = true;
        PrintStream ps = new PrintStream(new java.io.FileOutputStream(out), false, "UTF-8");
        BufferedReader r = new BufferedReader(new InputStreamReader(new FileInputStream(in), "UTF-8"));
        float[] tmp = new float[64];
        for (String line; (line = r.readLine()) != null; ) {
            if (line.trim().isEmpty() || line.startsWith("#")) continue;
            String[] f = line.split("\t");
            float x = Float.parseFloat(f[1]), z = Float.parseFloat(f[3]);

            Tiles.Level l = f.length > 4 && f[4].length() > 0 ? th.tiles.byName.get(f[4].toLowerCase(Locale.ROOT)) : th.tiles.levelAt(x, z);
            TerrainTile t = f.length > 4 && f[4].length() > 0 ? (l == null ? null : th.tile(l)) : th.tileAt(x, z);
            StringBuilder walk = new StringBuilder(), solid = new StringBuilder();
            float ground = Float.NaN, liquid = Float.NaN;
            if (t != null) {
                int n = t.solidSurfaces(x, z, tmp);
                for (int k = 0; k < n; k++) walk.append(k == 0 ? "" : ";").append(String.format(Locale.ROOT, "%.3f", tmp[k]));
                n = t.allSurfaces(x, z, tmp);
                for (int k = 0; k < n; k++) solid.append(k == 0 ? "" : ";").append(String.format(Locale.ROOT, "%.3f", tmp[k]));
                ground = th.heightAt(x, z);
                liquid = th.liquidAt(x, z);
            }
            ps.println(f[0] + "\t" + (l == null ? "-" : l.name + ":" + l.id) + "\t" + String.format(Locale.ROOT, "%.3f\t%.3f", ground, liquid)
                    + "\t" + walk + "\t" + solid);
        }
        r.close();
        ps.close();
        System.out.println("wrote " + out + " (" + th.tilesLoaded + " tiles loaded)");
        if (scan != null) scanLevels(th, scan);
    }


    static void scanLevels(TerrainHeight th, String file) throws Exception {
        LevelObjects lo = th.placed;
        List<LevelObjects.Lvl> lvls = new ArrayList<LevelObjects.Lvl>();
        Set<String> seen = new HashSet<String>();
        for (Tiles.Level l : th.tiles.levels) {
            if (!seen.add(l.name)) continue;
            LevelObjects.Lvl lv = lo.level(l);
            if (lv != null) lvls.add(lv);
        }
        lo.resolve(lvls);
        Map<Integer, String> hits = new HashMap<Integer, String>();
        for (Map.Entry<Integer, LevelObjects.XmlObject> e : lo.types.entrySet()) {
            String note = lo.notes.get(e.getKey());
            String p = e.getValue().path;
            if (p.contains("quest_targets/") || (note != null && note.contains("quest_targets/"))) hits.put(e.getKey(), p + (note == null ? "" : " | " + note));
        }
        PrintStream ps = new PrintStream(new java.io.FileOutputStream(file), false, "UTF-8");
        int n = 0;
        for (LevelObjects.Lvl l : lvls) {
            for (LevelObjects.Placed p : l.objects) {
                String h = hits.get(p.typeId);
                if (h == null) continue;
                ps.println(String.format(Locale.ROOT, "%s\t%d\t%.2f\t%.2f\t%.2f\t%s", l.name, p.typeId, p.x, p.y, p.z, h));
                n++;
            }
        }
        ps.close();
        System.out.println("scan: " + n + " placed objects resolve to quest target definitions -> " + file);
    }
}
