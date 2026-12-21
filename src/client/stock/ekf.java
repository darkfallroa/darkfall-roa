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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class ekf
extends ehj {
    private int acng = 0;
    private int acnh = 0;

    public ekf(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        SFGUID sFGUID = this.knu().abob.kle();
        if (this.acdm == null || this.acdm.trim().equals("") || this.acdn == null || this.acdn.trim().equals("")) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        Object object = "";
        Object object2 = "";
        String string = "";
        String string2 = "player_pve_overview";
        String string3 = "player_pve_monster_skill_overview";
        String string4 = "player_pve_monster_tile_overview";
        int n = SFDarkfallConfig.bqo(this.acdn);
        if (SFDarkfallConfig$SortSearchBy.isValidOrdinal(n) && this.acdn != null) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case RESOURCE_NAME: {
                    object = " And ResourceName='r_" + this.acdm + "'";
                    string = "player_pve_overview";
                    break;
                }
                case SKILL: {
                    object = " And SkillName='s_" + this.acdm + "'";
                    string = "player_pve_monster_skill_overview";
                    break;
                }
                case TILE_NAME: {
                    object = " And TileName='" + this.acdm + "'";
                    string = "player_pve_monster_tile_overview";
                    object2 = " Inner Join tileids_names On tileids_names.TileID=" + string + ".TileID";
                    break;
                }
            }
        }
        String string5 = "SELECT Cast(Sum(Kills) As Unsigned) As Kills,Cast(Sum(Deaths) As Unsigned) As Deaths  FROM " + string + (String)object2 + " WHERE WorldID=" + abkx + " AND   GameID=" + abkw + " AND   CharacterID=" + sFGUID.getObjectSpaceGUID() + (String)object;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string5);
        this.MessageDelegator.aab(mam2);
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
                this.acng = Integer.parseInt(nojArray[0].toString());
                this.acnh = Integer.parseInt(nojArray[1].toString());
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
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.PveDetailsRatioHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.PveDetailsRatioHarvester.getName();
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

