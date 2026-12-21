// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class rza
implements ndk {
    final /* synthetic */ ryw ctix;

    rza(ryw ryw2) {
        this.ctix = ryw2;
    }

    @Override
    public void observeEvent() {
        if (!this.ctix.cnfx && this.ctix.ctin == null) {
            return;
        }
        this.ctix.cnfx = false;
        this.ctix.ctin = null;
        this.ctix.abq(nfb.cyiz.fjh(), true);
        this.ctix.imx();
    }
}

