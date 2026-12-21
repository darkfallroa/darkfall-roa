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

public class ffm
extends mh {
    private static final int bBq = 0;
    private static final int fF = 1;
    private static final int m = 2;
    private static final int mS = 3;
    private int eNI = Filters$VaultTypeFilters.Contributed.ordinal();
    private List eNJ = kvs.cgy();

    public ffm(dzx dzx2) {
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
        String string2 = "login_characters";
        String string3 = "historic_characters";
        this.eNI = this.bMO().bJN();
        if (this.eNI == -1) {
            this.eNI = Filters$VaultTypeFilters.Contributed.ordinal();
        }
        String string4 = this.eNI == Filters$VaultTypeFilters.Contributed.ordinal() ? "clan_vault_transactions_players_contributed_overview" : "clan_vault_transactions_players_withdrawn_overview";
        String string5 = " Left Join login_characters On  login_characters.CharacterID=" + string4 + ".CharacterID" + " And " + "login_characters" + ".GameID=" + string4 + ".GameID" + " And " + "login_characters" + ".WorldID=" + string4 + ".WorldID" + " Left Join " + "historic_characters" + " On  " + "historic_characters" + ".CharacterID=" + string4 + ".CharacterID" + " And " + "historic_characters" + ".GameID=" + string4 + ".GameID" + " And " + "historic_characters" + ".WorldID=" + string4 + ".WorldID";
        String string6 = "";
        if (this.tM != null && !this.tM.trim().isEmpty()) {
            string6 = " AND (if(" + string4 + ".CharacterID<" + 10000000 + "," + "concat(" + "login_characters" + ".FirstName," + "' '" + "," + "login_characters" + ".LastName)," + "concat(" + "historic_characters" + ".FirstName," + "' '" + "," + "historic_characters" + ".LastName)) Like '%" + this.tM + "%')";
        }
        String string7 = "";
        if (this.tN != null && this.tO != null && (string = hip.lF(this.tO)) != null) {
            string7 = !string.equals("FirstName") ? " Order By " + string + " " + this.tN : " Order By if(" + string4 + ".CharacterID<" + 10000000 + "," + "login_characters" + ".FirstName," + "historic_characters" + ".FirstName)" + this.tN;
        }
        string = " Group By ResourceName,PlayerName ";
        String string8 = " LIMIT " + this.tK + "," + 20;
        String string9 = "Select if(" + string4 + ".CharacterID<" + 10000000 + "," + "concat(" + "login_characters" + ".FirstName," + "' '" + "," + "login_characters" + ".LastName)," + "concat(" + "historic_characters" + ".FirstName," + "' '" + "," + "historic_characters" + ".LastName)) As PlayerName," + "ResourceName," + "Quantity," + "(SELECT COUNT(" + string4 + ".CharacterID)  FROM " + string4 + string5 + " WHERE " + string4 + ".GameID=" + hip.bba + " AND   " + string4 + ".WorldID=" + hip.bbb + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + string6 + ")" + " AS ROWS FROM " + string4 + string5 + " Where " + string4 + ".GameID=" + hip.bba + " And   " + string4 + ".WorldID=" + hip.bbb + " AND   " + string4 + ".ClanGUID=" + this.bMN().eKK.getGUID() + string6 + " Group By ResourceName,PlayerName " + string7 + string8;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string9);
        this.MessageDelegator.b(bck2);
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        if (hsy2 == null) {
            assert (false);
            return;
        }
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        this.tP = hiuArray.length;
        if (hiuArray.length == 0) {
            this.d();
            this.Dt();
            return;
        }
        hvp hvp2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            Object[] objectArray = hiuArray[i2].bqM();
            assert (lpsArray.length == objectArray.length);
            hvp2 = new hvp(this);
            try {
                block9: for (int i3 = 0; i3 < objectArray.length; ++i3) {
                    switch (i3) {
                        case 0: {
                            hvp2.cV = objectArray[i3].toString();
                            continue block9;
                        }
                        case 1: {
                            hvp2.ResourceName = lft.rx(objectArray[i3].toString());
                            continue block9;
                        }
                        case 2: {
                            hvp2.jW = (int)Float.parseFloat(objectArray[i3].toString());
                            continue block9;
                        }
                        case 3: {
                            if (this.tQ != 0) continue block9;
                            this.tQ = Integer.parseInt(objectArray[i3].toString());
                            continue block9;
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, "SFPlayerClanVaultStatisticsPlayersResourcesOverviewHarvesterNew", "handleSqlResultMessage() Error " + Arrays.toString(objectArray));
                continue;
            }
            this.eNJ.add(hvp2);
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
            object = (hvp)this.eNJ.get(i2);
            Element element3 = this.Dv().b("Player", false);
            element = this.Dv().b(((hvp)object).cV, "FullName", false);
            Element element4 = this.Dv().b(((hvp)object).ResourceName, "ResourceName", false);
            Element element5 = this.Dv().b(String.valueOf(Math.abs(((hvp)object).jW)), "Quantity", false);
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

