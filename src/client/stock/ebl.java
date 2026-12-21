// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.warpgate.clan.SFWarpGateClanManager$ClanRequestType;
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultSourceFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultTypeFilters;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;

public class ebl
extends cgf {
    private static final int abap = 0;
    private static final int abaq = 1;
    private static final int abar = 2;
    private static final int abas = 3;
    private static final int abat = 4;
    private boolean abau = false;
    private int abav = Filters$TimeFilters.Day.ordinal();
    private int abaw = Filters$VaultTypeFilters.Contributed.ordinal();
    private int abax = Filters$VaultSourceFilters.Players.ordinal();
    private fdg abay;
    protected int abac = SFWarpGateClanManager$ClanRequestType.ClanVault.ordinal();
    private List vom = ner.rzj();
    int lfv = 0;
    int lfu = 0;

    public ebl(fdg fdg2) {
        this.abay = fdg2;
    }

    public void kjd() {
        this.abav = this.abay.agpw;
        if (!Filters$TimeFilters.isValidOrdinal(this.abav)) {
            this.abav = Filters$TimeFilters.Day.ordinal();
        }
        this.abax = this.abay.agsy;
        if (!Filters$VaultSourceFilters.isValidOrdinal(this.abax)) {
            this.abax = Filters$VaultSourceFilters.Players.ordinal();
        }
        this.abau = this.abay.agta;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(this.kjf());
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        this.lfu = nopArray.length;
        if (nopArray.length == 0) {
            this.kje();
            this.ecm();
            return;
        }
        ebn ebn2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            Object[] objectArray = nopArray[i].sqn();
            assert (nohArray.length == objectArray.length);
            ebn2 = new ebn();
            try {
                block10: for (int j = 0; j < objectArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            ebn2.Name = objectArray[j].toString();
                            continue block10;
                        }
                        case 1: {
                            ebn2.ResourceName = SFResourceConstants.aqc(objectArray[j].toString());
                            continue block10;
                        }
                        case 2: {
                            ebn2.gjm = (int)Float.parseFloat(objectArray[j].toString());
                            continue block10;
                        }
                        case 3: {
                            ebn2.abbc = objectArray[j].toString();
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
            this.vom.add(ebn2);
        }
        this.kje();
    }

    public void kje() {
        fdh fdh2 = (fdh)this.MessageDelegator.aap(13957, this.GUID, this.abay.aej());
        int n = this.vom.size();
        fdh2.agtd = new String[n];
        fdh2.agte = new String[n];
        fdh2.agtf = new int[n];
        fdh2.agtg = new String[n];
        int n2 = 0;
        for (ebn ebn2 : this.vom) {
            fdh2.agtd[n2] = ebn2.Name;
            fdh2.agte[n2] = ebn2.ResourceName;
            fdh2.agtf[n2] = ebn2.gjm;
            fdh2.agtg[n2] = ebn2.abbc;
            ++n2;
        }
        this.MessageDelegator.abd(fdh2);
        this.ecm();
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
                this.ecm();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void ecm() {
        this.vom = null;
        this.MessageDelegator.aoi(this.getGUID());
    }

    private String kjf() {
        String string = " LIMIT " + this.abay.agtb + "," + this.abay.agtc;
        boolean bl = this.abay.agrw != null && !this.abay.agrw.trim().isEmpty();
        boolean bl2 = this.abay.agrx != null && this.abay.agry != null && !this.abay.agrx.trim().isEmpty() && !this.abay.agry.trim().isEmpty();
        Filters$TimeFilters filters$TimeFilters = Filters$TimeFilters.getValueByOrdinal(this.abav);
        String string2 = switch (filters$TimeFilters) {
            case Filters$TimeFilters.AllTime -> "";
            case Filters$TimeFilters.Month -> " AND Timestamp >= DATE_SUB(CURRENT_TIMESTAMP(), interval 30 DAY)";
            case Filters$TimeFilters.Week -> " AND Timestamp >= DATE_SUB(CURRENT_TIMESTAMP(), interval 7 DAY)";
            default -> " AND Timestamp >= DATE_SUB(CURRENT_TIMESTAMP(), interval 1 DAY)";
        };
        Filters$VaultSourceFilters filters$VaultSourceFilters = Filters$VaultSourceFilters.getValueByOrdinal(this.abax);
        return switch (filters$VaultSourceFilters) {
            case Filters$VaultSourceFilters.Fortresses -> {
                String var13_17;
                String var4_12;
                String var3_7 = "clan_vault_transactions_fortresses";
                String v0 = var4_12 = bl ? " AND (FortressName Like '%" + and.aee(this.abay.agrw) + "%')" : "";
                Object var5_21 = bl2 ? ((var13_17 = SFDarkfallConfig.bqn(this.abay.agry)) != null ? " Order By " + var13_17 + " " + SFDarkfallConfig.cfn(this.abay.agrx) : "") : "";
                String var6_26 = "";
                String var8_31 = "";
                yield "Select FortressName,ResourceName,Quantity,Timestamp,(SELECT COUNT(" + var3_7 + ".FortressName)  FROM " + var3_7 + var6_26 + " WHERE " + var3_7 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_7 + ".GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.abay.abab.getGUID() + var4_12 + var8_31 + string2 + ") AS `ROWS` FROM " + var3_7 + var6_26 + " WHERE " + var3_7 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_7 + ".GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.abay.abab.getGUID() + var4_12 + var8_31 + string2 + (String)var5_21 + string;
            }
            case Filters$VaultSourceFilters.Stations -> {
                String var13_18;
                String var4_13;
                String var3_8 = "clan_vault_transactions_stations";
                String v1 = var4_13 = bl ? " AND (StationName Like '%" + and.aee(this.abay.agrw) + "%')" : "";
                Object var5_22 = bl2 ? ((var13_18 = SFDarkfallConfig.bqn(this.abay.agry)) != null ? " Order By " + var13_18 + " " + SFDarkfallConfig.cfn(this.abay.agrx) : "") : "";
                String var6_27 = "";
                String var8_32 = "";
                yield "Select StationName,ResourceName,Quantity,Timestamp,(SELECT COUNT(" + var3_8 + ".StationName)  FROM " + var3_8 + var6_27 + " WHERE " + var3_8 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_8 + ".GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.abay.abab.getGUID() + var4_13 + var8_32 + string2 + ") AS `ROWS` FROM " + var3_8 + var6_27 + " WHERE " + var3_8 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_8 + ".GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.abay.abab.getGUID() + var4_13 + var8_32 + string2 + (String)var5_22 + string;
            }
            case Filters$VaultSourceFilters.Villages -> {
                String var13_19;
                String var4_14;
                String var3_9 = "clan_vault_transactions_villages";
                String v2 = var4_14 = bl ? " AND (VillageName Like '%" + and.aee(this.abay.agrw) + "%')" : "";
                Object var5_23 = bl2 ? ((var13_19 = SFDarkfallConfig.bqn(this.abay.agry)) != null ? " Order By " + var13_19 + " " + SFDarkfallConfig.cfn(this.abay.agrx) : "") : "";
                String var6_28 = "";
                String var8_33 = "";
                yield "Select VillageName,ResourceName,Quantity,Timestamp,(SELECT COUNT(" + var3_9 + ".VillageName)  FROM " + var3_9 + var6_28 + " WHERE " + var3_9 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_9 + ".GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.abay.abab.getGUID() + var4_14 + var8_33 + string2 + ") AS `ROWS` FROM " + var3_9 + var6_28 + " WHERE " + var3_9 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_9 + ".GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.abay.abab.getGUID() + var4_14 + var8_33 + string2 + (String)var5_23 + string;
            }
            case Filters$VaultSourceFilters.Challenges, Filters$VaultSourceFilters.Wars -> {
                String var14_37;
                String var4_15;
                String var8_34;
                int var13_20;
                if (filters$VaultSourceFilters == Filters$VaultSourceFilters.Challenges) {
                    var13_20 = 4;
                    this.abaw = this.abay.agsz;
                    String v3 = var8_34 = this.abaw == -1 || this.abaw == Filters$VaultTypeFilters.Contributed.ordinal() ? " And Quantity > 0" : " And Quantity < 0";
                    if (this.abaw == -1) {
                        this.abaw = Filters$VaultTypeFilters.WithDrawn.ordinal();
                    }
                } else {
                    var13_20 = 5;
                    this.abaw = Filters$VaultTypeFilters.WithDrawn.ordinal();
                    var8_34 = "";
                }
                String var3_10 = "clan_vault_transactions_challenges_wars";
                String v4 = var4_15 = bl ? " AND (ClanName Like '%" + and.aee(this.abay.agrw) + "%')" : "";
                Object var5_24 = bl2 ? ((var14_37 = SFDarkfallConfig.bqn(this.abay.agry)) != null ? " Order By " + var14_37 + " " + SFDarkfallConfig.cfn(this.abay.agrx) : "") : "";
                String var6_29 = " Inner Join clan_info On  clan_info.GameID=" + var3_10 + ".GameID And clan_info.WorldID=" + var3_10 + ".WorldID And  clan_info.ClanGUID=" + var3_10 + ".TargetClanGUID";
                yield "Select ClanName,ResourceName,Quantity,Timestamp,(SELECT COUNT(" + var3_10 + ".ClanGUID)  FROM " + var3_10 + var6_29 + " WHERE " + var3_10 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_10 + ".GameID=" + SFDarkfallConfig.abkw + " AND   " + var3_10 + ".ClanGUID=" + this.abay.abab.getGUID() + " AND   " + var3_10 + ".Type=" + var13_20 + var4_15 + var8_34 + string2 + ") AS `ROWS` FROM " + var3_10 + var6_29 + " WHERE " + var3_10 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_10 + ".GameID=" + SFDarkfallConfig.abkw + " AND   " + var3_10 + ".ClanGUID=" + this.abay.abab.getGUID() + " AND   " + var3_10 + ".Type=" + var13_20 + var4_15 + var8_34 + string2 + (String)var5_24 + string;
            }
            default -> {
                String var8_35;
                String var14_38;
                String var3_11 = "clan_vault_transactions";
                Object var4_16 = bl ? " AND (if(clan_vault_transactions.CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) Like '%" + and.aee(this.abay.agrw) + "%')" : "";
                Object var5_25 = bl2 ? ((var14_38 = SFDarkfallConfig.bqn(this.abay.agry)) != null ? (!var14_38.equals("FirstName") ? " Order By " + var14_38 + " " + SFDarkfallConfig.cfn(this.abay.agrx) : " Order By if(clan_vault_transactions.CharacterID<10000000,login_characters.FirstName,historic_characters.FirstName)" + SFDarkfallConfig.cfn(this.abay.agrx)) : "") : "";
                this.abaw = this.abay.agsz;
                String v5 = var8_35 = this.abaw == -1 || this.abaw == Filters$VaultTypeFilters.Contributed.ordinal() ? " And Quantity > 0" : " And Quantity < 0";
                if (this.abaw == -1) {
                    this.abaw = Filters$VaultTypeFilters.Contributed.ordinal();
                }
                String var6_30 = " Left Join login_characters On  login_characters.CharacterID=" + var3_11 + ".CharacterID And login_characters.GameID=" + var3_11 + ".GameID And login_characters.WorldID=" + var3_11 + ".WorldID Left Join historic_characters On  historic_characters.CharacterID=" + var3_11 + ".CharacterID And historic_characters.GameID=" + var3_11 + ".GameID And historic_characters.WorldID=" + var3_11 + ".WorldID";
                yield "Select If(" + var3_11 + ".CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) As PlayerName,ResourceName,Quantity,Timestamp,(SELECT COUNT(" + var3_11 + ".CharacterID)  FROM " + var3_11 + var6_30 + " WHERE " + var3_11 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_11 + ".GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.abay.abab.getGUID() + (String)var4_16 + var8_35 + string2 + ") AS `ROWS` FROM " + var3_11 + var6_30 + " WHERE " + var3_11 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + var3_11 + ".GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.abay.abab.getGUID() + (String)var4_16 + var8_35 + string2 + (String)var5_25 + string;
            }
        };
    }
}

