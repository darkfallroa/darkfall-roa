// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class scn
implements ndk {
    final /* synthetic */ boolean cukh;
    final /* synthetic */ String cuki;
    final /* synthetic */ scg cukj;

    scn(scg scg2, boolean bl, String string) {
        this.cukj = scg2;
        this.cukh = bl;
        this.cuki = string;
    }

    @Override
    public final void observeEvent() {
        this.cukj.abe(this.cukh ? 2 : 1, this.cuki, "");
    }
}

