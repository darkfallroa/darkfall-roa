// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGameTime;

public class lzx
extends igu {
    protected fei ltP = null;
    private final kso azF;

    public lzx(aun aun2) {
        super(aun2);
        this.azF = new kso(aun2);
    }

    public final kso wH() {
        return this.azF;
    }

    @Override
    public final void xI(int n2) {
        switch (n2) {
            case 1: {
                this.iRX = this.ltP;
                break;
            }
            default: {
                dkh.c(5, "SFControllerManagerGroundedMonsterClient", "changeController() Invalid controllertype provided: " + n2);
                return;
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.azF.doTick(sFGameTime);
    }

    @Override
    public final void bIP() {
        if (((aun)this.aZn).eS()) {
            this.iRX = this.ltP;
        }
    }

    @Override
    public final void m(mq mq2) {
        exx exx2 = (exx)this.MessageDelegator.a(20483, this.GUID, this.aZn.atH());
        exx2.aQa = mq2;
        this.MessageDelegator.d(exx2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5123: {
                this.a((bpz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 5385: {
                this.azF.a((oc)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    protected final void bEB() {
        assert (this.iRW == null);
        assert (this.ltP == null);
        this.ltP = new fei(this.aZn);
        this.ltP.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.ltP);
        this.iRX = this.ltP;
        this.ltP.jL();
    }

    @Override
    protected final void bEC() {
        if (this.ltP.bKo()) {
            this.ltP.jM();
        }
        this.MessageDelegator.bv(this.ltP.getGUID());
    }

    private void a(bpz bpz2) {
        this.azF.HY(bpz2.cl);
    }
}

