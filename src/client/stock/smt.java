// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class smt {
    private static final long cyki = 120000000L;
    private static volatile boolean cykj;
    private static volatile boolean cykk;
    private static volatile boolean adc;
    private static volatile boolean cykl;
    private static volatile long cykm;
    private static volatile long cykn;

    private smt() {
    }

    public static void cax(boolean bl) {
        if (cykj) {
            return;
        }
        long l = System.nanoTime();
        if (!bl) {
            cykm = l;
            cykl = true;
        } else if (!smt.isHeld()) {
            cykn = l;
        }
        adc = bl;
    }

    public static void cay(boolean bl) {
        cykj = true;
        if (bl && !cykk) {
            cykn = System.nanoTime();
        }
        cykk = bl;
    }

    public static void yry() {
        cykk = false;
    }

    public static double yrz() {
        return smt.isHeld() ? (double)(System.nanoTime() - cykn) / 1.0E9 : 0.0;
    }

    public static boolean isHeld() {
        if (cykj) {
            return cykk;
        }
        return adc || cykl && System.nanoTime() - cykm < 120000000L;
    }
}

