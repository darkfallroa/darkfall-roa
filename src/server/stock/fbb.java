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

public class fbb
extends afz {
    private static final int abH = 0;
    private static final int TIMESTAMP = 0;
    private static final int aeS = 1;
    private static final int fUh = 2;
    private static final int aeT = 3;
    private static final int frX = 4;
    private int fUi = Filters$FightFilters.Kills.ordinal();
    private List fUj = kvs.cgy();

    public fbb(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        int n2;
        this.fUi = this.bIe().boN();
        if (!Filters$FightFilters.isValidOrdinal(this.fUi)) {
            this.fUi = Filters$FightFilters.Kills.ordinal();
        }
        String string = "";
        String string2 = "";
        String string3 = "";
        if (this.aqf != null && this.tM != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.aqf))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case RESOURCE_NAME: {
                    string2 = " And ResourceName Like '%" + this.tM + "%'";
                    break;
                }
                case SKILL: {
                    string2 = " And SkillName Like '%" + this.tM + "%'";
                    break;
                }
                case TILE_NAME: {
                    string2 = " And TileName Like '%" + this.tM + "%'";
                    break;
                }
            }
        }
        if (SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.tO)) && this.tN != null) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case RESOURCE_NAME: {
                    string3 = " Order By ResourceName " + this.tN;
                    break;
                }
                case SKILL: {
                    string3 = " Order By SkillName " + this.tN;
                    break;
                }
                case TILE_NAME: {
                    string3 = " Order By TileName " + this.tN;
                    break;
                }
                case TIMEDATA: {
                    string3 = " Order By TimeStamp " + this.tN;
                    break;
                }
            }
        }
        String string4 = " LIMIT " + this.tK + "," + 20;
        if (this.fUi == Filters$FightFilters.Kills.ordinal()) {
            String string5 = " Inner Join tileids_names On tileids_names.TileID=player_pve_history.TileID";
            string = "SELECT TimeStamp,SkillName,ResourceName,TileName,(SELECT COUNT(ResourceName) FROM player_pve_history WHERE WorldID=" + bbb + " AND   GameID=" + bba + " AND   CharacterID=" + this.bId().eNN.EC().getObjectSpaceGUID() + string2 + ")" + " AS ROWS" + " FROM " + "player_pve_history" + " Inner Join tileids_names On tileids_names.TileID=player_pve_history.TileID" + " WHERE WorldID=" + bbb + " AND   GameID=" + bba + " AND   CharacterID=" + this.bId().eNN.EC().getObjectSpaceGUID() + string2 + string3 + string4;
        } else {
            String string6 = " Inner Join tileids_names On tileids_names.TileID=monster_killed_player_history.TileID";
            string = "SELECT TimeStamp,SkillName,ResourceName,TileName,(SELECT COUNT(monster_killed_player_history.ResourceName) FROM monster_killed_player_history WHERE WorldID=" + bbb + " AND   GameID=" + bba + " AND   CharacterID=" + this.bId().eNN.EC().getObjectSpaceGUID() + string2 + ")" + " AS ROWS" + " FROM " + "monster_killed_player_history" + " Inner Join tileids_names On tileids_names.TileID=monster_killed_player_history.TileID" + " WHERE WorldID=" + bbb + " AND   GameID=" + bba + " AND   CharacterID=" + this.bId().eNN.EC().getObjectSpaceGUID() + string2 + string3 + string4;
        }
        this.b(string, 0, "Darkfall_Read");
    }

    private void b(String string, int n2, String string2) {
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw(string2);
        bck2.dx(string);
        bck2.setContext(n2);
        this.MessageDelegator.b(bck2);
    }

    private void d(hiu[] hiuArray) {
        this.tP = hiuArray.length;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            jjn jjn2 = new jjn(this, null);
            block8: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                switch (i3) {
                    case 0: {
                        jjn2.foe = cznArray[i3].toString();
                        continue block8;
                    }
                    case 1: {
                        jjn2.SkillName = cznArray[i3].toString();
                        continue block8;
                    }
                    case 2: {
                        jjn2.TargetResourceName = cznArray[i3].toString();
                        continue block8;
                    }
                    case 3: {
                        jjn2.aCn = cznArray[i3].toString();
                        continue block8;
                    }
                    case 4: {
                        if (this.tQ != 0) continue block8;
                        this.tQ = Integer.parseInt(cznArray[i3].toString());
                        continue block8;
                    }
                    default: {
                        dkh.c(5, "SFPlayerJournalMonsterKillHarvest", "handleSqlResultMessage() Unknown SQL Field.");
                    }
                }
            }
            this.fUj.add(jjn2);
        }
        this.d();
        this.Dt();
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        int n2 = ekn2.getContext();
        switch (n2) {
            case 0: {
                this.d(hiuArray);
            }
        }
    }

    @Override
    protected void d() {
        Object object;
        Element element;
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.PveDetailsHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateJournalRequest.PveDetailsHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element2 = this.Dv().b("PostData", false);
        element2.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.PveDetailsRatioHarvester.ordinal()), "PostOverview", false));
        node.appendChild(element2);
        Element element3 = this.Dv().b("Entries", true);
        for (int i2 = 0; i2 < this.fUj.size(); ++i2) {
            element = this.Dv().b("Entry", true);
            String string = "Unknown";
            object = (jjn)this.fUj.get(i2);
            if (((jjn)object).aCn != null) {
                string = (String)hsj.bwC().get(((jjn)object).aCn);
            }
            if (string == null) {
                string = ((jjn)object).aCn;
            }
            ((jjn)object).TargetResourceName = lft.rx(((jjn)object).TargetResourceName);
            ((jjn)object).SkillName = ((jjn)object).SkillName.replace("s_", "");
            element.appendChild(this.Dv().b(String.valueOf(i2), "ID", false));
            element.appendChild(this.Dv().b(((jjn)object).TargetResourceName, "ResourceName", false));
            element.appendChild(this.Dv().b(((jjn)object).SkillName, "Skill", false));
            element.appendChild(this.Dv().b(((jjn)object).foe, "TimeData", false));
            element.appendChild(this.Dv().b(string, "TileName", false));
            element3.appendChild(element);
        }
        node.appendChild(element3);
        if (this.tR) {
            Element element4 = this.Dv().b("StatsGridLiveFilters", false);
            element = this.Dv().b("StatsGridLiveFilter", false);
            for (int i3 = 0; i3 < Filters$FightFilters.values().length; ++i3) {
                object = this.Dv().b("FightFilter", false);
                object.appendChild(this.Dv().b(String.valueOf(Filters$FightFilters.values()[i3].ordinal()), "Index", false));
                object.appendChild(this.Dv().b(Filters$FightFilters.values()[i3].name(), "Name", false));
                if (i3 == this.fUi) {
                    object.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
                }
                element.appendChild((Node)object);
            }
            element4.appendChild(element);
            node.appendChild(element4);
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
    protected void e() {
        this.fUj = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

