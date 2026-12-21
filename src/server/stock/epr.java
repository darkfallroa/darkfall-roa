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

public class epr
extends afz {
    private static final int uV = 6;
    private static final int bBq = 0;
    private static final int gX = 1;
    private static final int gY = 2;
    private static final int uY = 3;
    private static final int n = 4;
    private List fvf = kvs.cgy();
    private Filters$TimeFilters fvg = Filters$TimeFilters.Day;
    private SFWebGateJournalRequest fvh = null;
    private int FO = -1;

    public epr(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        int n2;
        String string;
        String string2;
        String string3;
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
        String string4 = "player_pvp_highscore_";
        String string5 = "login_characters";
        String string6 = "historic_characters";
        this.fvg = Filters$TimeFilters.getValueByOrdinal(this.bIe().bxI());
        switch (this.fvg) {
            case Day: {
                string4 = string4 + "day";
                string3 = "Counter";
                break;
            }
            case Week: {
                string4 = string4 + "week";
                string3 = "Counter";
                break;
            }
            case Month: {
                string4 = string4 + "month";
                string3 = "Counter";
                break;
            }
            case AllTime: {
                string4 = "player_pvp_race_overview";
                string3 = "Kills";
                break;
            }
            default: {
                string4 = string4 + "day";
                string3 = "Counter";
            }
        }
        this.fvh = SFWebGateJournalRequest.getValueByOrdinal(this.FO);
        switch (this.fvh) {
            case HighScoreFactionHumanHarvester: {
                string2 = " And " + string4 + ".Race In (" + 3 + "," + 2 + "," + 5 + ")";
                string = " And TargetRace In (1,6,4)";
                break;
            }
            case HighScoreFactionOrkHarvester: {
                string2 = " And " + string4 + ".Race In (" + 4 + "," + 6 + ")";
                string = " And TargetRace In (3,2,5,1)";
                break;
            }
            case HighScoreFactionAlfarHarvester: {
                string2 = " And " + string4 + ".Race In (" + 1 + ")";
                string = " And TargetRace Not In (1)";
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.Dt();
                return;
            }
        }
        String string7 = "";
        if (this.aqf != null && this.tM != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.aqf))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case RESOURCE_NAME: {
                    string7 = " AND (if(" + string4 + ".CharacterID<" + 10000000 + "," + "concat(" + "login_characters" + ".FirstName," + "' '" + "," + "login_characters" + ".LastName)," + "concat(" + "historic_characters" + ".FirstName," + "' '" + "," + "historic_characters" + ".LastName)) Like '%" + this.tM + "%')";
                    break;
                }
            }
        }
        String string8 = " Left Join login_characters On  login_characters.CharacterID=" + string4 + ".CharacterID" + " And " + "login_characters" + ".GameID=" + string4 + ".GameID" + " And " + "login_characters" + ".WorldID=" + string4 + ".WorldID" + " Left Join " + "historic_characters" + " On  " + "historic_characters" + ".CharacterID=" + string4 + ".CharacterID" + " And " + "historic_characters" + ".GameID=" + string4 + ".GameID" + " And " + "historic_characters" + ".WorldID=" + string4 + ".WorldID";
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
        String string9 = " LIMIT " + this.tK + "," + n3;
        String string10 = "Select if(" + string4 + ".CharacterID<" + 10000000 + "," + "concat(" + "login_characters" + ".FirstName," + "' '" + "," + "login_characters" + ".LastName)," + "concat(" + "historic_characters" + ".FirstName," + "' '" + "," + "historic_characters" + ".LastName)) As PlayerName," + "if(" + string4 + ".CharacterID<" + 10000000 + "," + "login_characters" + ".Race," + "historic_characters" + ".Race) As Race," + "if(" + string4 + ".CharacterID<" + 10000000 + "," + "login_characters" + ".Gender," + "historic_characters" + ".Gender) As Gender," + "cast(sum(" + string3 + ") As Unsigned) As TotalKills," + "(SELECT COUNT(" + string4 + ".CharacterID)  FROM " + string4 + string8 + " WHERE " + string4 + ".GameID=" + bba + " AND   " + string4 + ".WorldID=" + bbb + string7 + ") AS TOTAL_ENTRIES" + " From " + string4 + string8 + " Where " + string4 + ".GameID=" + bba + " And " + string4 + ".WorldID=" + bbb + string2 + string + " Group By " + string4 + ".CharacterID Order By TotalKills desc " + string9;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string10);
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
            bdt bdt2 = new bdt(this);
            try {
                block10: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                    switch (i3) {
                        case 0: {
                            bdt2.cV = cznArray[i3].toString();
                            continue block10;
                        }
                        case 1: {
                            bdt2.bhi = igs.Cq(Integer.parseInt(cznArray[i3].toString()));
                            continue block10;
                        }
                        case 2: {
                            bdt2.bhj = igs.Cy(Integer.parseInt(cznArray[i3].toString()));
                            continue block10;
                        }
                        case 3: {
                            bdt2.clS = cznArray[i3].toString();
                            continue block10;
                        }
                        case 4: {
                            if (this.tQ != 0) continue block10;
                            this.tQ = Integer.parseInt(cznArray[i3].toString());
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, "SFPlayerJournalFactionHighscoreHarvester", "handleSqlResultMessage() Number format exception : " + hiuArray[i2] + " for ");
                continue;
            }
            this.fvf.add(bdt2);
        }
        if (this.tQ > 100) {
            this.tQ = 100;
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.HighscoreFactionCommon.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester : " + SFWebGateJournalRequest.HighscoreFactionCommon.getName();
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
            bdt bdt2 = (bdt)this.fvf.get(i2);
            Element element3 = i2 < 3 && this.bIe().bxK() < 1 ? this.Dv().b("Entry", false) : this.Dv().b("Player", false);
            Element element4 = this.Dv().b(String.valueOf(n2), "Index", false);
            Element element5 = this.Dv().b(bdt2.cV, "FullName", false);
            Element element6 = this.Dv().b(bdt2.bhi, "Race", false);
            Element element7 = this.Dv().b(bdt2.bhj, "Gender", false);
            Element element8 = this.Dv().b(bdt2.clS, "Counter", false);
            element3.appendChild(element4);
            element3.appendChild(element5);
            element3.appendChild(element6);
            element3.appendChild(element7);
            element3.appendChild(element8);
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

