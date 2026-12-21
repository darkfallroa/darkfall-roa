// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class qsh
implements qsf {
    final /* synthetic */ qsg chkm;

    qsh(qsg qsg2) {
        this.chkm = qsg2;
    }

    @Override
    public void cdy(String string) {
        this.chkm.chkd.mfz().aad("gm_teleport_to_player \"" + string + "\"", null, "");
    }

    @Override
    public void cdz(String string) {
        this.chkm.chkd.mfz().aad("gm_recall_of_player \"" + string + "\"", null, "");
    }
}

