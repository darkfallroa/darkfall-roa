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

public class eis
extends ehj {
    private static final int acip = 0;
    private static final int aciq = 1;
    private static final int acir = 2;
    private static final int acis = 3;
    private static final int acit = 4;
    private static final int aciu = 5;
    private List dic = ner.rzj();

    public eis(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        Object object;
        int n;
        int n2 = this.knu().abob.kle().getObjectSpaceGUID();
        String string = "player_friend_requests";
        String string2 = "login_characters";
        Object object2 = "";
        Object object3 = "";
        String string3 = " LIMIT " + this.lfq + ",20";
        String string4 = " inner join login_characters on  RequestList.SenderCharacterID = login_characters.CharacterID And RequestList.WorldID           = login_characters.WorldID And RequestList.GameID            = login_characters.GameID";
        if (this.acdl != null && this.aayr != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.acdl))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case PLAYER_NAME: {
                    object2 = " And  (LastName Like '%" + this.aayr + "%' Or FirstName Like '%" + this.aayr + "%')";
                    break;
                }
            }
        }
        if (this.lft != null && this.lfs != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.lft))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case PLAYER_NAME: 
                case GENDER: 
                case RACE: {
                    object = SFDarkfallConfig.bqn(this.lft);
                    if (object == null) break;
                    object3 = " Order By " + (String)object + " " + this.lfs;
                    break;
                }
            }
        }
        String string5 = "Select SenderCharacterID,LastName,FirstName,Race,Gender,(SELECT Count(SenderCharacterID) From  (Select WorldID,GameID,SenderCharacterID From player_friend_requests Where player_friend_requests.GameID      = " + abkw + " And   player_friend_requests.WorldID     = " + abkx + " And   player_friend_requests.CharacterID = " + n2 + ") As RequestList  inner join login_characters on  RequestList.SenderCharacterID = login_characters.CharacterID And RequestList.WorldID           = login_characters.WorldID And RequestList.GameID            = login_characters.GameID" + (String)object2 + ") As TotalRows From  (Select WorldID,GameID,SenderCharacterID From player_friend_requests Where player_friend_requests.GameID      = " + abkw + " And   player_friend_requests.WorldID     = " + abkx + " And   player_friend_requests.CharacterID = " + n2 + ") As RequestList  inner join login_characters on  RequestList.SenderCharacterID = login_characters.CharacterID And RequestList.WorldID           = login_characters.WorldID And RequestList.GameID            = login_characters.GameID" + (String)object2 + (String)object3 + string3;
        object = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        ((mam)object).blg("Darkfall_Read");
        ((mam)object).blh(string5);
        this.MessageDelegator.aab((SFMiddlewareMessage)object);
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
        this.aab(nopArray, nohArray);
    }

    private void aab(nop[] nopArray, noh[] nohArray) {
        this.lfu = nopArray.length;
        if (this.lfu == 0) {
            this.kls();
            this.kjz();
            return;
        }
        eiu eiu2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            eiu2 = new eiu(this);
            block11: for (int j = 0; j < nojArray.length; ++j) {
                try {
                    switch (j) {
                        case 0: {
                            eiu2.dfe = Integer.parseInt(nojArray[j].toString());
                            break;
                        }
                        case 1: {
                            eiu2.LastName = nojArray[j].toString();
                            break;
                        }
                        case 2: {
                            eiu2.FirstName = nojArray[j].toString();
                            break;
                        }
                        case 3: {
                            eiu2.jhw = SFDarkfallConstants.aal(Integer.valueOf(nojArray[j].toString()));
                            break;
                        }
                        case 4: {
                            eiu2.jgz = SFDarkfallConstants.aau(Integer.valueOf(nojArray[j].toString()));
                            break;
                        }
                        case 5: {
                            if (this.lfv != 0) continue block11;
                            this.lfv = Integer.valueOf(nojArray[j].toString());
                            break;
                        }
                        default: {
                            nhv.aav(5, "SFPlayerJournalFriendsRequestHarvester", "handleFriendsListQueryResponse() Unknown SQL Field [" + nohArray[j].getClass().getName() + "]");
                            break;
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    nhv.aav(5, "SFPlayerJournalFriendsRequestHarvester CharacterID :", nohArray[j].getName() + "  Value: " + nojArray[j].toString());
                }
            }
            this.dic.add(eiu2);
        }
        assert (this.dic.size() == this.lfu) : "Corrupted data in db table";
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Object object;
        Object object2;
        Object object32;
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.FriendsRequestsHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.FriendsRequestsHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Players", true);
        for (Object object32 : this.dic) {
            int n = ((eiu)object32).dfe;
            object2 = ((eiu)object32).LastName;
            object = ((eiu)object32).FirstName;
            String string = ((eiu)object32).jhw;
            String string2 = ((eiu)object32).jgz;
            Element element2 = this.kka().aal("Player", false);
            element2.appendChild(this.kka().aax(n, false));
            element2.appendChild(this.kka().aac((String)object2 + " " + (String)object, "FullName", false));
            element2.appendChild(this.kka().aac(string, "Race", false));
            element2.appendChild(this.kka().aac(string2, "Gender", false));
            element.appendChild(element2);
        }
        node.appendChild(element);
        Element element3 = this.kka().aal("PostData", false);
        element3.appendChild(this.kka().aac(String.valueOf(SFWebGateJournalRequest.FriendsRequestsActionManager.ordinal()), "PostSave", false));
        node.appendChild(element3);
        object32 = this.kka().aal("MemberActions", false);
        Element element4 = this.kka().aal("MemberAction", false);
        element4.appendChild(this.kka().aac("Accept", "MemberActionName", false));
        element4.appendChild(this.kka().aac(String.valueOf(SFFriendActions.ACCEPT_REQUEST.ordinal()), "MemberActionIndex", false));
        element4.appendChild(this.kka().aac("Accept", "MemberActionLabel", false));
        object32.appendChild(element4);
        object2 = this.kka().aal("MemberAction", false);
        object2.appendChild(this.kka().aac("Reject", "MemberActionName", false));
        object2.appendChild(this.kka().aac(String.valueOf(SFFriendActions.REJECT_REQUEST.ordinal()), "MemberActionIndex", false));
        object2.appendChild(this.kka().aac("Reject", "MemberActionLabel", false));
        object32.appendChild((Node)object2);
        object = this.kka().aal("MemberAction", false);
        object.appendChild(this.kka().aac("Ignore", "MemberActionName", false));
        object.appendChild(this.kka().aac(String.valueOf(SFFriendActions.IGNORE_PLAYER.ordinal()), "MemberActionIndex", false));
        object.appendChild(this.kka().aac("Ignore", "MemberActionLabel", false));
        object32.appendChild((Node)object);
        node.appendChild((Node)object32);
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
        this.dic = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

