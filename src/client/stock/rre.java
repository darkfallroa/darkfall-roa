// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rre {
    public static final int cqgi = 0;
    public static final int cqgj = 1;
    public static final int cqgk = 2;
    public static final int cqgl = 3;
    public static final int cqgm = 4;
    public static final int cqgn = 5;
    public static final int cqgo = 6;
    public static final int cqgp = 7;
    public static final int cqgq = 8;
    public static final int cqgr = 9;
    public static final int cqgs = 10;
    private static final int cqgt = 1;
    private static final int cqgu = 2;
    private static final int cqgv = 3;
    private static final int cqgw = 4;

    private rre() {
    }

    public static int aaa(boolean bl, boolean bl2, int n, boolean bl3, boolean bl4, rrq rrq2, rrq rrq3, rrt rrt2, int n2, int n3) {
        rrt rrt3;
        if (!bl) {
            return 1;
        }
        if (!bl2) {
            return 10;
        }
        if (n == 1 || n == 2 || n == 3) {
            return 2;
        }
        if (n == 4) {
            return 3;
        }
        if (bl3) {
            return 4;
        }
        if (!bl4) {
            return 5;
        }
        if (rrq2 == null) {
            return 6;
        }
        if (rrq2.equals(rrq3)) {
            return 7;
        }
        rrt rrt4 = rrt3 = rrt2 == null ? rrt.cqjb : rrt2;
        if (rrq3 != null && rrt3.areAllied(rrq2, rrq3)) {
            return 8;
        }
        if (n2 < n3) {
            return 9;
        }
        return 0;
    }

    public static String nameOf(int n) {
        switch (n) {
            case 0: {
                return "OK";
            }
            case 1: {
                return "NOT_RUNE_GLYPH";
            }
            case 2: {
                return "BATTLE_RUNNING";
            }
            case 3: {
                return "PROTECTED";
            }
            case 4: {
                return "BUSY";
            }
            case 5: {
                return "WINDOW_CLOSED";
            }
            case 6: {
                return "NOT_ELIGIBLE";
            }
            case 7: {
                return "OWN_SIDE";
            }
            case 8: {
                return "ALLIED_OWNER";
            }
            case 9: {
                return "NOT_ENOUGH_PLAYERS";
            }
            case 10: {
                return "UNAVAILABLE";
            }
        }
        return "UNKNOWN(" + n + ")";
    }
}

