// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;
import spenefett.gamelogic.framework.webgate.external.SFWebGateExternalRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class ehd
extends egx {
    private String duf;
    private String accr;
    private final eby accs;

    public ehd(ehb ehb2, eby eby2) {
        super(ehb2);
        this.accs = eby2;
        this.abky = false;
    }

    @Override
    public void eck() {
        String string = this.knq().kkz();
        boolean bl = this.accs.atv(string);
        if (!bl) {
            nhv.aav(5, "SFDarkfallCharacterPageHarvester", "handleRequest() IP " + string + " Has Been Banned For Now.");
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TEMPORARY_BAN, new String[0]));
            this.kjz();
            return;
        }
        this.duf = this.knq().azv();
        if (this.duf == null || this.duf.trim().equals("")) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        boolean bl2 = this.accs.atw(this.duf);
        if (!bl2) {
            nhv.aav(5, "SFDarkfallCharacterPageHarvester", "handleRequest() UserName " + this.duf + " Has Been Banned For Now.");
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TEMPORARY_BAN, new String[0]));
            this.kjz();
            return;
        }
        if (ebr.atn(this.duf) != null) {
            ebr.atp(this.duf);
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        String string2 = "SELECT User.AccountID FROM  User WHERE User.login='" + this.duf + "' AND  (User.Status & 1) = 1 ";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Accounts");
        mam2.blh(string2);
        this.MessageDelegator.aab(mam2);
    }

    private void abt(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        nop[] nopArray = noo2.sql();
        if (nopArray.length == 0) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCOUNT_DOES_NOT_MATCH_TO_ANY_CHARACTERS, new String[0]));
            this.kjz();
            return;
        }
        this.accr = ebr.ato(this.duf);
        if (this.accr == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        this.kka().aaa(String.valueOf(SFWebGateExternalRequest.Characters.ordinal()), SFWebGateRequestOwner.EXTERNAL_BROWSER.Value, this.kkb(), this.kkc(), null);
        this.kka().aac(this.accr, "RCK", true);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.abt((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void kiy() {
        this.duf = null;
        this.accr = null;
        ebs.atq(this.knq().kkz());
        this.MessageDelegator.aoi(this.getGUID());
    }
}

