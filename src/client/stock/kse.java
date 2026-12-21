// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kse
implements nds {
    final /* synthetic */ int azzb;
    final /* synthetic */ krv azzc;

    kse(krv krv2, int n) {
        this.azzc = krv2;
        this.azzb = n;
    }

    @Override
    public void cwl(int n) {
        if (this.azzc.azuh != null && this.azzc.azuh.okr()) {
            return;
        }
        this.azzc.dha(this.azzb);
    }
}

