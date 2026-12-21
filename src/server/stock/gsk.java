// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class gsk
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bjy hCF;

    gsk(bjy bjy2) {
        this.hCF = bjy2;
    }

    @Override
    public final void w() {
        if (!s && !bjy.a(this.hCF)) {
            throw new AssertionError();
        }
        boolean bl2 = this.hCF.isFocusOwner();
        if (bl2) {
            bjy.c(this.hCF).aGt();
        }
    }

    static {
        s = !bjy.class.desiredAssertionStatus();
    }
}

