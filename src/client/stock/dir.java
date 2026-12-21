// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

class dir {
    public int SkillType = 0;
    public int SpecialEffectType = 0;
    public SFGUID hjp = null;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSessionSpecialEffect: Skil='");
        stringBuilder.append(SFGamelogicInfo.sbz().dww(this.SkillType));
        stringBuilder.append("' SpecialEffect='");
        stringBuilder.append(SFSpecialEffectConstants.cch(this.SpecialEffectType));
        stringBuilder.append("' SpecialEffectGUID=");
        stringBuilder.append(this.hjp);
        return stringBuilder.toString();
    }
}

