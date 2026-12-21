// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.harvester.SFFriendActions;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class km
extends jsc {
    private static final int qt = 100;
    private static final int qu = 200;
    private static final int qv = 300;
    private static final int qw = 1;
    private static final int qx = 2;
    private static final int qy = 3;
    private int[] mT = null;
    private int[] qz = null;
    private int qA = 0;
    private aem qB = null;
    private Map qC = kvs.cgz();
    private int qD = 0;
    private Map qE = kvs.cgz();

    public km(iwb iwb2) {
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
        for (int n2 : this.qz) {
            if (SFFriendActions.isValidOrdinal(n2)) continue;
            dkh.c(5, "SFPlayerJournalFriendRequestsActionHandler", "handleRequest() Invalid Action :" + n2);
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        SFGUID sFGUID = this.bId().eNN.EC();
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), sFGUID);
        gmi2.jse = true;
        gmi2.bu = this.bId().eNN.EC().getObjectSpaceGUID();
        this.MessageDelegator.w(gmi2);
        ++this.qD;
        for (int n3 : this.mT) {
            SFGUID sFGUID2 = bvd.jH(n3);
            gmi gmi3 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), sFGUID2);
            gmi3.jse = true;
            gmi3.bu = n3;
            this.MessageDelegator.w(gmi3);
            ++this.qD;
        }
    }

    private void a(aem aem2) {
        int n2 = aem2.ac();
        if (n2 == this.bId().eNN.EC().getObjectSpaceGUID()) {
            this.qB = aem2;
        } else {
            this.qC.put(aem2.cC().getObjectSpaceGUID(), aem2);
        }
        --this.qD;
        if (this.qD > 0) {
            return;
        }
        this.gT();
    }

    private void gT() {
        if (this.qA > this.mT.length - 1) {
            this.gU();
            this.Dt();
            return;
        }
        int n2 = this.bId().eNN.EC().getObjectSpaceGUID();
        int n3 = this.mT[this.qA];
        int n4 = this.qz[this.qA];
        SFFriendActions sFFriendActions = SFFriendActions.values()[n4];
        switch (sFFriendActions) {
            case REJECT_REQUEST: 
            case IGNORE_PLAYER: {
                String string = "Call deleteFriendRequest(" + hip.bba + "," + hip.bbb + "," + n2 + "," + n3 + ")";
                this.a(string, 1, "Darkfall");
                break;
            }
            case ACCEPT_REQUEST: {
                String string = "Call insertFriend(" + hip.bba + "," + hip.bbb + "," + n2 + "," + n3 + ")";
                this.a(string, 2, "Darkfall");
                break;
            }
            case REMOVE_MY_REQUESTS: {
                String string = "Call deleteMyFriendRequest(" + hip.bba + "," + hip.bbb + "," + n2 + "," + n3 + ")";
                this.a(string, 3, "Darkfall");
                break;
            }
            default: {
                dkh.c(5, "SFPlayerJournalFriendRequestsActionHandler", "handleRequest() Invalid Action :" + n4);
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.Dt();
                assert (false);
                break;
            }
        }
    }

    private void a(ekn ekn2) {
        int n2 = this.mT[this.qA];
        int n3 = ekn2.getContext();
        hsy hsy2 = ekn2.aDP();
        if (hsy2 == null) {
            dkh.c(5, "SFPlayerJournalFriendRequestsActionHandler", "handleSqlResultMessage() Query failed. Result NULL. Context :" + n3 + " for player :" + n2);
            this.qE.put(n2, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            ++this.qA;
            this.gT();
            assert (false);
            return;
        }
        int n4 = ekn2.aDP().getErrorCode();
        if (n4 != 0) {
            dkh.c(5, "SFPlayerJournalFriendRequestsActionHandler", "handleSqlResultMessage() Query failed. Error Code :" + n4 + " Context :" + n3 + " for player :" + n2);
            this.qE.put(n2, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            ++this.qA;
            this.gT();
            assert (false);
            return;
        }
        hiu[] hiuArray = hsy2.bxb();
        if (hiuArray == null || hiuArray.length == 0) {
            dkh.c(5, "SFPlayerJournalFriendRequestsActionHandler", "handleSqlResultMessage() No Rows. Context :" + n3 + " for player :" + n2);
            String string = "";
            aem aem2 = (aem)this.qC.get(n2);
            if (aem2 != null) {
                string = aem2.us() + " " + aem2.ut();
            }
            this.qE.put(n2, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_FRIEND_REQUEST_FROM_THIS_PLAYER, string));
            ++this.qA;
            this.gT();
            return;
        }
        czn[] cznArray = hiuArray[0].bqM();
        if (cznArray == null || cznArray.length != 1) {
            dkh.c(5, "SFPlayerJournalFriendRequestsActionHandler", "handleSqlResultMessage() no Fields. Context :" + n3 + " for player :" + n2);
            String string = "";
            aem aem3 = (aem)this.qC.get(n2);
            if (aem3 != null) {
                string = aem3.us() + " " + aem3.ut();
            }
            this.qE.put(n2, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_FRIEND_REQUEST_FROM_THIS_PLAYER, string));
            ++this.qA;
            this.gT();
            return;
        }
        int n5 = -1;
        String string = cznArray[0].toString();
        try {
            n5 = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, "SFPlayerJournalFriendRequestsActionHandler", "handleSqlResultMessage() Number Format Exception On :" + string);
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            assert (false);
            return;
        }
        if (n5 != 100 && n5 != 200 && n5 != 300) {
            dkh.c(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() Unknown result :" + n5);
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            assert (false);
            return;
        }
        int n6 = this.qz[this.qA];
        SFFriendActions sFFriendActions = SFFriendActions.values()[n6];
        switch (sFFriendActions) {
            case ACCEPT_REQUEST: {
                this.b(n3, n5, n2);
                break;
            }
            case REJECT_REQUEST: {
                this.c(n3, n5, n2);
                break;
            }
            case IGNORE_PLAYER: {
                this.e(n3, n5, n2);
                break;
            }
            case REMOVE_MY_REQUESTS: {
                this.d(n3, n5, n2);
                break;
            }
            default: {
                this.qE.put(n2, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_REQUEST, new String[0]));
                ++this.qA;
                this.gT();
            }
        }
    }

    private void b(int n2, int n3, int n4) {
        block0 : switch (n2) {
            case 2: {
                switch (n3) {
                    case 100: {
                        String string = "";
                        aem aem2 = (aem)this.qC.get(n4);
                        if (aem2 != null) {
                            string = aem2.us() + " " + aem2.ut();
                        }
                        this.qE.put(n4, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_FRIEND_REQUEST_FROM_THIS_PLAYER, string));
                        ++this.qA;
                        this.gT();
                        break block0;
                    }
                    case 200: {
                        String string = "";
                        aem aem3 = (aem)this.qC.get(n4);
                        if (aem3 != null) {
                            string = aem3.us() + " " + aem3.ut();
                        }
                        this.qE.put(n4, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IN_IGNORE_LIST, string));
                        ++this.qA;
                        this.gT();
                        break block0;
                    }
                    case 300: {
                        String string = "";
                        aem aem4 = (aem)this.qC.get(n4);
                        if (aem4 != null) {
                            gyy gyy2;
                            String string2;
                            string = aem4.us() + " " + aem4.ut();
                            if (aem4.uC()) {
                                string2 = this.qB.us() + " " + this.qB.ut();
                                gyy2 = (gyy)this.MessageDelegator.a(12832, this.getGUID(), aem4.cC());
                                gyy2.R(11);
                                gyy2.al(string2);
                                gyy2.bq(this.qB.cC());
                                this.MessageDelegator.w(gyy2);
                            }
                            if (this.qB.uC()) {
                                string2 = aem4.us() + " " + aem4.ut();
                                gyy2 = (gyy)this.MessageDelegator.a(12832, this.getGUID(), this.qB.cC());
                                gyy2.R(10);
                                gyy2.al(string2);
                                gyy2.bq(aem4.cC());
                                this.MessageDelegator.w(gyy2);
                            }
                        }
                        this.qE.put(n4, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_ACCEPTED_REQUEST, string));
                        ++this.qA;
                        this.gT();
                        break block0;
                    }
                }
            }
        }
    }

    private void c(int n2, int n3, int n4) {
        block0 : switch (n2) {
            case 1: {
                switch (n3) {
                    case 100: {
                        String string = "";
                        aem aem2 = (aem)this.qC.get(n4);
                        if (aem2 != null) {
                            string = aem2.us() + " " + aem2.ut();
                        }
                        this.qE.put(n4, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_FRIEND_REQUEST_FROM_THIS_PLAYER, string));
                        ++this.qA;
                        this.gT();
                        break block0;
                    }
                    case 300: {
                        String string = "";
                        aem aem3 = (aem)this.qC.get(n4);
                        if (aem3 != null) {
                            gyy gyy2;
                            String string2;
                            string = aem3.us() + " " + aem3.ut();
                            if (aem3.uC()) {
                                string2 = this.qB.us() + " " + this.qB.ut();
                                gyy2 = (gyy)this.MessageDelegator.a(12832, this.getGUID(), aem3.cC());
                                gyy2.R(5);
                                gyy2.al(string2);
                                gyy2.bq(this.qB.cC());
                                this.MessageDelegator.w(gyy2);
                            }
                            if (this.qB.uC()) {
                                string2 = aem3.us() + " " + aem3.ut();
                                gyy2 = (gyy)this.MessageDelegator.a(12832, this.getGUID(), this.qB.cC());
                                gyy2.R(4);
                                gyy2.al(string2);
                                gyy2.bq(aem3.cC());
                                this.MessageDelegator.w(gyy2);
                            }
                        } else {
                            dkh.c(5, "SFPlayerJournalFriendRequestsActionHandler", "handleSqlResultMessage() [REJECT REQUEST] There is no response entry for Context :" + n2 + " and for player :" + n4);
                            assert (false);
                        }
                        this.qE.put(n4, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_REJECT_REQUEST, string));
                        ++this.qA;
                        this.gT();
                        break block0;
                    }
                }
            }
        }
    }

    private void d(int n2, int n3, int n4) {
        block0 : switch (n2) {
            case 3: {
                switch (n3) {
                    case 100: {
                        String string = "";
                        aem aem2 = (aem)this.qC.get(n4);
                        if (aem2 != null) {
                            string = aem2.us() + " " + aem2.ut();
                        }
                        this.qE.put(n4, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_FRIEND_REQUEST_TO_THIS_PLAYER, string));
                        ++this.qA;
                        this.gT();
                        break block0;
                    }
                    case 300: {
                        String string = "";
                        aem aem3 = (aem)this.qC.get(n4);
                        if (aem3 != null) {
                            gyy gyy2;
                            String string2;
                            string = aem3.us() + " " + aem3.ut();
                            if (aem3.uC()) {
                                string2 = this.qB.us() + " " + this.qB.ut();
                                gyy2 = (gyy)this.MessageDelegator.a(12832, this.getGUID(), aem3.cC());
                                gyy2.R(15);
                                gyy2.al(string2);
                                gyy2.bq(this.qB.cC());
                                this.MessageDelegator.w(gyy2);
                            }
                            if (this.qB.uC()) {
                                string2 = aem3.us() + " " + aem3.ut();
                                gyy2 = (gyy)this.MessageDelegator.a(12832, this.getGUID(), this.qB.cC());
                                gyy2.R(14);
                                gyy2.al(string2);
                                gyy2.bq(aem3.cC());
                                this.MessageDelegator.w(gyy2);
                            }
                        } else {
                            dkh.c(5, "SFPlayerJournalFriendRequestsActionHandler", "handleSqlResultMessage() [REJECT REQUEST] There is no response entry for Context :" + n2 + " and for player :" + n4);
                            assert (false);
                        }
                        this.qE.put(n4, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_DELETE_REQUEST_TO_OTHER_PLAYER, string));
                        ++this.qA;
                        this.gT();
                        break block0;
                    }
                }
            }
        }
    }

    private void e(int n2, int n3, int n4) {
        block0 : switch (n2) {
            case 1: {
                switch (n3) {
                    case 100: {
                        String string = "";
                        aem aem2 = (aem)this.qC.get(n4);
                        if (aem2 != null) {
                            string = aem2.us() + " " + aem2.ut();
                        }
                        this.qE.put(n4, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_FRIEND_REQUEST_FROM_THIS_PLAYER, string));
                        ++this.qA;
                        this.gT();
                        break block0;
                    }
                    case 300: {
                        aem aem3 = (aem)this.qC.get(n4);
                        if (aem3 != null) {
                            jmn jmn2 = (jmn)this.MessageDelegator.a(12826, this.getGUID(), this.bId().eNN.EC());
                            jmn2.jKL = new SFGUID[]{aem3.cC()};
                            jmn2.jKK = new String[]{aem3.us() + " " + aem3.ut()};
                            jmn2.ia = 0;
                            jmn2.jse = true;
                            this.MessageDelegator.w(jmn2);
                            break block0;
                        }
                        dkh.c(5, "SFPlayerJournalFriendRequestsActionHandler", "handleSqlResultMessage() [IGNORE PLAYER] There is no response entry for Context :" + n2 + " and for player :" + n4);
                        assert (false);
                        this.qE.put(n4, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
                        ++this.qA;
                        this.gT();
                    }
                }
            }
        }
    }

    private void b(dja dja2) {
        int n2 = this.mT[this.qA];
        aem aem2 = (aem)this.qC.get(n2);
        if (aem2 != null) {
            String string = aem2.us() + " " + aem2.ut();
            int[] nArray = dja2.mV;
            if (nArray != null && nArray.length == 1) {
                int n3 = nArray[0];
                if (n3 == SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_ADDED_IN_IGNORE_LIST.ordinal()) {
                    if (aem2.uC()) {
                        String string2 = this.qB.us() + " " + this.qB.ut();
                        gyy gyy2 = (gyy)this.MessageDelegator.a(12832, this.getGUID(), aem2.cC());
                        gyy2.R(7);
                        gyy2.al(string2);
                        gyy2.bq(this.qB.cC());
                        this.MessageDelegator.w(gyy2);
                    }
                    this.qE.put(n2, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_ADDED_IN_IGNORE_LIST, string));
                } else {
                    this.qE.put(n2, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_ALREADY_IN_IGNORED_LIST, string));
                }
            } else {
                dkh.c(5, "SFPlayerJournalFriendRequestsActionHandler", "handleCharacterSetIgnorePlayerStateResponseMessage() [IGNORE STATE RESPONSE] There is no ignore result for player :" + n2);
                this.qE.put(n2, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
                assert (false);
            }
        } else {
            dkh.c(5, "SFPlayerJournalFriendRequestsActionHandler", "handleCharacterSetIgnorePlayerStateResponseMessage() [IGNORE PLAYER] There is no response entry for player :" + n2);
            assert (false);
        }
        ++this.qA;
        this.gT();
    }

    private void gU() {
        this.Dv().bi(this.Dw());
        Element element = this.Dv().b("ResultNode", true);
        for (Map.Entry entry : this.qE.entrySet()) {
            String string = (String)entry.getValue();
            Element element2 = this.Dv().b("Result", false);
            element2.appendChild(this.Dv().b(string, "Message", false));
            element.appendChild(element2);
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 270: {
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
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                break;
            }
            case 12827: {
                this.b((dja)sFMessageBase);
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
        this.mT = null;
        this.qz = null;
        this.qB = null;
        this.qC = null;
        this.qE = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

