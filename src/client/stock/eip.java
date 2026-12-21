// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.framework.webgate.journal.harvester.SFFriendActions;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class eip
extends ehj {
    private static final int acie = 0;
    private static final int acif = 1;
    private static final int acig = 2;
    private static final int acih = 3;
    private static final int acii = 4;
    private static final int acij = 5;
    private static final int acik = 6;
    private Map acil = ner.rzk();

    public eip(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        int n;
        String string = "player_friend_list";
        String string2 = "login_characters";
        String string3 = "login_character_state";
        Object object = "";
        Object object2 = "";
        String string4 = " LIMIT " + this.lfq + ",20";
        String string5 = " inner join login_characters on  player_friend_list.FriendCharacterID = login_characters.CharacterID And player_friend_list.WorldID           = login_characters.WorldID And player_friend_list.GameID            = login_characters.GameID inner join login_character_state on  player_friend_list.FriendCharacterID = login_character_state.CharacterID And player_friend_list.WorldID           = login_character_state.WorldID And player_friend_list.GameID            = login_character_state.GameID";
        if (this.acdl != null && this.aayr != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.acdl))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case PLAYER_NAME: {
                    String[] stringArray = this.aayr.split(" ");
                    if (stringArray.length == 2 && stringArray[0] != null && stringArray[1] != null) {
                        object = " And  (LastName Like '%" + stringArray[1] + "%' && FirstName Like '%" + stringArray[0] + "%')";
                        break;
                    }
                    object = " And  (LastName Like '%" + this.aayr + "%' || FirstName Like '%" + this.aayr + "%')";
                    break;
                }
            }
        }
        if (SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.lft)) && this.lfs != null) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case PLAYER_NAME: {
                    object2 = " Order By LastName " + this.lfs;
                    break;
                }
                case GENDER: {
                    object2 = " Order By Gender " + this.lfs;
                    break;
                }
                case RACE: {
                    object2 = " Order By Race " + this.lfs;
                    break;
                }
                case GAME_STATUS: {
                    object2 = " Order By State " + this.lfs;
                    break;
                }
            }
        }
        int n2 = this.knu().abob.kle().getObjectSpaceGUID();
        String string6 = "Select FriendCharacterID,LastName,FirstName,Race,Gender,State,(SELECT Count(FriendCharacterID) From player_friend_list Where player_friend_list.CharacterID = " + n2 + " And   player_friend_list.GameID      = " + abkw + " And   player_friend_list.WorldID     = " + abkx + (String)object + ") As TotalRows  From  player_friend_list inner join login_characters on  player_friend_list.FriendCharacterID = login_characters.CharacterID And player_friend_list.WorldID           = login_characters.WorldID And player_friend_list.GameID            = login_characters.GameID inner join login_character_state on  player_friend_list.FriendCharacterID = login_character_state.CharacterID And player_friend_list.WorldID           = login_character_state.WorldID And player_friend_list.GameID            = login_character_state.GameID Where player_friend_list.CharacterID = " + n2 + " And   player_friend_list.GameID      = " + abkw + " And   player_friend_list.WorldID     = " + abkx + (String)object + (String)object2 + string4;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string6);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            assert (false);
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (noo2.lrj() != 0) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        this.aab(nopArray, nohArray);
    }

    private void aab(nop[] nopArray, noh[] nohArray) {
        this.lfu = nopArray.length;
        if (this.lfu == 0) {
            this.kls();
            this.kjz();
            return;
        }
        eir eir2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            eir2 = new eir(this);
            for (int j = 0; j < nojArray.length; ++j) {
                try {
                    switch (j) {
                        case 0: {
                            eir2.dfe = Integer.parseInt(nojArray[j].toString());
                            break;
                        }
                        case 1: {
                            eir2.LastName = nojArray[j].toString();
                            break;
                        }
                        case 2: {
                            eir2.FirstName = nojArray[j].toString();
                            break;
                        }
                        case 3: {
                            eir2.jhw = SFDarkfallConstants.aal(Integer.valueOf(nojArray[j].toString()));
                            break;
                        }
                        case 4: {
                            eir2.jgz = SFDarkfallConstants.aau(Integer.valueOf(nojArray[j].toString()));
                            break;
                        }
                        case 5: {
                            int n = Integer.valueOf(nojArray[j].toString());
                            eir2.acio = n == SFDarkfallConfig.bpjq ? "Online" : "Offline";
                            break;
                        }
                        case 6: {
                            if (this.lfv != 0) break;
                            this.lfv = Integer.valueOf(nojArray[j].toString());
                            break;
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
            SFGUID sFGUID = net.dwn(eir2.dfe);
            this.acil.put(sFGUID, eir2);
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Object object;
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.FriendsRegisteredHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.FriendsRegisteredHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Players", true);
        for (Map.Entry object22 : this.acil.entrySet()) {
            object = (eir)object22.getValue();
            String string = ((eir)object).LastName;
            String string2 = ((eir)object).FirstName;
            String string3 = ((eir)object).jhw;
            String string4 = ((eir)object).jgz;
            Element element2 = this.kka().aal("Player", false);
            element2.appendChild(this.kka().aax(((eir)object).dfe, false));
            element2.appendChild(this.kka().aac(string2 + " " + string, "FullName", false));
            element2.appendChild(this.kka().aac(string3, "Race", false));
            element2.appendChild(this.kka().aac(string4, "Gender", false));
            element2.appendChild(this.kka().aac(((eir)object).acio, "Status", false));
            Element element3 = this.kka().aal("RemoveNode", false);
            Element element4 = this.kka().aal("Remove", false);
            element4.appendChild(this.kka().aac("Remove", "RemoveName", false));
            element4.appendChild(this.kka().aac(String.valueOf(SFFriendActions.REMOVE_FROM_FRIENDS.ordinal()), "RemoveIndex", false));
            element3.appendChild(element4);
            element2.appendChild(element3);
            element.appendChild(element2);
        }
        node.appendChild(element);
        Element element5 = this.kka().aal("RemoveNode", false);
        Element element6 = this.kka().aal("Remove", false);
        element6.appendChild(this.kka().aac("Remove", "RemoveName", false));
        element6.appendChild(this.kka().aac(String.valueOf(SFFriendActions.REMOVE_FROM_FRIENDS.ordinal()), "RemoveIndex", false));
        element5.appendChild(element6);
        node.appendChild(element5);
        object = this.kka().aal("PostData", false);
        object.appendChild(this.kka().aac(String.valueOf(SFFriendActions.SEND_A_REQUEST.ordinal()), "PostType", false));
        object.appendChild(this.kka().aac(String.valueOf(SFWebGateJournalRequest.GetAllPlayersInGame.ordinal()), "PostGetPlayer", false));
        object.appendChild(this.kka().aac(String.valueOf(SFWebGateJournalRequest.FriendsRegisteredActionManager.ordinal()), "PostAdd", false));
        object.appendChild(this.kka().aac(String.valueOf(SFWebGateJournalRequest.FriendsRegisteredActionManager.ordinal()), "PostSave", false));
        node.appendChild((Node)object);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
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
                this.aak((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void kiy() {
        this.acil = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

