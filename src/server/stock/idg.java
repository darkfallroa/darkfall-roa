// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class idg
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bji iKR;

    idg(bji bji2) {
        this.iKR = bji2;
    }

    public void a(idy idy2) {
        if (!s && !bji.a(this.iKR)) {
            throw new AssertionError();
        }
        if (bji.c(this.iKR) != null) {
            bji.c(this.iKR).l(idy2.iMc);
        }
    }

    static {
        s = !bji.class.desiredAssertionStatus();
    }
}

