// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.clan;

import java.util.Map;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestAttacker;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestAttackerSiegeStone;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBWConquestAttackers$Job;

public class SFStatsDBWConquestAttackers
extends dzw
implements dzz {
    private Map luc = null;

    public SFStatsDBOConquestAttacker[] kgt() {
        return this.luc.values().toArray(new SFStatsDBOConquestAttacker[this.luc.size()]);
    }

    public SFStatsDBWConquestAttackers(String string) {
        this.atd(string);
        this.luc = ner.bpa(false);
        this.aaa(SFStatsDBWConquestAttackers$Job.values());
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
        switch (((SFStatsDBWConquestAttackers$Job)this.khh()).ordinal()) {
            case 0: {
                for (int i = 0; i < noo2.sql().length; ++i) {
                    SFStatsDBOConquestAttacker sFStatsDBOConquestAttacker = SFStatsDBOConquestAttacker.aaa(noo2.sql()[i].sqn(), noo2.sqk());
                    if (sFStatsDBOConquestAttacker == null) continue;
                    this.luc.put(sFStatsDBOConquestAttacker.kfn(), sFStatsDBOConquestAttacker);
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
        switch (((SFStatsDBWConquestAttackers$Job)enum_).ordinal()) {
            case 0: {
                this.aae(this.khg(), 0, "Darkfall_Read");
                return true;
            }
            case 1: {
                this.aad(new dzu(dzt.aaa(this.kgt())));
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
        switch (((SFStatsDBWConquestAttackers$Job)this.khh()).ordinal()) {
            case 1: {
                SFStatsDBOConquestAttackerSiegeStone[] sFStatsDBOConquestAttackerSiegeStoneArray;
                if (!(dzw2 instanceof dzu)) {
                    this.khl();
                    return;
                }
                for (SFStatsDBOConquestAttackerSiegeStone sFStatsDBOConquestAttackerSiegeStone : sFStatsDBOConquestAttackerSiegeStoneArray = ((dzu)dzw2).kgr()) {
                    if (!this.luc.containsKey(sFStatsDBOConquestAttackerSiegeStone.kfn())) continue;
                    ((SFStatsDBOConquestAttacker)this.luc.get(sFStatsDBOConquestAttackerSiegeStone.kfn())).aaa(sFStatsDBOConquestAttackerSiegeStone);
                }
                break;
            }
        }
        this.khj();
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " :: Database worker to retrieve a collection of conquest attackers... Current Job = " + String.valueOf(this.khh()) + "... SQL = " + this.khg();
    }
}

