// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class atb
extends atj {
    public int SkillType = 0;
    public double gnu = 0.0;
    public double dhw = 0.0;

    public atb(int n) {
        super(n);
    }

    private atb() {
        super(0);
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        atb atb2 = (atb)asq2;
        atb2.SkillType = this.SkillType;
        atb2.gnu = this.gnu;
        atb2.dhw = this.dhw;
    }
}

