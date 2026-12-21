// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class sfm {
    private sfm() {
    }

    public static int acp(int n, int n2, int n3) {
        int n4 = Math.min(n - n3 / 2, n2 - n3 + 1);
        return Math.max(1, n4);
    }

    public static int acq(int n, int n2, int n3) {
        return Math.min(n2, sfm.acp(n, n2, n3) + n3 - 1);
    }
}

