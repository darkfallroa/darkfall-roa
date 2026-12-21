// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ihh
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    ihh(amh amh2) {
        this.fzL = amh2;
    }

    @Override
    public final void w() {
        if (!s && !amh.g(this.fzL)) {
            throw new AssertionError();
        }
        hip.icW = this.fzL.aHE.ceB().getValue();
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

