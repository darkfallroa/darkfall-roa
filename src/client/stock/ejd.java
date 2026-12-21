// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGamelogicInfo;

public class ejd
extends ehj {
    private static final int acju = 6;
    private static final int acjv = 0;
    private static final int acjw = 1;
    private static final int acjx = 2;
    private static final int acjy = 3;
    private static final int acjz = 4;
    private static final int acka = 5;
    private List acgr = ner.rzj();
    private Filters$TimeFilters acgs = Filters$TimeFilters.Day;
    private SFWebGateJournalRequest acgt = null;
    private int rjq = -1;

    public ejd(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        int n;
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
        String string = "login_characters";
        String string2 = "historic_characters";
        Object object = "";
        this.acgt = SFWebGateJournalRequest.getValueByOrdinal(this.rjq);
        switch (this.acgt) {
            case HighScoreMonsterHarvester: {
                object2 = "player_pve_highscore_";
                break;
            }
            case HighScoreCraftingHarvester: {
                object2 = "player_crafting_highscore_";
                break;
            }
            case HighScoreEnchantedHarvester: {
                object2 = "player_enchanting_highscore_";
                break;
            }
            case HighScoreShipsHarvester: {
                object2 = "player_destroyed_resource_highscore_";
                object = " And ParentResourceName='" + SFGamelogicInfo.sby().dww(SFResourceConstants.uub) + "'";
                break;
            }
            case HighScoreWarhulksHarvester: {
                object2 = "player_destroyed_resource_highscore_";
                object = " And ParentResourceName='" + SFGamelogicInfo.sby().dww(SFResourceConstants.utq) + "'";
                break;
            }
            case HighScoreCannonsHarvester: {
                object2 = "player_destroyed_resource_highscore_";
                object = " And ParentResourceName='" + SFGamelogicInfo.sby().dww(SFResourceConstants.uti) + "'";
                break;
            }
            case HighScoreCityElementsHarvester: {
                object2 = "player_destroyed_resource_highscore_";
                object = " And ParentResourceName='" + SFGamelogicInfo.sby().dww(SFResourceConstants.uxx) + "'";
                break;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.kjz();
                return;
            }
        }
        this.acgs = Filters$TimeFilters.getValueByOrdinal(this.knv().kkj());
        Object object2 = switch (this.acgs) {
            case Filters$TimeFilters.Day -> (String)object2 + "day";
            case Filters$TimeFilters.Week -> (String)object2 + "week";
            case Filters$TimeFilters.Month -> (String)object2 + "month";
            case Filters$TimeFilters.AllTime -> (String)object2 + "all_time";
            default -> (String)object2 + "day";
        };
        Object object3 = "";
        if (this.acdl != null && this.aayr != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.acdl))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case RESOURCE_NAME: {
                    object3 = " AND (if(" + (String)object2 + ".CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) Like '%" + this.aayr + "%')";
                    break;
                }
            }
        }
        String string3 = " Left Join login_characters On  login_characters.CharacterID=" + (String)object2 + ".CharacterID And login_characters.GameID=" + (String)object2 + ".GameID And login_characters.WorldID=" + (String)object2 + ".WorldID Left Join historic_characters On  historic_characters.CharacterID=" + (String)object2 + ".CharacterID And historic_characters.GameID=" + (String)object2 + ".GameID And historic_characters.WorldID=" + (String)object2 + ".WorldID";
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
        String string4 = " LIMIT " + this.lfq + "," + n2;
        String string5 = "Select if(" + (String)object2 + ".CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) As PlayerName,if(" + (String)object2 + ".CharacterID<10000000,login_characters.Race,historic_characters.Race) As Race,if(" + (String)object2 + ".CharacterID<10000000,login_characters.Gender,historic_characters.Gender) As Gender,TotalValue,Counter,(SELECT COUNT(" + (String)object2 + ".CharacterID)  FROM " + (String)object2 + string3 + " WHERE " + (String)object2 + ".GameID=" + abkw + " AND   " + (String)object2 + ".WorldID=" + abkx + (String)object + (String)object3 + ") AS TOTAL_ENTRIES FROM " + (String)object2 + string3 + " WHERE " + (String)object2 + ".GameID=" + abkw + " AND   " + (String)object2 + ".WorldID=" + abkx + (String)object + (String)object3 + " Order By TotalValue Desc,Counter Desc " + string4;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string5);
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
            ejf ejf2 = new ejf(this);
            try {
                block11: for (int j = 0; j < nojArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            ejf2.dqb = nojArray[j].toString();
                            continue block11;
                        }
                        case 1: {
                            ejf2.jhw = SFDarkfallConstants.aal(Integer.parseInt(nojArray[j].toString()));
                            continue block11;
                        }
                        case 2: {
                            ejf2.jgz = SFDarkfallConstants.aau(Integer.parseInt(nojArray[j].toString()));
                            continue block11;
                        }
                        case 3: {
                            ejf2.ackf = nojArray[j].toString();
                            continue block11;
                        }
                        case 4: {
                            ejf2.abvf = nojArray[j].toString();
                            continue block11;
                        }
                        case 5: {
                            if (this.lfv != 0) continue block11;
                            this.lfv = Integer.parseInt(nojArray[j].toString());
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            this.acgr.add(ejf2);
        }
        if (this.lfv > 100) {
            this.lfv = 100;
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.HighscoreCommon.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester : " + SFWebGateJournalRequest.HighscoreCommon.getName();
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
            ejf ejf2 = (ejf)this.acgr.get(i);
            Element element3 = i < 3 && this.knv().kkl() < 1 ? this.kka().aal("Entry", false) : this.kka().aal("Player", false);
            Element element4 = this.kka().aac(String.valueOf(n), "Index", false);
            Element element5 = this.kka().aac(ejf2.dqb, "FullName", false);
            Element element6 = this.kka().aac(ejf2.jhw, "Race", false);
            Element element7 = this.kka().aac(ejf2.jgz, "Gender", false);
            Element element8 = this.kka().aac(ejf2.ackf, "WeightValue", false);
            Element element9 = this.kka().aac(ejf2.abvf, "Counter", false);
            element3.appendChild(element4);
            element3.appendChild(element5);
            element3.appendChild(element6);
            element3.appendChild(element7);
            element3.appendChild(element8);
            element3.appendChild(element9);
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

