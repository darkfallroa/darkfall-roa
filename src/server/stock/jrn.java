// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class jrn
extends mh {
    private static final int fF = 0;
    private static final int m = 1;
    private static final int mS = 2;
    private List dHU = kvs.cgy();

    public jrn(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        SFGUID sFGUID = this.bMN().eKK;
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (sFGUID == null || !sFGUID.equals(this.L)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.c();
    }

    protected void c() {
        String string;
        if (!SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM).canSeeInventoryContent()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        String string2 = "";
        this.tM = this.bMO().bxS();
        if (this.tM != null && !this.tM.trim().equals("")) {
            string2 = " And ResourceName Like '%" + this.tM + "%'";
        }
        String string3 = "";
        if (this.tN != null && this.tO != null && (string = hip.lF(this.tO)) != null) {
            string3 = " Order By " + string + " " + this.tN;
        }
        string = " LIMIT " + this.tL + "," + 28;
        String string4 = "(SELECT COUNT(*) FROM clan_vault WHERE WorldID=" + hip.bbb + " AND GameID=" + hip.bba + " And Quantity>" + 0 + " AND ClanGUID=" + this.bMN().eKK.getGUID() + string2 + ")" + " AS ROWS";
        String string5 = "Select ResourceName,Quantity, " + string4 + " From " + "clan_vault" + " Where GameID=" + bba + " And WorldID=" + bbb + " And Quantity>" + 0 + " And ClanGUID=" + this.bMN().eKK.getGUID() + string2 + string3 + string;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string5);
        this.MessageDelegator.b(bck2);
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        this.tP = hiuArray.length;
        if (hiuArray.length == 0) {
            this.d();
            this.Dt();
            return;
        }
        tg tg2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            tg2 = new tg(this);
            try {
                block10: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                    switch (i3) {
                        case 0: {
                            String string = cznArray[i3].toString();
                            int n2 = hsj.bvJ().getType(string);
                            cex cex2 = (cex)hsj.bvJ().pi(n2);
                            String string2 = cex2.Km();
                            try {
                                if (string2 != null) {
                                    int n3 = cex2.Km().lastIndexOf("/");
                                    if (n3 != -1) {
                                        string2 = string2.substring(n3 + 1);
                                    }
                                    string2 = string2.replace(".dds", "");
                                } else {
                                    string2 = "";
                                }
                            }
                            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                                dkh.c(5, "SFPlayerClanVaultItemsHarvester", "handleSqlResultMessage() Icon File Name [" + string2 + "] For Resource [" + string + "]");
                            }
                            tg2.Name = lft.rx(string);
                            tg2.QQ = string2;
                            continue block10;
                        }
                        case 1: {
                            tg2.jW = (int)Float.parseFloat(cznArray[i3].toString());
                            continue block10;
                        }
                        case 2: {
                            if (this.tQ != 0) continue block10;
                            this.tQ = Integer.parseInt(cznArray[i3].toString());
                        }
                    }
                }
                this.dHU.add(tg2);
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.ClanVaultItemsHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.ClanVaultItemsHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().b(node, this.tL + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Resources", true);
        for (int i2 = 0; i2 < this.dHU.size(); ++i2) {
            tg tg2 = (tg)this.dHU.get(i2);
            if (tg2.jW <= 0) continue;
            Element element2 = this.Dv().b("Resource", false);
            Element element3 = this.Dv().b(tg2.Name, "ResourceName", false);
            Element element4 = this.Dv().b(tg2.QQ, "IconFileName", false);
            Element element5 = this.Dv().b(String.valueOf(Math.abs(tg2.jW)), "Quantity", false);
            element2.appendChild(element3);
            element2.appendChild(element5);
            element2.appendChild(element4);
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
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.Dt();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.dHU = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

