// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import java.util.Map;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.gamelogic.framework.stats.quests.SFStatsDBOQuests;
import spenefett.gamelogic.framework.stats.quests.SFStatsDBOQuests$PlayerHighscoreQuestResultsTable;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.stats.StatsQuestMessageTypes;

public class eac
extends cgf
implements dzz {
    public static final int aaue = 0;
    public static final int aauf = 1;
    public static final int aaug = 2;
    public static final int aauh = 3;
    public static final int aaui = 4;
    private static final int aauj = 0;
    private dzo aarx = null;
    private Map aauk = ner.rzk();

    public eac(dzo dzo2) {
        this.aarx = dzo2;
    }

    public boolean aao(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 3593: {
                return true;
            }
        }
        return false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 3593: {
                switch (StatsQuestMessageTypes.values()[((gtu)sFMessageBase).log()]) {
                    case StoreActiveQuest: {
                        this.aaa((gtu)sFMessageBase);
                        break;
                    }
                    case SetActiveCurrentSubQuest: {
                        this.aab((gtu)sFMessageBase);
                        break;
                    }
                    case UpdateQuestState: {
                        this.aac((gtu)sFMessageBase);
                    }
                }
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getSimpleName(), "receiveMessage() : Unhandled Message Received!!!... Message = " + String.valueOf(sFMessageBase));
                super.receiveMessage(sFMessageBase);
                assert (false);
                return;
            }
        }
    }

    private void aaa(gtu gtu2, boolean bl) {
        if (gtu2.loh()) {
            gtv gtv2 = (gtv)this.MessageDelegator.aap(3594, this.GUID, gtu2.aej());
            gtv2.ayx(bl);
            this.MessageDelegator.abd(gtv2);
        }
    }

    private void aaa(gtu gtu2) {
        String string = SFStatsDBOQuests.aaa(gtu2.bnx(), gtu2.bwp(), 0, gtu2.loi(), gtu2.loj());
        if (string == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "storeActiveQuest() : Failed to generate an SQL statement to set the active state of a player's quest!!!... Message = " + String.valueOf(gtu2));
            assert (false);
            return;
        }
        dzx dzx2 = new dzx(string);
        dzx2.aaa(this);
        this.aauk.put(dzx2, gtu2);
        this.aarx.aaa(dzx2);
    }

    private void aab(gtu gtu2) {
        String string = SFStatsDBOQuests.aan(gtu2.bnx(), gtu2.bwp(), gtu2.loe());
        if (string == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "setActiveCurrentSubQuest() : Failed to generate an SQL statement to set the current sub-quest inde of an active quest!!!... Message = " + String.valueOf(gtu2));
            assert (false);
            return;
        }
        dzx dzx2 = new dzx(string);
        dzx2.aaa(this);
        this.aauk.put(dzx2, gtu2);
        this.aarx.aaa(dzx2);
    }

    private void aac(gtu gtu2) {
        switch (gtu2.lod()) {
            case 0: {
                String string = SFStatsDBOQuests.aaa(gtu2.bnx(), gtu2.bwp(), gtu2.loe(), gtu2.loi(), gtu2.loj());
                if (string == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "updateQuestState() : Failed to generate an SQL statement to set the active state of a player's quest!!!... Message = " + String.valueOf(gtu2));
                    assert (false);
                    return;
                }
                dzx dzx2 = new dzx(string);
                dzx2.aaa(this);
                this.aauk.put(dzx2, gtu2);
                this.aarx.aaa(dzx2);
                break;
            }
            case 1: 
            case 2: 
            case 3: {
                String string = SFStatsDBOQuests.afo(gtu2.bnx(), gtu2.bwp());
                if (string == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "updateQuestState() : Failed to generate an SQL statement to set the scheduled for removal state of a player's quest!!!... Message = " + String.valueOf(gtu2));
                    assert (false);
                    return;
                }
                dzx dzx3 = new dzx(string);
                dzx3.aaa(this);
                this.aauk.put(dzx3, gtu2);
                this.aarx.aaa(dzx3);
                if (gtu2.getScore() != -1) {
                    string = SFStatsDBOQuests.afq(gtu2.bnx(), gtu2.bwp());
                    if (string == null) {
                        nhv.aav(5, this.getClass().getSimpleName(), "updateQuestState() : Failed to generate an SQL statement to retrieve a player's high-score for a quest!!!... Message = " + String.valueOf(gtu2));
                        assert (false);
                        return;
                    }
                    dzy dzy2 = new dzy(string);
                    dzy2.aaa(this);
                    this.aauk.put(dzy2, gtu2);
                    this.aarx.aaa(dzy2);
                    break;
                }
                string = SFStatsDBOQuests.aab(gtu2.bnx(), gtu2.bwp(), gtu2.lof(), gtu2.lod(), new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()));
                if (string == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "updateQuestState() : Failed to generate an SQL statement to insert a player's result for a quest!!!... Message = " + String.valueOf(gtu2));
                    assert (false);
                    return;
                }
                dzx dzx4 = new dzx(string);
                dzx4.aaa(this);
                this.aauk.put(dzx4, gtu2);
                this.aarx.aaa(dzx4);
                break;
            }
            case 4: {
                String string = SFStatsDBOQuests.afp(gtu2.bnx(), gtu2.bwp());
                if (string == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "updateQuestState() : Failed to generate an SQL statement to delete a player's active quest!!!... Message = " + String.valueOf(gtu2));
                    assert (false);
                    return;
                }
                dzx dzx5 = new dzx(string);
                dzx5.aaa(this);
                this.aauk.put(dzx5, gtu2);
                this.aarx.aaa(dzx5);
                break;
            }
        }
    }

    @Override
    public void aab(dzw dzw2) {
        nhv.aav(5, this.getClass().getSimpleName(), "workFailed() : Database worker failed to complete its work!!!... Worker = " + String.valueOf(dzw2));
        assert (false);
        gtu gtu2 = (gtu)this.aauk.remove(dzw2);
        if (gtu2 == null) {
            return;
        }
        if (dzw2 instanceof dzx && StatsQuestMessageTypes.values()[gtu2.log()] == StatsQuestMessageTypes.UpdateQuestState) {
            this.aaa(gtu2, false);
        }
    }

    @Override
    public void aac(dzw dzw2) {
        gtu gtu2 = (gtu)this.aauk.remove(dzw2);
        if (gtu2 == null) {
            return;
        }
        if (dzw2 instanceof dzx) {
            if (StatsQuestMessageTypes.values()[gtu2.log()] == StatsQuestMessageTypes.UpdateQuestState) {
                this.aaa(gtu2, true);
            }
        } else if (dzw2 instanceof dzy) {
            noo noo2 = ((dzy)dzw2).kho();
            if (noo2.sql().length == 0) {
                String string = SFStatsDBOQuests.aaa(gtu2.bnx(), gtu2.bwp(), gtu2.lod(), gtu2.getScore(), new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()));
                if (string == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "workComplete() : Failed to generate an SQL statement to insert a new player quest high-score!!!... Message = " + String.valueOf(gtu2));
                    assert (false);
                    return;
                }
                this.aarx.aaa(new dzx(string));
            } else {
                String string;
                int n = 0;
                int n2 = 0;
                int n3 = 0;
                noh[] nohArray = noo2.sqk();
                noj[] nojArray = noo2.sql()[0].sqn();
                for (int i = 0; i < nohArray.length; ++i) {
                    if (nohArray[i].getName().compareToIgnoreCase(SFStatsDBOQuests$PlayerHighscoreQuestResultsTable.BestScore.name()) == 0) {
                        n = SFStatsDatabaseObject.aad(nojArray[i]);
                        continue;
                    }
                    if (nohArray[i].getName().compareToIgnoreCase(SFStatsDBOQuests$PlayerHighscoreQuestResultsTable.TotalScore.name()) == 0) {
                        n2 = SFStatsDatabaseObject.aad(nojArray[i]);
                        continue;
                    }
                    if (nohArray[i].getName().compareToIgnoreCase(SFStatsDBOQuests$PlayerHighscoreQuestResultsTable.Counter.name()) != 0) continue;
                    n3 = SFStatsDatabaseObject.aad(nojArray[i]);
                }
                n2 += gtu2.getScore();
                if (gtu2.getScore() > n) {
                    n = gtu2.getScore();
                }
                if ((string = SFStatsDBOQuests.aaa(gtu2.bnx(), gtu2.bwp(), n, n2, ++n3, new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()))) == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "workComplete() : Failed to generate an SQL statement to update a player's quest high-score!!!... Message = " + String.valueOf(gtu2));
                    assert (false);
                    return;
                }
                this.aarx.aaa(new dzx(string));
            }
        } else {
            nhv.aav(5, this.getClass().getSimpleName(), "workComplete() : Unrecognised database worker class reported work completion!!!... Worker = " + String.valueOf(dzw2));
            assert (false);
        }
    }
}

