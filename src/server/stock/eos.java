// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.framework.webgate.journal.harvester.SFFriendActions;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

public class eos
extends afz {
    private static final int YN = 0;
    private static final int gU = 0;
    private static final int gW = 1;
    private static final int gV = 2;
    private static final int gX = 3;
    private static final int gY = 4;
    private static final int frX = 5;
    private List fuw = kvs.cgy();

    public eos(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        this.aFs();
    }

    private void aFs() {
        int n2;
        int n3 = this.bId().eNN.EC().getObjectSpaceGUID();
        String string = "player_friend_requests";
        String string2 = "login_characters";
        String string3 = "";
        String string4 = "";
        String string5 = " LIMIT " + this.tK + "," + 20;
        String string6 = " inner join login_characters on  RequestList.CharacterID = login_characters.CharacterID And RequestList.WorldID     = login_characters.WorldID And RequestList.GameID      = login_characters.GameID";
        if (this.aqf != null && this.tM != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.aqf))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case PLAYER_NAME: {
                    string3 = " And  (LastName Like '%" + this.tM + "%' Or FirstName Like '%" + this.tM + "%')";
                    break;
                }
            }
        }
        if (this.tO != null && this.tN != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.tO))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case PLAYER_NAME: 
                case GENDER: 
                case RACE: {
                    String string7 = hip.lF(this.tO);
                    if (string7 == null) break;
                    string4 = " Order By " + string7 + " " + this.tN;
                    break;
                }
            }
        }
        String string8 = "Select RequestList.CharacterID,LastName,FirstName,Race,Gender,(SELECT Count(RequestList.CharacterID) From  (Select WorldID,GameID,CharacterID From player_friend_requests Where player_friend_requests.GameID      = " + bba + " And   " + "player_friend_requests" + ".WorldID     = " + bbb + " And   " + "player_friend_requests" + ".SenderCharacterID = " + n3 + ") As RequestList " + " inner join login_characters on  RequestList.CharacterID = login_characters.CharacterID And RequestList.WorldID     = login_characters.WorldID And RequestList.GameID      = login_characters.GameID" + string3 + ") As TotalRows" + " From  (Select WorldID,GameID,CharacterID From " + "player_friend_requests" + " Where " + "player_friend_requests" + ".GameID      = " + bba + " And   " + "player_friend_requests" + ".WorldID     = " + bbb + " And   " + "player_friend_requests" + ".SenderCharacterID = " + n3 + ") As RequestList " + " inner join login_characters on  RequestList.CharacterID = login_characters.CharacterID And RequestList.WorldID     = login_characters.WorldID And RequestList.GameID      = login_characters.GameID" + string3 + string4 + string5;
        this.a(string8, 0, "Darkfall");
    }

    private void a(String string, int n2, String string2) {
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw(string2);
        bck2.dx(string);
        bck2.setContext(n2);
        this.MessageDelegator.b(bck2);
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (hsy2.getErrorCode() != 0) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        int n2 = ekn2.getContext();
        switch (n2) {
            case 0: {
                this.b(hiuArray, lpsArray);
            }
        }
    }

    private void b(hiu[] hiuArray, lps[] lpsArray) {
        this.tP = hiuArray.length;
        if (this.tP == 0) {
            this.d();
            this.Dt();
            return;
        }
        hae hae2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            hae2 = new hae(this, null);
            block11: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                try {
                    switch (i3) {
                        case 0: {
                            hae2.M = Integer.parseInt(cznArray[i3].toString());
                            break;
                        }
                        case 1: {
                            hae2.LastName = cznArray[i3].toString();
                            break;
                        }
                        case 2: {
                            hae2.FirstName = cznArray[i3].toString();
                            break;
                        }
                        case 3: {
                            hae2.bhi = igs.Cq(Integer.valueOf(cznArray[i3].toString()));
                            break;
                        }
                        case 4: {
                            hae2.bhj = igs.Cy(Integer.valueOf(cznArray[i3].toString()));
                            break;
                        }
                        case 5: {
                            if (this.tQ != 0) continue block11;
                            this.tQ = Integer.valueOf(cznArray[i3].toString());
                            break;
                        }
                        default: {
                            dkh.c(5, "SFPlayerJournalFriendsRequestsManager", "handleFriendsListQueryResponse() Unknown SQL Field [" + lpsArray[i3].getClass().getName() + "]");
                            break;
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c(5, "SFPlayerJournalFriendsRequestsManager CharacterID :", lpsArray[i3].getName() + "  Value: " + cznArray[i3].toString());
                }
            }
            this.fuw.add(hae2);
        }
        assert (this.fuw.size() == this.tP) : "Corrupted data in db table";
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Object object;
        Object object22;
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.FriendsMyRequestsHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.FriendsMyRequestsHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Players", true);
        for (Object object22 : this.fuw) {
            int n2 = ((hae)object22).M;
            object = ((hae)object22).LastName;
            String string = ((hae)object22).FirstName;
            String string2 = ((hae)object22).bhi;
            String string3 = ((hae)object22).bhj;
            Element element2 = this.Dv().b("Player", false);
            element2.appendChild(this.Dv().d(n2, false));
            element2.appendChild(this.Dv().b((String)object + " " + string, "FullName", false));
            element2.appendChild(this.Dv().b(string2, "Race", false));
            element2.appendChild(this.Dv().b(string3, "Gender", false));
            element.appendChild(element2);
            Element element3 = this.Dv().b("RemoveNode", false);
            Element element4 = this.Dv().b("Remove", false);
            element4.appendChild(this.Dv().b("Remove", "RemoveName", false));
            element4.appendChild(this.Dv().b(String.valueOf(1), "RemoveIndex", false));
            element3.appendChild(element4);
            element2.appendChild(element3);
        }
        node.appendChild(element);
        Element element5 = this.Dv().b("PostData", false);
        element5.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.FriendsRequestsActionManager.ordinal()), "PostSave", false));
        element5.appendChild(this.Dv().b(String.valueOf(SFFriendActions.REMOVE_MY_REQUESTS.ordinal()), "PostType", false));
        node.appendChild(element5);
        object22 = this.Dv().b("Actions", false);
        Element element6 = this.Dv().b("Action", false);
        element6.appendChild(this.Dv().b("Remove", "ActionName", false));
        element6.appendChild(this.Dv().b(String.valueOf(0), "ActionCheck", false));
        element6.appendChild(this.Dv().b(String.valueOf(1), "ActionIndex", false));
        object22.appendChild(element6);
        object = this.Dv().b("Action", false);
        object.appendChild(this.Dv().b("Ignore", "ActionName", false));
        object.appendChild(this.Dv().b(String.valueOf(1), "ActionCheck", false));
        object.appendChild(this.Dv().b(String.valueOf(-1), "ActionIndex", false));
        object22.appendChild((Node)object);
        node.appendChild((Node)object22);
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
        this.MessageDelegator.bv(this.getGUID());
    }
}

