// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rhf {
    private rhf() {
    }

    public static int aaa(boolean bl, boolean bl2, int n, int n2, boolean bl3, boolean bl4, boolean bl5, long l, boolean bl6, boolean bl7) {
        if (!bl) {
            return 1;
        }
        if (!bl2 || n < 0) {
            return 2;
        }
        if (!bl3 || n2 < 0) {
            return 3;
        }
        if (n2 == n) {
            return 4;
        }
        if (!bl4) {
            return 5;
        }
        if (!bl5) {
            return 6;
        }
        if (l > 0L) {
            return 7;
        }
        if (bl6) {
            return 8;
        }
        if (bl7) {
            return 12;
        }
        return 0;
    }
}

