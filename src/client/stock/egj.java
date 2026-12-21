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
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultSourceFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultTypeFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class egj
extends ecb {
    private static final int acbe = 0;
    private static final int acbf = 1;
    private static final int acbg = 2;
    private static final int acbh = 3;
    private static final int acbi = 4;
    private boolean abau = false;
    private int abav = Filters$TimeFilters.Day.ordinal();
    private int abaw = Filters$VaultTypeFilters.Contributed.ordinal();
    private int abax = Filters$VaultSourceFilters.Players.ordinal();
    private SFWebGateMessages$MessageTypes acbj = null;
    private List acbb = ner.rzj();
    private String acbk = "FullName";

    public egj(ecf ecf2) {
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
        if (!SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz).canSeeInventoryContent()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        this.kjd();
    }

    protected void kjd() {
        this.abav = this.kly().kkj();
        if (!Filters$TimeFilters.isValidOrdinal(this.abav) || this.abav == Filters$TimeFilters.AllTime.ordinal()) {
            this.abav = Filters$TimeFilters.Day.ordinal();
        }
        this.abax = this.kly().kkk();
        if (!Filters$VaultSourceFilters.isValidOrdinal(this.abax)) {
            this.abax = Filters$VaultSourceFilters.Players.ordinal();
        }
        this.abau = this.kly().kkf();
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(this.kjf());
        this.MessageDelegator.aab(mam2);
    }

    private String kjf() {
        String string = " LIMIT " + this.lfq + ",20";
        boolean bl = this.aayr != null && !this.aayr.trim().isEmpty();
        boolean bl2 = this.lfs != null && this.lft != null && !this.lfs.trim().isEmpty() && !this.lft.trim().isEmpty();
        Filters$TimeFilters filters$TimeFilters = Filters$TimeFilters.getValueByOrdinal(this.abav);
        String string2 = switch (filters$TimeFilters) {
            case Filters$TimeFilters.Month -> " AND Timestamp >= DATE_SUB(CURRENT_TIMESTAMP(), interval 30 DAY)";
            case Filters$TimeFilters.Week -> " AND Timestamp >= DATE_SUB(CURRENT_TIMESTAMP(), interval 7 DAY)";
            default -> " AND Timestamp >= DATE_SUB(CURRENT_TIMESTAMP(), interval 1 DAY)";
        };
        Filters$VaultSourceFilters filters$VaultSourceFilters = Filters$VaultSourceFilters.getValueByOrdinal(this.abax);
        return switch (filters$VaultSourceFilters) {
            case Filters$VaultSourceFilters.Fortresses -> {
                String var13_17;
                String var4_12;
                this.acbk = "FortressName";
                this.acbj = SFWebGateMessages$MessageTypes.MESSAGE_TAG_FORTRESSES;
                String var3_7 = "clan_vault_transactions_fortresses";
                String v0 = var4_12 = bl ? " AND (FortressName Like '%" + this.aayr + "%')" : "";
                Object var5_21 = bl2 ? ((var13_17 = SFDarkfallConfig.bqn(this.lft)) != null ? " Order By " + var13_17 + " " + this.lfs : "") : "";
                String var6_26 = "";
                String var8_31 = "";
                yield "Select FortressName,ResourceName,Quantity,Timestamp,(SELECT COUNT(" + var3_7 + ".FortressName)  FROM " + var3_7 + var6_26 + " WHERE " + var3_7 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_7 + ".GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.klx().abny.getGUID() + var4_12 + var8_31 + string2 + ") AS `ROWS` FROM " + var3_7 + var6_26 + " WHERE " + var3_7 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_7 + ".GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.klx().abny.getGUID() + var4_12 + var8_31 + string2 + (String)var5_21 + string;
            }
            case Filters$VaultSourceFilters.Stations -> {
                String var13_18;
                String var4_13;
                this.acbk = "StationName";
                this.acbj = SFWebGateMessages$MessageTypes.MESSAGE_TAG_STATIONS;
                String var3_8 = "clan_vault_transactions_stations";
                String v1 = var4_13 = bl ? " AND (StationName Like '%" + this.aayr + "%')" : "";
                Object var5_22 = bl2 ? ((var13_18 = SFDarkfallConfig.bqn(this.lft)) != null ? " Order By " + var13_18 + " " + this.lfs : "") : "";
                String var6_27 = "";
                String var8_32 = "";
                yield "Select StationName,ResourceName,Quantity,Timestamp,(SELECT COUNT(" + var3_8 + ".StationName)  FROM " + var3_8 + var6_27 + " WHERE " + var3_8 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_8 + ".GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.klx().abny.getGUID() + var4_13 + var8_32 + string2 + ") AS `ROWS` FROM " + var3_8 + var6_27 + " WHERE " + var3_8 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_8 + ".GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.klx().abny.getGUID() + var4_13 + var8_32 + string2 + (String)var5_22 + string;
            }
            case Filters$VaultSourceFilters.Villages -> {
                String var13_19;
                String var4_14;
                this.acbk = "VillageName";
                this.acbj = SFWebGateMessages$MessageTypes.MESSAGE_TAG_VILLAGES;
                String var3_9 = "clan_vault_transactions_villages";
                String v2 = var4_14 = bl ? " AND (VillageName Like '%" + this.aayr + "%')" : "";
                Object var5_23 = bl2 ? ((var13_19 = SFDarkfallConfig.bqn(this.lft)) != null ? " Order By " + var13_19 + " " + this.lfs : "") : "";
                String var6_28 = "";
                String var8_33 = "";
                yield "Select VillageName,ResourceName,Quantity,Timestamp,(SELECT COUNT(" + var3_9 + ".VillageName)  FROM " + var3_9 + var6_28 + " WHERE " + var3_9 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_9 + ".GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.klx().abny.getGUID() + var4_14 + var8_33 + string2 + ") AS `ROWS` FROM " + var3_9 + var6_28 + " WHERE " + var3_9 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_9 + ".GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.klx().abny.getGUID() + var4_14 + var8_33 + string2 + (String)var5_23 + string;
            }
            case Filters$VaultSourceFilters.Challenges, Filters$VaultSourceFilters.Wars -> {
                String var14_37;
                String var4_15;
                String var8_34;
                int var13_20;
                if (filters$VaultSourceFilters == Filters$VaultSourceFilters.Challenges) {
                    this.acbk = "ChallengeName";
                    var13_20 = 4;
                    this.abaw = this.kly().kme();
                    String v3 = var8_34 = this.abaw == -1 || this.abaw == Filters$VaultTypeFilters.Contributed.ordinal() ? " And Quantity > 0" : " And Quantity < 0";
                    if (this.abaw == -1) {
                        this.abaw = Filters$VaultTypeFilters.WithDrawn.ordinal();
                    }
                    this.acbj = this.abaw == Filters$VaultTypeFilters.WithDrawn.ordinal() ? SFWebGateMessages$MessageTypes.MESSAGE_TAG_CHALLENGES_GOLD_SPENT : SFWebGateMessages$MessageTypes.MESSAGE_TAG_CHALLENGES_GOLD_EARNED;
                } else {
                    this.acbk = "WarName";
                    var13_20 = 5;
                    this.abaw = Filters$VaultTypeFilters.WithDrawn.ordinal();
                    this.acbj = SFWebGateMessages$MessageTypes.MESSAGE_TAG_WARS;
                    var8_34 = "";
                }
                String var3_10 = "clan_vault_transactions_challenges_wars";
                String v4 = var4_15 = bl ? " AND (ClanName Like '%" + this.aayr + "%')" : "";
                Object var5_24 = bl2 ? ((var14_37 = SFDarkfallConfig.bqn(this.lft)) != null ? " Order By " + var14_37 + " " + this.lfs : "") : "";
                String var6_29 = " Inner Join clan_info On  clan_info.GameID=" + var3_10 + ".GameID And clan_info.WorldID=" + var3_10 + ".WorldID And  clan_info.ClanGUID=" + var3_10 + ".TargetClanGUID";
                yield "Select ClanName,ResourceName,Quantity,Timestamp,(SELECT COUNT(" + var3_10 + ".ClanGUID)  FROM " + var3_10 + var6_29 + " WHERE " + var3_10 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_10 + ".GameID=" + SFDarkfallConfig.abkw + " AND   " + var3_10 + ".ClanGUID=" + this.klx().abny.getGUID() + " AND   " + var3_10 + ".Type=" + var13_20 + var4_15 + var8_34 + string2 + ") AS `ROWS` FROM " + var3_10 + var6_29 + " WHERE " + var3_10 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_10 + ".GameID=" + SFDarkfallConfig.abkw + " AND   " + var3_10 + ".ClanGUID=" + this.klx().abny.getGUID() + " AND   " + var3_10 + ".Type=" + var13_20 + var4_15 + var8_34 + string2 + (String)var5_24 + string;
            }
            default -> {
                String var8_35;
                String var14_38;
                this.acbk = "FullName";
                String var3_11 = "clan_vault_transactions";
                Object var4_16 = bl ? " AND (if(clan_vault_transactions.CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) Like '%" + this.aayr + "%')" : "";
                Object var5_25 = bl2 ? ((var14_38 = SFDarkfallConfig.bqn(this.lft)) != null ? (!var14_38.equals("FirstName") ? " Order By " + var14_38 + " " + this.lfs : " Order By if(clan_vault_transactions.CharacterID<10000000,login_characters.FirstName,historic_characters.FirstName)" + this.lfs) : "") : "";
                this.abaw = this.kly().kme();
                String v5 = var8_35 = this.abaw == -1 || this.abaw == Filters$VaultTypeFilters.Contributed.ordinal() ? " And Quantity > 0" : " And Quantity < 0";
                if (this.abaw == -1) {
                    this.abaw = Filters$VaultTypeFilters.Contributed.ordinal();
                }
                this.acbj = this.abaw == Filters$VaultTypeFilters.WithDrawn.ordinal() ? SFWebGateMessages$MessageTypes.MESSAGE_TAG_PLAYERS_WITHDRAWN : SFWebGateMessages$MessageTypes.MESSAGE_TAG_PLAYERS_CONTRIBUTED;
                String var6_30 = " Left Join login_characters On  login_characters.CharacterID=" + var3_11 + ".CharacterID And login_characters.GameID=" + var3_11 + ".GameID And login_characters.WorldID=" + var3_11 + ".WorldID Left Join historic_characters On  historic_characters.CharacterID=" + var3_11 + ".CharacterID And historic_characters.GameID=" + var3_11 + ".GameID And historic_characters.WorldID=" + var3_11 + ".WorldID";
                yield "Select If(" + var3_11 + ".CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) As PlayerName,ResourceName,Quantity,Timestamp,(SELECT COUNT(" + var3_11 + ".CharacterID)  FROM " + var3_11 + var6_30 + " WHERE " + var3_11 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_11 + ".GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.klx().abny.getGUID() + (String)var4_16 + var8_35 + string2 + ") AS `ROWS` FROM " + var3_11 + var6_30 + " WHERE " + var3_11 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_11 + ".GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.klx().abny.getGUID() + (String)var4_16 + var8_35 + string2 + (String)var5_25 + string;
            }
        };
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
        egl egl2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            Object[] objectArray = nopArray[i].sqn();
            assert (nohArray.length == objectArray.length);
            egl2 = new egl(this);
            try {
                block10: for (int j = 0; j < objectArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            egl2.Name = objectArray[j].toString();
                            continue block10;
                        }
                        case 1: {
                            egl2.ResourceName = SFResourceConstants.aqc(objectArray[j].toString());
                            continue block10;
                        }
                        case 2: {
                            egl2.gjm = (int)Float.parseFloat(objectArray[j].toString());
                            continue block10;
                        }
                        case 3: {
                            egl2.abbc = objectArray[j].toString();
                            continue block10;
                        }
                        case 4: {
                            if (this.lfv != 0) continue block10;
                            this.lfv = Integer.parseInt(objectArray[j].toString());
                            continue block10;
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPlayerClanVaultStatisticsOverviewHarvesterNew", "handleSqlResultMessage() Error " + Arrays.toString(objectArray));
                continue;
            }
            this.acbb.add(egl2);
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Element element;
        Element element2;
        Element element3;
        Element element4;
        Object object;
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.ClanVaultStatisticsOverviewHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.ClanVaultStatisticsOverviewHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element5 = this.kka().aal("Players", true);
        for (int i = 0; i < this.acbb.size(); ++i) {
            object = (egl)this.acbb.get(i);
            element4 = this.kka().aal("Player", false);
            element3 = this.kka().aac(((egl)object).Name, this.acbk, false);
            Element element6 = this.kka().aac(((egl)object).ResourceName, "ResourceName", false);
            element2 = this.kka().aac(String.valueOf(Math.abs(((egl)object).gjm)), "Quantity", false);
            element = this.kka().aac(((egl)object).abbc, "TimeData", false);
            element4.appendChild(element3);
            element4.appendChild(element6);
            element4.appendChild(element2);
            element4.appendChild(element);
            element5.appendChild(element4);
        }
        node.appendChild(element5);
        if (this.abau || this.abni) {
            Element element7 = this.kka().aal("OwnerTypeHeader", false);
            object = this.kka().aac(SFWebGateMessages$MessageTypes.getMessage(this.acbj, new String[0]), "OwnerType", false);
            element7.appendChild((Node)object);
            node.appendChild(element7);
            element4 = this.kka().aal("StatsGridLiveFilters", false);
            element3 = this.kka().aal("StatsGridLiveFilter", false);
            for (int i = 0; i < Filters$TimeFilters.values().length; ++i) {
                element2 = this.kka().aal("TimeFilter", false);
                if (Filters$TimeFilters.values()[i].ordinal() == Filters$TimeFilters.AllTime.ordinal()) continue;
                element2.appendChild(this.kka().aac(String.valueOf(Filters$TimeFilters.values()[i].ordinal()), "Index", false));
                element2.appendChild(this.kka().aac(Filters$TimeFilters.values()[i].getName(), "Name", false));
                if (i == this.abav) {
                    element2.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
                }
                element3.appendChild(element2);
            }
            element4.appendChild(element3);
            if (this.abax == Filters$VaultSourceFilters.Players.ordinal() || this.abax == Filters$VaultSourceFilters.Challenges.ordinal()) {
                Element element8 = this.kka().aal("StatsGridLiveFilter", false);
                for (int i = 0; i < Filters$VaultTypeFilters.values().length; ++i) {
                    element = this.kka().aal("TypeFilter", false);
                    element.appendChild(this.kka().aac(String.valueOf(Filters$VaultTypeFilters.values()[i].ordinal()), "Index", false));
                    element.appendChild(this.kka().aac(Filters$VaultTypeFilters.values()[i].getName(Filters$VaultSourceFilters.getValueByOrdinal(this.abax)), "Name", false));
                    if (i == this.abaw) {
                        element.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
                    }
                    element8.appendChild(element);
                }
                element4.appendChild(element8);
            }
            Element element9 = this.kka().aal("StatsGridLiveFilter", false);
            for (int i = 0; i < Filters$VaultSourceFilters.values().length; ++i) {
                element = this.kka().aal("GridHiddenColumns", false);
                node.appendChild(element);
                Element element10 = this.kka().aal("OwnerFilter", false);
                element10.appendChild(this.kka().aac(String.valueOf(Filters$VaultSourceFilters.values()[i].ordinal()), "Index", false));
                element10.appendChild(this.kka().aac(Filters$VaultSourceFilters.values()[i].name(), "Name", false));
                if (i == this.abax) {
                    element10.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
                } else {
                    Element element11 = this.kka().aac("", "GridHiddenColumn", false);
                    element11.setAttribute("Index".toLowerCase(), Filters$VaultSourceFilters.values()[i].getName());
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
        this.acbb = null;
        this.lfs = null;
        this.lft = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

