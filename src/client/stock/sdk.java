// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class sdk
implements ndk {
    final /* synthetic */ Integer curr;
    final /* synthetic */ iwr curs;

    sdk(iwr iwr2, Integer n) {
        this.curs = iwr2;
        this.curr = n;
    }

    @Override
    public void observeEvent() {
        this.curs.curm = this.curr;
        this.curs.map();
    }
}

