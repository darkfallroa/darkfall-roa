// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.creature.monster.SFCollisionSchemeManagerMonster;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGameTime;

public class ctf
extends csp {
    protected bqp rfm = null;
    private final SFCollisionSchemeManagerMonster rfn;

    public ctf(ctl ctl2) {
        super(ctl2);
        this.rfn = new SFCollisionSchemeManagerMonster(ctl2);
    }

    public final SFCollisionSchemeManagerMonster hbx() {
        return this.rfn;
    }

    @Override
    public final void bil(int n) {
        switch (n) {
            case 1: {
                this.rcg = this.rfm;
                break;
            }
            default: {
                nhv.aav(5, "SFControllerManagerGroundedMonsterClient", "changeController() Invalid controllertype provided: " + n);
                return;
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.bij(this.rcd.hah().goy().gnk());
        super.doTick(sFGameTime);
        this.rfn.doTick(sFGameTime);
    }

    @Override
    public final void bij(int n) {
        if (!this.rcd.hal() || this.rfm == null) {
            return;
        }
        this.rfm.bwk(n == 3 || n == 4);
    }

    @Override
    public final void gsz() {
        if (((ctl)this.rcd).hal()) {
            this.rcg = this.rfm;
        }
    }

    @Override
    public final void aag(nip nip2) {
        gck gck2 = (gck)this.MessageDelegator.aap(20483, this.GUID, this.rcd.fpd());
        gck2.pql = nip2;
        this.MessageDelegator.abc(gck2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5123: {
                this.aaa((fhr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 5385: {
                this.rfn.aaa((msn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    protected final void gzx() {
        assert (this.rcf == null);
        assert (this.rfm == null);
        this.rfm = new bqp(this.rcd);
        this.rfm.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rfm);
        this.rcg = this.rfm;
        this.rfm.etd();
    }

    @Override
    protected final void gzy() {
        if (this.rfm.etm()) {
            this.rfm.ete();
        }
        this.MessageDelegator.aoi(this.rfm.getGUID());
    }

    private void aaa(fhr fhr2) {
        this.rfn.arl(fhr2.grs);
    }
}

