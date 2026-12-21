// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestBindStoneDamager;

public class dzv
extends dzw {
    private Set aath = null;

    public SFStatsDBOConquestBindStoneDamager[] kgv() {
        return this.aath.toArray(new SFStatsDBOConquestBindStoneDamager[this.aath.size()]);
    }

    public dzv(String string) {
        this.atd(string);
        this.aath = ner.rzn();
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
            SFStatsDBOConquestBindStoneDamager sFStatsDBOConquestBindStoneDamager = SFStatsDBOConquestBindStoneDamager.aac(noo2.sql()[i].sqn(), noo2.sqk());
            if (sFStatsDBOConquestBindStoneDamager == null) continue;
            this.aath.add(sFStatsDBOConquestBindStoneDamager);
        }
        this.khk();
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " :: Database worker to retrieve a collection of conquest challenge bind-stone damagers... SQL = " + this.khg();
    }
}

