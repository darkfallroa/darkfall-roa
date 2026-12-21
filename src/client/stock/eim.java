// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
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

public class eim
extends ehj {
    private static final int achv = 0;
    private static final int achw = 0;
    private static final int achx = 1;
    private static final int achy = 2;
    private static final int achz = 3;
    private static final int acia = 4;
    private static final int acib = 5;
    private List dic = ner.rzj();

    public eim(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        this.kog();
    }

    private void kog() {
        int n;
        int n2 = this.knu().abob.kle().getObjectSpaceGUID();
        String string = "player_friend_requests";
        String string2 = "login_characters";
        Object object = "";
        Object object2 = "";
        String string3 = " LIMIT " + this.lfq + ",20";
        String string4 = " inner join login_characters on  RequestList.CharacterID = login_characters.CharacterID And RequestList.WorldID     = login_characters.WorldID And RequestList.GameID      = login_characters.GameID";
        if (this.acdl != null && this.aayr != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.acdl))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case PLAYER_NAME: {
                    object = " And  (LastName Like '%" + this.aayr + "%' Or FirstName Like '%" + this.aayr + "%')";
                    break;
                }
            }
        }
        if (this.lft != null && this.lfs != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.lft))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case PLAYER_NAME: 
                case GENDER: 
                case RACE: {
                    String string5 = SFDarkfallConfig.bqn(this.lft);
                    if (string5 == null) break;
                    object2 = " Order By " + string5 + " " + this.lfs;
                    break;
                }
            }
        }
        String string6 = "Select RequestList.CharacterID,LastName,FirstName,Race,Gender,(SELECT Count(RequestList.CharacterID) From  (Select WorldID,GameID,CharacterID From player_friend_requests Where player_friend_requests.GameID      = " + abkw + " And   player_friend_requests.WorldID     = " + abkx + " And   player_friend_requests.SenderCharacterID = " + n2 + ") As RequestList  inner join login_characters on  RequestList.CharacterID = login_characters.CharacterID And RequestList.WorldID     = login_characters.WorldID And RequestList.GameID      = login_characters.GameID" + (String)object + ") As TotalRows From  (Select WorldID,GameID,CharacterID From player_friend_requests Where player_friend_requests.GameID      = " + abkw + " And   player_friend_requests.WorldID     = " + abkx + " And   player_friend_requests.SenderCharacterID = " + n2 + ") As RequestList  inner join login_characters on  RequestList.CharacterID = login_characters.CharacterID And RequestList.WorldID     = login_characters.WorldID And RequestList.GameID      = login_characters.GameID" + (String)object + (String)object2 + string3;
        this.aag(string6, 0, "Darkfall");
    }

    private void aag(String string, int n, String string2) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg(string2);
        mam2.blh(string);
        mam2.dmf(n);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (noo2.lrj() != 0) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        int n = man2.qqw();
        switch (n) {
            case 0: {
                this.aab(nopArray, nohArray);
            }
        }
    }

    private void aab(nop[] nopArray, noh[] nohArray) {
        this.lfu = nopArray.length;
        if (this.lfu == 0) {
            this.kls();
            this.kjz();
            return;
        }
        eio eio2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            eio2 = new eio(this);
            block11: for (int j = 0; j < nojArray.length; ++j) {
                try {
                    switch (j) {
                        case 0: {
                            eio2.dfe = Integer.parseInt(nojArray[j].toString());
                            break;
                        }
                        case 1: {
                            eio2.LastName = nojArray[j].toString();
                            break;
                        }
                        case 2: {
                            eio2.FirstName = nojArray[j].toString();
                            break;
                        }
                        case 3: {
                            eio2.jhw = SFDarkfallConstants.aal(Integer.valueOf(nojArray[j].toString()));
                            break;
                        }
                        case 4: {
                            eio2.jgz = SFDarkfallConstants.aau(Integer.valueOf(nojArray[j].toString()));
                            break;
                        }
                        case 5: {
                            if (this.lfv != 0) continue block11;
                            this.lfv = Integer.valueOf(nojArray[j].toString());
                            break;
                        }
                        default: {
                            nhv.aav(5, "SFPlayerJournalFriendsRequestsManager", "handleFriendsListQueryResponse() Unknown SQL Field [" + nohArray[j].getClass().getName() + "]");
                            break;
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    nhv.aav(5, "SFPlayerJournalFriendsRequestsManager CharacterID :", nohArray[j].getName() + "  Value: " + nojArray[j].toString());
                }
            }
            this.dic.add(eio2);
        }
        assert (this.dic.size() == this.lfu) : "Corrupted data in db table";
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Object object;
        Object object22;
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.FriendsMyRequestsHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.FriendsMyRequestsHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Players", true);
        for (Object object22 : this.dic) {
            int n = ((eio)object22).dfe;
            object = ((eio)object22).LastName;
            String string = ((eio)object22).FirstName;
            String string2 = ((eio)object22).jhw;
            String string3 = ((eio)object22).jgz;
            Element element2 = this.kka().aal("Player", false);
            element2.appendChild(this.kka().aax(n, false));
            element2.appendChild(this.kka().aac((String)object + " " + string, "FullName", false));
            element2.appendChild(this.kka().aac(string2, "Race", false));
            element2.appendChild(this.kka().aac(string3, "Gender", false));
            element.appendChild(element2);
            Element element3 = this.kka().aal("RemoveNode", false);
            Element element4 = this.kka().aal("Remove", false);
            element4.appendChild(this.kka().aac("Remove", "RemoveName", false));
            element4.appendChild(this.kka().aac(String.valueOf(1), "RemoveIndex", false));
            element3.appendChild(element4);
            element2.appendChild(element3);
        }
        node.appendChild(element);
        Element element5 = this.kka().aal("PostData", false);
        element5.appendChild(this.kka().aac(String.valueOf(SFWebGateJournalRequest.FriendsRequestsActionManager.ordinal()), "PostSave", false));
        element5.appendChild(this.kka().aac(String.valueOf(SFFriendActions.REMOVE_MY_REQUESTS.ordinal()), "PostType", false));
        node.appendChild(element5);
        object22 = this.kka().aal("Actions", false);
        Element element6 = this.kka().aal("Action", false);
        element6.appendChild(this.kka().aac("Remove", "ActionName", false));
        element6.appendChild(this.kka().aac(String.valueOf(0), "ActionCheck", false));
        element6.appendChild(this.kka().aac(String.valueOf(1), "ActionIndex", false));
        object22.appendChild(element6);
        object = this.kka().aal("Action", false);
        object.appendChild(this.kka().aac("Ignore", "ActionName", false));
        object.appendChild(this.kka().aac(String.valueOf(1), "ActionCheck", false));
        object.appendChild(this.kka().aac(String.valueOf(-1), "ActionIndex", false));
        object22.appendChild((Node)object);
        node.appendChild((Node)object22);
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
        this.MessageDelegator.aoi(this.getGUID());
    }
}

