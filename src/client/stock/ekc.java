// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.Filters$FightFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGamelogicInfo;

public class ekc
extends ehj {
    private static final int acnl = 0;
    private static final int acnm = 0;
    private static final int acnn = 1;
    private static final int acno = 2;
    private static final int acnp = 3;
    private static final int acnq = 4;
    private int acdz = Filters$FightFilters.Kills.ordinal();
    private List acnr = ner.rzj();

    public ekc(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        int n;
        this.acdz = this.knv().knx();
        if (!Filters$FightFilters.isValidOrdinal(this.acdz)) {
            this.acdz = Filters$FightFilters.Kills.ordinal();
        }
        Object object = "";
        Object object2 = "";
        Object object3 = "";
        if (this.acdl != null && this.aayr != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.acdl))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case RESOURCE_NAME: {
                    object2 = " And ResourceName Like '%" + this.aayr + "%'";
                    break;
                }
                case SKILL: {
                    object2 = " And SkillName Like '%" + this.aayr + "%'";
                    break;
                }
                case TILE_NAME: {
                    object2 = " And TileName Like '%" + this.aayr + "%'";
                    break;
                }
            }
        }
        if (SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.lft)) && this.lfs != null) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case RESOURCE_NAME: {
                    object3 = " Order By ResourceName " + this.lfs;
                    break;
                }
                case SKILL: {
                    object3 = " Order By SkillName " + this.lfs;
                    break;
                }
                case TILE_NAME: {
                    object3 = " Order By TileName " + this.lfs;
                    break;
                }
                case TIMEDATA: {
                    object3 = " Order By TimeStamp " + this.lfs;
                    break;
                }
            }
        }
        String string = " LIMIT " + this.lfq + ",20";
        if (this.acdz == Filters$FightFilters.Kills.ordinal()) {
            String string2 = " Inner Join tileids_names On tileids_names.TileID=player_pve_history.TileID";
            object = "SELECT TimeStamp,SkillName,ResourceName,TileName,(SELECT COUNT(ResourceName) FROM player_pve_history WHERE WorldID=" + abkx + " AND   GameID=" + abkw + " AND   CharacterID=" + this.knu().abob.kle().getObjectSpaceGUID() + (String)object2 + ") AS `ROWS` FROM player_pve_history Inner Join tileids_names On tileids_names.TileID=player_pve_history.TileID WHERE WorldID=" + abkx + " AND   GameID=" + abkw + " AND   CharacterID=" + this.knu().abob.kle().getObjectSpaceGUID() + (String)object2 + (String)object3 + string;
        } else {
            String string3 = " Inner Join tileids_names On tileids_names.TileID=monster_killed_player_history.TileID";
            object = "SELECT TimeStamp,SkillName,ResourceName,TileName,(SELECT COUNT(monster_killed_player_history.ResourceName) FROM monster_killed_player_history WHERE WorldID=" + abkx + " AND   GameID=" + abkw + " AND   CharacterID=" + this.knu().abob.kle().getObjectSpaceGUID() + (String)object2 + ") AS `ROWS` FROM monster_killed_player_history Inner Join tileids_names On tileids_names.TileID=monster_killed_player_history.TileID WHERE WorldID=" + abkx + " AND   GameID=" + abkw + " AND   CharacterID=" + this.knu().abob.kle().getObjectSpaceGUID() + (String)object2 + (String)object3 + string;
        }
        this.aah((String)object, 0, "Darkfall_Read");
    }

    private void aah(String string, int n, String string2) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg(string2);
        mam2.blh(string);
        mam2.dmf(n);
        this.MessageDelegator.aab(mam2);
    }

    private void aah(nop[] nopArray) {
        this.lfu = nopArray.length;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            eke eke2 = new eke(this);
            block8: for (int j = 0; j < nojArray.length; ++j) {
                switch (j) {
                    case 0: {
                        eke2.acey = nojArray[j].toString();
                        continue block8;
                    }
                    case 1: {
                        eke2.SkillName = nojArray[j].toString();
                        continue block8;
                    }
                    case 2: {
                        eke2.TargetResourceName = nojArray[j].toString();
                        continue block8;
                    }
                    case 3: {
                        eke2.aah = nojArray[j].toString();
                        continue block8;
                    }
                    case 4: {
                        if (this.lfv != 0) continue block8;
                        this.lfv = Integer.parseInt(nojArray[j].toString());
                        continue block8;
                    }
                    default: {
                        nhv.aav(5, "SFPlayerJournalMonsterKillHarvest", "handleSqlResultMessage() Unknown SQL Field.");
                    }
                }
            }
            this.acnr.add(eke2);
        }
        this.kls();
        this.kjz();
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        int n = man2.qqw();
        switch (n) {
            case 0: {
                this.aah(nopArray);
            }
        }
    }

    @Override
    protected void kls() {
        Object object;
        Element element;
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.PveDetailsHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateJournalRequest.PveDetailsHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element2 = this.kka().aal("PostData", false);
        element2.appendChild(this.kka().aac(String.valueOf(SFWebGateJournalRequest.PveDetailsRatioHarvester.ordinal()), "PostOverview", false));
        node.appendChild(element2);
        Element element3 = this.kka().aal("Entries", true);
        for (int i = 0; i < this.acnr.size(); ++i) {
            element = this.kka().aal("Entry", true);
            String string = "Unknown";
            object = (eke)this.acnr.get(i);
            if (((eke)object).aah != null) {
                string = (String)SFGamelogicInfo.sdw().get(((eke)object).aah);
            }
            if (string == null) {
                string = ((eke)object).aah;
            }
            ((eke)object).TargetResourceName = SFResourceConstants.aqc(((eke)object).TargetResourceName);
            ((eke)object).SkillName = ((eke)object).SkillName.replace("s_", "");
            element.appendChild(this.kka().aac(String.valueOf(i), "ID", false));
            element.appendChild(this.kka().aac(((eke)object).TargetResourceName, "ResourceName", false));
            element.appendChild(this.kka().aac(((eke)object).SkillName, "Skill", false));
            element.appendChild(this.kka().aac(((eke)object).acey, "TimeData", false));
            element.appendChild(this.kka().aac(string, "TileName", false));
            element3.appendChild(element);
        }
        node.appendChild(element3);
        if (this.acdo) {
            Element element4 = this.kka().aal("StatsGridLiveFilters", false);
            element = this.kka().aal("StatsGridLiveFilter", false);
            for (int i = 0; i < Filters$FightFilters.values().length; ++i) {
                object = this.kka().aal("FightFilter", false);
                object.appendChild(this.kka().aac(String.valueOf(Filters$FightFilters.values()[i].ordinal()), "Index", false));
                object.appendChild(this.kka().aac(Filters$FightFilters.values()[i].name(), "Name", false));
                if (i == this.acdz) {
                    object.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
                }
                element.appendChild((Node)object);
            }
            element4.appendChild(element);
            node.appendChild(element4);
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
    protected void kiy() {
        this.acnr = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

