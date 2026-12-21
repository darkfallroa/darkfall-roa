// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionConstants$BankTypes;
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class dft
extends dfs
implements cgj {
    private cxe vpv = null;

    public dft(int n) {
        super(n, false);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.vpv != null && this.vpv.ffv()) {
            this.vpv.axw(this.GUID);
            this.Active = false;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4865: {
                this.aaa((gjz)sFMessageBase);
                break;
            }
            case 4878: {
                this.aab((gko)sFMessageBase);
                break;
            }
            case 4879: {
                this.aaa((gkp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void bag(SFGUID sFGUID) {
        assert (this.odh.equals(sFGUID));
        this.vpv = (cxe)this.bap(sFGUID);
        this.Active = true;
    }

    private void aaa(gjz gjz2) {
        assert (this.vsf == SFSessionHandler$States.NO_SESSION);
        this.vpt = SFSessionConstants$BankTypes.getBankType(gjz2.ajgc);
        if (this.vpt == null) {
            nhv.aav(5, "SFBankSessionHandlerClient", "handleSessionBeginBankMessage() BankTypeOrdinal is invalid.");
            return;
        }
        if (gjz2.odh == null) {
            nhv.aav(5, "SFBankSessionHandlerClient", "handleSessionBeginBankMessage() BankGUID is null.");
            return;
        }
        if (gjz2.vpu == null) {
            nhv.aav(5, "SFBankSessionHandlerClient", "handleSessionBeginBankMessage() BankPosition is null.");
            return;
        }
        this.vsf = SFSessionHandler$States.SESSION_STARTED;
        this.odh = net.acu(gjz2.odh, this.GUID.getNodeID());
        this.vpu = gjz2.vpu;
        this.baq(this.odh);
        fzn fzn2 = new fzn();
        fzn2.aal(this.GUID);
        fzn2.bfa(net.bpct);
        fzn2.aipx = this.iko();
        this.MessageDelegator.abd(fzn2);
    }

    private void aab(gko gko2) {
        assert (this.vsf != SFSessionHandler$States.NO_SESSION);
        SFGUID sFGUID = this.iko();
        if (!gko2.aej().equalsObjectSpace(sFGUID)) {
            nhv.aav(5, "SFBankSessionHandlerClient", "handleSessionEndMessage() Message received from unknown object.");
            nhv.aav(5, "SFBankSessionHandlerClient", "handleSessionEndMessage() FromGUID=" + String.valueOf(gko2.aej()) + " ServerSessionHandlerGUID=" + String.valueOf(sFGUID));
            return;
        }
        this.vsf = SFSessionHandler$States.SESSION_STOPPED;
        if (this.vpv != null) {
            gko2.aal(this.GUID);
            gko2.bfa(this.odh);
            this.MessageDelegator.abd(gko2);
        }
        this.vpt = null;
        this.odh = null;
        this.vpu = null;
        this.ikp();
    }

    private void aaa(gkp gkp2) {
        if (this.vsf == SFSessionHandler$States.SESSION_STOPPED) {
            nhv.aav(5, "SFBankSessionHandlerClient", "handleSessionEndRequest() Bank session is already stopped.");
            return;
        }
        if (!gkp2.aej().equals(this.odh)) {
            nhv.aav(5, "SFBankSessionHandlerClient", "handleSessionEndRequest() Message received from unknown object.");
            nhv.aav(5, "SFBankSessionHandlerClient", "handleSessionEndRequest() FromGUID=" + String.valueOf(gkp2.aej()) + " BankGUID=" + String.valueOf(this.odh));
            return;
        }
        this.vsf = SFSessionHandler$States.AWAITING_END_RESPONSE;
        gkp2.aal(this.GUID);
        gkp2.bfa(this.iko());
        this.MessageDelegator.abd(gkp2);
        gko gko2 = (gko)this.MessageDelegator.aap(4878, this.GUID, this.odh);
        this.MessageDelegator.abd(gko2);
        this.vpv = null;
    }
}

