// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iho
implements ndk {
    final /* synthetic */ ihl aqhm;

    iho(ihl ihl2) {
        this.aqhm = ihl2;
    }

    @Override
    public final void observeEvent() {
        kup kup2 = (kup)this.aqhm.aqet.pcu();
        this.aqhm.aqet = null;
        kuw kuw2 = kup2.poq();
        if (kuw2 == ihl.aqgx) {
            this.aqhm.abi(this.aqhm.aqhf.barz.mvl(), "report");
        }
    }
}

