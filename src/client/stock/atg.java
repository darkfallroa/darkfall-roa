// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class atg
extends atj {
    public int goe = 0;
    public int ggx = 0;
    public String edl;
    public String edm;
    public int gof;
    public int gog;

    public atg() {
        super(43);
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        atg atg2 = (atg)asq2;
        atg2.goe = this.goe;
        atg2.ggx = this.ggx;
        atg2.edl = this.edl;
        atg2.edm = this.edm;
        atg2.gof = this.gof;
        atg2.gog = this.gog;
    }

    @Override
    public String toString() {
        return "SFDuelMemberPropertyUpdate{memberId=" + this.goe + ", resourceType=" + this.ggx + ", firstName='" + this.edl + "', lastName='" + this.edm + "', teamId=" + this.gof + ", status=" + this.gog + "}";
    }
}

