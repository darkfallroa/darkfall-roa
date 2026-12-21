// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jic
implements ndk {
    final /* synthetic */ jhv aucp;

    jic(jhv jhv2) {
        this.aucp = jhv2;
    }

    @Override
    public void observeEvent() {
        if (this.aucp.aubs == null) {
            return;
        }
        kup kup2 = (kup)this.aucp.aubs.pcu();
        kuw kuw2 = kup2.poq();
        this.aucp.aubs = null;
        if (kuw2 == jhv.aubq) {
            this.aucp.adz(null);
        }
    }
}

