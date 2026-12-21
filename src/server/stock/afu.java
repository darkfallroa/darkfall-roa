// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class afu
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bll apZ;

    afu(bll bll2) {
        this.apZ = bll2;
    }

    @Override
    public final void w() {
        if (!s && !bll.a(this.apZ)) {
            throw new AssertionError();
        }
        this.apZ.cDo.refresh();
    }

    static {
        s = !gto.class.desiredAssertionStatus();
    }
}

