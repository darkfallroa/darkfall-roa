// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.harvester.SFFriendActions;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class eii
extends ehi {
    public static final int acgz = 100;
    public static final int acha = 200;
    public static final int achb = 300;
    public static final int achc = 400;
    public static final int achd = 500;
    public static final int ache = 600;
    public static final int achf = 700;
    private erz achg = null;
    private erz achh = null;
    private int[] abuu = null;
    private int[] abln = null;

    public eii(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        this.abuu = this.knv().kkq();
        this.abln = this.knv().kkp();
        if (this.abuu == null || this.abuu.length == 0 || this.abln == null || this.abln.length == 0 || this.abuu.length != this.abln.length) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        int n = this.abln[0];
        if (!SFFriendActions.isValidOrdinal(n)) {
            nhv.aav(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleRequest() Invalid Action :" + n);
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        SFGUID sFGUID = this.knu().abob.kle();
        SFGUID sFGUID2 = net.dwn(this.abuu[0]);
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID);
        ery2.acom = true;
        ery2.nhn = this.knu().abob.kle().getObjectSpaceGUID();
        this.MessageDelegator.abd(ery2);
        ery ery3 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID2);
        ery3.acom = true;
        ery3.nhn = this.abuu[0];
        this.MessageDelegator.abd(ery3);
    }

    private void aaa(erz erz2) {
        int n = erz2.hqo();
        if (n == this.knu().abob.kle().getObjectSpaceGUID()) {
            this.achg = erz2;
        } else {
            this.achh = erz2;
        }
        if (this.achg == null || this.achh == null) {
            return;
        }
        int n2 = this.abln[0];
        if (!SFFriendActions.isValidOrdinal(n2)) {
            nhv.aav(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleCharacterNamedPropertiesResponseMessage() Invalid Action :" + n2);
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        SFFriendActions sFFriendActions = SFFriendActions.values()[n2];
        int n3 = this.achg.aej().getObjectSpaceGUID();
        int n4 = this.achh.aej().getObjectSpaceGUID();
        switch (sFFriendActions) {
            case SEND_A_REQUEST: {
                String string = "Call insertFriendRequest(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + n4 + "," + n3 + ")";
                this.aag(string, n2, "Darkfall");
                break;
            }
            case REMOVE_FROM_FRIENDS: {
                String string = "Call deleteFriend(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + n3 + "," + n4 + ")";
                this.aag(string, n2, "Darkfall");
                break;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.kjz();
            }
        }
    }

    private void aak(man man2) {
        int n = man2.qqw();
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            nhv.aav(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() Query failed. Result NULL. Context :" + n);
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            assert (false);
            return;
        }
        int n2 = man2.qrc().lrj();
        if (n2 != 0) {
            nhv.aav(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() Query failed. Error Code :" + n2 + " Context :" + n);
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            assert (false);
            return;
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            nhv.aav(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() No result rows. Context :" + n);
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            assert (false);
            return;
        }
        noj[] nojArray = nopArray[0].sqn();
        if (nojArray == null || nojArray.length != 1) {
            nhv.aav(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() No result fields. Context :" + n);
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            assert (false);
            return;
        }
        int n3 = -1;
        String string = nojArray[0].toString();
        try {
            n3 = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() Number Format Exception On :" + string);
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            assert (false);
            return;
        }
        if (n3 != 100 && n3 != 200 && n3 != 300 && n3 != 400 && n3 != 500 && n3 != 600 && n3 != 700) {
            nhv.aav(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() Unknown result :" + n3);
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            assert (false);
            return;
        }
        if (!SFFriendActions.isValidOrdinal(n)) {
            nhv.aav(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() Invalid Action :" + n);
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            assert (false);
            return;
        }
        SFFriendActions sFFriendActions = SFFriendActions.values()[n];
        block1 : switch (sFFriendActions) {
            case SEND_A_REQUEST: {
                switch (n3) {
                    case 100: {
                        String string2 = this.achh.avw() + " " + this.achh.avy();
                        String string3 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_FRIEND_SOURCE_ALREADY_PENDING_REQUEST, string2);
                        this.auf(string3);
                        this.kjz();
                        break block1;
                    }
                    case 200: {
                        String string4 = this.achh.avw() + " " + this.achh.avy();
                        String string5 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IN_IGNORE_LIST, string4);
                        this.auf(string5);
                        this.kjz();
                        break block1;
                    }
                    case 500: {
                        String string6 = this.achh.avw() + " " + this.achh.avy();
                        String string7 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ALREADY_FRIENDS, string6);
                        this.auf(string7);
                        this.kjz();
                        break block1;
                    }
                    case 600: {
                        String string8 = this.achh.avw() + " " + this.achh.avy();
                        String string9 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_FRIEND_TARGET_ALREADY_PENDING_REQUEST, string8);
                        this.auf(string9);
                        this.kjz();
                        break block1;
                    }
                    case 700: {
                        String string10 = this.achh.avw() + " " + this.achh.avy();
                        String string11 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_IN_IGNORE_LIST, string10);
                        this.auf(string11);
                        this.kjz();
                        break block1;
                    }
                    case 300: {
                        Object object;
                        String string12;
                        if (this.achh.bla()) {
                            string12 = this.achg.avw() + " " + this.achg.avy();
                            object = (erl)this.MessageDelegator.aap(12833, this.getGUID(), this.achh.aej());
                            ((erl)object).cjk(3);
                            ((erl)object).akn(string12);
                            ((erl)object).avt(this.achg.aej());
                            this.MessageDelegator.abd((SFMessageBase)object);
                        }
                        if (this.achg.bla()) {
                            string12 = this.achh.avw() + " " + this.achh.avy();
                            object = (erl)this.MessageDelegator.aap(12833, this.getGUID(), this.achg.aej());
                            ((erl)object).cjk(2);
                            ((erl)object).akn(string12);
                            ((erl)object).avt(this.achh.aej());
                            this.MessageDelegator.abd((SFMessageBase)object);
                        }
                        string12 = this.achh.avw() + " " + this.achh.avy();
                        object = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_SENT_FRIEND_REQUEST, string12);
                        this.auf((String)object);
                        this.kjz();
                        break block1;
                    }
                }
                nhv.aav(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() Unknown Result :" + n3 + " For Context :" + n);
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
                this.kjz();
                assert (false);
                break;
            }
            case REMOVE_FROM_FRIENDS: {
                switch (n3) {
                    case 400: {
                        String string13 = this.achh.avw() + " " + this.achh.avy();
                        String string14 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_NOT_IN_FRIEND_LIST, string13);
                        this.auf(string14);
                        this.kjz();
                        break block1;
                    }
                    case 300: {
                        Object object;
                        String string15;
                        if (this.achh.bla()) {
                            string15 = this.achg.avw() + " " + this.achg.avy();
                            object = (erl)this.MessageDelegator.aap(12833, this.getGUID(), this.achh.aej());
                            ((erl)object).cjk(9);
                            ((erl)object).akn(string15);
                            ((erl)object).avt(this.achg.aej());
                            this.MessageDelegator.abd((SFMessageBase)object);
                        }
                        if (this.achg.bla()) {
                            string15 = this.achh.avw() + " " + this.achh.avy();
                            object = (erl)this.MessageDelegator.aap(12833, this.getGUID(), this.achg.aej());
                            ((erl)object).cjk(8);
                            ((erl)object).akn(string15);
                            ((erl)object).avt(this.achh.aej());
                            this.MessageDelegator.abd((SFMessageBase)object);
                        }
                        string15 = this.achh.avw() + " " + this.achh.avy();
                        object = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_REMOVE_PLAYER_FROM_FRIENDS_LIST, string15);
                        this.auf((String)object);
                        this.kjz();
                        break block1;
                    }
                }
                nhv.aav(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() Unknown Result :" + n3 + " For Context :" + n);
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
                this.kjz();
                assert (false);
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() Unhandled Action :" + n);
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.kjz();
                assert (false);
                break;
            }
        }
    }

    private void auf(String string) {
        this.kka().aub(this.kkb());
        Element element = this.kka().aal("ResultNode", true);
        Element element2 = this.kka().aal("Result", false);
        element2.appendChild(this.kka().aac(string, "Message", false));
        element.appendChild(element2);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 270: {
                nhv.aav(5, "SFPlayerJournalFriendRegisteredActionHandler", "receiveMiddlewareMessage() Delivery Error.");
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
                break;
            }
            case 260: {
                this.aak((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                nhv.aav(5, "SFPlayerJournalFriendRegisteredActionHandler", "receiveMessage() Message Send Error.");
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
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

    private void aag(String string, int n, String string2) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg(string2);
        mam2.dmf(n);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    @Override
    protected void kiy() {
        this.achg = null;
        this.achh = null;
        this.abuu = null;
        this.abln = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

