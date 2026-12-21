// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class sln
implements ndk {
    final /* synthetic */ int cwwq;
    final /* synthetic */ sla cwwr;

    sln(sla sla2, int n) {
        this.cwwr = sla2;
        this.cwwq = n;
    }

    @Override
    public void observeEvent() {
        if (this.cwwr.cwus[this.cwwq] != 0) {
            this.cwwr.frj(this.cwwr.cwus[this.cwwq]);
        }
    }
}

