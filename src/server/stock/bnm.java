// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class bnm {
    public int SkillType = 0;
    public int SpecialEffectType = 0;
    public SFGUID kl = null;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSessionSpecialEffect: Skil='");
        stringBuilder.append(hsj.bvK().getName(this.SkillType));
        stringBuilder.append("' SpecialEffect='");
        stringBuilder.append(lut.N(this.SpecialEffectType));
        stringBuilder.append("' SpecialEffectGUID=");
        stringBuilder.append(this.kl);
        return stringBuilder.toString();
    }
}

