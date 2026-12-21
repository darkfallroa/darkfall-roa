// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import java.util.Set;

public final class quh {
    private static final String cite = "SFPetTileCollision";
    private static final Set citf = new HashSet();
    private static final Set citg = new HashSet();
    private static int cith = 0;

    private quh() {
    }

    public static boolean ces(String string) {
        return string != null && citg.contains(string);
    }

    public static void cet(String string) {
        if (string == null || !citg.add(string)) {
            return;
        }
        citf.remove(string);
        quh.cev("tile " + string + " has NO engine collision; pets there glide on the heightmap");
    }

    public static void ceu(String string) {
        if (string == null || citf.contains(string) || citg.contains(string)) {
            return;
        }
        citf.add(string);
        quh.cev("tile " + string + " has engine collision; pets there stay on engine walking");
    }

    private static void cev(String string) {
        if (cith >= 40) {
            return;
        }
        nhv.aav(3, cite, string + (++cith == 40 ? " (further tile verdicts will not be logged)" : ""));
    }
}

