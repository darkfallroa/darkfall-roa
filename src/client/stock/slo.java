// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class slo
implements ndk {
    final /* synthetic */ int cwws;
    final /* synthetic */ sla cwwt;

    slo(sla sla2, int n) {
        this.cwwt = sla2;
        this.cwws = n;
    }

    @Override
    public void observeEvent() {
        nhv.aav(3, "SFComponentJournalSlayerPanel", "View pressed on row " + this.cwws + " - task id " + this.cwwt.cwvm[this.cwws]);
        if (this.cwwt.cwvm[this.cwws] != 0) {
            this.cwwt.aaa(this.cwwt.cwvm[this.cwws], this.cwwt.cwvn[this.cwws], null);
        } else {
            this.cwwt.lyu().aad("slayer_status", null, "");
        }
    }
}

