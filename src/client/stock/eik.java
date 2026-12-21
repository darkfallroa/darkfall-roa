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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class eik
extends ehi {
    private static final int achk = 100;
    private static final int achl = 200;
    private static final int achm = 300;
    private static final int achn = 1;
    private static final int acho = 2;
    private static final int achp = 3;
    private int[] abuu = null;
    private int[] abln = null;
    private int achq = 0;
    private erz achg = null;
    private Map achr = ner.rzk();
    private int dpu = 0;
    private Map achs = ner.rzk();

    public eik(ehn ehn2) {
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
        for (int n : this.abln) {
            if (SFFriendActions.isValidOrdinal(n)) continue;
            nhv.aav(5, "SFPlayerJournalFriendRequestsActionHandler", "handleRequest() Invalid Action :" + n);
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        SFGUID sFGUID = this.knu().abob.kle();
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID);
        ery2.acom = true;
        ery2.nhn = this.knu().abob.kle().getObjectSpaceGUID();
        this.MessageDelegator.abd(ery2);
        ++this.dpu;
        for (int n : this.abuu) {
            SFGUID sFGUID2 = net.dwn(n);
            ery ery3 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID2);
            ery3.acom = true;
            ery3.nhn = n;
            this.MessageDelegator.abd(ery3);
            ++this.dpu;
        }
    }

    private void aaa(erz erz2) {
        int n = erz2.hqo();
        if (n == this.knu().abob.kle().getObjectSpaceGUID()) {
            this.achg = erz2;
        } else {
            this.achr.put(erz2.aej().getObjectSpaceGUID(), erz2);
        }
        --this.dpu;
        if (this.dpu > 0) {
            return;
        }
        this.kof();
    }

    private void kof() {
        if (this.achq > this.abuu.length - 1) {
            this.kmw();
            this.kjz();
            return;
        }
        int n = this.knu().abob.kle().getObjectSpaceGUID();
        int n2 = this.abuu[this.achq];
        int n3 = this.abln[this.achq];
        SFFriendActions sFFriendActions = SFFriendActions.values()[n3];
        switch (sFFriendActions) {
            case REJECT_REQUEST: 
            case IGNORE_PLAYER: {
                String string = "Call deleteFriendRequest(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + n + "," + n2 + ")";
                this.aag(string, 1, "Darkfall");
                break;
            }
            case ACCEPT_REQUEST: {
                String string = "Call insertFriend(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + n + "," + n2 + ")";
                this.aag(string, 2, "Darkfall");
                break;
            }
            case REMOVE_MY_REQUESTS: {
                String string = "Call deleteMyFriendRequest(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + n + "," + n2 + ")";
                this.aag(string, 3, "Darkfall");
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerJournalFriendRequestsActionHandler", "handleRequest() Invalid Action :" + n3);
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.kjz();
                assert (false);
                break;
            }
        }
    }

    private void aak(man man2) {
        int n = this.abuu[this.achq];
        int n2 = man2.qqw();
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            nhv.aav(5, "SFPlayerJournalFriendRequestsActionHandler", "handleSqlResultMessage() Query failed. Result NULL. Context :" + n2 + " for player :" + n);
            this.achs.put(n, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            ++this.achq;
            this.kof();
            assert (false);
            return;
        }
        int n3 = man2.qrc().lrj();
        if (n3 != 0) {
            nhv.aav(5, "SFPlayerJournalFriendRequestsActionHandler", "handleSqlResultMessage() Query failed. Error Code :" + n3 + " Context :" + n2 + " for player :" + n);
            this.achs.put(n, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            ++this.achq;
            this.kof();
            assert (false);
            return;
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            nhv.aav(5, "SFPlayerJournalFriendRequestsActionHandler", "handleSqlResultMessage() No Rows. Context :" + n2 + " for player :" + n);
            Object object = "";
            erz erz2 = (erz)this.achr.get(n);
            if (erz2 != null) {
                object = erz2.avw() + " " + erz2.avy();
            }
            this.achs.put(n, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_FRIEND_REQUEST_FROM_THIS_PLAYER, new String[]{object}));
            ++this.achq;
            this.kof();
            return;
        }
        noj[] nojArray = nopArray[0].sqn();
        if (nojArray == null || nojArray.length != 1) {
            nhv.aav(5, "SFPlayerJournalFriendRequestsActionHandler", "handleSqlResultMessage() no Fields. Context :" + n2 + " for player :" + n);
            Object object = "";
            erz erz3 = (erz)this.achr.get(n);
            if (erz3 != null) {
                object = erz3.avw() + " " + erz3.avy();
            }
            this.achs.put(n, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_FRIEND_REQUEST_FROM_THIS_PLAYER, new String[]{object}));
            ++this.achq;
            this.kof();
            return;
        }
        int n4 = -1;
        String string = nojArray[0].toString();
        try {
            n4 = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFPlayerJournalFriendRequestsActionHandler", "handleSqlResultMessage() Number Format Exception On :" + string);
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            assert (false);
            return;
        }
        if (n4 != 100 && n4 != 200 && n4 != 300) {
            nhv.aav(5, "SFPlayerJournalFriendRegisteredActionHandler", "handleSqlResultMessage() Unknown result :" + n4);
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            assert (false);
            return;
        }
        int n5 = this.abln[this.achq];
        SFFriendActions sFFriendActions = SFFriendActions.values()[n5];
        switch (sFFriendActions) {
            case ACCEPT_REQUEST: {
                this.aao(n2, n4, n);
                break;
            }
            case REJECT_REQUEST: {
                this.aap(n2, n4, n);
                break;
            }
            case IGNORE_PLAYER: {
                this.aar(n2, n4, n);
                break;
            }
            case REMOVE_MY_REQUESTS: {
                this.aaq(n2, n4, n);
                break;
            }
            default: {
                this.achs.put(n, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_REQUEST, new String[0]));
                ++this.achq;
                this.kof();
            }
        }
    }

    private void aao(int n, int n2, int n3) {
        block0 : switch (n) {
            case 2: {
                switch (n2) {
                    case 100: {
                        Object object = "";
                        erz erz2 = (erz)this.achr.get(n3);
                        if (erz2 != null) {
                            object = erz2.avw() + " " + erz2.avy();
                        }
                        this.achs.put(n3, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_FRIEND_REQUEST_FROM_THIS_PLAYER, new String[]{object}));
                        ++this.achq;
                        this.kof();
                        break block0;
                    }
                    case 200: {
                        Object object = "";
                        erz erz3 = (erz)this.achr.get(n3);
                        if (erz3 != null) {
                            object = erz3.avw() + " " + erz3.avy();
                        }
                        this.achs.put(n3, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IN_IGNORE_LIST, new String[]{object}));
                        ++this.achq;
                        this.kof();
                        break block0;
                    }
                    case 300: {
                        Object object = "";
                        erz erz4 = (erz)this.achr.get(n3);
                        if (erz4 != null) {
                            erl erl2;
                            String string;
                            object = erz4.avw() + " " + erz4.avy();
                            if (erz4.bla()) {
                                string = this.achg.avw() + " " + this.achg.avy();
                                erl2 = (erl)this.MessageDelegator.aap(12833, this.getGUID(), erz4.aej());
                                erl2.cjk(11);
                                erl2.akn(string);
                                erl2.avt(this.achg.aej());
                                this.MessageDelegator.abd(erl2);
                            }
                            if (this.achg.bla()) {
                                string = erz4.avw() + " " + erz4.avy();
                                erl2 = (erl)this.MessageDelegator.aap(12833, this.getGUID(), this.achg.aej());
                                erl2.cjk(10);
                                erl2.akn(string);
                                erl2.avt(erz4.aej());
                                this.MessageDelegator.abd(erl2);
                            }
                        }
                        this.achs.put(n3, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_ACCEPTED_REQUEST, new String[]{object}));
                        ++this.achq;
                        this.kof();
                        break block0;
                    }
                }
            }
        }
    }

    private void aap(int n, int n2, int n3) {
        block0 : switch (n) {
            case 1: {
                switch (n2) {
                    case 100: {
                        Object object = "";
                        erz erz2 = (erz)this.achr.get(n3);
                        if (erz2 != null) {
                            object = erz2.avw() + " " + erz2.avy();
                        }
                        this.achs.put(n3, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_FRIEND_REQUEST_FROM_THIS_PLAYER, new String[]{object}));
                        ++this.achq;
                        this.kof();
                        break block0;
                    }
                    case 300: {
                        Object object = "";
                        erz erz3 = (erz)this.achr.get(n3);
                        if (erz3 != null) {
                            erl erl2;
                            String string;
                            object = erz3.avw() + " " + erz3.avy();
                            if (erz3.bla()) {
                                string = this.achg.avw() + " " + this.achg.avy();
                                erl2 = (erl)this.MessageDelegator.aap(12833, this.getGUID(), erz3.aej());
                                erl2.cjk(5);
                                erl2.akn(string);
                                erl2.avt(this.achg.aej());
                                this.MessageDelegator.abd(erl2);
                            }
                            if (this.achg.bla()) {
                                string = erz3.avw() + " " + erz3.avy();
                                erl2 = (erl)this.MessageDelegator.aap(12833, this.getGUID(), this.achg.aej());
                                erl2.cjk(4);
                                erl2.akn(string);
                                erl2.avt(erz3.aej());
                                this.MessageDelegator.abd(erl2);
                            }
                        } else {
                            nhv.aav(5, "SFPlayerJournalFriendRequestsActionHandler", "handleSqlResultMessage() [REJECT REQUEST] There is no response entry for Context :" + n + " and for player :" + n3);
                            assert (false);
                        }
                        this.achs.put(n3, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_REJECT_REQUEST, new String[]{object}));
                        ++this.achq;
                        this.kof();
                        break block0;
                    }
                }
            }
        }
    }

    private void aaq(int n, int n2, int n3) {
        block0 : switch (n) {
            case 3: {
                switch (n2) {
                    case 100: {
                        Object object = "";
                        erz erz2 = (erz)this.achr.get(n3);
                        if (erz2 != null) {
                            object = erz2.avw() + " " + erz2.avy();
                        }
                        this.achs.put(n3, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_FRIEND_REQUEST_TO_THIS_PLAYER, new String[]{object}));
                        ++this.achq;
                        this.kof();
                        break block0;
                    }
                    case 300: {
                        Object object = "";
                        erz erz3 = (erz)this.achr.get(n3);
                        if (erz3 != null) {
                            erl erl2;
                            String string;
                            object = erz3.avw() + " " + erz3.avy();
                            if (erz3.bla()) {
                                string = this.achg.avw() + " " + this.achg.avy();
                                erl2 = (erl)this.MessageDelegator.aap(12833, this.getGUID(), erz3.aej());
                                erl2.cjk(15);
                                erl2.akn(string);
                                erl2.avt(this.achg.aej());
                                this.MessageDelegator.abd(erl2);
                            }
                            if (this.achg.bla()) {
                                string = erz3.avw() + " " + erz3.avy();
                                erl2 = (erl)this.MessageDelegator.aap(12833, this.getGUID(), this.achg.aej());
                                erl2.cjk(14);
                                erl2.akn(string);
                                erl2.avt(erz3.aej());
                                this.MessageDelegator.abd(erl2);
                            }
                        } else {
                            nhv.aav(5, "SFPlayerJournalFriendRequestsActionHandler", "handleSqlResultMessage() [REJECT REQUEST] There is no response entry for Context :" + n + " and for player :" + n3);
                            assert (false);
                        }
                        this.achs.put(n3, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_DELETE_REQUEST_TO_OTHER_PLAYER, new String[]{object}));
                        ++this.achq;
                        this.kof();
                        break block0;
                    }
                }
            }
        }
    }

    private void aar(int n, int n2, int n3) {
        block0 : switch (n) {
            case 1: {
                switch (n2) {
                    case 100: {
                        Object object = "";
                        erz erz2 = (erz)this.achr.get(n3);
                        if (erz2 != null) {
                            object = erz2.avw() + " " + erz2.avy();
                        }
                        this.achs.put(n3, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_FRIEND_REQUEST_FROM_THIS_PLAYER, new String[]{object}));
                        ++this.achq;
                        this.kof();
                        break block0;
                    }
                    case 300: {
                        erz erz3 = (erz)this.achr.get(n3);
                        if (erz3 != null) {
                            esn esn2 = (esn)this.MessageDelegator.aap(12827, this.getGUID(), this.knu().abob.kle());
                            esn2.afyn = new SFGUID[]{erz3.aej()};
                            esn2.afym = new String[]{erz3.avw() + " " + erz3.avy()};
                            esn2.aft = 0;
                            esn2.acom = true;
                            this.MessageDelegator.abd(esn2);
                            break block0;
                        }
                        nhv.aav(5, "SFPlayerJournalFriendRequestsActionHandler", "handleSqlResultMessage() [IGNORE PLAYER] There is no response entry for Context :" + n + " and for player :" + n3);
                        assert (false);
                        this.achs.put(n3, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
                        ++this.achq;
                        this.kof();
                    }
                }
            }
        }
    }

    private void aaa(eso eso2) {
        int n = this.abuu[this.achq];
        erz erz2 = (erz)this.achr.get(n);
        if (erz2 != null) {
            String string = erz2.avw() + " " + erz2.avy();
            int[] nArray = eso2.ackz;
            if (nArray != null && nArray.length == 1) {
                int n2 = nArray[0];
                if (n2 == SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_ADDED_IN_IGNORE_LIST.ordinal()) {
                    if (erz2.bla()) {
                        String string2 = this.achg.avw() + " " + this.achg.avy();
                        erl erl2 = (erl)this.MessageDelegator.aap(12833, this.getGUID(), erz2.aej());
                        erl2.cjk(7);
                        erl2.akn(string2);
                        erl2.avt(this.achg.aej());
                        this.MessageDelegator.abd(erl2);
                    }
                    this.achs.put(n, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_ADDED_IN_IGNORE_LIST, string));
                } else {
                    this.achs.put(n, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_ALREADY_IN_IGNORED_LIST, string));
                }
            } else {
                nhv.aav(5, "SFPlayerJournalFriendRequestsActionHandler", "handleCharacterSetIgnorePlayerStateResponseMessage() [IGNORE STATE RESPONSE] There is no ignore result for player :" + n);
                this.achs.put(n, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
                assert (false);
            }
        } else {
            nhv.aav(5, "SFPlayerJournalFriendRequestsActionHandler", "handleCharacterSetIgnorePlayerStateResponseMessage() [IGNORE PLAYER] There is no response entry for player :" + n);
            assert (false);
        }
        ++this.achq;
        this.kof();
    }

    private void kmw() {
        this.kka().aub(this.kkb());
        Element element = this.kka().aal("ResultNode", true);
        for (Map.Entry entry : this.achs.entrySet()) {
            String string = (String)entry.getValue();
            Element element2 = this.kka().aal("Result", false);
            element2.appendChild(this.kka().aac(string, "Message", false));
            element.appendChild(element2);
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 270: {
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
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
                break;
            }
            case 12828: {
                this.aaa((eso)sFMessageBase);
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
        this.abuu = null;
        this.abln = null;
        this.achg = null;
        this.achr = null;
        this.achs = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

