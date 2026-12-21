// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class igu
implements ndk {
    final /* synthetic */ igr aqfa;

    igu(igr igr2) {
        this.aqfa = igr2;
    }

    @Override
    public void observeEvent() {
        if (this.aqfa.aqet == null) {
            return;
        }
        kup kup2 = (kup)this.aqfa.aqet.pcu();
        this.aqfa.aqet = null;
        if (kup2.poq() == igr.aqed && this.aqfa.aqeu >= 0) {
            this.aqfa.aqef.mfz().aad("portal_destroy " + this.aqfa.aqeu, null, "");
            this.aqfa.aqeu = -1;
            this.aqfa.mxv();
        }
    }
}

