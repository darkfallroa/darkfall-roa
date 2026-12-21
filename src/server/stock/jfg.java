// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jfg
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ djg jxM;

    jfg(djg djg2) {
        this.jxM = djg2;
    }

    @Override
    public final void w() {
        if (!s && !djg.a(this.jxM)) {
            throw new AssertionError();
        }
        djg.b(this.jxM);
    }

    static {
        s = !djg.class.desiredAssertionStatus();
    }
}

