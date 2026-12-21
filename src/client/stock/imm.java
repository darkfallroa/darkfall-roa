// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class imm
implements ndk {
    static final /* synthetic */ boolean aqzb;
    final /* synthetic */ iml aqzc;

    imm(iml iml2) {
        this.aqzc = iml2;
    }

    @Override
    public final void observeEvent() {
        if (!aqzb && !this.aqzc.Initialized) {
            throw new AssertionError();
        }
        hsf hsf2 = this.aqzc.ncx();
        if (hsf2 == null) {
            return;
        }
        this.aqzc.aai(hsf2);
    }

    static {
        aqzb = !iml.class.desiredAssertionStatus();
    }
}

