// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

class rks
implements rkv {
    final /* synthetic */ cll cnnb;

    rks(cll cll2) {
        this.cnnb = cll2;
    }

    @Override
    public void aaq(SFGUID sFGUID, SFVector3 sFVector3) {
        enm enm2 = (enm)cll.aaa(this.cnnb).aap(22785, this.cnnb.getGUID(), sFGUID);
        enm2.Position = new SFVector3(sFVector3);
        enm2.gnq = "r_Marker My Mount";
        enm2.ResourceType = SFResourceConstants.coog;
        enm2.gnr = false;
        cll.aab(this.cnnb).abd(enm2);
    }

    @Override
    public void ado(SFGUID sFGUID, int n) {
        enn enn2 = (enn)cll.aac(this.cnnb).aap(22787, this.cnnb.getGUID(), sFGUID);
        enn2.afrj = true;
        enn2.nhn = n;
        cll.aad(this.cnnb).abd(enn2);
    }

    @Override
    public void adp(SFGUID sFGUID, int n) {
        enq enq2 = (enq)cll.aae(this.cnnb).aap(22786, this.cnnb.getGUID(), sFGUID);
        enq2.afrk = n;
        cll.aaf(this.cnnb).abd(enq2);
    }
}

