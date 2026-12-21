// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kto
implements nds {
    final /* synthetic */ krv badh;
    final /* synthetic */ String badi;
    final /* synthetic */ ktn badj;

    kto(ktn ktn2, krv krv2, String string) {
        this.badj = ktn2;
        this.badh = krv2;
        this.badi = string;
    }

    @Override
    public void cwl(int n) {
        if (this.badj.badg.azuh == null) {
            return;
        }
        if (this.badj.badg.azuh.okr()) {
            return;
        }
        this.badj.badg.azuh.bcj(this.badi);
        this.badj.badg.azuh.okx();
    }
}

