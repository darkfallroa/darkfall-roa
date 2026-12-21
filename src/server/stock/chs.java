// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class chs
extends afz {
    private int dFs = 0;
    private int dFt = 0;
    private boolean dFu = false;

    public chs(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        Object object;
        SFGUID sFGUID = this.bId().eNN.EC();
        if (this.aqg == null || this.aqg.trim().equals("") || this.aqh == null || this.aqh.trim().equals("")) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        int n2 = sFGUID.getObjectSpaceGUID();
        String string = "";
        int n3 = hip.lG(this.aqh);
        if (SFDarkfallConfig$SortSearchBy.isValidOrdinal(n3) && this.aqh != null) {
            SFDarkfallConfig$SortSearchBy sFDarkfallConfig$SortSearchBy = SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n3);
            switch (sFDarkfallConfig$SortSearchBy) {
                case PLAYER_NAME: {
                    object = this.bIe().bxO();
                    if (object == null || ((Object)object).length != 1) {
                        this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                        this.Dt();
                        return;
                    }
                    String[] stringArray = this.aqg.split(" ");
                    if (stringArray.length != 2 || stringArray[0] == null || stringArray[1] == null) {
                        this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                        this.Dt();
                        return;
                    }
                    this.dFu = n2 < object[0];
                    String string2 = "player_pvp_overview";
                    string = "Select Kills,Deaths From player_pvp_overview Where player_pvp_overview.GameID=" + bba + " And " + "player_pvp_overview" + ".WorldID=" + bbb + " And ((CharacterID=" + n2 + " And " + " TargetCharacterID=" + (int)object[0] + ") OR " + "(CharacterID=" + (int)object[0] + " And " + " TargetCharacterID=" + n2 + "))";
                    break;
                }
                case GENDER: {
                    int n4 = igs.nB(this.aqg);
                    if (n4 == 0) {
                        this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                        this.Dt();
                        return;
                    }
                    string = "Select Kills,Deaths From player_pvp_gender_overview Where GameID=" + bba + " And WorldID=" + bbb + " And  CharacterID=" + n2 + " And Gender=" + "'" + n4 + "'";
                    break;
                }
                case RACE: {
                    int n5 = igs.nz(this.aqg);
                    if (n5 == 0) {
                        this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                        this.Dt();
                        return;
                    }
                    string = "Select Kills,Deaths From player_pvp_race_overview Where GameID=" + bba + " And WorldID=" + bbb + " And  CharacterID=" + n2 + " And TargetRace=" + "'" + n5 + "'";
                    break;
                }
                case SKILL: {
                    string = "Select Kills,Deaths From player_pvp_skill_overview Where GameID=" + bba + " And WorldID=" + bbb + " And  CharacterID=" + n2 + " And SkillName=" + "'s_" + this.aqg + "'";
                    break;
                }
                case TILE_NAME: {
                    string = "Select Kills,Deaths From player_pvp_tile_overview Inner Join tileids_names On tileids_names.TileID=player_pvp_tile_overview.TileID Where GameID=" + bba + " And WorldID=" + bbb + " And  CharacterID=" + n2 + " And TileName=" + "'" + this.aqg + "'";
                    break;
                }
                case CLAN_NAME: {
                    string = "Select Kills,Deaths From player_pvp_clan_overview Where GameID=" + bba + " And WorldID=" + bbb + " And  CharacterID=" + n2 + " And ClanName=" + "'" + this.aqg + "'";
                    break;
                }
                default: {
                    this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                    this.Dt();
                    return;
                }
            }
        }
        object = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        ((bck)object).dw("Darkfall_Read");
        ((bck)object).dx(string);
        this.MessageDelegator.b((SFMiddlewareMessage)object);
    }

    private void a(ekn ekn2) {
        czn[] cznArray;
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (hsy2.getErrorCode() != 0) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        if (hiuArray.length == 1 && (cznArray = hiuArray[0].bqM()).length == 2) {
            try {
                if (this.dFu) {
                    this.dFt = Integer.parseInt(cznArray[0].toString());
                    this.dFs = Integer.parseInt(cznArray[1].toString());
                } else {
                    this.dFs = Integer.parseInt(cznArray[0].toString());
                    this.dFt = Integer.parseInt(cznArray[1].toString());
                }
            }
            catch (NumberFormatException numberFormatException) {
                this.dFs = 0;
                this.dFt = 0;
            }
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.PlayersKillsDeathsOverviewHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For  Harvester:" + SFWebGateJournalRequest.PlayersKillsDeathsOverviewHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        Element element = this.Dv().b("Fights", false);
        float f2 = this.dFt != 0 ? (float)this.dFs / (float)this.dFt : (float)this.dFs;
        Element element2 = this.Dv().b(String.valueOf(this.dFt), "Loses", false);
        Element element3 = this.Dv().b(String.valueOf(this.dFs), "Wins", false);
        Element element4 = this.Dv().b(String.valueOf(this.dFt + this.dFs), "TotalFights", false);
        Element element5 = this.Dv().b(String.valueOf(f2), "Ratio", false);
        element.appendChild(element2);
        element.appendChild(element3);
        element.appendChild(element4);
        element.appendChild(element5);
        node.appendChild(element);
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
        this.MessageDelegator.bv(this.getGUID());
    }
}

