// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class fjc
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ eaf geH;

    fjc(eaf eaf2) {
        this.geH = eaf2;
    }

    public void a(fwv fwv2) {
        if (!s && !eaf.a(this.geH)) {
            throw new AssertionError();
        }
        this.geH.baK = fwv2.egg;
        eaf.a(this.geH, fwv2.gXj);
        eaf.b(this.geH);
    }

    static {
        s = !eaf.class.desiredAssertionStatus();
    }
}

