// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ish
implements ndk {
    static final /* synthetic */ boolean aruj;
    final /* synthetic */ isg aruk;

    ish(isg isg2) {
        this.aruk = isg2;
    }

    @Override
    public final void observeEvent() {
        if (!aruj && !this.aruk.Initialized) {
            throw new AssertionError();
        }
        this.aruk.nkr();
    }

    static {
        aruj = !isg.class.desiredAssertionStatus();
    }
}

