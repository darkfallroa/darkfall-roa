// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jhy
implements ndk {
    final /* synthetic */ jio cvgu;
    final /* synthetic */ jhv cvgv;

    jhy(jhv jhv2, jio jio2) {
        this.cvgv = jhv2;
        this.cvgu = jio2;
    }

    @Override
    public void observeEvent() {
        this.cvgu.aueo = !this.cvgu.aueo;
        this.cvgu.auep.setText(jhv.aaa(this.cvgu, this.cvgu.aqgg.size()));
        this.cvgv.nxk();
        this.cvgv.nxh();
    }
}

