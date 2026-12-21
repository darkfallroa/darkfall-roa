// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;
import spenefett.gamelogic.framework.webgate.external.SFWebGateExternalRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class gbh
extends lec {
    private String ehR;
    private String hcH;
    private final jbz RL;

    public gbh(jci jci2, jbz jbz2) {
        super(jci2);
        this.RL = jbz2;
        this.bbc = false;
    }

    @Override
    public void b() {
        String string = this.cbT().bpk();
        boolean bl2 = this.RL.pe(string);
        if (!bl2) {
            dkh.c(5, "SFDarkfallCharacterPageHarvester", "handleRequest() IP " + string + " Has Been Banned For Now.");
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TEMPORARY_BAN, new String[0]));
            this.Dt();
            return;
        }
        this.ehR = this.cbT().getUserName();
        if (this.ehR == null || this.ehR.trim().equals("")) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        boolean bl3 = this.RL.pf(this.ehR);
        if (!bl3) {
            dkh.c(5, "SFDarkfallCharacterPageHarvester", "handleRequest() UserName " + this.ehR + " Has Been Banned For Now.");
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TEMPORARY_BAN, new String[0]));
            this.Dt();
            return;
        }
        if (hdg.lx(this.ehR) != null) {
            hdg.lz(this.ehR);
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        String string2 = "SELECT User.AccountID FROM  User WHERE User.login='" + this.ehR + "'" + " AND  (" + "User" + ".Status & 1) = 1 ";
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Accounts");
        bck2.dx(string2);
        this.MessageDelegator.b(bck2);
    }

    private void n(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        hiu[] hiuArray = hsy2.bxb();
        if (hiuArray.length == 0) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCOUNT_DOES_NOT_MATCH_TO_ANY_CHARACTERS, new String[0]));
            this.Dt();
            return;
        }
        this.hcH = hdg.ly(this.ehR);
        if (this.hcH == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        this.Dv().a(String.valueOf(SFWebGateExternalRequest.Characters.ordinal()), SFWebGateRequestOwner.EXTERNAL_BROWSER.Value, this.Dw(), this.Dx(), null);
        this.Dv().b(this.hcH, "RCK", true);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.n((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void e() {
        this.ehR = null;
        this.hcH = null;
        fin.iV(this.cbT().bpk());
        this.MessageDelegator.bv(this.getGUID());
    }
}

