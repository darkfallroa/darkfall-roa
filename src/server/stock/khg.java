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
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultSourceFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultTypeFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class khg
extends mh {
    private static final int NAME = 0;
    private static final int fF = 1;
    private static final int m = 2;
    private static final int TIMESTAMP = 3;
    private static final int mS = 4;
    private boolean krz = false;
    private int uZ = Filters$TimeFilters.Day.ordinal();
    private int eNI = Filters$VaultTypeFilters.Contributed.ordinal();
    private int iAV = Filters$VaultSourceFilters.Players.ordinal();
    private SFWebGateMessages$MessageTypes krA = null;
    private List eNJ = kvs.cgy();
    private String krB = "FullName";

    public khg(dzx dzx2) {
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
        this.uZ = this.bMO().bxI();
        if (!Filters$TimeFilters.isValidOrdinal(this.uZ) || this.uZ == Filters$TimeFilters.AllTime.ordinal()) {
            this.uZ = Filters$TimeFilters.Day.ordinal();
        }
        this.iAV = this.bMO().bxJ();
        if (!Filters$VaultSourceFilters.isValidOrdinal(this.iAV)) {
            this.iAV = Filters$VaultSourceFilters.Players.ordinal();
        }
        this.krz = this.bMO().bxD();
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(this.bOD());
        this.MessageDelegator.b(bck2);
    }

    private String bOD() {
        String string;
        String string2;
        String string3 = " LIMIT " + this.tK + "," + 20;
        boolean bl2 = this.tM != null && !this.tM.trim().isEmpty();
        boolean bl3 = this.tN != null && this.tO != null && !this.tN.trim().isEmpty() && !this.tO.trim().isEmpty();
        Filters$TimeFilters filters$TimeFilters = Filters$TimeFilters.getValueByOrdinal(this.uZ);
        switch (filters$TimeFilters) {
            case Month: {
                string2 = " AND Timestamp >= DATE_SUB(CURRENT_TIMESTAMP(), interval 30 DAY)";
                break;
            }
            case Week: {
                string2 = " AND Timestamp >= DATE_SUB(CURRENT_TIMESTAMP(), interval 7 DAY)";
                break;
            }
            default: {
                string2 = " AND Timestamp >= DATE_SUB(CURRENT_TIMESTAMP(), interval 1 DAY)";
            }
        }
        Filters$VaultSourceFilters filters$VaultSourceFilters = Filters$VaultSourceFilters.getValueByOrdinal(this.iAV);
        switch (filters$VaultSourceFilters) {
            case Fortresses: {
                String string4;
                String string5;
                this.krB = "FortressName";
                this.krA = SFWebGateMessages$MessageTypes.MESSAGE_TAG_FORTRESSES;
                String string6 = "clan_vault_transactions_fortresses";
                String string7 = string5 = bl2 ? " AND (FortressName Like '%" + this.tM + "%')" : "";
                String string8 = bl3 ? ((string4 = hip.lF(this.tO)) != null ? " Order By " + string4 + " " + this.tN : "") : "";
                String string9 = "";
                String string10 = "";
                string = "Select FortressName,ResourceName,Quantity,Timestamp,(SELECT COUNT(" + string6 + ".FortressName)  FROM " + string6 + string9 + " WHERE " + string6 + ".WorldID=" + hip.bbb + " AND   " + string6 + ".GameID=" + hip.bba + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + string5 + string10 + string2 + ")" + " AS ROWS FROM " + string6 + string9 + " WHERE " + string6 + ".WorldID=" + hip.bbb + " AND   " + string6 + ".GameID=" + hip.bba + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + string5 + string10 + string2 + string8 + string3;
                break;
            }
            case Stations: {
                String string11;
                String string12;
                this.krB = "StationName";
                this.krA = SFWebGateMessages$MessageTypes.MESSAGE_TAG_STATIONS;
                String string13 = "clan_vault_transactions_stations";
                String string14 = string12 = bl2 ? " AND (StationName Like '%" + this.tM + "%')" : "";
                String string15 = bl3 ? ((string11 = hip.lF(this.tO)) != null ? " Order By " + string11 + " " + this.tN : "") : "";
                String string16 = "";
                String string17 = "";
                string = "Select StationName,ResourceName,Quantity,Timestamp,(SELECT COUNT(" + string13 + ".StationName)  FROM " + string13 + string16 + " WHERE " + string13 + ".WorldID=" + hip.bbb + " AND   " + string13 + ".GameID=" + hip.bba + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + string12 + string17 + string2 + ")" + " AS ROWS FROM " + string13 + string16 + " WHERE " + string13 + ".WorldID=" + hip.bbb + " AND   " + string13 + ".GameID=" + hip.bba + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + string12 + string17 + string2 + string15 + string3;
                break;
            }
            case Villages: {
                String string18;
                String string19;
                this.krB = "VillageName";
                this.krA = SFWebGateMessages$MessageTypes.MESSAGE_TAG_VILLAGES;
                String string20 = "clan_vault_transactions_villages";
                String string21 = string19 = bl2 ? " AND (VillageName Like '%" + this.tM + "%')" : "";
                String string22 = bl3 ? ((string18 = hip.lF(this.tO)) != null ? " Order By " + string18 + " " + this.tN : "") : "";
                String string23 = "";
                String string24 = "";
                string = "Select VillageName,ResourceName,Quantity,Timestamp,(SELECT COUNT(" + string20 + ".VillageName)  FROM " + string20 + string23 + " WHERE " + string20 + ".WorldID=" + hip.bbb + " AND   " + string20 + ".GameID=" + hip.bba + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + string19 + string24 + string2 + ")" + " AS ROWS FROM " + string20 + string23 + " WHERE " + string20 + ".WorldID=" + hip.bbb + " AND   " + string20 + ".GameID=" + hip.bba + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + string19 + string24 + string2 + string22 + string3;
                break;
            }
            case Challenges: 
            case Wars: {
                String string25;
                String string26;
                String string27;
                int n2;
                if (filters$VaultSourceFilters == Filters$VaultSourceFilters.Challenges) {
                    this.krB = "ChallengeName";
                    n2 = 4;
                    this.eNI = this.bMO().bJN();
                    String string28 = string27 = this.eNI == -1 || this.eNI == Filters$VaultTypeFilters.Contributed.ordinal() ? " And Quantity > 0" : " And Quantity < 0";
                    if (this.eNI == -1) {
                        this.eNI = Filters$VaultTypeFilters.WithDrawn.ordinal();
                    }
                    this.krA = this.eNI == Filters$VaultTypeFilters.WithDrawn.ordinal() ? SFWebGateMessages$MessageTypes.MESSAGE_TAG_CHALLENGES_GOLD_SPENT : SFWebGateMessages$MessageTypes.MESSAGE_TAG_CHALLENGES_GOLD_EARNED;
                } else {
                    this.krB = "WarName";
                    n2 = 5;
                    this.eNI = Filters$VaultTypeFilters.WithDrawn.ordinal();
                    this.krA = SFWebGateMessages$MessageTypes.MESSAGE_TAG_WARS;
                    string27 = "";
                }
                String string29 = "clan_vault_transactions_challenges_wars";
                String string30 = string26 = bl2 ? " AND (ClanName Like '%" + this.tM + "%')" : "";
                String string31 = bl3 ? ((string25 = hip.lF(this.tO)) != null ? " Order By " + string25 + " " + this.tN : "") : "";
                String string32 = " Inner Join clan_info On  clan_info.GameID=" + string29 + ".GameID" + " And " + "clan_info" + ".WorldID=" + string29 + ".WorldID" + " And  " + "clan_info" + ".ClanGUID=" + string29 + ".TargetClanGUID";
                string = "Select ClanName,ResourceName,Quantity,Timestamp,(SELECT COUNT(" + string29 + ".ClanGUID)  FROM " + string29 + string32 + " WHERE " + string29 + ".WorldID=" + hip.bbb + " AND   " + string29 + ".GameID=" + hip.bba + " AND   " + string29 + ".ClanGUID=" + this.bMN().eKK.getGUID() + " AND   " + string29 + ".Type=" + n2 + string26 + string27 + string2 + ")" + " AS ROWS FROM " + string29 + string32 + " WHERE " + string29 + ".WorldID=" + hip.bbb + " AND   " + string29 + ".GameID=" + hip.bba + " AND   " + string29 + ".ClanGUID=" + this.bMN().eKK.getGUID() + " AND   " + string29 + ".Type=" + n2 + string26 + string27 + string2 + string31 + string3;
                break;
            }
            default: {
                String string33;
                String string34;
                this.krB = "FullName";
                String string35 = "clan_vault_transactions";
                String string36 = bl2 ? " AND (if(clan_vault_transactions.CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) Like '%" + this.tM + "%')" : "";
                String string37 = bl3 ? ((string34 = hip.lF(this.tO)) != null ? (!string34.equals("FirstName") ? " Order By " + string34 + " " + this.tN : " Order By if(clan_vault_transactions.CharacterID<10000000,login_characters.FirstName,historic_characters.FirstName)" + this.tN) : "") : "";
                this.eNI = this.bMO().bJN();
                String string38 = string33 = this.eNI == -1 || this.eNI == Filters$VaultTypeFilters.Contributed.ordinal() ? " And Quantity > 0" : " And Quantity < 0";
                if (this.eNI == -1) {
                    this.eNI = Filters$VaultTypeFilters.Contributed.ordinal();
                }
                this.krA = this.eNI == Filters$VaultTypeFilters.WithDrawn.ordinal() ? SFWebGateMessages$MessageTypes.MESSAGE_TAG_PLAYERS_WITHDRAWN : SFWebGateMessages$MessageTypes.MESSAGE_TAG_PLAYERS_CONTRIBUTED;
                String string39 = " Left Join login_characters On  login_characters.CharacterID=" + string35 + ".CharacterID" + " And " + "login_characters" + ".GameID=" + string35 + ".GameID" + " And " + "login_characters" + ".WorldID=" + string35 + ".WorldID" + " Left Join " + "historic_characters" + " On  " + "historic_characters" + ".CharacterID=" + string35 + ".CharacterID" + " And " + "historic_characters" + ".GameID=" + string35 + ".GameID" + " And " + "historic_characters" + ".WorldID=" + string35 + ".WorldID";
                string = "Select If(" + string35 + ".CharacterID<" + 10000000 + ",concat(" + "login_characters" + ".FirstName," + "' '" + "," + "login_characters" + ".LastName)" + ",concat(" + "historic_characters" + ".FirstName," + "' '" + "," + "historic_characters" + ".LastName)) As PlayerName,ResourceName,Quantity,Timestamp," + "(SELECT COUNT(" + string35 + ".CharacterID)  FROM " + string35 + string39 + " WHERE " + string35 + ".WorldID=" + hip.bbb + " AND   " + string35 + ".GameID=" + hip.bba + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + string36 + string33 + string2 + ")" + " AS ROWS FROM " + string35 + string39 + " WHERE " + string35 + ".WorldID=" + hip.bbb + " AND   " + string35 + ".GameID=" + hip.bba + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + string36 + string33 + string2 + string37 + string3;
            }
        }
        return string;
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
        jes jes2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            Object[] objectArray = hiuArray[i2].bqM();
            assert (lpsArray.length == objectArray.length);
            jes2 = new jes(this);
            try {
                block10: for (int i3 = 0; i3 < objectArray.length; ++i3) {
                    switch (i3) {
                        case 0: {
                            jes2.Name = objectArray[i3].toString();
                            continue block10;
                        }
                        case 1: {
                            jes2.ResourceName = lft.rx(objectArray[i3].toString());
                            continue block10;
                        }
                        case 2: {
                            jes2.jW = (int)Float.parseFloat(objectArray[i3].toString());
                            continue block10;
                        }
                        case 3: {
                            jes2.aHt = objectArray[i3].toString();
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
                dkh.c(5, "SFPlayerClanVaultStatisticsOverviewHarvesterNew", "handleSqlResultMessage() Error " + Arrays.toString(objectArray));
                continue;
            }
            this.eNJ.add(jes2);
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Element element;
        Element element2;
        Element element3;
        Element element4;
        Object object;
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.ClanVaultStatisticsOverviewHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.ClanVaultStatisticsOverviewHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element5 = this.Dv().b("Players", true);
        for (int i2 = 0; i2 < this.eNJ.size(); ++i2) {
            object = (jes)this.eNJ.get(i2);
            element4 = this.Dv().b("Player", false);
            element3 = this.Dv().b(((jes)object).Name, this.krB, false);
            Element element6 = this.Dv().b(((jes)object).ResourceName, "ResourceName", false);
            element2 = this.Dv().b(String.valueOf(Math.abs(((jes)object).jW)), "Quantity", false);
            element = this.Dv().b(((jes)object).aHt, "TimeData", false);
            element4.appendChild(element3);
            element4.appendChild(element6);
            element4.appendChild(element2);
            element4.appendChild(element);
            element5.appendChild(element4);
        }
        node.appendChild(element5);
        if (this.krz || this.tR) {
            Element element7 = this.Dv().b("OwnerTypeHeader", false);
            object = this.Dv().b(SFWebGateMessages$MessageTypes.getMessage(this.krA, new String[0]), "OwnerType", false);
            element7.appendChild((Node)object);
            node.appendChild(element7);
            element4 = this.Dv().b("StatsGridLiveFilters", false);
            element3 = this.Dv().b("StatsGridLiveFilter", false);
            for (int i3 = 0; i3 < Filters$TimeFilters.values().length; ++i3) {
                element2 = this.Dv().b("TimeFilter", false);
                if (Filters$TimeFilters.values()[i3].ordinal() == Filters$TimeFilters.AllTime.ordinal()) continue;
                element2.appendChild(this.Dv().b(String.valueOf(Filters$TimeFilters.values()[i3].ordinal()), "Index", false));
                element2.appendChild(this.Dv().b(Filters$TimeFilters.values()[i3].getName(), "Name", false));
                if (i3 == this.uZ) {
                    element2.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
                }
                element3.appendChild(element2);
            }
            element4.appendChild(element3);
            if (this.iAV == Filters$VaultSourceFilters.Players.ordinal() || this.iAV == Filters$VaultSourceFilters.Challenges.ordinal()) {
                Element element8 = this.Dv().b("StatsGridLiveFilter", false);
                for (int i4 = 0; i4 < Filters$VaultTypeFilters.values().length; ++i4) {
                    element = this.Dv().b("TypeFilter", false);
                    element.appendChild(this.Dv().b(String.valueOf(Filters$VaultTypeFilters.values()[i4].ordinal()), "Index", false));
                    element.appendChild(this.Dv().b(Filters$VaultTypeFilters.values()[i4].getName(Filters$VaultSourceFilters.getValueByOrdinal(this.iAV)), "Name", false));
                    if (i4 == this.eNI) {
                        element.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
                    }
                    element8.appendChild(element);
                }
                element4.appendChild(element8);
            }
            Element element9 = this.Dv().b("StatsGridLiveFilter", false);
            for (int i5 = 0; i5 < Filters$VaultSourceFilters.values().length; ++i5) {
                element = this.Dv().b("GridHiddenColumns", false);
                node.appendChild(element);
                Element element10 = this.Dv().b("OwnerFilter", false);
                element10.appendChild(this.Dv().b(String.valueOf(Filters$VaultSourceFilters.values()[i5].ordinal()), "Index", false));
                element10.appendChild(this.Dv().b(Filters$VaultSourceFilters.values()[i5].name(), "Name", false));
                if (i5 == this.iAV) {
                    element10.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
                } else {
                    Element element11 = this.Dv().b("", "GridHiddenColumn", false);
                    element11.setAttribute("Index".toLowerCase(), Filters$VaultSourceFilters.values()[i5].getName());
                    element.appendChild(element11);
                }
                element9.appendChild(element10);
            }
            element4.appendChild(element9);
            node.appendChild(element4);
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

