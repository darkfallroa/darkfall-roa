// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qtp
implements ndk {
    final /* synthetic */ qto cioa;

    qtp(qto qto2) {
        this.cioa = qto2;
    }

    @Override
    public void observeEvent() {
        if (this.cioa.cmbw == null) {
            return;
        }
        kup kup2 = (kup)this.cioa.cmbw.pcu();
        if (kup2 != null && kup2.poq() == qto.cmbx) {
            this.cioa.bvv(true);
        }
    }
}

