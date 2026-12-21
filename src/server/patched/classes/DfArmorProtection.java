// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DfArmorProtection {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Map<Integer, List<Entry>> load() {
        HashMap<Integer, List> hashMap = new HashMap<Integer, List>();
        try (InputStream inputStream = DfArmorProtection.class.getResourceAsStream("/DfArmorProtection.tsv");){
            if (inputStream == null) {
                throw new IllegalStateException("Missing armor protection catalog");
            }
            try (Object object = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));){
                String string;
                while ((string = ((BufferedReader)object).readLine()) != null) {
                    String[] stringArray = string.split("\t", -1);
                    if (stringArray.length != 4) {
                        throw new IllegalArgumentException("Invalid armor protection row");
                    }
                    int n2 = Integer.parseInt(stringArray[0]);
                    int n3 = nc.ai(stringArray[1]);
                    float f = Float.parseFloat(stringArray[2]);
                    float f2 = Float.parseFloat(stringArray[3]);
                    if (n2 <= 0) throw new IllegalArgumentException("Invalid armor protection values");
                    if (n3 <= 0) throw new IllegalArgumentException("Invalid armor protection values");
                    if (!nc.bq(n3)) throw new IllegalArgumentException("Invalid armor protection values");
                    if (!stringArray[1].endsWith(" Protection")) throw new IllegalArgumentException("Invalid armor protection values");
                    if (!Float.isFinite(f)) throw new IllegalArgumentException("Invalid armor protection values");
                    if (!Float.isFinite(f2)) throw new IllegalArgumentException("Invalid armor protection values");
                    if (f < 0.0f) throw new IllegalArgumentException("Invalid armor protection values");
                    if (f2 < 0.0f) {
                        throw new IllegalArgumentException("Invalid armor protection values");
                    }
                    List list = hashMap.computeIfAbsent(n2, n -> new ArrayList());
                    for (Entry entry : list) {
                        if (entry.type != n3) continue;
                        throw new IllegalArgumentException("Duplicate armor protection");
                    }
                    list.add(new Entry(n3, f, f2));
                }
            }
            object = hashMap;
            return object;
        }
        catch (Exception exception) {
            System.err.println("Armor protection migration disabled: " + exception.getMessage());
            return Collections.emptyMap();
        }
    }

    public static void normalize(buk buk2) {
        if (buk2 == null || !buk2.Xa() || !"roa64".equals(System.getProperty("dfhost.clientProfile"))) {
            return;
        }
        List<Entry> list = Catalog.entries.get(buk2.br());
        if (list == null) {
            return;
        }
        for (Entry entry : list) {
            efr efr2;
            dsy dsy2 = buk2.js(entry.type);
            if (dsy2 == null && entry.before == 0.0f && entry.after > 0.0f) {
                efr2 = new efr();
                efr2.setType(entry.type);
                efr2.cL(entry.after);
                buk2.c((dsy)efr2);
                continue;
            }
            if (!(dsy2 instanceof efr) || Float.compare((efr2 = (efr)dsy2).aBS(), entry.before) != 0) continue;
            efr2.cL(entry.after);
        }
    }

    private DfArmorProtection() {
    }

    static /* synthetic */ Map access$000() {
        return DfArmorProtection.load();
    }

    private static final class Catalog {
        static final Map<Integer, List<Entry>> entries = DfArmorProtection.access$000();

        private Catalog() {
        }
    }

    private static final class Entry {
        final int type;
        final float before;
        final float after;

        Entry(int n, float f, float f2) {
            this.type = n;
            this.before = f;
            this.after = f2;
        }
    }
}

