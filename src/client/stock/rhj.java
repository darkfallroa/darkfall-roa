// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.structure.SFStructureStatus;

public final class rhj {
    public static final int cmub = 0;
    public static final int cmuc = 1;
    public static final int cmud = 2;
    public static final int cmue = 0;
    public static final int cmuf = 1;
    public static final int cmug = 2;
    public static final int cmuh = 3;
    public static final int cmui = 4;
    public static final int cmuj = 5;
    public static final int cmuk = 8;
    public static final long cmul = 50L;
    public static final long cmum = 60000L;
    public static final int cmun = -1;

    private rhj() {
    }

    public static SFStructureStatus ewt(int n) {
        if (n == 1) {
            return SFStructureStatus.FACTION_SIEGE_DECLARED;
        }
        if (n == 2) {
            return SFStructureStatus.FACTION_SIEGE_PREPARATION;
        }
        if (n == 3) {
            return SFStructureStatus.FACTION_SIEGE_ACTIVE;
        }
        return SFStructureStatus.FACTION_BIND_STONE_INVULNERABLE;
    }

    public static boolean bwf(boolean bl) {
        return !bl;
    }

    public static int abg(boolean bl, boolean bl2) {
        if (bl2) {
            return 0;
        }
        return bl ? 1 : 2;
    }

    public static boolean abh(boolean bl, boolean bl2) {
        return !bl && !bl2;
    }

    public static boolean bwg(boolean bl) {
        return !bl;
    }

    public static boolean aam(boolean bl, int n) {
        return !bl || n == 3;
    }

    public static boolean ewu(int n) {
        return n == 3;
    }

    public static boolean aaf(boolean bl, boolean bl2, boolean bl3) {
        return bl ? bl2 : bl3;
    }

    public static int aaa(boolean bl, int n, int n2, int n3) {
        if (n == 3) {
            return n2;
        }
        if (bl) {
            return -1;
        }
        return n3;
    }

    public static boolean aaa(int n, boolean bl, long l) {
        return n == 3 && bl && l >= 0L && l < 60000L;
    }

    public static int aaa(rhl rhl2, long l, boolean bl, long l2, rhk rhk2) {
        int n;
        int n2;
        if (rhj.aaa(rhl2.ele(), bl, l2)) {
            return -1;
        }
        for (n2 = 0; n2 < 8 && (n = rhl2.aeb(l)) != 0; ++n2) {
            rhk2.ewi(n);
        }
        return n2;
    }

    public static int[] aaa(rhl rhl2, long l) {
        int n;
        int[] nArray = new int[8];
        int n2 = 0;
        while (n2 < 8 && (n = rhl2.aeb(l)) != 0) {
            nArray[n2++] = n;
        }
        return Arrays.copyOf(nArray, n2);
    }

    public static boolean aaa(int n, boolean bl, int n2, int n3, int n4) {
        if (n == 0) {
            return true;
        }
        return bl && n2 >= 0 && n3 >= 0 && n3 != n2 && n4 == n2;
    }

    public static int aaa(boolean bl, int[] nArray, int n) {
        if (!bl) {
            return 5;
        }
        if (nArray != null && nArray.length > 0 && nArray[nArray.length - 1] == 3) {
            return 4;
        }
        if (n == 1) {
            return 1;
        }
        if (n == 2) {
            return 2;
        }
        if (n == 3) {
            return 3;
        }
        return 0;
    }

    public static boolean ewv(int n) {
        return n == 4;
    }

    public static double aea(long l) {
        return (double)Math.max(l, 50L) / 1000.0;
    }

    public static int aaa(boolean bl, int n, boolean bl2, int n2, boolean bl3, int n3, int n4) {
        if (bl) {
            return n < 0 ? 0 : n;
        }
        if (bl2) {
            return n2;
        }
        if (n3 > 0) {
            return bl3 ? -1 : n3;
        }
        if (n4 > 0) {
            return n4;
        }
        return -1;
    }

    public static boolean aab(boolean bl, long l) {
        return bl && l > 0L;
    }

    public static long aaa(int n, long l, long l2, long l3, long l4, long l5) {
        long l6;
        if (n == 1) {
            l6 = l3;
        } else if (n == 2) {
            l6 = l4;
        } else if (n == 3) {
            l6 = l5;
        } else {
            return l;
        }
        long l7 = l2 + Math.max(0L, l6);
        return l > l7 ? l7 : l;
    }

    public static int aan(SFRaceAlliance sFRaceAlliance) {
        return sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN ? -1 : sFRaceAlliance.ordinal();
    }
}

