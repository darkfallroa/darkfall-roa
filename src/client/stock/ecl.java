// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class ecl
extends eca {
    private static final int abpb = 2;
    private static final int abpc = 3;
    private SFGUID aayw = null;
    private int dfe = -1;
    private int Race = 0;
    private int dak = 0;
    private String fjk = null;

    public ecl(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        this.aayw = this.kly().auz();
        this.dfe = this.klx().abob.kle().getObjectSpaceGUID();
        if (this.klx().abny != null) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_ALREADY_HAS_CLAN, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        if (this.aayw == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        ezy ezy2 = (ezy)this.MessageDelegator.aap(13897, this.getGUID(), this.aayw);
        ezy2.abpj = this.klx().abob.kle();
        this.MessageDelegator.abd(ezy2);
    }

    private void aab(ezz ezz2) {
        boolean bl = ezz2.agnm;
        if (bl) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_BANNED, new String[0]));
            this.kjz();
            return;
        }
        boolean bl2 = ezz2.agnl;
        if (bl2) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IN_KOS_LIST, new String[0]));
            this.kjz();
            return;
        }
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), this.klx().abob.kle());
        ery2.avf(true);
        this.MessageDelegator.abd(ery2);
    }

    private void aaa(erz erz2) {
        this.Race = erz2.axu();
        this.dak = erz2.aqf();
        String string = "SELECT AcceptMembers,AllowedRaces,AllowedAlignments,ClanName FROM clan_info WHERE ClanGUID=" + this.aayw.getGUID() + " AND   WorldID=" + SFDarkfallConfig.abkx + " AND   GameID=" + SFDarkfallConfig.abkw;
        this.aaf(string, 2, "Darkfall_Read");
    }

    private void aab(nop[] nopArray) {
        Object object;
        if (nopArray.length == 0) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_RESULT, new String[0]));
            this.kjz();
            return;
        }
        noj[] nojArray = nopArray[0].sqn();
        if (nojArray == null || nojArray.length != 4) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
            this.kjz();
            return;
        }
        int n = -1;
        try {
            n = nojArray[0] != null ? Integer.parseInt(nojArray[0].toString()) : 2;
        }
        catch (NumberFormatException numberFormatException) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
            this.kjz();
            return;
        }
        boolean bl = nojArray[1] != null ? nojArray[1].toString().contains(String.valueOf(this.Race)) : false;
        boolean bl2 = false;
        if (nojArray[2] != null) {
            object = nojArray[2].toString().split(":");
            bl2 = ((String[])object).length > 1 ? true : (this.dak > 0 ? object[0].equals(String.valueOf(SFDarkfallConstants.aat("Good"))) : object[0].equals(String.valueOf(SFDarkfallConstants.aat("Evil"))));
        }
        this.fjk = nojArray[3] != null ? nojArray[3].toString() : null;
        switch (n) {
            case 1: {
                if (!bl) {
                    this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_FROM_YOUR_RACE, this.fjk));
                    this.kjz();
                    return;
                }
                if (!bl2) {
                    this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_WITH_YOUR_ALIGNMENT, this.fjk));
                    this.kjz();
                    return;
                }
                object = "Call insertPlayerApplication(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.aayw.getGUID() + "," + this.dfe + ")";
                this.aaf((String)object, 3, "Darkfall");
                break;
            }
            case 2: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS, this.fjk));
                this.kjz();
                break;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
            }
        }
    }

    private void aax(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (noo2.lrj() != 0 || nopArray == null || nohArray == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        int n = man2.qqw();
        switch (n) {
            case 2: {
                this.aab(nopArray);
                break;
            }
            case 3: {
                this.aac(nopArray);
            }
        }
    }

    private void aac(nop[] nopArray) {
        if (nopArray.length != 1 || nopArray[0].sqn() == null || nopArray[0].sqn().length != 2) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        try {
            int n = Integer.parseInt(nopArray[0].sqn()[0].toString());
            if (n == 1) {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_ALREADY_APPLIED_TO_CLAN, new String[0]));
                this.kjz();
                return;
            }
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_APPLIED_SUCCESSFULLY_TO_CLAN, this.fjk));
            this.kjz();
            return;
        }
        catch (NumberFormatException numberFormatException) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
    }

    private void aaf(String string, int n, String string2) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg(string2);
        mam2.blh(string);
        mam2.dmf(n);
        this.MessageDelegator.aab(mam2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.kjz();
                break;
            }
            case 13898: {
                this.aab((ezz)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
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
        this.aayw = null;
        this.fjk = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

