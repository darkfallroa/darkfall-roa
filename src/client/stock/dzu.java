// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestAttackerSiegeStone;

public class dzu
extends dzw {
    private Set luu = null;

    public SFStatsDBOConquestAttackerSiegeStone[] kgr() {
        return this.luu.toArray(new SFStatsDBOConquestAttackerSiegeStone[this.luu.size()]);
    }

    public dzu(String string) {
        this.atd(string);
        this.luu = ner.rzn();
    }

    @Override
    public boolean kgs() {
        if (this.khg() == null || this.khg().isEmpty() || !this.Initialized) {
            return false;
        }
        this.aae(this.khg(), 0, "Darkfall_Read");
        return true;
    }

    @Override
    protected void aaa(noo noo2, int n) {
        if (noo2.sql() == null || noo2.sqk() == null || noo2.sqk().length == 0) {
            this.khl();
            return;
        }
        for (int i = 0; i < noo2.sql().length; ++i) {
            SFStatsDBOConquestAttackerSiegeStone sFStatsDBOConquestAttackerSiegeStone = SFStatsDBOConquestAttackerSiegeStone.aab(noo2.sql()[i].sqn(), noo2.sqk());
            if (sFStatsDBOConquestAttackerSiegeStone == null) continue;
            this.luu.add(sFStatsDBOConquestAttackerSiegeStone);
        }
        this.khk();
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " :: Database worker to retrieve a collection of conquest attackers' siege-stones... SQL = " + this.khg();
    }
}

