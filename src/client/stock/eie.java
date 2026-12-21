// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

public class eie
extends ehj {
    private static final int acgl = 6;
    private static final int acgm = 0;
    private static final int acgn = 1;
    private static final int acgo = 2;
    private static final int acgp = 3;
    private static final int acgq = 4;
    private List acgr = ner.rzj();
    private Filters$TimeFilters acgs = Filters$TimeFilters.Day;
    private SFWebGateJournalRequest acgt = null;
    private int rjq = -1;

    public eie(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        int n;
        String string;
        String string2;
        this.rjq = this.knv().kkn();
        if (this.rjq == -1) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (!SFWebGateJournalRequest.isValidOrdinal(this.rjq)) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_OPERATION, new String[0]));
            this.kjz();
            return;
        }
        Object object = "player_pvp_highscore_";
        String string3 = "login_characters";
        String string4 = "historic_characters";
        this.acgs = Filters$TimeFilters.getValueByOrdinal(this.knv().kkj());
        String string5 = switch (this.acgs) {
            case Filters$TimeFilters.Day -> {
                object = (String)object + "day";
                yield "Counter";
            }
            case Filters$TimeFilters.Week -> {
                object = (String)object + "week";
                yield "Counter";
            }
            case Filters$TimeFilters.Month -> {
                object = (String)object + "month";
                yield "Counter";
            }
            case Filters$TimeFilters.AllTime -> {
                object = "player_pvp_race_overview";
                yield "Kills";
            }
            default -> {
                object = (String)object + "day";
                yield "Counter";
            }
        };
        this.acgt = SFWebGateJournalRequest.getValueByOrdinal(this.rjq);
        switch (this.acgt) {
            case HighScoreFactionHumanHarvester: {
                string2 = " And " + (String)object + ".Race In (3,2,5)";
                string = " And TargetRace In (1,6,4)";
                break;
            }
            case HighScoreFactionOrkHarvester: {
                string2 = " And " + (String)object + ".Race In (4,6)";
                string = " And TargetRace In (3,2,5,1)";
                break;
            }
            case HighScoreFactionAlfarHarvester: {
                string2 = " And " + (String)object + ".Race In (1)";
                string = " And TargetRace Not In (1)";
                break;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.kjz();
                return;
            }
        }
        Object object2 = "";
        if (this.acdl != null && this.aayr != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.acdl))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case RESOURCE_NAME: {
                    object2 = " AND (if(" + (String)object + ".CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) Like '%" + this.aayr + "%')";
                    break;
                }
            }
        }
        String string6 = " Left Join login_characters On  login_characters.CharacterID=" + (String)object + ".CharacterID And login_characters.GameID=" + (String)object + ".GameID And login_characters.WorldID=" + (String)object + ".WorldID Left Join historic_characters On  historic_characters.CharacterID=" + (String)object + ".CharacterID And historic_characters.GameID=" + (String)object + ".GameID And historic_characters.WorldID=" + (String)object + ".WorldID";
        int n2 = 17;
        int n3 = this.knv().kkl();
        if (n3 > 6) {
            n3 = 6;
        }
        if (n3 < 1) {
            this.lfq = 0;
            n2 = 20;
        } else {
            this.lfq = n3 * n2 + 3 - n2;
        }
        String string7 = " LIMIT " + this.lfq + "," + n2;
        String string8 = "Select if(" + (String)object + ".CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) As PlayerName,if(" + (String)object + ".CharacterID<10000000,login_characters.Race,historic_characters.Race) As Race,if(" + (String)object + ".CharacterID<10000000,login_characters.Gender,historic_characters.Gender) As Gender,cast(sum(" + string5 + ") As Unsigned) As TotalKills,(SELECT COUNT(" + (String)object + ".CharacterID)  FROM " + (String)object + string6 + " WHERE " + (String)object + ".GameID=" + abkw + " AND   " + (String)object + ".WorldID=" + abkx + (String)object2 + ") AS TOTAL_ENTRIES From " + (String)object + string6 + " Where " + (String)object + ".GameID=" + abkw + " And " + (String)object + ".WorldID=" + abkx + string2 + string + " Group By " + (String)object + ".CharacterID Order By TotalKills desc " + string7;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string8);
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
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            eig eig2 = new eig(this);
            try {
                block10: for (int j = 0; j < nojArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            eig2.dqb = nojArray[j].toString();
                            continue block10;
                        }
                        case 1: {
                            eig2.jhw = SFDarkfallConstants.aal(Integer.parseInt(nojArray[j].toString()));
                            continue block10;
                        }
                        case 2: {
                            eig2.jgz = SFDarkfallConstants.aau(Integer.parseInt(nojArray[j].toString()));
                            continue block10;
                        }
                        case 3: {
                            eig2.abvf = nojArray[j].toString();
                            continue block10;
                        }
                        case 4: {
                            if (this.lfv != 0) continue block10;
                            this.lfv = Integer.parseInt(nojArray[j].toString());
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPlayerJournalFactionHighscoreHarvester", "handleSqlResultMessage() Number format exception : " + String.valueOf(nopArray[i]) + " for ");
                continue;
            }
            this.acgr.add(eig2);
        }
        if (this.lfv > 100) {
            this.lfv = 100;
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.HighscoreFactionCommon.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester : " + SFWebGateJournalRequest.HighscoreFactionCommon.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aac(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Entries", false);
        node.appendChild(element);
        Element element2 = this.kka().aal("Players", false);
        node.appendChild(element2);
        int n = 0;
        for (int i = 0; i < this.acgr.size(); ++i) {
            n = this.lfq + i + 1;
            eig eig2 = (eig)this.acgr.get(i);
            Element element3 = i < 3 && this.knv().kkl() < 1 ? this.kka().aal("Entry", false) : this.kka().aal("Player", false);
            Element element4 = this.kka().aac(String.valueOf(n), "Index", false);
            Element element5 = this.kka().aac(eig2.dqb, "FullName", false);
            Element element6 = this.kka().aac(eig2.jhw, "Race", false);
            Element element7 = this.kka().aac(eig2.jgz, "Gender", false);
            Element element8 = this.kka().aac(eig2.abvf, "Counter", false);
            element3.appendChild(element4);
            element3.appendChild(element5);
            element3.appendChild(element6);
            element3.appendChild(element7);
            element3.appendChild(element8);
            if (i < 3 && this.knv().kkl() < 1) {
                element.appendChild(element3);
                continue;
            }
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
        this.acgr.clear();
        this.acgr = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

