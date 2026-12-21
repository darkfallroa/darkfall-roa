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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class efr
extends ecb {
    private static final int abzm = 0;
    private static final int abzn = 1;
    private static final int abzo = 2;
    private static final int abzp = 3;
    private static final int abzq = 4;
    private static final int abzr = 5;
    private static final int abzs = 6;
    private List abzt = ner.rzj();

    public efr(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        SFGUID sFGUID = this.klx().abny;
        if (this.esz == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (sFGUID == null || !sFGUID.equals(this.esz)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.chq(this.klx().abnz);
    }

    private void chq(int n) {
        String string;
        if (!SFClanAccessLevelType.getValueByOrdinal(n).canSeeSupport()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        String string2 = "clan_member_revive_counter_overview";
        String string3 = "login_characters";
        String string4 = "historic_characters";
        String string5 = "player_info";
        Object object = "";
        if (this.aayr != null && !this.aayr.trim().isEmpty()) {
            object = " AND (if(clan_member_revive_counter_overview.CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) Like '%" + this.aayr + "%')";
        }
        Object object2 = "";
        if (this.lfs != null && this.lft != null && (string = SFDarkfallConfig.bqn(this.lft)) != null) {
            object2 = !string.equals("FirstName") ? " Order By " + string + " " + this.lfs : " Order By if(clan_member_revive_counter_overview.CharacterID<10000000,login_characters.FirstName,historic_characters.FirstName)" + this.lfs;
        }
        string = " Left join login_characters on login_characters.CharacterID   = clan_member_revive_counter_overview.CharacterID And login_characters.GameID        = clan_member_revive_counter_overview.GameID And login_characters.WorldID       = clan_member_revive_counter_overview.WorldID Left join historic_characters on historic_characters.CharacterID   = clan_member_revive_counter_overview.CharacterID And historic_characters.GameID        = clan_member_revive_counter_overview.GameID And historic_characters.WorldID       = clan_member_revive_counter_overview.WorldID Left join player_info on player_info.CharacterID   = clan_member_revive_counter_overview.CharacterID And player_info.GameID        = clan_member_revive_counter_overview.GameID And player_info.WorldID       = clan_member_revive_counter_overview.WorldID";
        String string6 = " LIMIT " + this.lfq + ",20";
        String string7 = "Select Timestamp,clan_member_revive_counter_overview.CharacterID,if(clan_member_revive_counter_overview.CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) As PlayerName,if(clan_member_revive_counter_overview.CharacterID<10000000,player_info.ClanGUID,111111) As ClanGUID,if(clan_member_revive_counter_overview.CharacterID<10000000,player_info.Rank,-1) As Rank,Counter, (Select Count(*) From clan_member_revive_counter_overview" + string + " Where clan_member_revive_counter_overview.GameID   = " + abkw + " And   clan_member_revive_counter_overview.WorldID  = " + abkx + " And   clan_member_revive_counter_overview.ClanGUID = " + this.klx().abny.getGUID() + " And Rank != 0" + (String)object + ") AS `ROWS` FROM clan_member_revive_counter_overview" + string + " Where clan_member_revive_counter_overview.GameID   = " + abkw + " And  clan_member_revive_counter_overview.WorldID  = " + abkx + " And  clan_member_revive_counter_overview.ClanGUID = " + this.klx().abny.getGUID() + " And Rank != 0" + (String)object + " Group By CharacterID " + (String)object2 + string6;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string7);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        this.lfu = nopArray.length;
        if (nopArray.length == 0) {
            this.kls();
            this.kjz();
            return;
        }
        for (int i = 0; i < nopArray.length; ++i) {
            Object[] objectArray = nopArray[i].sqn();
            assert (nohArray.length == objectArray.length);
            efs efs2 = new efs(this);
            for (int j = 0; j < objectArray.length; ++j) {
                try {
                    switch (j) {
                        case 0: {
                            efs2.abvg = objectArray[j].toString();
                            break;
                        }
                        case 1: {
                            efs2.dfe = Integer.parseInt(objectArray[j].toString());
                            break;
                        }
                        case 2: {
                            efs2.dqb = objectArray[j].toString();
                            break;
                        }
                        case 3: {
                            String string = objectArray[j].toString();
                            if (string == null || string.trim().equals("")) break;
                            efs2.abyx = SFGUID.fromLong(Long.parseLong(string));
                            break;
                        }
                        case 4: {
                            String string = objectArray[j].toString();
                            if (string == null || string.trim().equals("")) break;
                            efs2.abve = SFClanAccessLevelType.getValueByOrdinal(Integer.parseInt(string)).getAccessLevelName();
                            break;
                        }
                        case 5: {
                            efs2.geq = Integer.parseInt(objectArray[j].toString());
                            break;
                        }
                        case 6: {
                            this.lfv = Integer.parseInt(objectArray[j].toString());
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    nhv.aav(5, "SFPlayerClanRosterSupportHarvester", "handleSqlResultMessage() Error " + Arrays.toString(objectArray));
                    nhv.aav(5, "SFPlayerClanRosterSupportHarvester", "handleSqlResultMessage() Error " + numberFormatException.getMessage());
                }
            }
            this.abzt.add(efs2);
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.RostersRosterSupportHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.RostersRosterSupportHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("PostData", false);
        element.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.RostersRosterSupportMemberStatsHarvester.ordinal()), "PostLoad", false));
        node.appendChild(element);
        Element element2 = this.kka().aal("Players", false);
        node.appendChild(element2);
        for (int i = 0; i < this.abzt.size(); ++i) {
            Element element3 = this.kka().aal("Player", false);
            efs efs2 = (efs)this.abzt.get(i);
            int n2 = efs2.dfe;
            String string = efs2.abvg;
            int n3 = efs2.geq;
            String string2 = this.esz.equals(efs2.abyx) ? efs2.abve : SFClanAccessLevelType.NoMember.getAccessLevelName();
            element3.appendChild(this.kka().aax(n2, false));
            element3.appendChild(this.kka().aac(string2, "RankName", false));
            element3.appendChild(this.kka().aac(efs2.dqb, "FullName", false));
            element3.appendChild(this.kka().aac(String.valueOf(n3), "Revives", false));
            element3.appendChild(this.kka().aac(string, "TimeData", false));
            element2.appendChild(element3);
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
        this.abzt = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

