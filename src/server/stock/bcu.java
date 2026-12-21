// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class bcu
extends mh {
    private static final int bBp = 0;
    private static final int gU = 1;
    private static final int bBq = 2;
    private static final int uW = 3;
    private static final int bBr = 4;
    private static final int uY = 5;
    private static final int bBs = 6;
    private List bBt = kvs.cgy();

    public bcu(dzx dzx2) {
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
        if (sFGUID == null || !sFGUID.equals(this.L)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.cN(this.bMN().coM);
    }

    private void cN(int n2) {
        String string;
        if (!SFClanAccessLevelType.getValueByOrdinal(n2).canSeeSupport()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        String string2 = "clan_member_revive_counter_overview";
        String string3 = "login_characters";
        String string4 = "historic_characters";
        String string5 = "player_info";
        String string6 = "";
        if (this.tM != null && !this.tM.trim().isEmpty()) {
            string6 = " AND (if(clan_member_revive_counter_overview.CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) Like '%" + this.tM + "%')";
        }
        String string7 = "";
        if (this.tN != null && this.tO != null && (string = hip.lF(this.tO)) != null) {
            string7 = !string.equals("FirstName") ? " Order By " + string + " " + this.tN : " Order By if(clan_member_revive_counter_overview.CharacterID<10000000,login_characters.FirstName,historic_characters.FirstName)" + this.tN;
        }
        string = " Left join login_characters on login_characters.CharacterID   = clan_member_revive_counter_overview.CharacterID And login_characters.GameID        = clan_member_revive_counter_overview.GameID And login_characters.WorldID       = clan_member_revive_counter_overview.WorldID Left join historic_characters on historic_characters.CharacterID   = clan_member_revive_counter_overview.CharacterID And historic_characters.GameID        = clan_member_revive_counter_overview.GameID And historic_characters.WorldID       = clan_member_revive_counter_overview.WorldID Left join player_info on player_info.CharacterID   = clan_member_revive_counter_overview.CharacterID And player_info.GameID        = clan_member_revive_counter_overview.GameID And player_info.WorldID       = clan_member_revive_counter_overview.WorldID";
        String string8 = " LIMIT " + this.tK + "," + 20;
        String string9 = "Select Timestamp,clan_member_revive_counter_overview.CharacterID,if(clan_member_revive_counter_overview.CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) As PlayerName,if(clan_member_revive_counter_overview.CharacterID<10000000,player_info.ClanGUID,111111) As ClanGUID,if(clan_member_revive_counter_overview.CharacterID<10000000,player_info.Rank,-1) As Rank,Counter, (Select Count(*) From clan_member_revive_counter_overview" + string + " Where " + "clan_member_revive_counter_overview" + ".GameID   = " + bba + " And   " + "clan_member_revive_counter_overview" + ".WorldID  = " + bbb + " And   " + "clan_member_revive_counter_overview" + ".ClanGUID = " + this.bMN().eKK.getGUID() + " And Rank != 0" + string6 + ") AS ROWS FROM " + "clan_member_revive_counter_overview" + string + " Where " + "clan_member_revive_counter_overview" + ".GameID   = " + bba + " And  " + "clan_member_revive_counter_overview" + ".WorldID  = " + bbb + " And  " + "clan_member_revive_counter_overview" + ".ClanGUID = " + this.bMN().eKK.getGUID() + " And Rank != 0" + string6 + " Group By CharacterID " + string7 + string8;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string9);
        this.MessageDelegator.b(bck2);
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
            Object[] objectArray = hiuArray[i2].bqM();
            assert (lpsArray.length == objectArray.length);
            fej fej2 = new fej(this);
            for (int i3 = 0; i3 < objectArray.length; ++i3) {
                try {
                    switch (i3) {
                        case 0: {
                            fej2.csE = objectArray[i3].toString();
                            break;
                        }
                        case 1: {
                            fej2.M = Integer.parseInt(objectArray[i3].toString());
                            break;
                        }
                        case 2: {
                            fej2.cV = objectArray[i3].toString();
                            break;
                        }
                        case 3: {
                            String string = objectArray[i3].toString();
                            if (string == null || string.trim().equals("")) break;
                            fej2.fZq = SFGUID.fromLong(Long.parseLong(string));
                            break;
                        }
                        case 4: {
                            String string = objectArray[i3].toString();
                            if (string == null || string.trim().equals("")) break;
                            fej2.fZr = SFClanAccessLevelType.getValueByOrdinal(Integer.parseInt(string)).getAccessLevelName();
                            break;
                        }
                        case 5: {
                            fej2.bxF = Integer.parseInt(objectArray[i3].toString());
                            break;
                        }
                        case 6: {
                            this.tQ = Integer.parseInt(objectArray[i3].toString());
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c(5, "SFPlayerClanRosterSupportHarvester", "handleSqlResultMessage() Error " + Arrays.toString(objectArray));
                    dkh.c(5, "SFPlayerClanRosterSupportHarvester", "handleSqlResultMessage() Error " + numberFormatException.getMessage());
                }
            }
            this.bBt.add(fej2);
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.RostersRosterSupportHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.RostersRosterSupportHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("PostData", false);
        element.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.RostersRosterSupportMemberStatsHarvester.ordinal()), "PostLoad", false));
        node.appendChild(element);
        Element element2 = this.Dv().b("Players", false);
        node.appendChild(element2);
        for (int i2 = 0; i2 < this.bBt.size(); ++i2) {
            Element element3 = this.Dv().b("Player", false);
            fej fej2 = (fej)this.bBt.get(i2);
            int n3 = fej2.M;
            String string = fej2.csE;
            int n4 = fej2.bxF;
            String string2 = this.L.equals(fej2.fZq) ? fej2.fZr : SFClanAccessLevelType.NoMember.getAccessLevelName();
            element3.appendChild(this.Dv().d(n3, false));
            element3.appendChild(this.Dv().b(string2, "RankName", false));
            element3.appendChild(this.Dv().b(fej2.cV, "FullName", false));
            element3.appendChild(this.Dv().b(String.valueOf(n4), "Revives", false));
            element3.appendChild(this.Dv().b(string, "TimeData", false));
            element2.appendChild(element3);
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
        this.bBt = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

