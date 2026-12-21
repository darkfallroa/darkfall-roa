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
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

public class lhg
extends afz {
    private static final int liY = 0;
    private static final int abI = 1;
    private static final int liZ = 2;
    private static final int ewY = 3;
    private static final int TIMESTAMP = 4;
    private static final int ewZ = 5;
    private List lja = kvs.cgy();

    public lhg(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        String string;
        int n2;
        int n3 = this.bId().eNN.EC().getObjectSpaceGUID();
        String string2 = "player_enchanting_history";
        String string3 = "";
        String string4 = "";
        if (this.aqf != null && this.tM != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.aqf))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case RESOURCE_NAME: {
                    string3 = " And ResourceName Like '%" + this.tM + "%'";
                    break;
                }
            }
        }
        if (this.tO != null && this.tN != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.tO))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case TIMEDATA: {
                    string4 = " Order By TimeStamp " + this.tN;
                    break;
                }
                case RESOURCE_NAME: 
                case SOURCE: 
                case RESULT: 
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
        String string6 = "SELECT  OriginalResource,ResourceName,ResultResource,TileName,TimeStamp, (SELECT COUNT(ResourceName)  FROM  (Select TileID,ResourceName From player_enchanting_history WHERE WorldID=" + bbb + " AND   GameID=" + bba + " AND   CharacterID=" + n3 + string3 + ") As TotalEntries " + " Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID" + ") From " + " (Select WorldID,GameID,TimeStamp,OriginalResource,ResourceName,ResultResource,CharacterID," + "player_enchanting_history" + ".TileID FROM " + "player_enchanting_history" + " WHERE WorldID=" + bbb + " AND   GameID=" + bba + " AND   CharacterID= " + n3 + string3 + ") As TotalEntries " + " Inner Join tileids_names On tileids_names.TileID=TotalEntries.TileID" + string4 + string;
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
        kad kad2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            kad2 = new kad(this, null);
            block9: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                switch (i3) {
                    case 0: {
                        kad2.jXz = lft.rx(cznArray[i3].toString());
                        continue block9;
                    }
                    case 1: {
                        kad2.ResourceName = lft.rx(cznArray[i3].toString());
                        continue block9;
                    }
                    case 2: {
                        kad2.jXA = lft.rx(cznArray[i3].toString());
                        continue block9;
                    }
                    case 3: {
                        kad2.aCn = cznArray[i3].toString();
                        continue block9;
                    }
                    case 4: {
                        kad2.foe = cznArray[i3].toString();
                        continue block9;
                    }
                    case 5: {
                        if (this.tQ != 0) continue block9;
                        this.tQ = Integer.valueOf(cznArray[i3].toString());
                    }
                }
            }
            this.lja.add(kad2);
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.EnchantedHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester:" + SFWebGateJournalRequest.EnchantedHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Entries", true);
        for (kad kad2 : this.lja) {
            String string = kad2.foe;
            String string2 = kad2.jXz;
            String string3 = lft.rx(kad2.ResourceName);
            String string4 = kad2.jXA;
            String string5 = kad2.aCn;
            Element element2 = this.Dv().b("Entry", false);
            element2.appendChild(this.Dv().b(string2, "Source", false));
            element2.appendChild(this.Dv().b(string3, "ResourceName", false));
            element2.appendChild(this.Dv().b(string4, "Result", false));
            element2.appendChild(this.Dv().b(string5, "TileName", false));
            element2.appendChild(this.Dv().b(string, "TimeData", false));
            element.appendChild(element2);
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
        this.lja = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

