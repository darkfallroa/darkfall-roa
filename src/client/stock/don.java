// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class don
extends dol {
    private int SkillType = 0;

    public int aod() {
        return this.SkillType;
    }

    public void aep(int n) {
        this.SkillType = n;
    }

    @Override
    public dol jcd() {
        don don2 = new don();
        don2.anc(this.ubr);
        don2.aep(this.SkillType);
        return don2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFXPHeirSkill: InheritancePortion=");
        stringBuilder.append(this.ubr);
        stringBuilder.append(" SkillType='");
        stringBuilder.append(SFGamelogicInfo.sbz().dww(this.SkillType));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

