// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.harvester.SFFriendActions;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class hem
extends jsc {
    private static final int hVV = 100;
    private static final int qu = 200;
    private static final int qv = 300;
    private static final int hVW = 400;
    private static final int hVX = 500;
    private static final int hVY = 600;
    private static final int hVZ = 700;
    private aem qB = null;
    private aem hWa = null;
    private int[] mT = null;
    private int[] qz = null;

    public hem(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        this.mT = this.bIe().bxO();
        this.qz = this.bIe().bxN();
        if (this.mT == null || this.mT.length == 0 || this.qz == null || this.qz.length == 0 || this.mT.length != this.qz.length) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        int n2 = this.qz[0];
        if (!SFFriendActions.isValidOrdinal(n2)) {
            dkh.c(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleRequest() Invalid Action :" + n2);
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        SFGUID sFGUID = this.bId().eNN.EC();
        SFGUID sFGUID2 = bvd.jH(this.mT[0]);
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), sFGUID);
        gmi2.jse = true;
        gmi2.bu = this.bId().eNN.EC().getObjectSpaceGUID();
        this.MessageDelegator.w(gmi2);
        gmi gmi3 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), sFGUID2);
        gmi3.jse = true;
        gmi3.bu = this.mT[0];
        this.MessageDelegator.w(gmi3);
    }

    private void a(aem aem2) {
        int n2 = aem2.ac();
        if (n2 == this.bId().eNN.EC().getObjectSpaceGUID()) {
            this.qB = aem2;
        } else {
            this.hWa = aem2;
        }
        if (this.qB == null || this.hWa == null) {
            return;
        }
        int n3 = this.qz[0];
        if (!SFFriendActions.isValidOrdinal(n3)) {
            dkh.c(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleCharacterNamedPropertiesResponseMessage() Invalid Action :" + n3);
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        SFFriendActions sFFriendActions = SFFriendActions.values()[n3];
        int n4 = this.qB.cC().getObjectSpaceGUID();
        int n5 = this.hWa.cC().getObjectSpaceGUID();
        switch (sFFriendActions) {
            case SEND_A_REQUEST: {
                String string = "Call insertFriendRequest(" + hip.bba + "," + hip.bbb + "," + n5 + "," + n4 + ")";
                this.a(string, n3, "Darkfall");
                break;
            }
            case REMOVE_FROM_FRIENDS: {
                String string = "Call deleteFriend(" + hip.bba + "," + hip.bbb + "," + n4 + "," + n5 + ")";
                this.a(string, n3, "Darkfall");
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.Dt();
            }
        }
    }

    private void a(ekn ekn2) {
        int n2 = ekn2.getContext();
        hsy hsy2 = ekn2.aDP();
        if (hsy2 == null) {
            dkh.c(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() Query failed. Result NULL. Context :" + n2);
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            assert (false);
            return;
        }
        int n3 = ekn2.aDP().getErrorCode();
        if (n3 != 0) {
            dkh.c(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() Query failed. Error Code :" + n3 + " Context :" + n2);
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            assert (false);
            return;
        }
        hiu[] hiuArray = hsy2.bxb();
        if (hiuArray == null || hiuArray.length == 0) {
            dkh.c(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() No result rows. Context :" + n2);
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            assert (false);
            return;
        }
        czn[] cznArray = hiuArray[0].bqM();
        if (cznArray == null || cznArray.length != 1) {
            dkh.c(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() No result fields. Context :" + n2);
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            assert (false);
            return;
        }
        int n4 = -1;
        String string = cznArray[0].toString();
        try {
            n4 = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() Number Format Exception On :" + string);
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            assert (false);
            return;
        }
        if (n4 != 100 && n4 != 200 && n4 != 300 && n4 != 400 && n4 != 500 && n4 != 600 && n4 != 700) {
            dkh.c(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() Unknown result :" + n4);
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            assert (false);
            return;
        }
        if (!SFFriendActions.isValidOrdinal(n2)) {
            dkh.c(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() Invalid Action :" + n2);
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            assert (false);
            return;
        }
        SFFriendActions sFFriendActions = SFFriendActions.values()[n2];
        block1 : switch (sFFriendActions) {
            case SEND_A_REQUEST: {
                switch (n4) {
                    case 100: {
                        String string2 = this.hWa.us() + " " + this.hWa.ut();
                        String string3 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_FRIEND_SOURCE_ALREADY_PENDING_REQUEST, string2);
                        this.lB(string3);
                        this.Dt();
                        break block1;
                    }
                    case 200: {
                        String string4 = this.hWa.us() + " " + this.hWa.ut();
                        String string5 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IN_IGNORE_LIST, string4);
                        this.lB(string5);
                        this.Dt();
                        break block1;
                    }
                    case 500: {
                        String string6 = this.hWa.us() + " " + this.hWa.ut();
                        String string7 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ALREADY_FRIENDS, string6);
                        this.lB(string7);
                        this.Dt();
                        break block1;
                    }
                    case 600: {
                        String string8 = this.hWa.us() + " " + this.hWa.ut();
                        String string9 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_FRIEND_TARGET_ALREADY_PENDING_REQUEST, string8);
                        this.lB(string9);
                        this.Dt();
                        break block1;
                    }
                    case 700: {
                        String string10 = this.hWa.us() + " " + this.hWa.ut();
                        String string11 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_IN_IGNORE_LIST, string10);
                        this.lB(string11);
                        this.Dt();
                        break block1;
                    }
                    case 300: {
                        Object object;
                        String string12;
                        if (this.hWa.uC()) {
                            string12 = this.qB.us() + " " + this.qB.ut();
                            object = (gyy)this.MessageDelegator.a(12832, this.getGUID(), this.hWa.cC());
                            ((gyy)object).R(3);
                            ((gyy)object).al(string12);
                            ((gyy)object).bq(this.qB.cC());
                            this.MessageDelegator.w((SFMessageBase)object);
                        }
                        if (this.qB.uC()) {
                            string12 = this.hWa.us() + " " + this.hWa.ut();
                            object = (gyy)this.MessageDelegator.a(12832, this.getGUID(), this.qB.cC());
                            ((gyy)object).R(2);
                            ((gyy)object).al(string12);
                            ((gyy)object).bq(this.hWa.cC());
                            this.MessageDelegator.w((SFMessageBase)object);
                        }
                        string12 = this.hWa.us() + " " + this.hWa.ut();
                        object = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_SENT_FRIEND_REQUEST, string12);
                        this.lB((String)object);
                        this.Dt();
                        break block1;
                    }
                }
                dkh.c(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() Unknown Result :" + n4 + " For Context :" + n2);
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
                this.Dt();
                assert (false);
                break;
            }
            case REMOVE_FROM_FRIENDS: {
                switch (n4) {
                    case 400: {
                        String string13 = this.hWa.us() + " " + this.hWa.ut();
                        String string14 = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_NOT_IN_FRIEND_LIST, string13);
                        this.lB(string14);
                        this.Dt();
                        break block1;
                    }
                    case 300: {
                        Object object;
                        String string15;
                        if (this.hWa.uC()) {
                            string15 = this.qB.us() + " " + this.qB.ut();
                            object = (gyy)this.MessageDelegator.a(12832, this.getGUID(), this.hWa.cC());
                            ((gyy)object).R(9);
                            ((gyy)object).al(string15);
                            ((gyy)object).bq(this.qB.cC());
                            this.MessageDelegator.w((SFMessageBase)object);
                        }
                        if (this.qB.uC()) {
                            string15 = this.hWa.us() + " " + this.hWa.ut();
                            object = (gyy)this.MessageDelegator.a(12832, this.getGUID(), this.qB.cC());
                            ((gyy)object).R(8);
                            ((gyy)object).al(string15);
                            ((gyy)object).bq(this.hWa.cC());
                            this.MessageDelegator.w((SFMessageBase)object);
                        }
                        string15 = this.hWa.us() + " " + this.hWa.ut();
                        object = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_REMOVE_PLAYER_FROM_FRIENDS_LIST, string15);
                        this.lB((String)object);
                        this.Dt();
                        break block1;
                    }
                }
                dkh.c(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() Unknown Result :" + n4 + " For Context :" + n2);
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
                this.Dt();
                assert (false);
                break;
            }
            default: {
                dkh.c(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() Unhandled Action :" + n2);
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.Dt();
                assert (false);
                break;
            }
        }
    }

    private void lB(String string) {
        this.Dv().bi(this.Dw());
        Element element = this.Dv().b("ResultNode", true);
        Element element2 = this.Dv().b("Result", false);
        element2.appendChild(this.Dv().b(string, "Message", false));
        element.appendChild(element2);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 270: {
                dkh.c(5, "SFPlayerJournalFriendRegisteredActionHandler", "receiveMiddlewareMessage() Delivery Error.");
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                break;
            }
            case 260: {
                this.a((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                dkh.c(5, "SFPlayerJournalFriendRegisteredActionHandler", "receiveMessage() Message Send Error.");
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(String string, int n2, String string2) {
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw(string2);
        bck2.setContext(n2);
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    @Override
    protected void e() {
        this.qB = null;
        this.hWa = null;
        this.mT = null;
        this.qz = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

