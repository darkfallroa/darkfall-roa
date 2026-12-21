// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

public class dnp
extends afz {
    private static final int abI = 0;
    private static final int m = 1;
    private static final int ewY = 2;
    private static final int TIMESTAMP = 3;
    private static final int ewZ = 4;
    private List exa = kvs.cgy();

    public dnp(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        String string;
        int n2;
        if (this.aqg == null || this.aqg.trim().equals("")) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.aqg = this.aqg.replace(" ", "_");
        int n3 = this.bId().eNN.EC().getObjectSpaceGUID();
        String string2 = "player_crafting_history";
        String string3 = " And ResourceName Like '%" + this.aqg + "%'";
        String string4 = "";
        if (this.tO != null && this.tN != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.tO))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case TIMEDATA: 
                case RESOURCE_NAME: 
                case QUANTITY: 
                case TILE_NAME: {
                    string = hip.lF(this.tO);
                    if (string == null) break;
                    string4 = " Order By " + string + " " + this.tN;
                    break;
                }
            }
        }
        String string5 = " Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID";
        string = " LIMIT " + this.tK + "," + 20;
        String string6 = "SELECT  ResourceName,Quantity,TileName,TimeStamp, (SELECT COUNT(ResourceName)  FROM  (Select TileID,ResourceName From player_crafting_history WHERE WorldID=" + bbb + " AND   GameID=" + bba + " AND   CharacterID=" + n3 + string3 + ") As TotalEntries " + " Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID" + ") From " + " (Select WorldID,GameID,TimeStamp,ResourceName,Quantity,CharacterID," + "player_crafting_history" + ".TileID FROM " + "player_crafting_history" + " WHERE WorldID=" + bbb + " AND   GameID=" + bba + " AND   CharacterID= " + n3 + string3 + ") As TotalEntries " + " Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID" + string4 + string;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string6);
        this.MessageDelegator.b(bck2);
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        this.tP = hiuArray.length;
        eiu eiu2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            Object[] objectArray = hiuArray[i2].bqM();
            assert (lpsArray.length == objectArray.length);
            eiu2 = new eiu(this, null);
            try {
                block10: for (int i3 = 0; i3 < objectArray.length; ++i3) {
                    switch (i3) {
                        case 0: {
                            eiu2.ResourceName = objectArray[i3].toString();
                            continue block10;
                        }
                        case 1: {
                            eiu2.jW = Float.valueOf(objectArray[i3].toString()).intValue();
                            continue block10;
                        }
                        case 2: {
                            eiu2.aCn = objectArray[i3].toString();
                            continue block10;
                        }
                        case 3: {
                            eiu2.foe = objectArray[i3].toString();
                            continue block10;
                        }
                        case 4: {
                            if (this.tQ != 0) continue block10;
                            this.tQ = Integer.valueOf(objectArray[i3].toString());
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, "SFPlayerJournalCraftingDetailsHarvester", "receiveMiddlewareMessage() Invalid Entry " + Arrays.toString(objectArray));
                continue;
            }
            this.exa.add(eiu2);
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.CreationDetailsHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester:" + SFWebGateJournalRequest.CreationDetailsHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        String string = "r_" + this.aqg;
        int n2 = hsj.bvJ().getType(string);
        String string2 = n2 != -1 ? lft.Jn(n2) : "";
        Element element = this.Dv().b("Selected", false);
        element.appendChild(this.Dv().b(string2, "Resource", false));
        node.appendChild(element);
        Element element2 = this.Dv().b("Entries", true);
        int n3 = 0;
        for (eiu eiu2 : this.exa) {
            String string3 = eiu2.foe;
            int n4 = eiu2.jW;
            String string4 = lft.rx(eiu2.ResourceName);
            String string5 = eiu2.aCn;
            Element element3 = this.Dv().b("Entry", false);
            element3.appendChild(this.Dv().b(String.valueOf(n3), "ID", false));
            element3.appendChild(this.Dv().b(string4, "ResourceName", false));
            element3.appendChild(this.Dv().b(String.valueOf(n4), "Quantity", false));
            element3.appendChild(this.Dv().b(string5, "TileName", false));
            element3.appendChild(this.Dv().b(string3, "TimeData", false));
            element2.appendChild(element3);
            ++n3;
        }
        node.appendChild(element2);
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
        this.exa = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

