// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionConstants$BankTypes;
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class kvg
extends bje
implements lct {
    private glc kLp = null;

    public kvg(int n2) {
        super(n2, false);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.kLp != null && this.kLp.aOg()) {
            this.kLp.hT(this.GUID);
            this.Active = false;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4865: {
                this.a((cmx)sFMessageBase);
                break;
            }
            case 4878: {
                this.b((ixw)sFMessageBase);
                break;
            }
            case 4879: {
                this.a((ady)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void dX(SFGUID sFGUID) {
        assert (this.aNR.equals(sFGUID));
        this.kLp = (glc)this.br(sFGUID);
        this.Active = true;
    }

    private void a(cmx cmx2) {
        assert (this.dwf == SFSessionHandler$States.NO_SESSION);
        this.cvi = SFSessionConstants$BankTypes.getBankType(cmx2.dNs);
        if (this.cvi == null) {
            dkh.c(5, "SFBankSessionHandlerClient", "handleSessionBeginBankMessage() BankTypeOrdinal is invalid.");
            return;
        }
        if (cmx2.aNR == null) {
            dkh.c(5, "SFBankSessionHandlerClient", "handleSessionBeginBankMessage() BankGUID is null.");
            return;
        }
        if (cmx2.cvj == null) {
            dkh.c(5, "SFBankSessionHandlerClient", "handleSessionBeginBankMessage() BankPosition is null.");
            return;
        }
        this.dwf = SFSessionHandler$States.SESSION_STARTED;
        this.aNR = bvd.i(cmx2.aNR, this.GUID.getNodeID());
        this.cvj = cmx2.cvj;
        this.dY(this.aNR);
    }

    private void b(ixw ixw2) {
        assert (this.dwf != SFSessionHandler$States.NO_SESSION);
        SFGUID sFGUID = this.abb();
        if (!ixw2.cC().equalsObjectSpace(sFGUID)) {
            dkh.c(5, "SFBankSessionHandlerClient", "handleSessionEndMessage() Message received from unknown object.");
            dkh.c(5, "SFBankSessionHandlerClient", "handleSessionEndMessage() FromGUID=" + ixw2.cC() + " ServerSessionHandlerGUID=" + sFGUID);
            return;
        }
        this.dwf = SFSessionHandler$States.SESSION_STOPPED;
        if (this.kLp != null) {
            ixw2.l(this.GUID);
            ixw2.hD(this.aNR);
            this.MessageDelegator.w(ixw2);
        }
        this.cvi = null;
        this.aNR = null;
        this.cvj = null;
        this.abc();
    }

    private void a(ady ady2) {
        if (this.dwf == SFSessionHandler$States.SESSION_STOPPED) {
            dkh.c(5, "SFBankSessionHandlerClient", "handleSessionEndRequest() Bank session is already stopped.");
            return;
        }
        if (!ady2.cC().equals(this.aNR)) {
            dkh.c(5, "SFBankSessionHandlerClient", "handleSessionEndRequest() Message received from unknown object.");
            dkh.c(5, "SFBankSessionHandlerClient", "handleSessionEndRequest() FromGUID=" + ady2.cC() + " BankGUID=" + this.aNR);
            return;
        }
        this.dwf = SFSessionHandler$States.AWAITING_END_RESPONSE;
        ady2.l(this.GUID);
        ady2.hD(this.abb());
        this.MessageDelegator.w(ady2);
        ixw ixw2 = (ixw)this.MessageDelegator.a(4878, this.GUID, this.aNR);
        this.MessageDelegator.w(ixw2);
        this.kLp = null;
    }
}

