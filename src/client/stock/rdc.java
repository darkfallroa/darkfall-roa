// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rdc
implements ndk {
    final /* synthetic */ rct clkx;
    final /* synthetic */ rcz clky;

    rdc(rcz rcz2, rct rct2) {
        this.clky = rcz2;
        this.clkx = rct2;
    }

    @Override
    public void observeEvent() {
        this.clky.clkr.mfz().clkq.amf(this.clkx.Active ? 2 : 1, this.clkx.ID);
    }
}

