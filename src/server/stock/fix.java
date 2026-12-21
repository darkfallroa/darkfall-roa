// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class fix
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ eaf geH;

    fix(eaf eaf2) {
        this.geH = eaf2;
    }

    @Override
    public final void w() {
        if (!s && !eaf.a(this.geH)) {
            throw new AssertionError();
        }
        eaf.a(this.geH, true);
        eaf.b(this.geH);
    }

    static {
        s = !eaf.class.desiredAssertionStatus();
    }
}

