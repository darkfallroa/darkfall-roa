// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jtk {
    public final int ResourceType;
    public final float jQn;
    public final int EffectType;
    public final int SpecialEffectType;

    public jtk(int n2, float f2, int n3, int n4) {
        this.ResourceType = n2;
        this.jQn = f2;
        this.EffectType = n3;
        this.SpecialEffectType = n4;
    }

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFHostileLiquidInfo: ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' DamageMagnitude=");
        stringBuilder.append(this.jQn);
        stringBuilder.append(" EffectType='");
        stringBuilder.append(hsj.bvG().getName(this.EffectType));
        stringBuilder.append("' SpecialEffectType='");
        stringBuilder.append(lut.N(this.SpecialEffectType));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

