// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;

public final class rpa {
    private static final double cpix = 86400.0;
    public static final String cpiy = "faction_war_reason_glyph_harvest";

    private rpa() {
    }

    public static int aal(int n, double d) {
        if (n <= 0 || !(d > 0.0)) {
            return 0;
        }
        return (int)Math.round((double)n * d / 86400.0);
    }

    public static int[] apb(int n, int n2) {
        if (n2 <= 0) {
            return new int[0];
        }
        int[] nArray = new int[n2];
        Arrays.fill(nArray, Math.max(0, n));
        return nArray;
    }
}

