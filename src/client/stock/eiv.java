// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.webgate.Filters$GankReviveFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class eiv
extends ehj {
    public static final int acix = 0;
    public static final int aciy = 1;
    public static final int aciz = 2;
    public static final int acja = 3;
    public static final int acjb = 4;
    public static final int acjc = 5;
    public static final int acjd = 6;
    private boolean acje = false;
    private nea acjf = ner.rzp();
    private int acea = Filters$GankReviveFilters.FromMe.ordinal();

    public eiv(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        int n;
        int n2 = this.knu().abob.kle().getObjectSpaceGUID();
        int n3 = this.acje ? 1 : 0;
        String string = "login_characters";
        String string2 = "historic_characters";
        String string3 = "player_gank_revive_history";
        String string4 = "tileids_names";
        this.acea = this.knv().knz();
        if (!Filters$GankReviveFilters.isValidOrdinal(this.acea)) {
            this.acea = Filters$GankReviveFilters.FromMe.ordinal();
        }
        String string5 = this.acea == Filters$GankReviveFilters.FromMe.ordinal() ? "Target" : "";
        String string6 = this.acea == Filters$GankReviveFilters.FromMe.ordinal() ? "" : "Target";
        String string7 = " Left Join login_characters On  login_characters.CharacterID=player_gank_revive_history." + string5 + "CharacterID And login_characters.GameID=player_gank_revive_history.GameID And login_characters.WorldID=player_gank_revive_history.WorldID Left Join historic_characters On  historic_characters.CharacterID=player_gank_revive_history." + string5 + "CharacterID And historic_characters.GameID=player_gank_revive_history.GameID And historic_characters.WorldID=player_gank_revive_history.WorldID";
        String string8 = " LIMIT " + this.lfq + ",20";
        String string9 = " Inner Join tileids_names On  tileids_names.TileID=player_gank_revive_history.TileID";
        Object object = "";
        Object object2 = "";
        if (this.acdl != null && this.aayr != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.acdl))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case PLAYER_NAME: {
                    object = " AND (if(player_gank_revive_history.CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) Like '%" + this.aayr + "%')";
                    break;
                }
                case RACE: {
                    int n4 = SFDarkfallConstants.aap(this.aayr);
                    if (n4 == 0) break;
                    object = " And Race=" + n4;
                    break;
                }
                case GENDER: {
                    int n5 = SFDarkfallConstants.aar(this.aayr);
                    if (n5 == 0) break;
                    object = " And Gender=" + n5;
                    break;
                }
                case TILE_NAME: {
                    object = " And tileids_names.TileName Like '%" + this.aayr + "%'";
                    break;
                }
            }
        }
        if (this.lft != null && this.lfs != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.lft))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case PLAYER_NAME: {
                    object2 = " Order By if(player_gank_revive_history.CharacterID<10000000,login_characters.FirstName,historic_characters.FirstName)" + this.lfs;
                    break;
                }
                case RACE: 
                case GENDER: 
                case TILE_NAME: {
                    String string10 = SFDarkfallConfig.bqn(this.lft);
                    if (string10 == null) break;
                    object2 = " Order By " + string10 + " " + this.lfs;
                    break;
                }
                case TIMEDATA: {
                    object2 = " Order By TimeStamp " + this.lfs;
                    break;
                }
            }
        }
        String string11 = "SELECT TimeStamp,player_gank_revive_history." + string5 + "CharacterID, if(player_gank_revive_history." + string5 + "CharacterID<10000000, concat(login_characters.FirstName,' ',login_characters.LastName), concat(historic_characters.FirstName,' ',historic_characters.LastName)) As PlayerName,if(player_gank_revive_history." + string5 + "CharacterID<10000000,login_characters.Race,historic_characters.Race) As Race,if(player_gank_revive_history." + string5 + "CharacterID<10000000,login_characters.Gender,historic_characters.Gender) As Gender,TileName,(SELECT COUNT(player_gank_revive_history." + string5 + "CharacterID) FROM player_gank_revive_history" + string7 + " Inner Join tileids_names On  tileids_names.TileID=player_gank_revive_history.TileID WHERE player_gank_revive_history.WorldID=" + abkx + " AND player_gank_revive_history.GameID=" + abkw + " AND player_gank_revive_history." + string6 + "CharacterID=" + n2 + " AND     IsGanked=" + n3 + (String)object + ") AS `ROWS` FROM player_gank_revive_history" + string7 + " Inner Join tileids_names On  tileids_names.TileID=player_gank_revive_history.TileID WHERE player_gank_revive_history.WorldID=" + abkx + " AND player_gank_revive_history.GameID=" + abkw + " AND player_gank_revive_history." + string6 + "CharacterID=" + n2 + " AND     IsGanked=" + n3 + (String)object + (String)object2 + string8;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string11);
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
        if (nopArray.length == 0) {
            this.kls();
            this.kjz();
            return;
        }
        this.lfu = nopArray.length;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            eix eix2 = new eix(this);
            try {
                block12: for (int j = 0; j < nojArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            eix2.acey = nojArray[j].toString();
                            continue block12;
                        }
                        case 1: {
                            eix2.acji = SFGUID.fromLong(Long.parseLong(nojArray[j].toString()));
                            continue block12;
                        }
                        case 2: {
                            eix2.oal = nojArray[j].toString();
                            continue block12;
                        }
                        case 3: {
                            eix2.acjj = SFDarkfallConstants.aal(Integer.valueOf(nojArray[j].toString()));
                            continue block12;
                        }
                        case 4: {
                            eix2.acjk = SFDarkfallConstants.aau(Integer.valueOf(nojArray[j].toString()));
                            continue block12;
                        }
                        case 5: {
                            eix2.aah = nojArray[j].toString();
                            continue block12;
                        }
                        case 6: {
                            if (this.lfv != 0) continue block12;
                            this.lfv = Integer.parseInt(nojArray[j].toString());
                            continue block12;
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            this.acjf.put(eix2.acji, eix2);
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Object object;
        Element element;
        Document document = this.acje ? (Document)ebs.abko.get(SFWebGateJournalRequest.GanksHarvester.getName()) : (Document)ebs.abko.get(SFWebGateJournalRequest.RevivesHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester " + SFWebGateJournalRequest.GanksHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element2 = this.kka().aal("Players", false);
        Iterator iterator = this.acjf.rys().iterator();
        while (iterator.hasNext()) {
            element = this.kka().aal("Player", false);
            object = (eix)iterator.next();
            element.appendChild(this.kka().aac(String.valueOf(((eix)object).acji.getObjectSpaceGUID()), "CharacterID", false));
            element.appendChild(this.kka().aac(((eix)object).oal, "FullName", false));
            element.appendChild(this.kka().aac(((eix)object).acjj, "Race", false));
            element.appendChild(this.kka().aac(((eix)object).acjk, "Gender", false));
            element.appendChild(this.kka().aac(((eix)object).acey, "TimeData", false));
            element.appendChild(this.kka().aac(((eix)object).aah, "TileName", false));
            element2.appendChild(element);
        }
        node.appendChild(element2);
        if (this.acdo) {
            element = this.kka().aal("StatsGridLiveFilters", false);
            object = this.kka().aal("StatsGridLiveFilter", false);
            for (int i = 0; i < Filters$GankReviveFilters.values().length; ++i) {
                Element element3 = this.kka().aal("GankReviveFilter", false);
                element3.appendChild(this.kka().aac(String.valueOf(Filters$GankReviveFilters.values()[i].ordinal()), "Index", false));
                element3.appendChild(this.kka().aac(Filters$GankReviveFilters.values()[i].getName(), "Name", false));
                if (i == this.acea) {
                    element3.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
                }
                object.appendChild(element3);
            }
            element.appendChild((Node)object);
            node.appendChild(element);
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

    public void ave(boolean bl) {
        this.acje = bl;
    }

    @Override
    protected void kiy() {
        this.acjf = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

