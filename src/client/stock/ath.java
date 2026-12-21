// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ath
extends atj {
    public int gof = -1;
    public int goh = -1;
    public String amo;
    public int goi = 0;

    public ath() {
        super(44);
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        ath ath2 = (ath)asq2;
        ath2.gof = this.gof;
        ath2.goh = this.goh;
        ath2.amo = this.amo;
        ath2.goi = this.goi;
    }

    @Override
    public String toString() {
        return "SFDuelTeamPropertyUpdate{teamId=" + this.gof + ", leaderId=" + this.goh + ", name='" + this.amo + "', score=" + this.goi + "}";
    }
}

