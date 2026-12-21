// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class slb
implements ndk {
    final /* synthetic */ sla cwwc;

    slb(sla sla2) {
        this.cwwc = sla2;
    }

    @Override
    public void observeEvent() {
        kdw kdw2 = this.cwwc.cwuy;
        int n = this.cwwc.cwuz;
        this.cwwc.cwuy = null;
        this.cwwc.cwuz = 0;
        if (kdw2 == null || n == 0) {
            return;
        }
        kup kup2 = (kup)kdw2.pcu();
        if (kup2 != null && kup2.poq() == sla.cwuw) {
            this.cwwc.lyu().aad("slayer_abandon " + n, null, "");
        }
    }
}

