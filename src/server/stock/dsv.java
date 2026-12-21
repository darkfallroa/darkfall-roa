// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dsv
extends euq {
    private boolean eDa = true;
    private float eCU = 0.0f;

    public boolean auo() {
        return this.eDa;
    }

    public void fH(boolean bl2) {
        this.eDa = bl2;
    }

    public float aue() {
        return this.eCU;
    }

    public void fd(float f2) {
        this.eCU = f2;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" Skill='");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("' MinimumSkillLevelModifier=");
        stringBuilder.append(this.eDa);
        stringBuilder.append(" ModifierValue=");
        stringBuilder.append(this.eCU);
        return stringBuilder.toString();
    }

    @Override
    protected void a(igd igd2) {
        super.a(igd2);
        dsv dsv2 = (dsv)igd2;
        dsv2.fH(this.eDa);
        dsv2.fd(this.eCU);
    }
}

