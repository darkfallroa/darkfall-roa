// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class euq
extends igd {
    private int SkillType = 0;

    public final int gQ() {
        return this.SkillType;
    }

    public final void au(int n2) {
        this.SkillType = n2;
    }

    public final String getSkillName() {
        return hsj.bvK().getName(this.SkillType);
    }

    @Override
    protected void a(igd igd2) {
        super.a(igd2);
        euq euq2 = (euq)igd2;
        euq2.au(this.SkillType);
    }
}

