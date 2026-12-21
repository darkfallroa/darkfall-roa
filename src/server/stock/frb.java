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

public class frb
extends afz {
    private static final int gU = 0;
    private static final int gW = 1;
    private static final int gV = 2;
    private static final int gX = 3;
    private static final int gY = 4;
    private static final int frX = 5;
    private List fuw = kvs.cgy();

    public frb(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        Object object;
        int n2;
        int n3 = this.bId().eNN.EC().getObjectSpaceGUID();
        String string = "player_friend_requests";
        String string2 = "login_characters";
        String string3 = "";
        String string4 = "";
        String string5 = " LIMIT " + this.tK + "," + 20;
        String string6 = " inner join login_characters on  RequestList.SenderCharacterID = login_characters.CharacterID And RequestList.WorldID           = login_characters.WorldID And RequestList.GameID            = login_characters.GameID";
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
                    object = hip.lF(this.tO);
                    if (object == null) break;
                    string4 = " Order By " + (String)object + " " + this.tN;
                    break;
                }
            }
        }
        String string7 = "Select SenderCharacterID,LastName,FirstName,Race,Gender,(SELECT Count(SenderCharacterID) From  (Select WorldID,GameID,SenderCharacterID From player_friend_requests Where player_friend_requests.GameID      = " + bba + " And   " + "player_friend_requests" + ".WorldID     = " + bbb + " And   " + "player_friend_requests" + ".CharacterID = " + n3 + ") As RequestList " + " inner join login_characters on  RequestList.SenderCharacterID = login_characters.CharacterID And RequestList.WorldID           = login_characters.WorldID And RequestList.GameID            = login_characters.GameID" + string3 + ") As TotalRows" + " From  (Select WorldID,GameID,SenderCharacterID From " + "player_friend_requests" + " Where " + "player_friend_requests" + ".GameID      = " + bba + " And   " + "player_friend_requests" + ".WorldID     = " + bbb + " And   " + "player_friend_requests" + ".CharacterID = " + n3 + ") As RequestList " + " inner join login_characters on  RequestList.SenderCharacterID = login_characters.CharacterID And RequestList.WorldID           = login_characters.WorldID And RequestList.GameID            = login_characters.GameID" + string3 + string4 + string5;
        object = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        ((bck)object).dw("Darkfall_Read");
        ((bck)object).dx(string7);
        this.MessageDelegator.b((SFMiddlewareMessage)object);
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
        this.b(hiuArray, lpsArray);
    }

    private void b(hiu[] hiuArray, lps[] lpsArray) {
        this.tP = hiuArray.length;
        if (this.tP == 0) {
            this.d();
            this.Dt();
            return;
        }
        kgd kgd2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            kgd2 = new kgd(this, null);
            block11: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                try {
                    switch (i3) {
                        case 0: {
                            kgd2.M = Integer.parseInt(cznArray[i3].toString());
                            break;
                        }
                        case 1: {
                            kgd2.LastName = cznArray[i3].toString();
                            break;
                        }
                        case 2: {
                            kgd2.FirstName = cznArray[i3].toString();
                            break;
                        }
                        case 3: {
                            kgd2.bhi = igs.Cq(Integer.valueOf(cznArray[i3].toString()));
                            break;
                        }
                        case 4: {
                            kgd2.bhj = igs.Cy(Integer.valueOf(cznArray[i3].toString()));
                            break;
                        }
                        case 5: {
                            if (this.tQ != 0) continue block11;
                            this.tQ = Integer.valueOf(cznArray[i3].toString());
                            break;
                        }
                        default: {
                            dkh.c(5, "SFPlayerJournalFriendsRequestHarvester", "handleFriendsListQueryResponse() Unknown SQL Field [" + lpsArray[i3].getClass().getName() + "]");
                            break;
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c(5, "SFPlayerJournalFriendsRequestHarvester CharacterID :", lpsArray[i3].getName() + "  Value: " + cznArray[i3].toString());
                }
            }
            this.fuw.add(kgd2);
        }
        assert (this.fuw.size() == this.tP) : "Corrupted data in db table";
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Object object;
        Object object2;
        Object object32;
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.FriendsRequestsHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.FriendsRequestsHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Players", true);
        for (Object object32 : this.fuw) {
            int n2 = ((kgd)object32).M;
            object2 = ((kgd)object32).LastName;
            object = ((kgd)object32).FirstName;
            String string = ((kgd)object32).bhi;
            String string2 = ((kgd)object32).bhj;
            Element element2 = this.Dv().b("Player", false);
            element2.appendChild(this.Dv().d(n2, false));
            element2.appendChild(this.Dv().b((String)object2 + " " + (String)object, "FullName", false));
            element2.appendChild(this.Dv().b(string, "Race", false));
            element2.appendChild(this.Dv().b(string2, "Gender", false));
            element.appendChild(element2);
        }
        node.appendChild(element);
        Element element3 = this.Dv().b("PostData", false);
        element3.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.FriendsRequestsActionManager.ordinal()), "PostSave", false));
        node.appendChild(element3);
        object32 = this.Dv().b("MemberActions", false);
        Element element4 = this.Dv().b("MemberAction", false);
        element4.appendChild(this.Dv().b("Accept", "MemberActionName", false));
        element4.appendChild(this.Dv().b(String.valueOf(SFFriendActions.ACCEPT_REQUEST.ordinal()), "MemberActionIndex", false));
        element4.appendChild(this.Dv().b("Accept", "MemberActionLabel", false));
        object32.appendChild(element4);
        object2 = this.Dv().b("MemberAction", false);
        object2.appendChild(this.Dv().b("Reject", "MemberActionName", false));
        object2.appendChild(this.Dv().b(String.valueOf(SFFriendActions.REJECT_REQUEST.ordinal()), "MemberActionIndex", false));
        object2.appendChild(this.Dv().b("Reject", "MemberActionLabel", false));
        object32.appendChild((Node)object2);
        object = this.Dv().b("MemberAction", false);
        object.appendChild(this.Dv().b("Ignore", "MemberActionName", false));
        object.appendChild(this.Dv().b(String.valueOf(SFFriendActions.IGNORE_PLAYER.ordinal()), "MemberActionIndex", false));
        object.appendChild(this.Dv().b("Ignore", "MemberActionLabel", false));
        object32.appendChild((Node)object);
        node.appendChild((Node)object32);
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
        this.fuw = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

