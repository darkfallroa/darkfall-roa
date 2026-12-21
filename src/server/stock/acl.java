// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.framework.webgate.journal.harvester.SFPlayerJournalDestructionHarvester$StructureTypes;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

public class acl
extends afz {
    private static final int aeR = 0;
    private static final int aeS = 1;
    private static final int fF = 2;
    private static final int aeT = 3;
    private static final int uY = 4;
    private List aeU = kvs.cgy();

    public acl(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        String string;
        int n2;
        String string2 = SFPlayerJournalDestructionHarvester$StructureTypes.getRealName(this.bIe().getText());
        if (string2 == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        String string3 = "  And ParentResourceName=" + string2;
        int n3 = this.bId().eNN.EC().getObjectSpaceGUID();
        String string4 = "player_destroyed_resource_history";
        String string5 = "";
        String string6 = "";
        if (this.aqf != null && this.tM != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.aqf))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case RESOURCE_NAME: {
                    string5 = " And DisplayName Like '%" + this.tM + "%'";
                    break;
                }
            }
        }
        if (this.tO != null && this.tN != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.tO))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case RESOURCE_NAME: {
                    string6 = " Order By DisplayName " + this.tN;
                    break;
                }
                case TIMEDATA: {
                    string6 = " Order By TimeStamp " + this.tN;
                    break;
                }
                case SKILL: 
                case TILE_NAME: {
                    string = hip.lF(this.tO);
                    if (string == null) break;
                    string6 = " Order By " + string + " " + this.tN;
                    break;
                }
            }
        }
        String string7 = " Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID";
        string = " LIMIT " + this.tK + "," + 20;
        String string8 = "SELECT  TimeStamp,SkillName,DisplayName,TileName,(SELECT COUNT(DisplayName)  FROM  (Select TileID,DisplayName From player_destroyed_resource_history WHERE WorldID=" + bbb + " AND   GameID=" + bba + string3 + " AND   CharacterID=" + n3 + string5 + ") As TotalEntries " + ")" + " FROM   (Select WorldID,GameID,TimeStamp,SkillName,CharacterID,DisplayName,player_destroyed_resource_history.TileID FROM " + "player_destroyed_resource_history" + " WHERE WorldID=" + bbb + " AND   GameID=" + bba + string3 + " AND   CharacterID=" + n3 + string5 + ") As TotalEntries " + " Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID" + string6 + string;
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
        kdl kdl2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            kdl2 = new kdl(this, null);
            block8: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                switch (i3) {
                    case 0: {
                        kdl2.foe = cznArray[i3].toString();
                        continue block8;
                    }
                    case 1: {
                        kdl2.SkillName = cznArray[i3].toString();
                        continue block8;
                    }
                    case 2: {
                        kdl2.ResourceName = cznArray[i3].toString();
                        continue block8;
                    }
                    case 3: {
                        kdl2.aCn = cznArray[i3].toString();
                        continue block8;
                    }
                    case 4: {
                        if (this.tQ != 0) continue block8;
                        this.tQ = Integer.valueOf(cznArray[i3].toString());
                    }
                }
            }
            this.aeU.add(kdl2);
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.DestructionDetaisHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester " + SFWebGateJournalRequest.DestructionDetaisHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Entries", true);
        int n2 = 0;
        for (kdl kdl2 : this.aeU) {
            String string = kdl2.foe;
            String string2 = kdl2.SkillName.replace("s_", "");
            String string3 = kdl2.ResourceName;
            String string4 = kdl2.aCn;
            Element element2 = this.Dv().b("Entry", false);
            element2.appendChild(this.Dv().b(String.valueOf(n2), "ID", false));
            element2.appendChild(this.Dv().b(string3, "ResourceName", false));
            element2.appendChild(this.Dv().b(string2, "Skill", false));
            element2.appendChild(this.Dv().b(string4, "TileName", false));
            element2.appendChild(this.Dv().b(string, "TimeData", false));
            element.appendChild(element2);
            ++n2;
        }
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
        this.aeU = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

