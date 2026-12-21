// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.clan;

import java.util.Map;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestAttacker;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestBindStoneDamager;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestChallenge;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBWConquestAttackers;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBWConquestChallenges$Job;

public class SFStatsDBWConquestChallenges
extends dzw
implements dzz {
    private Map aati = null;

    public SFStatsDBOConquestChallenge[] kgw() {
        return this.aati.values().toArray(new SFStatsDBOConquestChallenge[this.aati.size()]);
    }

    public SFStatsDBWConquestChallenges(String string) {
        this.atd(string);
        this.aati = ner.bpa(false);
        this.aaa(SFStatsDBWConquestChallenges$Job.values());
    }

    @Override
    public boolean kgs() {
        if (this.khg() == null || this.khg().isEmpty() || !this.Initialized) {
            return false;
        }
        return this.khi();
    }

    @Override
    public void aaa(noo noo2, int n) {
        if (noo2.sql() == null || noo2.sqk() == null || noo2.sql().length == 0 || noo2.sqk().length == 0) {
            this.khl();
            return;
        }
        switch (((SFStatsDBWConquestChallenges$Job)this.khh()).ordinal()) {
            case 0: {
                for (int i = 0; i < noo2.sql().length; ++i) {
                    SFStatsDBOConquestChallenge sFStatsDBOConquestChallenge = SFStatsDBOConquestChallenge.aad(noo2.sql()[i].sqn(), noo2.sqk());
                    if (sFStatsDBOConquestChallenge == null) continue;
                    this.aati.put(sFStatsDBOConquestChallenge.kfo(), sFStatsDBOConquestChallenge);
                }
                break;
            }
            default: {
                this.khl();
                return;
            }
        }
        this.khj();
    }

    @Override
    public boolean aaa(Enum enum_) {
        if (enum_ == null) {
            return false;
        }
        switch (((SFStatsDBWConquestChallenges$Job)enum_).ordinal()) {
            case 0: {
                this.aae(this.khg(), 0, "Darkfall_Read");
                return true;
            }
            case 1: {
                this.aad(new SFStatsDBWConquestAttackers(dzt.aaa(this.kgw())));
                return this.khm();
            }
            case 2: {
                this.aad(new dzv(dzt.aab(this.kgw())));
                return this.khm();
            }
        }
        return false;
    }

    @Override
    public void aac(dzw dzw2) {
        if (dzw2 == null) {
            this.khl();
            return;
        }
        switch (((SFStatsDBWConquestChallenges$Job)this.khh()).ordinal()) {
            case 1: {
                SFStatsDBOConquestAttacker[] sFStatsDBOConquestAttackerArray;
                if (!(dzw2 instanceof SFStatsDBWConquestAttackers)) {
                    this.khl();
                    return;
                }
                for (SFStatsDBOConquestAttacker sFStatsDBOConquestAttacker : sFStatsDBOConquestAttackerArray = ((SFStatsDBWConquestAttackers)dzw2).kgt()) {
                    if (!this.aati.containsKey(sFStatsDBOConquestAttacker.kfo())) continue;
                    ((SFStatsDBOConquestChallenge)this.aati.get(sFStatsDBOConquestAttacker.kfo())).aaa(sFStatsDBOConquestAttacker);
                }
                break;
            }
            case 2: {
                SFStatsDBOConquestBindStoneDamager[] sFStatsDBOConquestBindStoneDamagerArray;
                if (!(dzw2 instanceof dzv)) {
                    this.khl();
                    return;
                }
                for (SFStatsDBOConquestBindStoneDamager sFStatsDBOConquestBindStoneDamager : sFStatsDBOConquestBindStoneDamagerArray = ((dzv)dzw2).kgv()) {
                    if (!this.aati.containsKey(sFStatsDBOConquestBindStoneDamager.kfo())) continue;
                    ((SFStatsDBOConquestChallenge)this.aati.get(sFStatsDBOConquestBindStoneDamager.kfo())).aaa(sFStatsDBOConquestBindStoneDamager);
                }
                break;
            }
        }
        this.khj();
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " :: Database worker to retrieve a collection of conquest challenges... Current Job = " + String.valueOf(this.khh()) + "... SQL = " + this.khg();
    }
}

