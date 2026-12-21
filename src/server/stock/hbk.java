// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hbk
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ kwk hQY;

    hbk(kwk kwk2) {
        this.hQY = kwk2;
    }

    public void a(kur kur2) {
        if (!s && kur2.kLg == null) {
            throw new AssertionError();
        }
        kwk.a(this.hQY, kur2.kLg);
        kwk.f(this.hQY).aKM();
    }

    static {
        s = !kwk.class.desiredAssertionStatus();
    }
}

