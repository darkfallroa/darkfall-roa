// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class eka
extends ehj {
    private int acng = 0;
    private int acnh = 0;
    private boolean acni = false;

    public eka(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        Object object;
        SFGUID sFGUID = this.knu().abob.kle();
        if (this.acdm == null || this.acdm.trim().equals("") || this.acdn == null || this.acdn.trim().equals("")) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        int n = sFGUID.getObjectSpaceGUID();
        Object object2 = "";
        int n2 = SFDarkfallConfig.bqo(this.acdn);
        if (SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2) && this.acdn != null) {
            SFDarkfallConfig$SortSearchBy sFDarkfallConfig$SortSearchBy = SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2);
            switch (sFDarkfallConfig$SortSearchBy) {
                case PLAYER_NAME: {
                    object = this.knv().kkq();
                    if (object == null || ((Object)object).length != 1) {
                        this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                        this.kjz();
                        return;
                    }
                    String[] stringArray = this.acdm.split(" ");
                    if (stringArray.length != 2 || stringArray[0] == null || stringArray[1] == null) {
                        this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                        this.kjz();
                        return;
                    }
                    this.acni = n < object[0];
                    String string = "player_pvp_overview";
                    object2 = "Select Kills,Deaths From player_pvp_overview Where player_pvp_overview.GameID=" + abkw + " And player_pvp_overview.WorldID=" + abkx + " And ((CharacterID=" + n + " And  TargetCharacterID=" + (int)object[0] + ") OR (CharacterID=" + (int)object[0] + " And  TargetCharacterID=" + n + "))";
                    break;
                }
                case GENDER: {
                    int n3 = SFDarkfallConstants.aas(this.acdm);
                    if (n3 == 0) {
                        this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                        this.kjz();
                        return;
                    }
                    object2 = "Select Kills,Deaths From player_pvp_gender_overview Where GameID=" + abkw + " And WorldID=" + abkx + " And  CharacterID=" + n + " And Gender='" + n3 + "'";
                    break;
                }
                case RACE: {
                    int n4 = SFDarkfallConstants.aaq(this.acdm);
                    if (n4 == 0) {
                        this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                        this.kjz();
                        return;
                    }
                    object2 = "Select Kills,Deaths From player_pvp_race_overview Where GameID=" + abkw + " And WorldID=" + abkx + " And  CharacterID=" + n + " And TargetRace='" + n4 + "'";
                    break;
                }
                case SKILL: {
                    object2 = "Select Kills,Deaths From player_pvp_skill_overview Where GameID=" + abkw + " And WorldID=" + abkx + " And  CharacterID=" + n + " And SkillName='s_" + this.acdm + "'";
                    break;
                }
                case TILE_NAME: {
                    object2 = "Select Kills,Deaths From player_pvp_tile_overview Inner Join tileids_names On tileids_names.TileID=player_pvp_tile_overview.TileID Where GameID=" + abkw + " And WorldID=" + abkx + " And  CharacterID=" + n + " And TileName='" + this.acdm + "'";
                    break;
                }
                case CLAN_NAME: {
                    object2 = "Select Kills,Deaths From player_pvp_clan_overview Where GameID=" + abkw + " And WorldID=" + abkx + " And  CharacterID=" + n + " And ClanName='" + this.acdm + "'";
                    break;
                }
                default: {
                    this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                    this.kjz();
                    return;
                }
            }
        }
        object = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        ((mam)object).blg("Darkfall_Read");
        ((mam)object).blh((String)object2);
        this.MessageDelegator.aab((SFMiddlewareMessage)object);
    }

    private void aak(man man2) {
        noj[] nojArray;
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (noo2.lrj() != 0) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        if (nopArray.length == 1 && (nojArray = nopArray[0].sqn()).length == 2) {
            try {
                if (this.acni) {
                    this.acnh = Integer.parseInt(nojArray[0].toString());
                    this.acng = Integer.parseInt(nojArray[1].toString());
                } else {
                    this.acng = Integer.parseInt(nojArray[0].toString());
                    this.acnh = Integer.parseInt(nojArray[1].toString());
                }
            }
            catch (NumberFormatException numberFormatException) {
                this.acng = 0;
                this.acnh = 0;
            }
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.PlayersKillsDeathsOverviewHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For  Harvester:" + SFWebGateJournalRequest.PlayersKillsDeathsOverviewHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        Element element = this.kka().aal("Fights", false);
        float f = this.acnh != 0 ? (float)this.acng / (float)this.acnh : (float)this.acng;
        Element element2 = this.kka().aac(String.valueOf(this.acnh), "Loses", false);
        Element element3 = this.kka().aac(String.valueOf(this.acng), "Wins", false);
        Element element4 = this.kka().aac(String.valueOf(this.acnh + this.acng), "TotalFights", false);
        Element element5 = this.kka().aac(String.valueOf(f), "Ratio", false);
        element.appendChild(element2);
        element.appendChild(element3);
        element.appendChild(element4);
        element.appendChild(element5);
        node.appendChild(element);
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
        this.MessageDelegator.aoi(this.getGUID());
    }
}

