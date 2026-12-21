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

public class gev
extends afz {
    private int dFs = 0;
    private int dFt = 0;

    public gev(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        SFGUID sFGUID = this.bId().eNN.EC();
        if (this.aqg == null || this.aqg.trim().equals("") || this.aqh == null || this.aqh.trim().equals("")) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        String string = "";
        String string2 = "";
        String string3 = "";
        String string4 = "player_pve_overview";
        String string5 = "player_pve_monster_skill_overview";
        String string6 = "player_pve_monster_tile_overview";
        int n2 = hip.lG(this.aqh);
        if (SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2) && this.aqh != null) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case RESOURCE_NAME: {
                    string = " And ResourceName='r_" + this.aqg + "'";
                    string3 = "player_pve_overview";
                    break;
                }
                case SKILL: {
                    string = " And SkillName='s_" + this.aqg + "'";
                    string3 = "player_pve_monster_skill_overview";
                    break;
                }
                case TILE_NAME: {
                    string = " And TileName='" + this.aqg + "'";
                    string3 = "player_pve_monster_tile_overview";
                    string2 = " Inner Join tileids_names On tileids_names.TileID=" + string3 + ".TileID";
                    break;
                }
            }
        }
        String string7 = "SELECT Cast(Sum(Kills) As Unsigned) As Kills,Cast(Sum(Deaths) As Unsigned) As Deaths  FROM " + string3 + string2 + " WHERE WorldID=" + bbb + " AND   GameID=" + bba + " AND   CharacterID=" + sFGUID.getObjectSpaceGUID() + string;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string7);
        this.MessageDelegator.b(bck2);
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
                this.dFs = Integer.parseInt(cznArray[0].toString());
                this.dFt = Integer.parseInt(cznArray[1].toString());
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
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.PveDetailsRatioHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.PveDetailsRatioHarvester.getName();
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

