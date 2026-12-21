// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.Filters$FightFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

public class flk
extends afz {
    private static final int abG = 0;
    private static final int ggE = 1;
    private static final int TIMESTAMP = 0;
    private static final int aeS = 1;
    private static final int ggF = 2;
    private static final int ggG = 3;
    private static final int ggH = 4;
    private static final int ggI = 5;
    private static final int ggJ = 6;
    private static final int ggK = 7;
    private static final int ewZ = 8;
    private int ggL = -1;
    private int ggM = -1;
    private int fUi = Filters$FightFilters.Kills.ordinal();
    private List ggN = kvs.cgy();
    private int M = -1;

    public flk(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        this.M = this.bId().eNN.EC().getObjectSpaceGUID();
        String string = "Select Kills,Deaths From player_pvp_overview_counter Where GameID=" + bba + " And WorldID=" + bbb + " And CharacterID=" + this.M;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string);
        bck2.setContext(0);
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
                this.c(hiuArray);
                break;
            }
            case 1: {
                this.g(hiuArray);
            }
        }
    }

    private void c(hiu[] hiuArray) {
        int n2;
        if (hiuArray != null && hiuArray.length == 1 && hiuArray[0] != null && hiuArray[0].bqM().length == 2) {
            try {
                this.ggM = Integer.parseInt(hiuArray[0].bqM()[0].toString());
                this.ggL = Integer.parseInt(hiuArray[0].bqM()[1].toString());
            }
            catch (NumberFormatException numberFormatException) {
                this.ggM = 0;
                this.ggL = 0;
            }
        } else {
            this.ggM = 0;
            this.ggL = 0;
        }
        this.fUi = this.bIe().boN();
        if (!Filters$FightFilters.isValidOrdinal(this.fUi)) {
            this.fUi = Filters$FightFilters.Kills.ordinal();
        }
        String string = this.fUi == Filters$FightFilters.Deaths.ordinal() ? "" : "Target";
        String string2 = this.fUi == Filters$FightFilters.Deaths.ordinal() ? "Target" : "";
        String string3 = "login_characters";
        String string4 = "historic_characters";
        String string5 = "player_pvp_history";
        String string6 = "";
        String string7 = "";
        if (this.aqf != null && this.tM != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.aqf))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case PLAYER_NAME: {
                    string6 = " AND (if(player_pvp_history." + string + "CharacterID<" + 10000000 + "," + "concat(" + "login_characters" + ".FirstName," + "' '" + "," + "login_characters" + ".LastName)," + "concat(" + "historic_characters" + ".FirstName," + "' '" + "," + "historic_characters" + ".LastName)) Like '%" + this.tM + "%')";
                    break;
                }
                case GENDER: {
                    int n3 = igs.nA(this.tM);
                    string6 = " And " + string + "Gender" + " Like '%" + n3 + "%'";
                    break;
                }
                case RACE: {
                    int n4 = igs.ny(this.tM);
                    string6 = " And " + string + "Race" + " Like '%" + n4 + "%'";
                    break;
                }
                case SKILL: {
                    string6 = " And Skill Like '%s_" + this.tM + "%'";
                    break;
                }
                case TILE_NAME: {
                    string6 = " And tileids_names.TileName Like '%" + this.tM + "%'";
                    break;
                }
                case CLAN_NAME: {
                    string6 = " And " + string + "ClanName" + " Like '%" + this.tM + "%'";
                    break;
                }
            }
        }
        if (this.tO != null && this.tN != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.tO))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case PLAYER_NAME: {
                    string7 = " Order By if(player_pvp_history." + string + "CharacterID<" + 10000000 + "," + "login_characters" + ".FirstName," + "historic_characters" + ".FirstName)" + this.tN;
                    break;
                }
                case GENDER: 
                case RACE: 
                case CLAN_NAME: {
                    String string8 = hip.lF(this.tO);
                    if (string8 == null) break;
                    string7 = " Order By " + string + string8 + " " + this.tN;
                    break;
                }
                case SKILL: 
                case TILE_NAME: {
                    String string9 = hip.lF(this.tO);
                    if (string9 == null) break;
                    string7 = " Order By " + string9 + " " + this.tN;
                    break;
                }
                case TIMEDATA: {
                    string7 = " Order By TimeStamp " + this.tN;
                    break;
                }
            }
        }
        String string10 = " Inner Join tileids_names On tileids_names.TileID=player_pvp_history.TileID";
        String string11 = " Left Join login_characters On  login_characters.CharacterID=player_pvp_history." + string + "CharacterID" + " And " + "login_characters" + ".GameID=" + "player_pvp_history" + ".GameID" + " And " + "login_characters" + ".WorldID=" + "player_pvp_history" + ".WorldID" + " Left Join " + "historic_characters" + " On  " + "historic_characters" + ".CharacterID=" + "player_pvp_history" + "." + string + "CharacterID" + " And " + "historic_characters" + ".GameID=" + "player_pvp_history" + ".GameID" + " And " + "historic_characters" + ".WorldID=" + "player_pvp_history" + ".WorldID";
        String string12 = " LIMIT " + this.tK + "," + 20;
        String string13 = "SELECT TimeStamp,SkillName,player_pvp_history." + string + "CharacterID," + "if(" + "player_pvp_history" + "." + string + "CharacterID<" + 10000000 + "," + "concat(" + "login_characters" + ".FirstName," + "' '" + "," + "login_characters" + ".LastName)," + "concat(" + "historic_characters" + ".FirstName," + "' '" + "," + "historic_characters" + ".LastName)) As PlayerName," + "if(" + "player_pvp_history" + "." + string + "CharacterID<" + 10000000 + "," + "login_characters" + ".Race," + "historic_characters" + ".Race) As Race," + "if(" + "player_pvp_history" + "." + string + "CharacterID<" + 10000000 + "," + "login_characters" + ".Gender," + "historic_characters" + ".Gender) As Gender," + string + "ClanName,TileName," + "(SELECT COUNT(" + "player_pvp_history" + "." + string2 + "CharacterID)  FROM " + "player_pvp_history" + " Inner Join tileids_names On tileids_names.TileID=player_pvp_history.TileID" + string11 + " WHERE " + "player_pvp_history" + ".WorldID=" + bbb + " AND   " + "player_pvp_history" + ".GameID=" + bba + " AND " + "player_pvp_history" + "." + string2 + "CharacterID=" + this.M + string6 + ") AS TOTAL_ENTRIES" + " FROM " + "player_pvp_history" + " Inner Join tileids_names On tileids_names.TileID=player_pvp_history.TileID" + string11 + " WHERE " + "player_pvp_history" + ".WorldID=" + bbb + " AND   " + "player_pvp_history" + ".GameID=" + bba + " AND " + "player_pvp_history" + "." + string2 + "CharacterID=" + this.M + string6 + string7 + string12;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string13);
        bck2.setContext(1);
        this.MessageDelegator.b(bck2);
    }

    private void g(hiu[] hiuArray) {
        this.tP = hiuArray.length;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            kak kak2 = new kak(this);
            try {
                block14: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                    switch (i3) {
                        case 0: {
                            kak2.foe = cznArray[i3].toString();
                            continue block14;
                        }
                        case 1: {
                            kak2.SkillName = cznArray[i3].toString().replace("s_", "");
                            continue block14;
                        }
                        case 2: {
                            kak2.jXO = Integer.parseInt(cznArray[i3].toString());
                            continue block14;
                        }
                        case 3: {
                            kak2.aLD = cznArray[i3].toString();
                            continue block14;
                        }
                        case 4: {
                            String string;
                            int n2 = Integer.parseInt(cznArray[i3].toString());
                            kak2.jXQ = string = igs.Cq(n2);
                            continue block14;
                        }
                        case 5: {
                            int n3 = Integer.parseInt(cznArray[i3].toString());
                            String string = igs.Cy(n3);
                            if (string == null) {
                                dkh.c(5, "SFPlayerJournalPlayerKillDeathsHarvester", "handleEntriesQuery() : * Gender     [" + n3 + "]");
                                dkh.c(5, "SFPlayerJournalPlayerKillDeathsHarvester", "handleEntriesQuery() : * TargetName [" + kak2.aLD + "]");
                                dkh.c(5, "SFPlayerJournalPlayerKillDeathsHarvester", "handleEntriesQuery() : * WorldID    [" + bbb + "]");
                                dkh.c(5, "SFPlayerJournalPlayerKillDeathsHarvester", "handleEntriesQuery() : * GameID     [" + bba + "]");
                                kak2.jXR = "Error";
                                continue block14;
                            }
                            kak2.jXR = string;
                            continue block14;
                        }
                        case 6: {
                            kak2.jXP = cznArray[i3].toString();
                            continue block14;
                        }
                        case 7: {
                            kak2.jXS = cznArray[i3].toString();
                            continue block14;
                        }
                        case 8: {
                            if (this.tQ != 0) continue block14;
                            this.tQ = Integer.parseInt(cznArray[i3].toString());
                            continue block14;
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            this.ggN.add(kak2);
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Object object;
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.PlayersKillsDeathsHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.PlayersKillsDeathsHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("PostData", false);
        element.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.PlayersKillsDeathsOverviewHarvester.ordinal()), "PostOverview", false));
        node.appendChild(element);
        Element element2 = this.Dv().b("Players", false);
        for (int i2 = 0; i2 < this.ggN.size(); ++i2) {
            Element element3 = this.Dv().b("Player", false);
            object = (kak)this.ggN.get(i2);
            element3.appendChild(this.Dv().d(((kak)object).jXO, false));
            element3.appendChild(this.Dv().b(((kak)object).aLD, "FullName", false));
            element3.appendChild(this.Dv().b(((kak)object).jXP, "ClanName", false));
            element3.appendChild(this.Dv().b(((kak)object).jXQ, "Race", false));
            element3.appendChild(this.Dv().b(((kak)object).jXR, "Gender", false));
            element3.appendChild(this.Dv().b(((kak)object).SkillName, "Skill", false));
            element3.appendChild(this.Dv().b(((kak)object).jXS, "TileName", false));
            element3.appendChild(this.Dv().b(((kak)object).foe, "TimeData", false));
            element2.appendChild(element3);
        }
        node.appendChild(element2);
        Element element4 = this.Dv().b("Fights", false);
        float f2 = this.ggL != 0 ? (float)this.ggM / (float)this.ggL : (float)this.ggM;
        object = this.Dv().b(String.valueOf(this.ggL), "Loses", false);
        Element element5 = this.Dv().b(String.valueOf(this.ggM), "Wins", false);
        Element element6 = this.Dv().b(String.valueOf(this.ggL + this.ggM), "TotalFights", false);
        Element element7 = this.Dv().b(String.valueOf(f2), "Ratio", false);
        element4.appendChild((Node)object);
        element4.appendChild(element5);
        element4.appendChild(element6);
        element4.appendChild(element7);
        node.appendChild(element4);
        if (this.tR) {
            Element element8 = this.Dv().b("StatsGridLiveFilters", false);
            Element element9 = this.Dv().b("StatsGridLiveFilter", false);
            for (int i3 = 0; i3 < Filters$FightFilters.values().length; ++i3) {
                Element element10 = this.Dv().b("FightFilter", false);
                element10.appendChild(this.Dv().b(String.valueOf(Filters$FightFilters.values()[i3].ordinal()), "Index", false));
                element10.appendChild(this.Dv().b(Filters$FightFilters.values()[i3].name(), "Name", false));
                if (i3 == this.fUi) {
                    element10.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
                }
                element9.appendChild(element10);
            }
            element8.appendChild(element9);
            node.appendChild(element8);
        }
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
        this.ggN = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

