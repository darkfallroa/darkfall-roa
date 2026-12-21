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

public class ltn
extends mh {
    private static final int uX = 0;
    private static final int aeR = 1;
    private static final int frX = 2;
    private List va = kvs.cgy();

    @Override
    public void b() {
        String string = this.bMO().bxS();
        if (string == null || !hsj.bwO().containsKey(string.toLowerCase())) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        string = "'" + string + "'";
        String string2 = "Select ClanName,Timestamp,(SELECT Count(RowID) From clan_fortress_history Where GameID=" + bba + " And   WorldID=" + bbb + " And   FortressName=" + string + ") As TotalRows   From " + "clan_fortress_history" + " Where GameID=" + bba + " And   WorldID=" + bbb + " And   FortressName=" + string + " LIMIT " + this.tK + "," + 20;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string2);
        this.MessageDelegator.b(bck2);
    }

    private void b(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (hsy2.getErrorCode() != 0 || hiuArray == null || lpsArray == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        this.tP = hiuArray.length;
        if (this.tP == 0) {
            this.d();
            this.Dt();
            return;
        }
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            String string = null;
            String string2 = null;
            block6: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                switch (i3) {
                    case 0: {
                        string = cznArray[i3].toString();
                        continue block6;
                    }
                    case 1: {
                        string2 = cznArray[i3].toString();
                        continue block6;
                    }
                    case 2: {
                        if (this.tQ != 0) continue block6;
                        this.tQ = Integer.valueOf(cznArray[i3].toString());
                        continue block6;
                    }
                }
            }
            this.va.add(new gms(string, string2));
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.FortresHistoryHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.FortresHistoryHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Clans", false);
        for (gms gms2 : this.va) {
            Element element2 = this.Dv().b("Clan", false);
            element.appendChild(element2);
            element2.appendChild(this.Dv().b((String)gms2.fGI, "ClanName", false));
            element2.appendChild(this.Dv().b((String)gms2.fGJ, "TimeData", false));
        }
        node.appendChild(element);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.b((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    public ltn(dzx dzx2) {
        super(dzx2);
    }

    @Override
    protected void e() {
        this.MessageDelegator.bv(this.getGUID());
    }
}

