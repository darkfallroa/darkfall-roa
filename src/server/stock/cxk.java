// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;
import spenefett.util.SFGUID;

public class cxk
extends cyg {
    private edq ega = null;
    private edq egb = null;
    private SFGUID dek = null;

    public cxk(exn exn2) {
        super(exn2);
    }

    @Override
    public void cleanUp() {
        if (this.ega != null) {
            this.MessageDelegator.gA(this.ega.bT);
        }
        if (this.egb != null) {
            this.MessageDelegator.gA(this.egb.bT);
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.ega = new edq();
        this.ega.dWn = SFSkillConstants$ProgressTypes.PROGRESS_INVENTORY_ATTACH;
        this.ega.bT = this.MessageDelegator.DT();
        this.egb = new edq();
        this.egb.dWn = SFSkillConstants$ProgressTypes.PROGRESS_INVENTORY_DETACH;
        this.egb.bT = this.MessageDelegator.DT();
    }

    @Override
    protected void alu() {
        double d2;
        if (this.ega.dWo) {
            dkh.c(5, "SFInventoryConstraintManagerClient", "handleAttachTimerStarted() AttachTimer progressbar is already started.");
            assert (false);
            return;
        }
        this.ega.anS = d2 = this.MessageDelegator.yx().TotalTime;
        this.ega.btc = this.egJ;
        this.ega.btd = this.egJ;
        this.a(this.ega);
        ((fxn)this.egI.rK()).j(1, this.egL.dZg);
    }

    @Override
    protected void alv() {
        super.alv();
        if (this.ega.dWo) {
            this.b(this.ega);
        }
    }

    @Override
    protected void alw() {
        double d2;
        if (this.egb.dWo) {
            dkh.c(5, "SFInventoryConstraintManagerClient", "handleDetachTimerStarted() DetachTimer progressbar is already started.");
            assert (false);
            return;
        }
        this.egb.anS = d2 = this.MessageDelegator.yx().TotalTime;
        this.egb.btc = this.egK;
        this.egb.btd = this.egK;
        this.a(this.egb);
        ((fxn)this.egI.rK()).j(1, this.egM.dZg);
    }

    @Override
    protected void alx() {
        super.alx();
        if (this.egb.dWo) {
            this.b(this.egb);
        }
    }

    @Override
    protected void aly() {
        super.aly();
        if (this.ega.dWo) {
            this.b(this.ega);
        }
        if (this.egb.dWo) {
            this.b(this.egb);
        }
    }

    private void a(edq edq2) {
        assert (edq2 != null);
        assert (!edq2.dWo);
        if (this.dek == null) {
            this.dek = ((drx)this.egI.aKg()).aqJ().YB();
        }
        bas bas2 = (bas)this.MessageDelegator.a(12808, this.egI.getGUID(), this.dek);
        bas2.bta = SFSkillConstants$ProgressTypes.getProgressTypeToMessage(edq2.dWn);
        bas2.Mb = edq2.bT;
        bas2.btb = false;
        bas2.anS = edq2.anS;
        bas2.btc = edq2.btc;
        bas2.btd = edq2.btd;
        this.MessageDelegator.d(bas2);
        edq2.dWo = true;
    }

    private void b(edq edq2) {
        assert (edq2 != null);
        assert (edq2.dWo);
        bas bas2 = (bas)this.MessageDelegator.a(12808, this.egI.getGUID(), this.dek);
        bas2.bta = SFSkillConstants$ProgressTypes.getProgressTypeToMessage(edq2.dWn);
        bas2.Mb = edq2.bT;
        bas2.btd = 0.0;
        this.MessageDelegator.d(bas2);
        edq2.dWo = false;
    }
}

