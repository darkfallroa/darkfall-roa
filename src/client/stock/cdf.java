// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;
import spenefett.util.SFGUID;

public class cdf
extends cdd {
    private ccm ono = null;
    private ccm onp = null;
    private SFGUID onq = null;

    public cdf(cdl cdl2) {
        super(cdl2);
    }

    @Override
    public void cleanUp() {
        if (this.ono != null) {
            this.MessageDelegator.bel(this.ono.eer);
        }
        if (this.onp != null) {
            this.MessageDelegator.bel(this.onp.eer);
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.ono = new ccm();
        this.ono.ogl = SFSkillConstants$ProgressTypes.PROGRESS_INVENTORY_ATTACH;
        this.ono.eer = this.MessageDelegator.kbu();
        this.onp = new ccm();
        this.onp.ogl = SFSkillConstants$ProgressTypes.PROGRESS_INVENTORY_DETACH;
        this.onp.eer = this.MessageDelegator.kbu();
    }

    @Override
    protected void fnh() {
        double d;
        if (this.ono.ogm) {
            nhv.aav(5, "SFInventoryConstraintManagerClient", "handleAttachTimerStarted() AttachTimer progressbar is already started.");
            assert (false);
            return;
        }
        this.ono.gnu = d = this.MessageDelegator.fcs().TotalTime;
        this.ono.ogn = this.ong;
        this.ono.ogo = this.ong;
        this.aaa(this.ono);
        ((cdc)this.onf.fgb()).aam(1, this.onj.ahxo);
    }

    @Override
    protected void fni() {
        super.fni();
        if (this.ono.ogm) {
            this.aab(this.ono);
        }
    }

    @Override
    protected void fnj() {
        double d;
        if (this.onp.ogm) {
            nhv.aav(5, "SFInventoryConstraintManagerClient", "handleDetachTimerStarted() DetachTimer progressbar is already started.");
            assert (false);
            return;
        }
        this.onp.gnu = d = this.MessageDelegator.fcs().TotalTime;
        this.onp.ogn = this.onh;
        this.onp.ogo = this.onh;
        this.aaa(this.onp);
        if (this.onk != null) {
            ((cdc)this.onf.fgb()).aam(1, this.onk.ahxo);
        }
    }

    @Override
    protected void fnk() {
        super.fnk();
        if (this.onp.ogm) {
            this.aab(this.onp);
        }
    }

    @Override
    protected void fnl() {
        super.fnl();
        if (this.ono.ogm) {
            this.aab(this.ono);
        }
        if (this.onp.ogm) {
            this.aab(this.onp);
        }
    }

    private void aaa(ccm ccm2) {
        assert (ccm2 != null);
        assert (!ccm2.ogm);
        if (this.onq == null) {
            this.onq = ((css)this.onf.foq()).har().fwu();
        }
        esh esh2 = (esh)this.MessageDelegator.aap(12809, this.onf.getGUID(), this.onq);
        esh2.afxq = SFSkillConstants$ProgressTypes.getProgressTypeToMessage(ccm2.ogl);
        esh2.ili = ccm2.eer;
        esh2.afyd = false;
        esh2.gnu = ccm2.gnu;
        esh2.ogn = ccm2.ogn;
        esh2.ogo = ccm2.ogo;
        this.MessageDelegator.abc(esh2);
        ccm2.ogm = true;
    }

    private void aab(ccm ccm2) {
        assert (ccm2 != null);
        assert (ccm2.ogm);
        esh esh2 = (esh)this.MessageDelegator.aap(12809, this.onf.getGUID(), this.onq);
        esh2.afxq = SFSkillConstants$ProgressTypes.getProgressTypeToMessage(ccm2.ogl);
        esh2.ili = ccm2.eer;
        esh2.ogo = 0.0;
        this.MessageDelegator.abc(esh2);
        ccm2.ogm = false;
    }
}

