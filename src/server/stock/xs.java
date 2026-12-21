// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class xs
extends ezg {
    private boolean Xg = false;

    public boolean pU() {
        return this.Xg;
    }

    public void ao(boolean bl2) {
        this.Xg = bl2;
    }

    public boolean equals(Object object) {
        xs xs2;
        return object instanceof xs && this.dzL == (xs2 = (xs)object).acb() && this.Xg == xs2.pU();
    }

    @Override
    public boolean a(bga bga2) {
        if (this.dzL) {
            return this.Xg != bga2.pU();
        }
        return this.Xg == bga2.pU();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFJumpSkillRequirement: ");
        stringBuilder.append(super.toString());
        stringBuilder.append(" JumpSkillTriggered=");
        stringBuilder.append(this.Xg);
        return stringBuilder.toString();
    }

    @Override
    protected void a(ezg ezg2) {
        super.a(ezg2);
        xs xs2 = (xs)ezg2;
        xs2.ao(this.Xg);
    }
}

