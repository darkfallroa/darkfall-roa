// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

public class jpq
extends afz {
    private static final int uV = 6;
    private static final int bBq = 0;
    private static final int gX = 1;
    private static final int gY = 2;
    private static final int jNt = 3;
    private static final int uY = 4;
    private static final int n = 5;
    private List fvf = kvs.cgy();
    private Filters$TimeFilters fvg = Filters$TimeFilters.Day;
    private SFWebGateJournalRequest fvh = null;
    private int FO = -1;

    public jpq(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        int n2;
        String string;
        this.FO = this.bIe().VA();
        if (this.FO == -1) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (!SFWebGateJournalRequest.isValidOrdinal(this.FO)) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_OPERATION, new String[0]));
            this.Dt();
            return;
        }
        String string2 = "login_characters";
        String string3 = "historic_characters";
        String string4 = "";
        this.fvh = SFWebGateJournalRequest.getValueByOrdinal(this.FO);
        switch (this.fvh) {
            case HighScoreMonsterHarvester: {
                string = "player_pve_highscore_";
                break;
            }
            case HighScoreCraftingHarvester: {
                string = "player_crafting_highscore_";
                break;
            }
            case HighScoreEnchantedHarvester: {
                string = "player_enchanting_highscore_";
                break;
            }
            case HighScoreShipsHarvester: {
                string = "player_destroyed_resource_highscore_";
                string4 = " And ParentResourceName='" + hsj.bvJ().getName(lft.ldi) + "'";
                break;
            }
            case HighScoreWarhulksHarvester: {
                string = "player_destroyed_resource_highscore_";
                string4 = " And ParentResourceName='" + hsj.bvJ().getName(lft.lcY) + "'";
                break;
            }
            case HighScoreCannonsHarvester: {
                string = "player_destroyed_resource_highscore_";
                string4 = " And ParentResourceName='" + hsj.bvJ().getName(lft.lcS) + "'";
                break;
            }
            case HighScoreCityElementsHarvester: {
                string = "player_destroyed_resource_highscore_";
                string4 = " And ParentResourceName='" + hsj.bvJ().getName(lft.leB) + "'";
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.Dt();
                return;
            }
        }
        this.fvg = Filters$TimeFilters.getValueByOrdinal(this.bIe().bxI());
        switch (this.fvg) {
            case Day: {
                string = string + "day";
                break;
            }
            case Week: {
                string = string + "week";
                break;
            }
            case Month: {
                string = string + "month";
                break;
            }
            case AllTime: {
                string = string + "all_time";
                break;
            }
            default: {
                string = string + "day";
            }
        }
        String string5 = "";
        if (this.aqf != null && this.tM != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.aqf))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case RESOURCE_NAME: {
                    string5 = " AND (if(" + string + ".CharacterID<" + 10000000 + "," + "concat(" + "login_characters" + ".FirstName," + "' '" + "," + "login_characters" + ".LastName)," + "concat(" + "historic_characters" + ".FirstName," + "' '" + "," + "historic_characters" + ".LastName)) Like '%" + this.tM + "%')";
                    break;
                }
            }
        }
        String string6 = " Left Join login_characters On  login_characters.CharacterID=" + string + ".CharacterID" + " And " + "login_characters" + ".GameID=" + string + ".GameID" + " And " + "login_characters" + ".WorldID=" + string + ".WorldID" + " Left Join " + "historic_characters" + " On  " + "historic_characters" + ".CharacterID=" + string + ".CharacterID" + " And " + "historic_characters" + ".GameID=" + string + ".GameID" + " And " + "historic_characters" + ".WorldID=" + string + ".WorldID";
        int n3 = 17;
        int n4 = this.bIe().bxK();
        if (n4 > 6) {
            n4 = 6;
        }
        if (n4 < 1) {
            this.tK = 0;
            n3 = 20;
        } else {
            this.tK = n4 * n3 + 3 - n3;
        }
        String string7 = " LIMIT " + this.tK + "," + n3;
        String string8 = "Select if(" + string + ".CharacterID<" + 10000000 + "," + "concat(" + "login_characters" + ".FirstName," + "' '" + "," + "login_characters" + ".LastName)," + "concat(" + "historic_characters" + ".FirstName," + "' '" + "," + "historic_characters" + ".LastName)) As PlayerName," + "if(" + string + ".CharacterID<" + 10000000 + "," + "login_characters" + ".Race," + "historic_characters" + ".Race) As Race," + "if(" + string + ".CharacterID<" + 10000000 + "," + "login_characters" + ".Gender," + "historic_characters" + ".Gender) As Gender," + "TotalValue,Counter," + "(SELECT COUNT(" + string + ".CharacterID)  FROM " + string + string6 + " WHERE " + string + ".GameID=" + bba + " AND   " + string + ".WorldID=" + bbb + string4 + string5 + ") AS TOTAL_ENTRIES" + " FROM " + string + string6 + " WHERE " + string + ".GameID=" + bba + " AND   " + string + ".WorldID=" + bbb + string4 + string5 + " Order By TotalValue Desc,Counter Desc " + string7;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string8);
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
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            jyh jyh2 = new jyh(this);
            try {
                block11: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                    switch (i3) {
                        case 0: {
                            jyh2.cV = cznArray[i3].toString();
                            continue block11;
                        }
                        case 1: {
                            jyh2.bhi = igs.Cq(Integer.parseInt(cznArray[i3].toString()));
                            continue block11;
                        }
                        case 2: {
                            jyh2.bhj = igs.Cy(Integer.parseInt(cznArray[i3].toString()));
                            continue block11;
                        }
                        case 3: {
                            jyh2.jVx = cznArray[i3].toString();
                            continue block11;
                        }
                        case 4: {
                            jyh2.clS = cznArray[i3].toString();
                            continue block11;
                        }
                        case 5: {
                            if (this.tQ != 0) continue block11;
                            this.tQ = Integer.parseInt(cznArray[i3].toString());
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            this.fvf.add(jyh2);
        }
        if (this.tQ > 100) {
            this.tQ = 100;
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.HighscoreCommon.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester : " + SFWebGateJournalRequest.HighscoreCommon.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().c(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Entries", false);
        node.appendChild(element);
        Element element2 = this.Dv().b("Players", false);
        node.appendChild(element2);
        int n2 = 0;
        for (int i2 = 0; i2 < this.fvf.size(); ++i2) {
            n2 = this.tK + i2 + 1;
            jyh jyh2 = (jyh)this.fvf.get(i2);
            Element element3 = i2 < 3 && this.bIe().bxK() < 1 ? this.Dv().b("Entry", false) : this.Dv().b("Player", false);
            Element element4 = this.Dv().b(String.valueOf(n2), "Index", false);
            Element element5 = this.Dv().b(jyh2.cV, "FullName", false);
            Element element6 = this.Dv().b(jyh2.bhi, "Race", false);
            Element element7 = this.Dv().b(jyh2.bhj, "Gender", false);
            Element element8 = this.Dv().b(jyh2.jVx, "WeightValue", false);
            Element element9 = this.Dv().b(jyh2.clS, "Counter", false);
            element3.appendChild(element4);
            element3.appendChild(element5);
            element3.appendChild(element6);
            element3.appendChild(element7);
            element3.appendChild(element8);
            element3.appendChild(element9);
            if (i2 < 3 && this.bIe().bxK() < 1) {
                element.appendChild(element3);
                continue;
            }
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
        this.fvf.clear();
        this.fvf = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

