// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class aew
extends all {
    public int SkillType = 0;
    public double anS = 0.0;
    public double mM = 0.0;

    public aew(int n2) {
        super(n2);
    }

    private aew() {
        super(0);
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        aew aew2 = (aew)enm2;
        aew2.SkillType = this.SkillType;
        aew2.anS = this.anS;
        aew2.mM = this.mM;
    }
}

