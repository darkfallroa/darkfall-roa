// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class sma
implements ndk {
    final /* synthetic */ slz cxba;

    sma(slz slz2) {
        this.cxba = slz2;
    }

    @Override
    public void observeEvent() {
        this.cxba.tick();
    }
}

