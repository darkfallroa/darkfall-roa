// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class jdc
extends mh {
    private int jwb = SFWebGateClanRequest.RostersRosterFightingHarvester.ordinal();
    private SFWebGateClanRequest jwc = null;
    private int[] mT;
    private static final int bBq = 0;
    private static final int bBr = 1;
    private static final int uX = 2;
    private static final int uY = 3;
    private static final int TIME = 4;
    private static final int mS = 5;
    private List q = kvs.cgy();

    public jdc(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        SFGUID sFGUID = this.bMN().eKK;
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.mT = this.bMO().bxO();
        if (this.mT == null || this.mT.length < 1) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (sFGUID == null || !sFGUID.equals(this.L)) {
            this.cN(SFClanAccessLevelType.NoMember.ordinal());
            return;
        }
        this.cN(this.bMN().coM);
    }

    private void cN(int n2) {
        this.jwb = this.Du();
        SFWebGateClanRequest sFWebGateClanRequest = SFWebGateClanRequest.getRequestByType(this.jwb);
        int n3 = sFWebGateClanRequest.getRequiredAccessLevel().ordinal();
        if (n2 < n3) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        String string = this.bOD();
        if (string == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    private String bOD() {
        this.jwc = SFWebGateClanRequest.getRequestByType(this.jwb);
        String string = "login_characters";
        String string2 = "historic_characters";
        String string3 = "player_info";
        String string4 = "clan_names";
        String string5 = "clan_war_player_kill_counter";
        String string6 = "clan_war_player_gank_counter";
        String string7 = "clan_member_revive_counter";
        long l2 = this.bMN().eKK.getGUID();
        String string8 = null;
        String string9 = "";
        switch (this.jwc) {
            case RostersRosterFightingMemberStatsHarvester: {
                string8 = "clan_war_player_kill_counter";
                string9 = "Target";
                break;
            }
            case RostersRosterGankingMemberStatsHarvester: {
                string8 = "clan_war_player_gank_counter";
                string9 = "Target";
                break;
            }
            case RostersRosterSupportMemberStatsHarvester: {
                string8 = "clan_member_revive_counter";
                string9 = "";
                break;
            }
        }
        if (string8 == null) {
            return null;
        }
        String string10 = " Left join login_characters on login_characters.CharacterID   = " + string8 + ".TargetCharacterID" + " And " + "login_characters" + ".GameID        = " + string8 + ".GameID" + " And " + "login_characters" + ".WorldID       = " + string8 + ".WorldID" + " Left join " + "historic_characters" + " on " + "historic_characters" + ".CharacterID   = " + string8 + ".TargetCharacterID" + " And " + "historic_characters" + ".GameID        = " + string8 + ".GameID" + " And " + "historic_characters" + ".WorldID       = " + string8 + ".WorldID" + " Left join " + "player_info" + " on " + "player_info" + ".CharacterID   = " + string8 + ".TargetCharacterID" + " And " + "player_info" + ".GameID        = " + string8 + ".GameID" + " And " + "player_info" + ".WorldID       = " + string8 + ".WorldID";
        String string11 = " Left Join clan_names On  clan_names.ClanGUID=" + string8 + "." + string9 + "ClanGUID" + " And " + "clan_names" + ".GameID=" + string8 + ".GameID" + " And " + "clan_names" + ".WorldID=" + string8 + ".WorldID";
        String string12 = "(SELECT COUNT(*) FROM  " + string8 + string10 + string11 + " WHERE " + string8 + ".GameID=" + bba + " AND   " + string8 + ".WorldID=" + bbb + " AND   " + string8 + ".ClanGUID=" + l2 + " AND   " + string8 + ".CharacterID=" + this.mT[0] + ")" + " AS ROWS";
        String string13 = "SELECT If(" + string8 + ".TargetCharacterID<" + 10000000 + ",concat(" + "login_characters" + ".FirstName," + "' '" + "," + "login_characters" + ".LastName)" + ",concat(" + "historic_characters" + ".FirstName," + "' '" + "," + "historic_characters" + ".LastName)) As PlayerName," + "if(" + string8 + ".TargetCharacterID<" + 10000000 + "," + "player_info" + ".Rank," + "-1) As Rank," + "if(" + string8 + ".TargetCharacterID<" + 10000000 + "," + "clan_names" + ".ClanName," + "'') As ClanName," + "Counter,Timestamp," + string12 + " From " + string8 + string10 + string11 + " WHERE " + string8 + ".GameID=" + bba + " AND   " + string8 + ".WorldID=" + bbb + " AND   " + string8 + ".ClanGUID=" + l2 + " AND   " + string8 + ".CharacterID=" + this.mT[0] + " LIMIT " + this.tK + "," + 20;
        return string13;
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        this.tP = hiuArray.length;
        if (hiuArray.length == 0) {
            this.d();
            this.Dt();
            return;
        }
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            hci hci2 = new hci(this);
            for (int i3 = 0; i3 < cznArray.length; ++i3) {
                try {
                    switch (i3) {
                        case 0: {
                            hci2.cV = cznArray[i3].toString();
                            break;
                        }
                        case 1: {
                            hci2.fZr = cznArray[i3].toString() == null || cznArray[i3].toString().trim().equals("") ? SFClanAccessLevelType.NoMember.getAccessLevelName() : SFClanAccessLevelType.getValueByOrdinal(Integer.parseInt(cznArray[i3].toString())).getAccessLevelName();
                            break;
                        }
                        case 2: {
                            hci2.K = cznArray[i3].toString();
                            break;
                        }
                        case 3: {
                            hci2.clS = cznArray[i3].toString();
                            break;
                        }
                        case 4: {
                            hci2.csE = cznArray[i3].toString();
                            break;
                        }
                        case 5: {
                            if (this.tQ != 0) break;
                            this.tQ = Integer.parseInt(cznArray[i3].toString());
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
            this.q.add(hci2);
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        String string = "";
        switch (this.jwc) {
            case RostersRosterFightingMemberStatsHarvester: {
                string = SFWebGateClanRequest.RostersRosterFightingMemberStatsHarvester.getName();
                break;
            }
            case RostersRosterSupportMemberStatsHarvester: {
                string = SFWebGateClanRequest.RostersRosterSupportMemberStatsHarvester.getName();
                break;
            }
            case RostersRosterGankingMemberStatsHarvester: {
                string = SFWebGateClanRequest.RostersRosterGankingMemberStatsHarvester.getName();
                break;
            }
        }
        Document document = (Document)fin.gdy.get(string);
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + string;
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Players", false);
        node.appendChild(element);
        for (int i2 = 0; i2 < this.q.size(); ++i2) {
            Element element2 = this.Dv().b("Player", false);
            hci hci2 = (hci)this.q.get(i2);
            String string2 = hci2.K;
            String string3 = hci2.fZr;
            String string4 = hci2.clS;
            String string5 = hci2.csE;
            element2.appendChild(this.Dv().b(hci2.cV, "FullName", false));
            element2.appendChild(this.Dv().b(string3, "RankName", false));
            element2.appendChild(this.Dv().b(string2, "ClanName", false));
            element2.appendChild(this.Dv().b(string4, "Number", false));
            element2.appendChild(this.Dv().b(string5, "TimeData", false));
            element.appendChild(element2);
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
        this.mT = null;
        this.q = null;
        this.jwc = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

