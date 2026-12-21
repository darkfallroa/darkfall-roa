// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.framework.webgate.journal.harvester.SFFriendActions;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class emj
extends afz {
    private static final int gU = 0;
    private static final int gW = 1;
    private static final int gV = 2;
    private static final int gX = 3;
    private static final int gY = 4;
    private static final int frW = 5;
    private static final int frX = 6;
    private Map frY = kvs.cgz();

    public emj(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        int n2;
        String string = "player_friend_list";
        String string2 = "login_characters";
        String string3 = "login_character_state";
        String string4 = "";
        String string5 = "";
        String string6 = " LIMIT " + this.tK + "," + 20;
        String string7 = " inner join login_characters on  player_friend_list.FriendCharacterID = login_characters.CharacterID And player_friend_list.WorldID           = login_characters.WorldID And player_friend_list.GameID            = login_characters.GameID inner join login_character_state on  player_friend_list.FriendCharacterID = login_character_state.CharacterID And player_friend_list.WorldID           = login_character_state.WorldID And player_friend_list.GameID            = login_character_state.GameID";
        if (this.aqf != null && this.tM != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.aqf))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case PLAYER_NAME: {
                    String[] stringArray = this.tM.split(" ");
                    if (stringArray.length == 2 && stringArray[0] != null && stringArray[1] != null) {
                        string4 = " And  (LastName Like '%" + stringArray[1] + "%' && FirstName Like '%" + stringArray[0] + "%')";
                        break;
                    }
                    string4 = " And  (LastName Like '%" + this.tM + "%' || FirstName Like '%" + this.tM + "%')";
                    break;
                }
            }
        }
        if (SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.tO)) && this.tN != null) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case PLAYER_NAME: {
                    string5 = " Order By LastName " + this.tN;
                    break;
                }
                case GENDER: {
                    string5 = " Order By Gender " + this.tN;
                    break;
                }
                case RACE: {
                    string5 = " Order By Race " + this.tN;
                    break;
                }
                case GAME_STATUS: {
                    string5 = " Order By State " + this.tN;
                    break;
                }
            }
        }
        int n3 = this.bId().eNN.EC().getObjectSpaceGUID();
        String string8 = "Select FriendCharacterID,LastName,FirstName,Race,Gender,State,(SELECT Count(FriendCharacterID) From player_friend_list Where player_friend_list.CharacterID = " + n3 + " And   " + "player_friend_list" + ".GameID      = " + bba + " And   " + "player_friend_list" + ".WorldID     = " + bbb + string4 + ") As TotalRows " + " From  " + "player_friend_list" + " inner join login_characters on  player_friend_list.FriendCharacterID = login_characters.CharacterID And player_friend_list.WorldID           = login_characters.WorldID And player_friend_list.GameID            = login_characters.GameID inner join login_character_state on  player_friend_list.FriendCharacterID = login_character_state.CharacterID And player_friend_list.WorldID           = login_character_state.WorldID And player_friend_list.GameID            = login_character_state.GameID" + " Where " + "player_friend_list" + ".CharacterID = " + n3 + " And   " + "player_friend_list" + ".GameID      = " + bba + " And   " + "player_friend_list" + ".WorldID     = " + bbb + string4 + string5 + string6;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string8);
        this.MessageDelegator.b(bck2);
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        if (hsy2 == null) {
            assert (false);
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (hsy2.getErrorCode() != 0) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        this.b(hiuArray, lpsArray);
    }

    private void b(hiu[] hiuArray, lps[] lpsArray) {
        this.tP = hiuArray.length;
        if (this.tP == 0) {
            this.d();
            this.Dt();
            return;
        }
        brc brc2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            brc2 = new brc(this, null);
            for (int i3 = 0; i3 < cznArray.length; ++i3) {
                try {
                    switch (i3) {
                        case 0: {
                            brc2.M = Integer.parseInt(cznArray[i3].toString());
                            break;
                        }
                        case 1: {
                            brc2.LastName = cznArray[i3].toString();
                            break;
                        }
                        case 2: {
                            brc2.FirstName = cznArray[i3].toString();
                            break;
                        }
                        case 3: {
                            brc2.bhi = igs.Cq(Integer.valueOf(cznArray[i3].toString()));
                            break;
                        }
                        case 4: {
                            brc2.bhj = igs.Cy(Integer.valueOf(cznArray[i3].toString()));
                            break;
                        }
                        case 5: {
                            int n2 = Integer.valueOf(cznArray[i3].toString());
                            brc2.cMT = n2 == hip.idx ? "Online" : "Offline";
                            break;
                        }
                        case 6: {
                            if (this.tQ != 0) break;
                            this.tQ = Integer.valueOf(cznArray[i3].toString());
                            break;
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
            SFGUID sFGUID = bvd.jH(brc2.M);
            this.frY.put(sFGUID, brc2);
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Object object;
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.FriendsRegisteredHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.FriendsRegisteredHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Players", true);
        for (Map.Entry object22 : this.frY.entrySet()) {
            object = (brc)object22.getValue();
            String string = ((brc)object).LastName;
            String string2 = ((brc)object).FirstName;
            String string3 = ((brc)object).bhi;
            String string4 = ((brc)object).bhj;
            Element element2 = this.Dv().b("Player", false);
            element2.appendChild(this.Dv().d(((brc)object).M, false));
            element2.appendChild(this.Dv().b(string2 + " " + string, "FullName", false));
            element2.appendChild(this.Dv().b(string3, "Race", false));
            element2.appendChild(this.Dv().b(string4, "Gender", false));
            element2.appendChild(this.Dv().b(((brc)object).cMT, "Status", false));
            Element element3 = this.Dv().b("RemoveNode", false);
            Element element4 = this.Dv().b("Remove", false);
            element4.appendChild(this.Dv().b("Remove", "RemoveName", false));
            element4.appendChild(this.Dv().b(String.valueOf(SFFriendActions.REMOVE_FROM_FRIENDS.ordinal()), "RemoveIndex", false));
            element3.appendChild(element4);
            element2.appendChild(element3);
            element.appendChild(element2);
        }
        node.appendChild(element);
        Element element5 = this.Dv().b("RemoveNode", false);
        Element element6 = this.Dv().b("Remove", false);
        element6.appendChild(this.Dv().b("Remove", "RemoveName", false));
        element6.appendChild(this.Dv().b(String.valueOf(SFFriendActions.REMOVE_FROM_FRIENDS.ordinal()), "RemoveIndex", false));
        element5.appendChild(element6);
        node.appendChild(element5);
        object = this.Dv().b("PostData", false);
        object.appendChild(this.Dv().b(String.valueOf(SFFriendActions.SEND_A_REQUEST.ordinal()), "PostType", false));
        object.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.GetAllPlayersInGame.ordinal()), "PostGetPlayer", false));
        object.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.FriendsRegisteredActionManager.ordinal()), "PostAdd", false));
        object.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.FriendsRegisteredActionManager.ordinal()), "PostSave", false));
        node.appendChild((Node)object);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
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
    protected void e() {
        this.frY = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

