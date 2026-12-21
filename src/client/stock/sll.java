// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class sll
implements ndk {
    final /* synthetic */ int cwwm;
    final /* synthetic */ sla cwwn;

    sll(sla sla2, int n) {
        this.cwwn = sla2;
        this.cwwm = n;
    }

    @Override
    public void observeEvent() {
        if (this.cwwn.cwus[this.cwwm] == 0 || this.cwwn.cwut[this.cwwm]) {
            return;
        }
        this.cwwn.frl(this.cwwn.cwus[this.cwwm]);
    }
}

