// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jhc
implements ndk {
    final /* synthetic */ jhb atws;

    jhc(jhb jhb2) {
        this.atws = jhb2;
    }

    @Override
    public void observeEvent() {
        kup kup2 = (kup)this.atws.atsq.pcu();
        kuw kuw2 = kup2.poq();
        if (kuw2 == jhb.atvl) {
            this.atws.nwi();
            this.atws.atmc.observeEvent();
        }
    }
}

