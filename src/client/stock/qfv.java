// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qfv
implements ndk {
    final /* synthetic */ qfs cemf;

    qfv(qfs qfs2) {
        this.cemf = qfs2;
    }

    @Override
    public void observeEvent() {
        String string = this.cemf.celi.pvj().mvl();
        String string2 = this.cemf.celj.pvj().mvl();
        if (string == null || string.trim().length() == 0) {
            this.cemf.bdd(nfb.cetu.fjh());
            return;
        }
        this.cemf.celc.aaz(this.cemf.celo, string, string2);
    }
}

