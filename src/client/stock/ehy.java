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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

public class ehy
extends ehj {
    private static final int acfh = 0;
    private static final int acfi = 1;
    private static final int acfj = 2;
    private static final int acfk = 3;
    private static final int acfl = 4;
    private List acfm = ner.rzj();

    public ehy(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        Object object;
        int n;
        String string = SFPlayerJournalDestructionHarvester$StructureTypes.getRealName(this.knv().getText());
        if (string == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        String string2 = "  And ParentResourceName=" + string;
        int n2 = this.knu().abob.kle().getObjectSpaceGUID();
        String string3 = "player_destroyed_resource_history";
        Object object2 = "";
        Object object3 = "";
        if (this.acdl != null && this.aayr != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.acdl))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case RESOURCE_NAME: {
                    object2 = " And DisplayName Like '%" + this.aayr + "%'";
                    break;
                }
            }
        }
        if (this.lft != null && this.lfs != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.lft))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case RESOURCE_NAME: {
                    object3 = " Order By DisplayName " + this.lfs;
                    break;
                }
                case TIMEDATA: {
                    object3 = " Order By TimeStamp " + this.lfs;
                    break;
                }
                case SKILL: 
                case TILE_NAME: {
                    object = SFDarkfallConfig.bqn(this.lft);
                    if (object == null) break;
                    object3 = " Order By " + (String)object + " " + this.lfs;
                    break;
                }
            }
        }
        String string4 = " Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID";
        object = " LIMIT " + this.lfq + ",20";
        String string5 = "SELECT  TimeStamp,SkillName,DisplayName,TileName,(SELECT COUNT(DisplayName)  FROM  (Select TileID,DisplayName From player_destroyed_resource_history WHERE WorldID=" + abkx + " AND   GameID=" + abkw + string2 + " AND   CharacterID=" + n2 + (String)object2 + ") As TotalEntries ) FROM   (Select WorldID,GameID,TimeStamp,SkillName,CharacterID,DisplayName,player_destroyed_resource_history.TileID FROM player_destroyed_resource_history WHERE WorldID=" + abkx + " AND   GameID=" + abkw + string2 + " AND   CharacterID=" + n2 + (String)object2 + ") As TotalEntries  Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID" + (String)object3 + (String)object;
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
        eia eia2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            eia2 = new eia(this);
            block8: for (int j = 0; j < nojArray.length; ++j) {
                switch (j) {
                    case 0: {
                        eia2.acey = nojArray[j].toString();
                        continue block8;
                    }
                    case 1: {
                        eia2.SkillName = nojArray[j].toString();
                        continue block8;
                    }
                    case 2: {
                        eia2.ResourceName = nojArray[j].toString();
                        continue block8;
                    }
                    case 3: {
                        eia2.aah = nojArray[j].toString();
                        continue block8;
                    }
                    case 4: {
                        if (this.lfv != 0) continue block8;
                        this.lfv = Integer.valueOf(nojArray[j].toString());
                    }
                }
            }
            this.acfm.add(eia2);
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.DestructionDetaisHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester " + SFWebGateJournalRequest.DestructionDetaisHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Entries", true);
        int n = 0;
        for (eia eia2 : this.acfm) {
            String string = eia2.acey;
            String string2 = eia2.SkillName.replace("s_", "");
            String string3 = eia2.ResourceName;
            String string4 = eia2.aah;
            Element element2 = this.kka().aal("Entry", false);
            element2.appendChild(this.kka().aac(String.valueOf(n), "ID", false));
            element2.appendChild(this.kka().aac(string3, "ResourceName", false));
            element2.appendChild(this.kka().aac(string2, "Skill", false));
            element2.appendChild(this.kka().aac(string4, "TileName", false));
            element2.appendChild(this.kka().aac(string, "TimeData", false));
            element.appendChild(element2);
            ++n;
        }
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
        this.acfm = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

