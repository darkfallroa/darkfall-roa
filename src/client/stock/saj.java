// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class saj
implements ndk {
    final /* synthetic */ huc cttb;
    final /* synthetic */ lez cttc;

    saj(irh irh2, huc huc2, lez lez2) {
        this.cttb = huc2;
        this.cttc = lez2;
    }

    @Override
    public final void observeEvent() {
        boolean bl = !ruj.flg(this.cttb.aonl);
        ruj.ada(this.cttb.aonl, bl);
        this.cttc.bgn(!bl);
    }
}

