// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class zw
extends mh {
    private SFGUID abb = null;
    private Map abc = kvs.cgz();
    private List gZ = kvs.cgy();
    private Map abd = kvs.cgz();
    private int abe = 0;
    private static final int abf = 0;
    private static final int gW = 1;
    private static final int gV = 2;
    private static final int gX = 3;
    private static final int gY = 4;
    private static final int n = 5;
    private static final int mQ = 0;
    private static final int abg = 1;
    private Map abh = kvs.cgz();
    private boolean abi = false;

    public zw(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (!this.L.equals(this.bMN().eKK)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.cN(this.bMN().coM);
    }

    private void cN(int n2) {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(n2);
        int n3 = this.bMO().VA();
        this.abi = sFClanAccessLevelType.canRemoveBannedPlayer();
        if (SFClanMemberOperations.isValidOrdinal(n3)) {
            SFClanMemberOperations sFClanMemberOperations = SFClanMemberOperations.getValueByOrdinal(n3);
            switch (sFClanMemberOperations) {
                case MemberUnban: {
                    if (!this.abi) {
                        this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
                        this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
                        return;
                    }
                    this.qY();
                    return;
                }
            }
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (!sFClanAccessLevelType.canSeeClanControlsBannedPlayers()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            return;
        }
        this.qZ();
    }

    private void qY() {
        int[] nArray = this.bMO().bxO();
        String[] stringArray = this.bMO().bxM();
        if (nArray == null || nArray.length == 0 || nArray[0] == -1 || stringArray == null || stringArray.length == 0 || stringArray.length != nArray.length) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            int n2 = nArray[i2];
            String string = stringArray[i2];
            this.abb = bvd.jH(n2);
            afb afb2 = (afb)this.MessageDelegator.a(13836, this.getGUID(), this.L);
            afb2.q(this.bMN().eNN.EC());
            afb2.as(this.abb);
            afb2.dE(SFClanMemberOperations.MemberUnban.ordinal());
            afb2.dD(this.bMN().coM);
            afb2.j(this.abe);
            this.MessageDelegator.w(afb2);
            this.abd.put(this.abe, this.abb);
            ++this.abe;
            this.abh.put(this.abb, string);
        }
    }

    private void a(iml iml2) {
        int n2 = iml2.ac();
        String string = null;
        SFGUID sFGUID = (SFGUID)this.abd.remove(n2);
        if (sFGUID == null) {
            dkh.c(5, "SFPlayerClanBannedPlayersHarvester", "handleClanMemberManagementRequestMessage() MESSAGE TAG [" + n2 + "] NOT IN MAP");
            assert (false);
            return;
        }
        String string2 = (String)this.abh.get(sFGUID);
        switch (SFClanOperationsResult.getValueByOrdinal(iml2.Ol())) {
            case REQUESTING_PLAYER_NOT_CLANMEMBER: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]);
                this.abc.put(sFGUID, string);
                break;
            }
            case INVALID_ACCESS_LEVEL: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_ACCESS_LEVEL, new String[0]);
                this.abc.put(sFGUID, string);
                break;
            }
            case PLAYER_IS_NOT_BANNED: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_IS_NOT_BANNED, string2);
                this.abc.put(sFGUID, string);
                this.aC(sFGUID);
                break;
            }
            case PLAYER_UNBANNED: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_UNBANNED, string2);
                this.abc.put(sFGUID, string);
                this.aC(sFGUID);
                break;
            }
            default: {
                dkh.c(5, "SFPlayerClanBannedPlayersHarvester", "handleClanMemberManagementRequestMessage() UNKNOWN RESULT [" + iml2.Ol() + "]");
                assert (false);
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_RESULT, new String[0]);
                this.abc.put(sFGUID, string);
            }
        }
    }

    private void aC(SFGUID sFGUID) {
        assert (sFGUID != null);
        String string = "Delete  FROM clan_banned_list WHERE GameID=" + hip.bba + " AND   WorldID=" + hip.bbb + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + " AND   CharacterID=" + sFGUID.getObjectSpaceGUID();
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string);
        bck2.setContext(0);
        this.MessageDelegator.b(bck2);
        if (this.abd.isEmpty()) {
            this.gU();
            this.Dt();
        }
    }

    private void gU() {
        this.Dv().bi(this.Dw());
        Element element = this.Dv().b("ResultNode", true);
        for (Map.Entry entry : this.abc.entrySet()) {
            SFGUID sFGUID = (SFGUID)entry.getKey();
            String string = (String)entry.getValue();
            Element element2 = this.Dv().b("Result", false);
            element2.appendChild(this.Dv().d(sFGUID.getObjectSpaceGUID(), false));
            element2.appendChild(this.Dv().b(string, "Message", false));
            element.appendChild(element2);
        }
    }

    private void qZ() {
        String string;
        String string2 = "login_characters";
        String string3 = "clan_banned_list";
        String string4 = "";
        if (this.tM != null && !this.tM.trim().isEmpty()) {
            string4 = " AND (LastName LIKE '%" + this.tM + "%' || FirstName Like '%" + this.tM + "%')";
        }
        String string5 = "";
        if (this.tO != null && this.tN != null && (string = hip.lF(this.tO)) != null) {
            string5 = " Order By " + string + " " + this.tN;
        }
        string = " LIMIT " + this.tK + "," + 20;
        String string6 = " inner join " + string2 + " on " + string3 + ".CharacterID=" + string2 + ".CharacterID " + " And " + string3 + ".GameID=" + string2 + ".GameID " + " And " + string3 + ".WorldID=" + string2 + ".WorldID";
        String string7 = "SELECT " + string3 + ".CharacterID,LastName,FirstName,Race,Gender," + "(SELECT COUNT(*) FROM " + "clan_banned_list" + " WHERE GameID=" + hip.bba + " AND   WorldID=" + hip.bbb + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + string4 + ")" + " AS ROWS FROM " + "clan_banned_list" + string6 + " WHERE " + string3 + ".GameID=" + bba + " AND   " + string3 + ".WorldID=" + bbb + " AND ClanGUID=" + this.bMN().eKK.getGUID() + string4 + string5 + string;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string7);
        bck2.setContext(1);
        this.MessageDelegator.b(bck2);
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (ekn2.getContext() == 0) {
            if (hsy2.getErrorCode() != 0) {
                dkh.c(5, "SFPlayerClanBannedPlayersHarvester", "handleSqlResultMessage() REMOVE PLAYER FROM BANNED LIST FAILED.REQUESTING PLAYER " + this.bMN().eNN.EC());
                dkh.c(5, "SFPlayerClanBannedPlayersHarvester", "handleSqlResultMessage() REMOVE PLAYER FROM BANNED LIST FAILED.FOR CLAN " + this.bMN().eKK);
                dkh.c(5, "SFPlayerClanBannedPlayersHarvester", "handleSqlResultMessage() ERROR CODE " + hsy2.getErrorCode());
            }
            return;
        }
        this.tP = hiuArray.length;
        fwm fwm2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            fwm2 = new fwm(this);
            block11: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                try {
                    if (cznArray[i3] == null) continue;
                    switch (i3) {
                        case 0: {
                            fwm2.M = Integer.parseInt(cznArray[i3].toString());
                            break;
                        }
                        case 1: {
                            String string;
                            fwm2.LastName = string = cznArray[i3].toString();
                            break;
                        }
                        case 2: {
                            String string;
                            fwm2.FirstName = string = cznArray[i3].toString();
                            break;
                        }
                        case 3: {
                            String string;
                            int n2 = Integer.valueOf(cznArray[i3].toString());
                            fwm2.bhi = string = igs.Cq(n2);
                            break;
                        }
                        case 4: {
                            String string;
                            int n3 = Integer.valueOf(cznArray[i3].toString());
                            fwm2.bhj = string = igs.Cy(n3);
                            break;
                        }
                        case 5: {
                            if (this.tQ != 0) continue block11;
                            this.tQ = Integer.valueOf(cznArray[i3].toString());
                            break;
                        }
                        default: {
                            assert (false) : "Field Value:" + cznArray[i3].toString();
                            continue block11;
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
            this.gZ.add(fwm2);
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Object object;
        Object object2;
        Object object3;
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.BannedPlayersHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.BannedPlayersHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.bMN().eKK);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Players", true);
        for (int i2 = 0; i2 < this.gZ.size(); ++i2) {
            object3 = (fwm)this.gZ.get(i2);
            object2 = ((fwm)object3).LastName;
            object = ((fwm)object3).FirstName;
            String string = ((fwm)object3).bhi;
            String string2 = ((fwm)object3).bhj;
            Element element2 = this.Dv().b("Player", false);
            element2.appendChild(this.Dv().d(((fwm)object3).M, false));
            element2.appendChild(this.Dv().b((String)object + " " + (String)object2, "FullName", false));
            element2.appendChild(this.Dv().b(string, "Race", false));
            element2.appendChild(this.Dv().b(string2, "Gender", false));
            element.appendChild(element2);
        }
        node.appendChild(element);
        Element element3 = this.Dv().b("BannedActions", false);
        node.appendChild(element3);
        if (this.abi) {
            object3 = this.Dv().b("PostData", false);
            object3.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.BannedPlayersHarvester.ordinal()), "PostSave", false));
            object3.appendChild(this.Dv().b(String.valueOf(SFClanMemberOperations.MemberUnban.ordinal()), "PostType", false));
            node.appendChild((Node)object3);
            object2 = this.Dv().b("BannedAction", false);
            object2.appendChild(this.Dv().b(SFClanMemberOperations.MemberBan.getName(), "BannedActionName", false));
            object2.appendChild(this.Dv().b(String.valueOf(0), "BannedActionCheck", false));
            object2.appendChild(this.Dv().b(String.valueOf(SFClanMemberOperations.MemberBan.ordinal()), "BannedActionIndex", false));
            element3.appendChild((Node)object2);
            object = this.Dv().b("BannedAction", false);
            object.appendChild(this.Dv().b(SFClanMemberOperations.MemberUnban.getName(), "BannedActionName", false));
            object.appendChild(this.Dv().b(String.valueOf(1), "BannedActionCheck", false));
            object.appendChild(this.Dv().b(String.valueOf(SFClanMemberOperations.MemberUnban.ordinal()), "BannedActionIndex", false));
            element3.appendChild((Node)object);
        } else {
            object3 = this.Dv().b("GridHiddenColumns", false);
            object2 = this.Dv().b("", "GridHiddenColumn", false);
            object2.setAttribute("Index".toLowerCase(), "BannedActions");
            object3.appendChild((Node)object2);
            node.appendChild((Node)object3);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.Dt();
                break;
            }
            case 13837: {
                this.a((iml)sFMessageBase);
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
        this.abd = null;
        this.abb = null;
        this.abc = null;
        this.gZ = null;
        this.abh = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

