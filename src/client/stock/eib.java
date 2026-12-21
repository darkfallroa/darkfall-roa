// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

public class eib
extends ehj {
    private static final int acga = 0;
    private static final int acgb = 1;
    private static final int acgc = 2;
    private static final int acgd = 3;
    private static final int acge = 4;
    private static final int acgf = 5;
    private List acgg = ner.rzj();

    public eib(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        Object object;
        int n;
        int n2 = this.knu().abob.kle().getObjectSpaceGUID();
        String string = "player_enchanting_history";
        Object object2 = "";
        Object object3 = "";
        if (this.acdl != null && this.aayr != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.acdl))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case RESOURCE_NAME: {
                    object2 = " And ResourceName Like '%" + this.aayr + "%'";
                    break;
                }
            }
        }
        if (this.lft != null && this.lfs != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.lft))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case TIMEDATA: {
                    object3 = " Order By TimeStamp " + this.lfs;
                    break;
                }
                case RESOURCE_NAME: 
                case SOURCE: 
                case RESULT: 
                case TILE_NAME: {
                    object = SFDarkfallConfig.bqn(this.lft);
                    if (object == null) break;
                    object3 = " Order By " + (String)object + " " + this.lfs;
                    break;
                }
            }
        }
        String string2 = " Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID";
        object = " LIMIT " + this.lfq + ",20";
        String string3 = "SELECT  OriginalResource,ResourceName,ResultResource,TileName,TimeStamp, (SELECT COUNT(ResourceName)  FROM  (Select TileID,ResourceName From player_enchanting_history WHERE WorldID=" + abkx + " AND   GameID=" + abkw + " AND   CharacterID=" + n2 + (String)object2 + ") As TotalEntries  Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID) From  (Select WorldID,GameID,TimeStamp,OriginalResource,ResourceName,ResultResource,CharacterID,player_enchanting_history.TileID FROM player_enchanting_history WHERE WorldID=" + abkx + " AND   GameID=" + abkw + " AND   CharacterID= " + n2 + (String)object2 + ") As TotalEntries  Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID" + (String)object3 + (String)object;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string3);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        this.lfu = nopArray.length;
        eid eid2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            eid2 = new eid(this);
            block9: for (int j = 0; j < nojArray.length; ++j) {
                switch (j) {
                    case 0: {
                        eid2.acgj = SFResourceConstants.aqc(nojArray[j].toString());
                        continue block9;
                    }
                    case 1: {
                        eid2.ResourceName = SFResourceConstants.aqc(nojArray[j].toString());
                        continue block9;
                    }
                    case 2: {
                        eid2.acgk = SFResourceConstants.aqc(nojArray[j].toString());
                        continue block9;
                    }
                    case 3: {
                        eid2.aah = nojArray[j].toString();
                        continue block9;
                    }
                    case 4: {
                        eid2.acey = nojArray[j].toString();
                        continue block9;
                    }
                    case 5: {
                        if (this.lfv != 0) continue block9;
                        this.lfv = Integer.valueOf(nojArray[j].toString());
                    }
                }
            }
            this.acgg.add(eid2);
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.EnchantedHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester:" + SFWebGateJournalRequest.EnchantedHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Entries", true);
        for (eid eid2 : this.acgg) {
            String string = eid2.acey;
            String string2 = eid2.acgj;
            String string3 = SFResourceConstants.aqc(eid2.ResourceName);
            String string4 = eid2.acgk;
            String string5 = eid2.aah;
            Element element2 = this.kka().aal("Entry", false);
            element2.appendChild(this.kka().aac(string2, "Source", false));
            element2.appendChild(this.kka().aac(string3, "ResourceName", false));
            element2.appendChild(this.kka().aac(string4, "Result", false));
            element2.appendChild(this.kka().aac(string5, "TileName", false));
            element2.appendChild(this.kka().aac(string, "TimeData", false));
            element.appendChild(element2);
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
        this.acgg = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

