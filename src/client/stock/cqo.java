// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class cqo {
    private final SFPhysicalObject qtp;
    private boolean qtq = true;
    private SFGUID qtr = null;

    public cqo(SFPhysicalObject sFPhysicalObject) {
        assert (sFPhysicalObject != null);
        this.qtp = sFPhysicalObject;
    }

    public void cleanUp() {
        this.gvf();
    }

    public void aal(afm afm2) {
        if (afm2.getType() != 1280) {
            return;
        }
        afs afs2 = (afs)afm2;
        this.setActive(afs2.aoa());
    }

    private void setActive(boolean bl) {
        if (bl) {
            if (!this.qtq) {
                this.gvd();
            }
            this.gvf();
        }
        if (!bl) {
            if (this.qtq) {
                this.gvc();
            }
            this.gve();
        }
        this.qtq = bl;
    }

    private SFGUID aaa(int n, SFVector3 sFVector3, SFGUID sFGUID) {
        SFGUID sFGUID2 = this.qtp.getMessageDelegator().azx(net.bowk);
        gsk gsk2 = (gsk)this.qtp.getMessageDelegator().aap(13057, this.qtp.getGUID(), net.bpfw);
        gsk2.setSpecialEffectType(n);
        gsk2.setStartTime(0.0);
        gsk2.adm(sFVector3);
        gsk2.setTargetObjectGUID(sFGUID);
        gsk2.aix(sFGUID2);
        gsk2.ays(true);
        gsk2.abu(0.0f);
        this.qtp.getMessageDelegator().abd(gsk2);
        return sFGUID2;
    }

    private void gvc() {
        if (this.qtp.gdz() == null) {
            return;
        }
        this.aaa(SFSpecialEffectConstants.yfj, this.qtp.gdz().gav(), this.qtp.gdz().getGUID());
    }

    private void gvd() {
        if (this.qtp.gdz() == null) {
            return;
        }
        this.aaa(SFSpecialEffectConstants.yfk, this.qtp.gdz().gav(), this.qtp.gdz().getGUID());
    }

    private void gve() {
        if (this.qtr != null) {
            return;
        }
        if (this.qtp.gdz() == null) {
            return;
        }
        this.qtr = this.aaa(SFSpecialEffectConstants.yfl, this.qtp.gdz().gav(), this.qtp.gdz().getGUID());
    }

    private void gvf() {
        if (this.qtr == null) {
            return;
        }
        gsm gsm2 = (gsm)this.qtp.getMessageDelegator().aap(13058, this.qtp.getGUID(), net.bpfw);
        gsm2.ajtn = 1;
        gsm2.hjp = this.qtr;
        this.qtp.getMessageDelegator().abd(gsm2);
        this.qtr = null;
    }
}

