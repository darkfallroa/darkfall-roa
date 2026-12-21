// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultTypeFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class kwo
extends mh {
    private static final int fF = 0;
    private static final int m = 1;
    private static final int mS = 2;
    private int uZ = Filters$TimeFilters.Day.ordinal();
    private int eNI = Filters$VaultTypeFilters.Contributed.ordinal();
    private List dHU = kvs.cgy();

    public kwo(dzx dzx2) {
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
        String string2;
        if (!SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM).canSeeInventoryContent()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        String string3 = "clan_vault_transactions";
        this.eNI = this.bMO().bJN();
        String string4 = string2 = this.eNI == -1 || this.eNI == Filters$VaultTypeFilters.Contributed.ordinal() ? " And Quantity > 0" : " And Quantity < 0";
        if (this.eNI == -1) {
            this.eNI = Filters$VaultTypeFilters.Contributed.ordinal();
        }
        String string5 = "";
        this.uZ = this.bMO().bxI();
        if (!Filters$TimeFilters.isValidOrdinal(this.uZ)) {
            this.uZ = Filters$TimeFilters.Day.ordinal();
        }
        Filters$TimeFilters filters$TimeFilters = Filters$TimeFilters.getValueByOrdinal(this.uZ);
        switch (filters$TimeFilters) {
            case AllTime: {
                string3 = this.eNI == Filters$VaultTypeFilters.Contributed.ordinal() ? "clan_vault_transactions_players_contributed_overview" : "clan_vault_transactions_players_withdrawn_overview";
                break;
            }
            case Month: {
                string5 = " AND Timestamp >= DATE_SUB(CURRENT_TIMESTAMP(), interval 30 DAY)";
                break;
            }
            case Week: {
                string5 = " AND Timestamp >= DATE_SUB(CURRENT_TIMESTAMP(), interval 7 DAY)";
                break;
            }
            default: {
                string5 = " AND Timestamp >= DATE_SUB(CURRENT_TIMESTAMP(), interval 1 DAY)";
            }
        }
        String string6 = "";
        this.tM = this.bMO().bxS();
        if (this.tM != null && !this.tM.trim().equals("")) {
            string6 = " And ResourceName Like '%" + this.tM + "%'";
        }
        String string7 = "";
        if (this.tN != null && this.tO != null && (string = hip.lF(this.tO)) != null) {
            string7 = " Order By " + string + " " + this.tN;
        }
        string = " group by ResourceName";
        String string8 = " LIMIT " + this.tK + "," + 20;
        String string9 = "";
        string9 = filters$TimeFilters != Filters$TimeFilters.AllTime ? "Select ResourceName,SUM(Quantity) As Quantity,(SELECT COUNT(DISTINCT ResourceName)  FROM clan_vault_transactions WHERE WorldID=" + hip.bbb + " AND   GameID=" + hip.bba + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + string6 + string2 + string5 + ")" + " AS ROWS FROM " + "clan_vault_transactions" + " WHERE WorldID=" + hip.bbb + " AND   GameID=" + hip.bba + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + string6 + string2 + string5 + string + string7 + string8 : "Select ResourceName,SUM(Quantity) As Quantity,(SELECT COUNT(DISTINCT ResourceName)  FROM " + string3 + " WHERE WorldID=" + hip.bbb + " AND   GameID=" + hip.bba + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + string6 + ")" + " AS ROWS FROM " + string3 + " WHERE WorldID=" + hip.bbb + " AND   GameID=" + hip.bba + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + string6 + string + string7 + string8;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string9);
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
        jbj jbj2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            jbj2 = new jbj(this);
            try {
                block8: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                    switch (i3) {
                        case 0: {
                            jbj2.Name = cznArray[i3].toString();
                            continue block8;
                        }
                        case 1: {
                            jbj2.jW = (int)Float.parseFloat(cznArray[i3].toString());
                            continue block8;
                        }
                        case 2: {
                            if (this.tQ != 0) continue block8;
                            this.tQ = Integer.parseInt(cznArray[i3].toString());
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            this.dHU.add(jbj2);
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Element element;
        Element element2;
        Object object;
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.ClanVaultStatisticsResourceOverviewHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.ClanVaultStatisticsResourceOverviewHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element3 = this.Dv().b("Resources", true);
        for (int i2 = 0; i2 < this.dHU.size(); ++i2) {
            object = (jbj)this.dHU.get(i2);
            Element element4 = this.Dv().b("Resource", false);
            element2 = this.Dv().b(lft.rx(((jbj)object).Name), "ResourceName", false);
            element = this.Dv().b(String.valueOf(Math.abs(((jbj)object).jW)), "Quantity", false);
            element4.appendChild(element2);
            element4.appendChild(element);
            element3.appendChild(element4);
        }
        node.appendChild(element3);
        if (this.tR) {
            Element element5 = this.Dv().b("StatsGridLiveFilters", false);
            object = this.Dv().b("StatsGridLiveFilter", false);
            for (int i3 = 0; i3 < Filters$TimeFilters.values().length; ++i3) {
                element2 = this.Dv().b("TimeFilter", false);
                element2.appendChild(this.Dv().b(String.valueOf(Filters$TimeFilters.values()[i3].ordinal()), "Index", false));
                element2.appendChild(this.Dv().b(Filters$TimeFilters.values()[i3].getName(), "Name", false));
                if (i3 == this.uZ) {
                    element2.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
                }
                object.appendChild(element2);
            }
            element5.appendChild((Node)object);
            Element element6 = this.Dv().b("StatsGridLiveFilter", false);
            for (int i4 = 0; i4 < Filters$VaultTypeFilters.values().length; ++i4) {
                element = this.Dv().b("TypeFilter", false);
                element.appendChild(this.Dv().b(String.valueOf(Filters$VaultTypeFilters.values()[i4].ordinal()), "Index", false));
                element.appendChild(this.Dv().b(Filters$VaultTypeFilters.values()[i4].name(), "Name", false));
                if (i4 == this.eNI) {
                    element.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
                }
                element6.appendChild(element);
            }
            element5.appendChild(element6);
            node.appendChild(element5);
        }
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

