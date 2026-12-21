// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.Filters$VaultTypeFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class jkx
extends mh {
    private static final int gV = 0;
    private static final int gW = 1;
    private static final int fF = 2;
    private static final int m = 3;
    private static final int mS = 4;
    private int eNI = Filters$VaultTypeFilters.Contributed.ordinal();
    private List eNJ = kvs.cgy();

    public jkx(dzx dzx2) {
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
        if (!SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM).canSeeInventoryContent()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        this.c();
    }

    protected void c() {
        String string;
        String string2;
        String string3 = "login_characters";
        String string4 = "clan_vault_transactions";
        String string5 = " Inner Join login_characters On  login_characters.CharacterID=clan_vault_transactions.CharacterID And login_characters.GameID=clan_vault_transactions.GameID And login_characters.WorldID=clan_vault_transactions.WorldID";
        this.eNI = this.bMO().bJN();
        String string6 = string2 = this.eNI == -1 || this.eNI == Filters$VaultTypeFilters.Contributed.ordinal() ? " And Quantity > 0" : " And Quantity < 0";
        if (this.eNI == -1) {
            this.eNI = Filters$VaultTypeFilters.Contributed.ordinal();
        }
        String string7 = "";
        if (this.tM != null && !this.tM.trim().isEmpty()) {
            string7 = " AND (login_characters.FirstName Like '%" + this.tM + "%' OR " + "login_characters" + ".LastName Like '%" + this.tM + "%')";
        }
        String string8 = "";
        if (this.tN != null && this.tO != null && (string = hip.lF(this.tO)) != null) {
            string8 = !string.equals("FirstName") ? " Order By " + string + " " + this.tN : " Order By login_characters.FirstName " + this.tN;
        }
        string = " Group By ResourceName,FirstName,LastName ";
        String string9 = " LIMIT " + this.tK + "," + 20;
        String string10 = "Select login_characters.FirstName,login_characters.LastName,ResourceName,Quantity,(SELECT COUNT(clan_vault_transactions.CharacterID)  FROM clan_vault_transactions Inner Join login_characters On  login_characters.CharacterID=clan_vault_transactions.CharacterID And login_characters.GameID=clan_vault_transactions.GameID And login_characters.WorldID=clan_vault_transactions.WorldID WHERE clan_vault_transactions.WorldID=" + hip.bbb + " AND   " + "clan_vault_transactions" + ".GameID=" + hip.bba + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + string7 + string2 + ")" + " AS ROWS FROM " + "clan_vault_transactions" + " Inner Join login_characters On  login_characters.CharacterID=clan_vault_transactions.CharacterID And login_characters.GameID=clan_vault_transactions.GameID And login_characters.WorldID=clan_vault_transactions.WorldID" + " Where " + "clan_vault_transactions" + ".GameID=" + hip.bba + " And   " + "clan_vault_transactions" + ".WorldID=" + hip.bbb + " AND   " + "clan_vault_transactions" + ". ClanGUID=" + this.bMN().eKK.getGUID() + string7 + string2 + " Group By ResourceName,FirstName,LastName " + string8 + string9;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string10);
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
        eeq eeq2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            Object[] objectArray = hiuArray[i2].bqM();
            assert (lpsArray.length == objectArray.length);
            eeq2 = new eeq(this);
            try {
                block10: for (int i3 = 0; i3 < objectArray.length; ++i3) {
                    switch (i3) {
                        case 0: {
                            eeq2.FirstName = objectArray[i3].toString();
                            continue block10;
                        }
                        case 1: {
                            eeq2.LastName = objectArray[i3].toString();
                            continue block10;
                        }
                        case 2: {
                            eeq2.ResourceName = lft.rx(objectArray[i3].toString());
                            continue block10;
                        }
                        case 3: {
                            eeq2.jW = (int)Float.parseFloat(objectArray[i3].toString());
                            continue block10;
                        }
                        case 4: {
                            if (this.tQ != 0) continue block10;
                            this.tQ = Integer.parseInt(objectArray[i3].toString());
                            continue block10;
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, "SFPlayerClanVaultStatisticsPlayersResourcesOverviewHarvester", "handleSqlResultMessage() Error " + Arrays.toString(objectArray));
                continue;
            }
            this.eNJ.add(eeq2);
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Element element;
        Object object;
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.ClanVaultStatisticsPlayerResourceOverviewHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.ClanVaultStatisticsPlayerResourceOverviewHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element2 = this.Dv().b("Players", true);
        for (int i2 = 0; i2 < this.eNJ.size(); ++i2) {
            object = (eeq)this.eNJ.get(i2);
            Element element3 = this.Dv().b("Player", false);
            element = this.Dv().b(((eeq)object).FirstName + " " + ((eeq)object).LastName, "FullName", false);
            Element element4 = this.Dv().b(((eeq)object).ResourceName, "ResourceName", false);
            Element element5 = this.Dv().b(String.valueOf(Math.abs(((eeq)object).jW)), "Quantity", false);
            element3.appendChild(element);
            element3.appendChild(element4);
            element3.appendChild(element5);
            element2.appendChild(element3);
        }
        node.appendChild(element2);
        if (this.tR) {
            Element element6 = this.Dv().b("StatsGridLiveFilters", false);
            object = this.Dv().b("StatsGridLiveFilter", false);
            for (int i3 = 0; i3 < Filters$VaultTypeFilters.values().length; ++i3) {
                element = this.Dv().b("TypeFilter", false);
                element.appendChild(this.Dv().b(String.valueOf(Filters$VaultTypeFilters.values()[i3].ordinal()), "Index", false));
                element.appendChild(this.Dv().b(Filters$VaultTypeFilters.values()[i3].name(), "Name", false));
                if (i3 == this.eNI) {
                    element.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
                }
                object.appendChild(element);
            }
            element6.appendChild((Node)object);
            node.appendChild(element6);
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
        this.eNJ = null;
        this.tN = null;
        this.tO = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

