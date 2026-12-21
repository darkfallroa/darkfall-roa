// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class sba
implements ndk {
    static final /* synthetic */ boolean ctwu;
    final /* synthetic */ isg ctwv;

    sba(isg isg2) {
        this.ctwv = isg2;
    }

    @Override
    public final void observeEvent() {
        if (!ctwu && !this.ctwv.Initialized) {
            throw new AssertionError();
        }
        this.ctwv.nkq();
    }

    static {
        ctwu = !isg.class.desiredAssertionStatus();
    }
}

