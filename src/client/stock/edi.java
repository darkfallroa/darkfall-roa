// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class edi
extends eca {
    private boolean absy = false;
    private int[] qxs = null;
    private boolean llb = false;
    private boolean llc = false;

    public edi(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        SFGUID sFGUID = this.kly().auz();
        SFGUID sFGUID2 = this.klx().abny;
        if (sFGUID == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (sFGUID2 == null || !sFGUID2.equals(sFGUID)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.kjd();
    }

    private void kjd() {
        if (!SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz).canChangeConfiguration()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kjz();
            return;
        }
        this.absy = this.kly().kmr();
        String string = this.absy ? String.valueOf(1) : String.valueOf(2);
        Object object = this.kly().kms();
        Object object2 = this.kly().kmu();
        if (object == null || object2 == null || ((String)object).trim().equals("''") || ((String)object2).trim().equals("''")) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        this.qxs = this.kly().kmt();
        if (this.kly().kmv() != null && this.kly().kmv().length > 0) {
            if (this.kly().kmv().length > 1) {
                this.llc = true;
                this.llb = true;
            } else {
                int n = this.kly().kmv()[0];
                this.llb = SFDarkfallConstants.aan(n);
                this.llc = !SFDarkfallConstants.aan(n);
            }
        } else {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        object = "'" + (String)object + "'";
        object2 = "'" + (String)object2 + "'";
        String string2 = "Update clan_info Set AcceptMembers=" + string + ",AllowedAlignments=" + (String)object2 + ",AllowedRaces=" + (String)object + " Where WorldID=" + SFDarkfallConfig.abkx + " And GameID=" + SFDarkfallConfig.abkw + " And ClanGUID=" + this.klx().abny.getGUID();
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string2);
        this.MessageDelegator.aab(mam2);
    }

    private void aax(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        int n = man2.qrc().lrj();
        if (n == 0) {
            ezm ezm2 = (ezm)this.MessageDelegator.aap(13915, this.getGUID(), this.klx().abny);
            ezm2.aboj = this.absy;
            ezm2.qxs = this.qxs;
            ezm2.llb = this.llb;
            ezm2.llc = this.llc;
            ezm2.agms = this.klx().abob.kle();
            this.MessageDelegator.abd(ezm2);
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CHANGES_SAVED, new String[0]));
            this.kjz();
            return;
        }
        this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACTION_FAILED, new String[0]));
        this.kjz();
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aax((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void kiy() {
        this.qxs = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

