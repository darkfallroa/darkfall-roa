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

public class edu
extends ecb {
    private int abus = SFWebGateClanRequest.RostersRosterFightingHarvester.ordinal();
    private SFWebGateClanRequest abut = null;
    private int[] abuu;
    private static final int abuv = 0;
    private static final int abuw = 1;
    private static final int abux = 2;
    private static final int abuy = 3;
    private static final int abuz = 4;
    private static final int abva = 5;
    private List abvb = ner.rzj();

    public edu(ecf ecf2) {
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
        this.abuu = this.kly().kkq();
        if (this.abuu == null || this.abuu.length < 1) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (sFGUID == null || !sFGUID.equals(this.esz)) {
            this.chq(SFClanAccessLevelType.NoMember.ordinal());
            return;
        }
        this.chq(this.klx().abnz);
    }

    private void chq(int n) {
        this.abus = this.fin();
        SFWebGateClanRequest sFWebGateClanRequest = SFWebGateClanRequest.getRequestByType(this.abus);
        int n2 = sFWebGateClanRequest.getRequiredAccessLevel().ordinal();
        if (n < n2) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        String string = this.kjf();
        if (string == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private String kjf() {
        this.abut = SFWebGateClanRequest.getRequestByType(this.abus);
        String string = "login_characters";
        String string2 = "historic_characters";
        String string3 = "player_info";
        String string4 = "clan_names";
        String string5 = "clan_war_player_kill_counter";
        String string6 = "clan_war_player_gank_counter";
        String string7 = "clan_member_revive_counter";
        long l = this.klx().abny.getGUID();
        String string8 = null;
        String string9 = "";
        switch (this.abut) {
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
        String string10 = " Left join login_characters on login_characters.CharacterID   = " + string8 + ".TargetCharacterID And login_characters.GameID        = " + string8 + ".GameID And login_characters.WorldID       = " + string8 + ".WorldID Left join historic_characters on historic_characters.CharacterID   = " + string8 + ".TargetCharacterID And historic_characters.GameID        = " + string8 + ".GameID And historic_characters.WorldID       = " + string8 + ".WorldID Left join player_info on player_info.CharacterID   = " + string8 + ".TargetCharacterID And player_info.GameID        = " + string8 + ".GameID And player_info.WorldID       = " + string8 + ".WorldID";
        String string11 = " Left Join clan_names On  clan_names.ClanGUID=" + string8 + "." + string9 + "ClanGUID And clan_names.GameID=" + string8 + ".GameID And clan_names.WorldID=" + string8 + ".WorldID";
        String string12 = "(SELECT COUNT(*) FROM  " + string8 + string10 + string11 + " WHERE " + string8 + ".GameID=" + abkw + " AND   " + string8 + ".WorldID=" + abkx + " AND   " + string8 + ".ClanGUID=" + l + " AND   " + string8 + ".CharacterID=" + this.abuu[0] + ") AS `ROWS`";
        String string13 = "SELECT If(" + string8 + ".TargetCharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) As PlayerName,if(" + string8 + ".TargetCharacterID<10000000,player_info.Rank,-1) As Rank,if(" + string8 + ".TargetCharacterID<10000000,clan_names.ClanName,'') As ClanName,Counter,Timestamp," + string12 + " From " + string8 + string10 + string11 + " WHERE " + string8 + ".GameID=" + abkw + " AND   " + string8 + ".WorldID=" + abkx + " AND   " + string8 + ".ClanGUID=" + l + " AND   " + string8 + ".CharacterID=" + this.abuu[0] + " LIMIT " + this.lfq + ",20";
        return string13;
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
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            edw edw2 = new edw(this);
            for (int j = 0; j < nojArray.length; ++j) {
                try {
                    switch (j) {
                        case 0: {
                            edw2.dqb = nojArray[j].toString();
                            break;
                        }
                        case 1: {
                            edw2.abve = nojArray[j].toString() == null || nojArray[j].toString().trim().equals("") ? SFClanAccessLevelType.NoMember.getAccessLevelName() : SFClanAccessLevelType.getValueByOrdinal(Integer.parseInt(nojArray[j].toString())).getAccessLevelName();
                            break;
                        }
                        case 2: {
                            edw2.fjk = nojArray[j].toString();
                            break;
                        }
                        case 3: {
                            edw2.abvf = nojArray[j].toString();
                            break;
                        }
                        case 4: {
                            edw2.abvg = nojArray[j].toString();
                            break;
                        }
                        case 5: {
                            if (this.lfv != 0) break;
                            this.lfv = Integer.parseInt(nojArray[j].toString());
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
            this.abvb.add(edw2);
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        String string = "";
        switch (this.abut) {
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
        Document document = (Document)ebs.abko.get(string);
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + string;
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Players", false);
        node.appendChild(element);
        for (int i = 0; i < this.abvb.size(); ++i) {
            Element element2 = this.kka().aal("Player", false);
            edw edw2 = (edw)this.abvb.get(i);
            String string2 = edw2.fjk;
            String string3 = edw2.abve;
            String string4 = edw2.abvf;
            String string5 = edw2.abvg;
            element2.appendChild(this.kka().aac(edw2.dqb, "FullName", false));
            element2.appendChild(this.kka().aac(string3, "RankName", false));
            element2.appendChild(this.kka().aac(string2, "ClanName", false));
            element2.appendChild(this.kka().aac(string4, "Number", false));
            element2.appendChild(this.kka().aac(string5, "TimeData", false));
            element.appendChild(element2);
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
        this.abuu = null;
        this.abvb = null;
        this.abut = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

