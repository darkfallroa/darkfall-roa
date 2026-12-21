// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultTypeFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class egt
extends ecb {
    private static final int acce = 0;
    private static final int accf = 1;
    private static final int accg = 2;
    private int abav = Filters$TimeFilters.Day.ordinal();
    private int abaw = Filters$VaultTypeFilters.Contributed.ordinal();
    private List Resources = ner.rzj();

    public egt(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        SFGUID sFGUID = this.klx().abny;
        if (this.esz == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (sFGUID == null || !sFGUID.equals(this.esz)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.kjd();
    }

    protected void kjd() {
        String string;
        String string2;
        if (!SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz).canSeeInventoryContent()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        String string3 = "clan_vault_transactions";
        this.abaw = this.kly().kme();
        String string4 = string2 = this.abaw == -1 || this.abaw == Filters$VaultTypeFilters.Contributed.ordinal() ? " And Quantity > 0" : " And Quantity < 0";
        if (this.abaw == -1) {
            this.abaw = Filters$VaultTypeFilters.Contributed.ordinal();
        }
        String string5 = "";
        this.abav = this.kly().kkj();
        if (!Filters$TimeFilters.isValidOrdinal(this.abav)) {
            this.abav = Filters$TimeFilters.Day.ordinal();
        }
        Filters$TimeFilters filters$TimeFilters = Filters$TimeFilters.getValueByOrdinal(this.abav);
        switch (filters$TimeFilters) {
            case AllTime: {
                string3 = this.abaw == Filters$VaultTypeFilters.Contributed.ordinal() ? "clan_vault_transactions_players_contributed_overview" : "clan_vault_transactions_players_withdrawn_overview";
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
        Object object = "";
        this.aayr = this.kly().kku();
        if (this.aayr != null && !this.aayr.trim().equals("")) {
            object = " And ResourceName Like '%" + this.aayr + "%'";
        }
        Object object2 = "";
        if (this.lfs != null && this.lft != null && (string = SFDarkfallConfig.bqn(this.lft)) != null) {
            object2 = " Order By " + string + " " + this.lfs;
        }
        string = " group by ResourceName";
        String string6 = " LIMIT " + this.lfq + ",20";
        Object object3 = "";
        object3 = filters$TimeFilters != Filters$TimeFilters.AllTime ? "Select ResourceName,SUM(Quantity) As Quantity,(SELECT COUNT(DISTINCT ResourceName)  FROM clan_vault_transactions WHERE WorldID=" + SFDarkfallConfig.abkx + " AND   GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.klx().abny.getGUID() + (String)object + string2 + string5 + ") AS `ROWS` FROM clan_vault_transactions WHERE WorldID=" + SFDarkfallConfig.abkx + " AND   GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.klx().abny.getGUID() + (String)object + string2 + string5 + string + (String)object2 + string6 : "Select ResourceName,SUM(Quantity) As Quantity,(SELECT COUNT(DISTINCT ResourceName)  FROM " + string3 + " WHERE WorldID=" + SFDarkfallConfig.abkx + " AND   GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.klx().abny.getGUID() + (String)object + ") AS `ROWS` FROM " + string3 + " WHERE WorldID=" + SFDarkfallConfig.abkx + " AND   GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.klx().abny.getGUID() + (String)object + string + (String)object2 + string6;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh((String)object3);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        this.lfu = nopArray.length;
        if (nopArray.length == 0) {
            this.kls();
            this.kjz();
            return;
        }
        egv egv2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            egv2 = new egv(this);
            try {
                block8: for (int j = 0; j < nojArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            egv2.Name = nojArray[j].toString();
                            continue block8;
                        }
                        case 1: {
                            egv2.gjm = (int)Float.parseFloat(nojArray[j].toString());
                            continue block8;
                        }
                        case 2: {
                            if (this.lfv != 0) continue block8;
                            this.lfv = Integer.parseInt(nojArray[j].toString());
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            this.Resources.add(egv2);
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Element element;
        Element element2;
        Object object;
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.ClanVaultStatisticsResourceOverviewHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.ClanVaultStatisticsResourceOverviewHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element3 = this.kka().aal("Resources", true);
        for (int i = 0; i < this.Resources.size(); ++i) {
            object = (egv)this.Resources.get(i);
            Element element4 = this.kka().aal("Resource", false);
            element2 = this.kka().aac(SFResourceConstants.aqc(((egv)object).Name), "ResourceName", false);
            element = this.kka().aac(String.valueOf(Math.abs(((egv)object).gjm)), "Quantity", false);
            element4.appendChild(element2);
            element4.appendChild(element);
            element3.appendChild(element4);
        }
        node.appendChild(element3);
        if (this.abni) {
            Element element5 = this.kka().aal("StatsGridLiveFilters", false);
            object = this.kka().aal("StatsGridLiveFilter", false);
            for (int i = 0; i < Filters$TimeFilters.values().length; ++i) {
                element2 = this.kka().aal("TimeFilter", false);
                element2.appendChild(this.kka().aac(String.valueOf(Filters$TimeFilters.values()[i].ordinal()), "Index", false));
                element2.appendChild(this.kka().aac(Filters$TimeFilters.values()[i].getName(), "Name", false));
                if (i == this.abav) {
                    element2.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
                }
                object.appendChild(element2);
            }
            element5.appendChild((Node)object);
            Element element6 = this.kka().aal("StatsGridLiveFilter", false);
            for (int i = 0; i < Filters$VaultTypeFilters.values().length; ++i) {
                element = this.kka().aal("TypeFilter", false);
                element.appendChild(this.kka().aac(String.valueOf(Filters$VaultTypeFilters.values()[i].ordinal()), "Index", false));
                element.appendChild(this.kka().aac(Filters$VaultTypeFilters.values()[i].name(), "Name", false));
                if (i == this.abaw) {
                    element.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
                }
                element6.appendChild(element);
            }
            element5.appendChild(element6);
            node.appendChild(element5);
        }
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
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.kjz();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.Resources = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

