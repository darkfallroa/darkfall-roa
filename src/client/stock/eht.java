// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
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
import spenefett.util.SFGamelogicInfo;

public class eht
extends ehj {
    private static final int aceq = 0;
    private static final int acer = 1;
    private static final int aces = 2;
    private static final int acet = 3;
    private static final int aceu = 4;
    private List acev = ner.rzj();

    public eht(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        Object object;
        int n;
        if (this.acdm == null || this.acdm.trim().equals("")) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        this.acdm = this.acdm.replace(" ", "_");
        int n2 = this.knu().abob.kle().getObjectSpaceGUID();
        String string = "player_crafting_history";
        String string2 = " And ResourceName Like '%" + this.acdm + "%'";
        Object object2 = "";
        if (this.lft != null && this.lfs != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.lft))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case TIMEDATA: 
                case RESOURCE_NAME: 
                case QUANTITY: 
                case TILE_NAME: {
                    object = SFDarkfallConfig.bqn(this.lft);
                    if (object == null) break;
                    object2 = " Order By " + (String)object + " " + this.lfs;
                    break;
                }
            }
        }
        String string3 = " Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID";
        object = " LIMIT " + this.lfq + ",20";
        String string4 = "SELECT  ResourceName,Quantity,TileName,TimeStamp, (SELECT COUNT(ResourceName)  FROM  (Select TileID,ResourceName From player_crafting_history WHERE WorldID=" + abkx + " AND   GameID=" + abkw + " AND   CharacterID=" + n2 + string2 + ") As TotalEntries  Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID) From  (Select WorldID,GameID,TimeStamp,ResourceName,Quantity,CharacterID,player_crafting_history.TileID FROM player_crafting_history WHERE WorldID=" + abkx + " AND   GameID=" + abkw + " AND   CharacterID= " + n2 + string2 + ") As TotalEntries  Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID" + (String)object2 + (String)object;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string4);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        this.lfu = nopArray.length;
        ehv ehv2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            Object[] objectArray = nopArray[i].sqn();
            assert (nohArray.length == objectArray.length);
            ehv2 = new ehv(this);
            try {
                block10: for (int j = 0; j < objectArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            ehv2.ResourceName = objectArray[j].toString();
                            continue block10;
                        }
                        case 1: {
                            ehv2.gjm = Float.valueOf(objectArray[j].toString()).intValue();
                            continue block10;
                        }
                        case 2: {
                            ehv2.aah = objectArray[j].toString();
                            continue block10;
                        }
                        case 3: {
                            ehv2.acey = objectArray[j].toString();
                            continue block10;
                        }
                        case 4: {
                            if (this.lfv != 0) continue block10;
                            this.lfv = Integer.valueOf(objectArray[j].toString());
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPlayerJournalCraftingDetailsHarvester", "receiveMiddlewareMessage() Invalid Entry " + Arrays.toString(objectArray));
                continue;
            }
            this.acev.add(ehv2);
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.CreationDetailsHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester:" + SFWebGateJournalRequest.CreationDetailsHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        String string = "r_" + this.acdm;
        int n = SFGamelogicInfo.sby().arm(string);
        String string2 = n != -1 ? SFResourceConstants.brt(n) : "";
        Element element = this.kka().aal("Selected", false);
        element.appendChild(this.kka().aac(string2, "Resource", false));
        node.appendChild(element);
        Element element2 = this.kka().aal("Entries", true);
        int n2 = 0;
        for (ehv ehv2 : this.acev) {
            String string3 = ehv2.acey;
            int n3 = ehv2.gjm;
            String string4 = SFResourceConstants.aqc(ehv2.ResourceName);
            String string5 = ehv2.aah;
            Element element3 = this.kka().aal("Entry", false);
            element3.appendChild(this.kka().aac(String.valueOf(n2), "ID", false));
            element3.appendChild(this.kka().aac(string4, "ResourceName", false));
            element3.appendChild(this.kka().aac(String.valueOf(n3), "Quantity", false));
            element3.appendChild(this.kka().aac(string5, "TileName", false));
            element3.appendChild(this.kka().aac(string3, "TimeData", false));
            element2.appendChild(element3);
            ++n2;
        }
        node.appendChild(element2);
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
        this.acev = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

