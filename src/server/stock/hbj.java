// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hbj
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ kwk hQY;

    hbj(kwk kwk2) {
        this.hQY = kwk2;
    }

    public void c(cqa cqa2) {
        if (!s && cqa2.aGI != 1 && cqa2.aGI != 2) {
            throw new AssertionError();
        }
        kwk.a(this.hQY, cqa2.cC(), cqa2.dF);
    }

    static {
        s = !kwk.class.desiredAssertionStatus();
    }
}

