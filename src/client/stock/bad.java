// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bad
extends bae {
    private boolean hkh = true;
    private float hix = 0.0f;

    public boolean cjq() {
        return this.hkh;
    }

    public void afn(boolean bl) {
        this.hkh = bl;
    }

    public float cih() {
        return this.hix;
    }

    public void ack(float f) {
        this.hix = f;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" Skill='");
        stringBuilder.append(this.cjs());
        stringBuilder.append("' MinimumSkillLevelModifier=");
        stringBuilder.append(this.hkh);
        stringBuilder.append(" ModifierValue=");
        stringBuilder.append(this.hix);
        return stringBuilder.toString();
    }

    @Override
    protected void aag(baa baa2) {
        super.aag(baa2);
        bad bad2 = (bad)baa2;
        bad2.afn(this.hkh);
        bad2.ack(this.hix);
    }
}

