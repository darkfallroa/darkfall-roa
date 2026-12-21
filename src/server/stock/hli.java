// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hli
extends fua {
    public int EffectType = 0;

    @Override
    public boolean kP(int n2) {
        if (!nc.aZ(n2)) {
            return false;
        }
        return hsj.bvG().isDescendant(n2, this.EffectType);
    }

    public String getEffectName() {
        return hsj.bvG().getName(this.EffectType);
    }

    @Override
    public String getPropertyName() {
        return this.getEffectName();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFRuleForEffect: EffectType='");
        stringBuilder.append(this.getEffectName());
        stringBuilder.append("' ");
        stringBuilder.append(super.toString());
        return stringBuilder.toString();
    }
}

