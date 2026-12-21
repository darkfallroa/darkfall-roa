// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.util.SFGUID;

class dfh {
    private final Set voe;
    final SFGUID vof;
    public int ResourceType = -1;
    public int vog = 0;
    public int voh = 0;
    public double voi = 0.0;
    public double voj = 3600.0;
    final /* synthetic */ dfg vok;

    public dfh(dfg dfg2, SFGUID sFGUID) {
        this.vok = dfg2;
        this.vof = sFGUID;
        this.voe = ner.rzl();
        this.iid();
    }

    public void bab(SFGUID sFGUID) {
        this.voe.add(sFGUID);
        if (this.vog <= 0) {
            this.iie();
        }
        this.bad(sFGUID);
    }

    public void bac(SFGUID sFGUID) {
        this.voe.remove(sFGUID);
    }

    public void iic() {
        for (SFGUID sFGUID : this.voe) {
            this.bad(sFGUID);
        }
    }

    public void bad(SFGUID sFGUID) {
        gog gog2 = (gog)dfg.aaa(this.vok).aap(6169, this.vok.getGUID(), sFGUID);
        gog2.ajmq = this.vog;
        gog2.ajmr = this.voh;
        dfg.aab(this.vok).abd(gog2);
    }

    public void iid() {
        boolean bl = niu.six().agu(0.1f);
        this.voj = bl ? 2700.0 : 60.0 * (double)niu.six().ajx(60, 90);
    }

    private void iie() {
        if (this.voi + this.voj < dfg.aac((dfg)this.vok).fcs().TotalTime) {
            this.voi = dfg.aad((dfg)this.vok).fcs().TotalTime;
            this.voh = this.vog = this.vok.acf(this.vof, this.ResourceType);
            this.iid();
            this.iic();
        }
    }
}

