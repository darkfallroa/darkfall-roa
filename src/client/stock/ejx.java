// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.webgate.Filters$FightFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

public class ejx
extends ehj {
    private static final int acmo = 0;
    private static final int acmp = 1;
    private static final int acmq = 0;
    private static final int acmr = 1;
    private static final int acms = 2;
    private static final int acmt = 3;
    private static final int acmu = 4;
    private static final int acmv = 5;
    private static final int acmw = 6;
    private static final int acmx = 7;
    private static final int acmy = 8;
    private int acmz = -1;
    private int acna = -1;
    private int acdz = Filters$FightFilters.Kills.ordinal();
    private List acnb = ner.rzj();
    private int dfe = -1;

    public ejx(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        this.dfe = this.knu().abob.kle().getObjectSpaceGUID();
        String string = "Select Kills,Deaths From player_pvp_overview_counter Where GameID=" + abkw + " And WorldID=" + abkx + " And CharacterID=" + this.dfe;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        mam2.dmf(0);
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
                this.aaf(nopArray);
                break;
            }
            case 1: {
                this.aag(nopArray);
            }
        }
    }

    private void aaf(nop[] nopArray) {
        int n;
        if (nopArray != null && nopArray.length == 1 && nopArray[0] != null && nopArray[0].sqn().length == 2) {
            try {
                this.acna = Integer.parseInt(nopArray[0].sqn()[0].toString());
                this.acmz = Integer.parseInt(nopArray[0].sqn()[1].toString());
            }
            catch (NumberFormatException numberFormatException) {
                this.acna = 0;
                this.acmz = 0;
            }
        } else {
            this.acna = 0;
            this.acmz = 0;
        }
        this.acdz = this.knv().knx();
        if (!Filters$FightFilters.isValidOrdinal(this.acdz)) {
            this.acdz = Filters$FightFilters.Kills.ordinal();
        }
        String string = this.acdz == Filters$FightFilters.Deaths.ordinal() ? "" : "Target";
        String string2 = this.acdz == Filters$FightFilters.Deaths.ordinal() ? "Target" : "";
        String string3 = "login_characters";
        String string4 = "historic_characters";
        String string5 = "player_pvp_history";
        Object object = "";
        Object object2 = "";
        if (this.acdl != null && this.aayr != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.acdl))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case PLAYER_NAME: {
                    object = " AND (if(player_pvp_history." + string + "CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) Like '%" + this.aayr + "%')";
                    break;
                }
                case GENDER: {
                    int n2 = SFDarkfallConstants.aar(this.aayr);
                    object = " And " + string + "Gender Like '%" + n2 + "%'";
                    break;
                }
                case RACE: {
                    int n3 = SFDarkfallConstants.aap(this.aayr);
                    object = " And " + string + "Race Like '%" + n3 + "%'";
                    break;
                }
                case SKILL: {
                    object = " And Skill Like '%s_" + this.aayr + "%'";
                    break;
                }
                case TILE_NAME: {
                    object = " And tileids_names.TileName Like '%" + this.aayr + "%'";
                    break;
                }
                case CLAN_NAME: {
                    object = " And " + string + "ClanName Like '%" + this.aayr + "%'";
                    break;
                }
            }
        }
        if (this.lft != null && this.lfs != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.lft))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case PLAYER_NAME: {
                    object2 = " Order By if(player_pvp_history." + string + "CharacterID<10000000,login_characters.FirstName,historic_characters.FirstName)" + this.lfs;
                    break;
                }
                case GENDER: 
                case RACE: 
                case CLAN_NAME: {
                    String string6 = SFDarkfallConfig.bqn(this.lft);
                    if (string6 == null) break;
                    object2 = " Order By " + string + string6 + " " + this.lfs;
                    break;
                }
                case SKILL: 
                case TILE_NAME: {
                    String string7 = SFDarkfallConfig.bqn(this.lft);
                    if (string7 == null) break;
                    object2 = " Order By " + string7 + " " + this.lfs;
                    break;
                }
                case TIMEDATA: {
                    object2 = " Order By TimeStamp " + this.lfs;
                    break;
                }
            }
        }
        String string8 = " Inner Join tileids_names On tileids_names.TileID=player_pvp_history.TileID";
        String string9 = " Left Join login_characters On  login_characters.CharacterID=player_pvp_history." + string + "CharacterID And login_characters.GameID=player_pvp_history.GameID And login_characters.WorldID=player_pvp_history.WorldID Left Join historic_characters On  historic_characters.CharacterID=player_pvp_history." + string + "CharacterID And historic_characters.GameID=player_pvp_history.GameID And historic_characters.WorldID=player_pvp_history.WorldID";
        String string10 = " LIMIT " + this.lfq + ",20";
        String string11 = "SELECT TimeStamp,SkillName,player_pvp_history." + string + "CharacterID,if(player_pvp_history." + string + "CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) As PlayerName,if(player_pvp_history." + string + "CharacterID<10000000,login_characters.Race,historic_characters.Race) As Race,if(player_pvp_history." + string + "CharacterID<10000000,login_characters.Gender,historic_characters.Gender) As Gender," + string + "ClanName,TileName,(SELECT COUNT(player_pvp_history." + string2 + "CharacterID)  FROM player_pvp_history Inner Join tileids_names On tileids_names.TileID=player_pvp_history.TileID" + string9 + " WHERE player_pvp_history.WorldID=" + abkx + " AND   player_pvp_history.GameID=" + abkw + " AND player_pvp_history." + string2 + "CharacterID=" + this.dfe + (String)object + ") AS TOTAL_ENTRIES FROM player_pvp_history Inner Join tileids_names On tileids_names.TileID=player_pvp_history.TileID" + string9 + " WHERE player_pvp_history.WorldID=" + abkx + " AND   player_pvp_history.GameID=" + abkw + " AND player_pvp_history." + string2 + "CharacterID=" + this.dfe + (String)object + (String)object2 + string10;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string11);
        mam2.dmf(1);
        this.MessageDelegator.aab(mam2);
    }

    private void aag(nop[] nopArray) {
        this.lfu = nopArray.length;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            ejz ejz2 = new ejz(this);
            try {
                block14: for (int j = 0; j < nojArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            ejz2.acey = nojArray[j].toString();
                            continue block14;
                        }
                        case 1: {
                            ejz2.SkillName = nojArray[j].toString().replace("s_", "");
                            continue block14;
                        }
                        case 2: {
                            ejz2.acne = Integer.parseInt(nojArray[j].toString());
                            continue block14;
                        }
                        case 3: {
                            ejz2.oal = nojArray[j].toString();
                            continue block14;
                        }
                        case 4: {
                            String string;
                            int n = Integer.parseInt(nojArray[j].toString());
                            ejz2.acjj = string = SFDarkfallConstants.aal(n);
                            continue block14;
                        }
                        case 5: {
                            int n = Integer.parseInt(nojArray[j].toString());
                            String string = SFDarkfallConstants.aau(n);
                            if (string == null) {
                                nhv.aav(5, "SFPlayerJournalPlayerKillDeathsHarvester", "handleEntriesQuery() : * Gender     [" + n + "]");
                                nhv.aav(5, "SFPlayerJournalPlayerKillDeathsHarvester", "handleEntriesQuery() : * TargetName [" + ejz2.oal + "]");
                                nhv.aav(5, "SFPlayerJournalPlayerKillDeathsHarvester", "handleEntriesQuery() : * WorldID    [" + abkx + "]");
                                nhv.aav(5, "SFPlayerJournalPlayerKillDeathsHarvester", "handleEntriesQuery() : * GameID     [" + abkw + "]");
                                ejz2.acjk = "Error";
                                continue block14;
                            }
                            ejz2.acjk = string;
                            continue block14;
                        }
                        case 6: {
                            ejz2.acnf = nojArray[j].toString();
                            continue block14;
                        }
                        case 7: {
                            ejz2.hii = nojArray[j].toString();
                            continue block14;
                        }
                        case 8: {
                            if (this.lfv != 0) continue block14;
                            this.lfv = Integer.parseInt(nojArray[j].toString());
                            continue block14;
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            this.acnb.add(ejz2);
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Object object;
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.PlayersKillsDeathsHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.PlayersKillsDeathsHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("PostData", false);
        element.appendChild(this.kka().aac(String.valueOf(SFWebGateJournalRequest.PlayersKillsDeathsOverviewHarvester.ordinal()), "PostOverview", false));
        node.appendChild(element);
        Element element2 = this.kka().aal("Players", false);
        for (int i = 0; i < this.acnb.size(); ++i) {
            Element element3 = this.kka().aal("Player", false);
            object = (ejz)this.acnb.get(i);
            element3.appendChild(this.kka().aax(((ejz)object).acne, false));
            element3.appendChild(this.kka().aac(((ejz)object).oal, "FullName", false));
            element3.appendChild(this.kka().aac(((ejz)object).acnf, "ClanName", false));
            element3.appendChild(this.kka().aac(((ejz)object).acjj, "Race", false));
            element3.appendChild(this.kka().aac(((ejz)object).acjk, "Gender", false));
            element3.appendChild(this.kka().aac(((ejz)object).SkillName, "Skill", false));
            element3.appendChild(this.kka().aac(((ejz)object).hii, "TileName", false));
            element3.appendChild(this.kka().aac(((ejz)object).acey, "TimeData", false));
            element2.appendChild(element3);
        }
        node.appendChild(element2);
        Element element4 = this.kka().aal("Fights", false);
        float f = this.acmz != 0 ? (float)this.acna / (float)this.acmz : (float)this.acna;
        object = this.kka().aac(String.valueOf(this.acmz), "Loses", false);
        Element element5 = this.kka().aac(String.valueOf(this.acna), "Wins", false);
        Element element6 = this.kka().aac(String.valueOf(this.acmz + this.acna), "TotalFights", false);
        Element element7 = this.kka().aac(String.valueOf(f), "Ratio", false);
        element4.appendChild((Node)object);
        element4.appendChild(element5);
        element4.appendChild(element6);
        element4.appendChild(element7);
        node.appendChild(element4);
        if (this.acdo) {
            Element element8 = this.kka().aal("StatsGridLiveFilters", false);
            Element element9 = this.kka().aal("StatsGridLiveFilter", false);
            for (int i = 0; i < Filters$FightFilters.values().length; ++i) {
                Element element10 = this.kka().aal("FightFilter", false);
                element10.appendChild(this.kka().aac(String.valueOf(Filters$FightFilters.values()[i].ordinal()), "Index", false));
                element10.appendChild(this.kka().aac(Filters$FightFilters.values()[i].name(), "Name", false));
                if (i == this.acdz) {
                    element10.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
                }
                element9.appendChild(element10);
            }
            element8.appendChild(element9);
            node.appendChild(element8);
        }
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
        this.acnb = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

