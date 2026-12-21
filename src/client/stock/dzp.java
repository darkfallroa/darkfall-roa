// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import java.util.Set;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestChallenge;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBWConquestHistory;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBWConquestHistory$ConquestHistoryType;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class dzp
extends cgf
implements dzz {
    private dzo aarx = null;

    public dzp(dzo dzo2) {
        this.aarx = dzo2;
    }

    public boolean aao(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 3600: 
            case 3603: 
            case 3605: 
            case 20024: {
                return true;
            }
        }
        return false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 3600: {
                this.aaa((gtb)sFMessageBase);
                break;
            }
            case 3605: {
                this.aaa((gte)sFMessageBase);
                break;
            }
            case 20024: {
                this.aaa((fgk)sFMessageBase);
                break;
            }
            case 3603: {
                assert (false) : "Not handled anymore";
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getSimpleName(), "receiveMessage() : Unrecognised message received!!!... Message = " + String.valueOf(sFMessageBase));
                assert (false);
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(SFStatsDBWConquestHistory sFStatsDBWConquestHistory) {
        SFStatsDBOConquestChallenge[] sFStatsDBOConquestChallengeArray;
        nhv.aav(2, "ConquestHistoryLog", "====================================================================================================");
        nhv.aav(2, "ConquestHistoryLog", "Conquest History for: " + sFStatsDBWConquestHistory.kgz());
        nhv.aav(2, "ConquestHistoryLog", "----------------------------------------------------------------------------------------------------");
        int n = 0;
        for (SFStatsDBOConquestChallenge sFStatsDBOConquestChallenge : sFStatsDBOConquestChallengeArray = sFStatsDBWConquestHistory.kgw()) {
            sFStatsDBOConquestChallenge.aaa("ConquestHistoryLog", true, "    ");
            if (n < sFStatsDBOConquestChallengeArray.length - 1) {
                nhv.aav(2, "ConquestHistoryLog", "------------------------------------------------------------------------------------------------");
            }
            ++n;
        }
        nhv.aav(2, "ConquestHistoryLog", "====================================================================================================");
    }

    private void aaa(gtb gtb2) {
        String string;
        long l = gtb2.ldq;
        SFGUID sFGUID = gtb2.ahev;
        String string2 = "'" + gtb2.ahew + "'";
        int n = gtb2.abra;
        if (!Filters$ChallengeStatusFilters.isValidOrdinal(n)) {
            assert (false) : "Invalid Status:" + n;
            return;
        }
        SFGUID sFGUID2 = gtb2.lms;
        String string3 = SFStatsDatabaseObject.aoj(gtb2.gql);
        SFGUID sFGUID3 = gtb2.lof;
        String string4 = "'" + gtb2.log + "'";
        SFGUID sFGUID4 = gtb2.ajul;
        switch (Filters$ChallengeStatusFilters.getValueByOrdinal(n)) {
            case Won: {
                String string5 = "'" + String.valueOf(new Timestamp(this.getMessageDelegator().kbz().getTimeInMillis())) + "'";
                int n2 = Filters$ChallengeStatusFilters.Lost.ordinal();
                string = "Update clan_challenge_history Set AttackerChallengeStatus=" + n + ",DefenderChallengeStatus=" + n2 + ",EndTimeStamp=" + string5 + " Where GameID=" + SFDarkfallConfig.abkw + " And WorldID=" + SFDarkfallConfig.abkx + " And AttackerClanGUID=" + sFGUID.getGUID() + " And AttackerClanName=" + string2 + " And DefenderClanGUID=" + sFGUID3.getGUID() + " And DefenderClanName=" + string4 + " And ObjectGUID=" + sFGUID2.getGUID() + " And ChallengeID=" + l;
                break;
            }
            case Lost: {
                String string6 = "'" + String.valueOf(new Timestamp(this.getMessageDelegator().kbz().getTimeInMillis())) + "'";
                int n3 = Filters$ChallengeStatusFilters.Won.ordinal();
                string = "Update clan_challenge_history Set AttackerChallengeStatus=" + n + ",DefenderChallengeStatus=" + n3 + ",EndTimeStamp=" + string6 + " Where GameID=" + SFDarkfallConfig.abkw + " And WorldID=" + SFDarkfallConfig.abkx + " And AttackerClanGUID=" + sFGUID.getGUID() + " And AttackerClanName=" + string2 + " And DefenderClanGUID=" + sFGUID3.getGUID() + " And DefenderClanName=" + string4 + " And ObjectGUID=" + sFGUID2.getGUID() + " And ChallengeID=" + l;
                break;
            }
            case TimeOut: 
            case PeaceTreaty: {
                String string7 = "'" + String.valueOf(new Timestamp(this.getMessageDelegator().kbz().getTimeInMillis())) + "'";
                int n4 = n;
                string = "Update clan_challenge_history Set AttackerChallengeStatus=" + n + ",DefenderChallengeStatus=" + n4 + ",EndTimeStamp=" + string7 + " Where GameID=" + SFDarkfallConfig.abkw + " And WorldID=" + SFDarkfallConfig.abkx + " And AttackerClanGUID=" + sFGUID.getGUID() + " And AttackerClanName=" + string2 + " And DefenderClanGUID=" + sFGUID3.getGUID() + " And DefenderClanName=" + string4 + " And ObjectGUID=" + sFGUID2.getGUID() + " And ChallengeID=" + l;
                break;
            }
            case Active: {
                int n5 = n;
                String string8 = "'" + String.valueOf(new Timestamp(this.getMessageDelegator().kbz().getTimeInMillis())) + "'";
                string = "Insert into clan_challenge_history(ChallengeID,GameID,WorldID,AttackerClanGUID,AttackerClanName,DefenderClanGUID,DefenderClanName,ObjectGUID,ObjectName,CharacterID,AttackerChallengeStatus,DefenderChallengeStatus,TimeStamp) VALUES(" + l + "," + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + sFGUID.getGUID() + "," + string2 + "," + sFGUID3.getGUID() + "," + string4 + "," + sFGUID2.getGUID() + "," + string3 + "," + sFGUID4.getGUID() + "," + n + "," + n5 + "," + string8 + ") ON DUPLICATE KEY UPDATE AttackerChallengeStatus=" + n + ", DefenderChallengeStatus=" + n5;
                break;
            }
            default: {
                return;
            }
        }
        this.aarx.aaa(new dzx(string));
    }

    private void aaa(gte gte2) {
        switch (gte2.ktg()) {
            case 0: {
                String string = dzt.aaa(gte2.eip(), gte2.eiq(), gte2.kyo(), gte2.kxp(), gte2.lnx());
                if (string == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handleStatsClanChallengeMessage() : CHALLENGE_START : Failed to generate an SQL statement for received update message!!!... Message = " + String.valueOf(gte2));
                    assert (false);
                    return;
                }
                this.aarx.aaa(new dzx(string));
                break;
            }
            case 1: {
                String string = dzt.aaa(gte2.eip(), gte2.kxp(), gte2.lnz().kfp(), gte2.lnz().kfq(), gte2.lnz().eox(), gte2.lnz().eim(), gte2.lnz().kft(), gte2.lnz().eja(), gte2.lnz().eil());
                if (string == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handleStatsClanChallengeMessage() : ATTACKER_JOINED : Failed to generate an SQL statement for received update message!!!... Message = " + String.valueOf(gte2));
                    assert (false);
                    return;
                }
                this.aarx.aaa(new dzx(string));
                break;
            }
            case 2: {
                String string = dzt.aaa(gte2.eip(), gte2.kxp(), gte2.lnz().kfp(), gte2.loa().lnu(), gte2.loa().lnv(), gte2.loa().lnw(), gte2.loa().epi(), gte2.loa().epj());
                if (string == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handleStatsClanChallengeMessage() : ATTACKER_SIEGE_STONE_PLACED : Failed to generate an SQL statement for received update message!!!... Message = " + String.valueOf(gte2));
                    assert (false);
                    return;
                }
                this.aarx.aaa(new dzx(string));
                break;
            }
            case 3: {
                String string = dzt.aaa(gte2.eip(), gte2.kxp(), gte2.lnz().kfp(), gte2.loa().lnv(), gte2.loa().kgd(), gte2.loa().kge(), gte2.loa().kgf());
                if (string == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handleStatsClanChallengeMessage() : ATTACKER_SIEGE_STONE_DESTROYED : Failed to generate an SQL statement for received update message!!!... Message = " + String.valueOf(gte2));
                    assert (false);
                    return;
                }
                this.aarx.aaa(new dzx(string));
                break;
            }
            case 4: {
                String string = dzt.aaa(gte2.eip(), gte2.kxp(), gte2.lnz().kfp(), gte2.lnz().lnt());
                if (string == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handleStatsClanChallengeMessage() : ATTACKER_REMOVED : Failed to generate an SQL statement for received update message!!!... Message = " + String.valueOf(gte2));
                    assert (false);
                    return;
                }
                this.aarx.aaa(new dzx(string));
                break;
            }
            case 5: {
                String string = dzt.aaa(gte2.eip(), gte2.kxp(), gte2.lnz().kfp(), gte2.lnz().lnt(), gte2.lnz().kfx());
                if (string == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handleStatsClanChallengeMessage() : ATTACKER_WON : Failed to generate an SQL statement for received update message!!!... Message = " + String.valueOf(gte2));
                    assert (false);
                    return;
                }
                this.aarx.aaa(new dzx(string));
                break;
            }
            case 6: {
                Object object;
                Object object2;
                Set set2 = ner.rzl();
                if (gte2.lob() != null && gte2.lob().length > 0) {
                    object2 = gte2.lob();
                    int n = ((bsu[])object2).length;
                    for (int i = 0; i < n; ++i) {
                        bsu bsu2 = object2[i];
                        object = "";
                        Object object3 = "";
                        Object object4 = "";
                        int n2 = -1;
                        bst[] bstArray = bsu2.eyl();
                        for (int j = 0; j < bstArray.length; ++j) {
                            set2.add(bstArray[j].getGUID());
                            object = (String)object + (((String)object).isEmpty() ? "" : ":") + Long.toString(bstArray[j].getGUID().getGUID());
                            object3 = (String)object3 + (((String)object3).isEmpty() ? "" : ":") + bstArray[j].getName();
                            object4 = (String)object4 + (((String)object4).isEmpty() ? "" : ":") + Integer.toString((int)bstArray[j].eyh());
                            if (!bstArray[j].eyi()) continue;
                            n2 = j;
                        }
                        String string = dzt.aaa(gte2.eip(), gte2.kxp(), bsu2.getGUID(), bsu2.getName(), (String)object, (String)object3, (String)object4, n2);
                        if (string == null) {
                            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsClanChallengeMessage() : CHALLENGE_END : Failed to generate an SQL statement for received update message!!!... Message = " + String.valueOf(gte2));
                            assert (false);
                            return;
                        }
                        this.aarx.aaa(new dzx(string));
                    }
                }
                if (gte2.loc() != null && gte2.loc().length > 0) {
                    object2 = "";
                    Object object5 = "";
                    Object object6 = "";
                    int n = -1;
                    object = gte2.loc();
                    for (int i = 0; i < ((bst[])object).length; ++i) {
                        if (set2.contains(object[i].getGUID())) continue;
                        object2 = (String)object2 + (((String)object2).isEmpty() ? "" : ":") + Long.toString(object[i].getGUID().getGUID());
                        object5 = (String)object5 + (((String)object5).isEmpty() ? "" : ":") + ((bst)object[i]).getName();
                        object6 = (String)object6 + (((String)object6).isEmpty() ? "" : ":") + Integer.toString((int)((bst)object[i]).eyh());
                        if (!((bst)object[i]).eyi()) continue;
                        n = i;
                    }
                    if (!(((String)object2).isEmpty() || ((String)object5).isEmpty() || ((String)object6).isEmpty())) {
                        String string = dzt.aaa(gte2.eip(), gte2.kxp(), (String)object2, (String)object5, (String)object6, n);
                        if (string == null) {
                            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsClanChallengeMessage() : CHALLENGE_END : Failed to generate an SQL statement for received update message!!!... Message = " + String.valueOf(gte2));
                            assert (false);
                            return;
                        }
                        this.aarx.aaa(new dzx(string));
                    }
                }
                if ((object2 = dzt.aaa(gte2.eip(), gte2.kxp(), gte2.lny())) == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handleStatsClanChallengeMessage() : CHALLENGE_END : Failed to generate an SQL statement for received update message!!!... Message = " + String.valueOf(gte2));
                    assert (false);
                    return;
                }
                this.aarx.aaa(new dzx((String)object2));
                break;
            }
        }
    }

    private void aaa(fgk fgk2) {
        SFStatsDBWConquestHistory sFStatsDBWConquestHistory = null;
        if (fgk2.bod() != null) {
            sFStatsDBWConquestHistory = new SFStatsDBWConquestHistory(SFStatsDBWConquestHistory$ConquestHistoryType.City, fgk2.bod(), fgk2.dxa());
        } else if (fgk2.auz() != null) {
            sFStatsDBWConquestHistory = new SFStatsDBWConquestHistory(SFStatsDBWConquestHistory$ConquestHistoryType.Clan, fgk2.auz(), fgk2.awc());
        } else {
            nhv.aav(5, this.getClass().getSimpleName(), "handleConquestLogHistoryMessage() : No City OR Clan GUID contained in message, no query sent to database!");
            return;
        }
        sFStatsDBWConquestHistory.aaa(this);
        this.aarx.aaa(sFStatsDBWConquestHistory);
    }

    @Override
    public void aab(dzw dzw2) {
        nhv.aav(5, this.getClass().getSimpleName(), "workFailed() : Database worker failed to complete its work!!!... Worker = " + String.valueOf(dzw2));
        assert (false);
    }

    @Override
    public void aac(dzw dzw2) {
        if (dzw2 instanceof SFStatsDBWConquestHistory) {
            this.aaa((SFStatsDBWConquestHistory)dzw2);
        }
    }
}

