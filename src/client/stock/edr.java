// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGamelogicInfo;

public class edr
extends ecb {
    private static final int abuf = 0;
    private static final int abug = 1;
    private static final int abuh = 2;
    private List abui = ner.rzj();

    @Override
    public void eck() {
        Object object = this.kly().kku();
        if (object == null || !SFGamelogicInfo.seq().containsKey(((String)object).toLowerCase())) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        object = "'" + (String)object + "'";
        String string = "Select ClanName,Timestamp,(SELECT Count(RowID) From clan_fortress_history Where GameID=" + abkw + " And   WorldID=" + abkx + " And   FortressName=" + (String)object + ") As TotalRows   From clan_fortress_history Where GameID=" + abkw + " And   WorldID=" + abkx + " And   FortressName=" + (String)object + " LIMIT " + this.lfq + ",20";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void aax(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (noo2.lrj() != 0 || nopArray == null || nohArray == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        this.lfu = nopArray.length;
        if (this.lfu == 0) {
            this.kls();
            this.kjz();
            return;
        }
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            String string = null;
            String string2 = null;
            block6: for (int j = 0; j < nojArray.length; ++j) {
                switch (j) {
                    case 0: {
                        string = nojArray[j].toString();
                        continue block6;
                    }
                    case 1: {
                        string2 = nojArray[j].toString();
                        continue block6;
                    }
                    case 2: {
                        if (this.lfv != 0) continue block6;
                        this.lfv = Integer.valueOf(nojArray[j].toString());
                        continue block6;
                    }
                }
            }
            this.abui.add(new nhz(string, string2));
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.FortresHistoryHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.FortresHistoryHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Clans", false);
        for (nhz nhz2 : this.abui) {
            Element element2 = this.kka().aal("Clan", false);
            element.appendChild(element2);
            element2.appendChild(this.kka().aac((String)nhz2.bszv, "ClanName", false));
            element2.appendChild(this.kka().aac((String)nhz2.bszw, "TimeData", false));
        }
        node.appendChild(element);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aax((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    public edr(ecf ecf2) {
        super(ecf2);
    }

    @Override
    protected void kiy() {
        this.MessageDelegator.aoi(this.getGUID());
    }
}

