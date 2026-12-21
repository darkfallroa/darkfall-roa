// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;

public final class rhi {
    public static final int cmtu = 0;
    public static final int cmtv = 0;
    public static final int cmtw = 1;
    public static final int cmtx = 2;
    public static final double cmty = 60.0;
    public static final long cmtz = 60000L;
    public static final String cmua = "faction_siege_hint_use_faction_clanstone";

    private rhi() {
    }

    public static int ewr(int n) {
        if (n <= 0 || n == Integer.MAX_VALUE) {
            return 1;
        }
        return n + 1;
    }

    public static int aal(int n, int n2, boolean bl) {
        if (n == 0) {
            return 0;
        }
        if (n2 != n) {
            return 0;
        }
        return bl ? 1 : 2;
    }

    public static boolean aal(double d, double d2, double d3) {
        return d2 - d >= d3;
    }

    public static boolean aae(boolean bl, boolean bl2, boolean bl3) {
        if (!bl) {
            return true;
        }
        return SFDarkfallAlignmentRules.aaz(bl2, bl3);
    }

    public static boolean abe(boolean bl, boolean bl2) {
        return bl || !bl2;
    }

    public static int ews(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 9;
        }
        return 10;
    }

    public static int amz(int n, int n2) {
        if (n != 1) {
            return 0;
        }
        return Math.max(0, n2);
    }

    public static boolean abf(boolean bl, boolean bl2) {
        return bl && !bl2;
    }

    public static boolean aaa(int n, String string, int n2, String string2) {
        if (n2 != n) {
            return false;
        }
        return string != null && string.equalsIgnoreCase(string2);
    }

    public static int aaa(int n, int n2, long l) {
        if (n == 6) {
            return Math.max(0, n2);
        }
        if (n == 7) {
            return (int)Math.max(0L, Math.min(Integer.MAX_VALUE, l));
        }
        return 0;
    }

    public static int abq(int n, int n2, int n3) {
        if (n != 0) {
            return n;
        }
        if (n2 != n3) {
            return 10;
        }
        return 0;
    }
}

