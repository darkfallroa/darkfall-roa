// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class aap {
    public final int acy;
    public final int acz;
    public final int ada;
    static final /* synthetic */ boolean adb;

    public aap(int n, int n2, int n3) {
        if (!adb && n == 0) {
            throw new AssertionError();
        }
        if (!adb && n2 == 0) {
            throw new AssertionError();
        }
        this.ada = n;
        this.acy = n2;
        this.acz = n3;
    }

    public aap(int n, int n2) {
        if (!adb && n == 0) {
            throw new AssertionError();
        }
        if (!adb && n2 == 0) {
            throw new AssertionError();
        }
        this.ada = n;
        this.acy = n2;
        this.acz = 1;
    }

    static {
        adb = !aad.class.desiredAssertionStatus();
    }
}

