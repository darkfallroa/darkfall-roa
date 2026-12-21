// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;
import spenefett.util.SFGamelogicInfo;

public class dng {
    public int SkillType = 0;
    public int hbj = 0;
    public boolean quf = false;

    public boolean afe(int n, int n2) {
        return this.SkillType == n && this.hbj == n2;
    }

    public boolean equals(Object object) {
        if (object instanceof dng) {
            dng dng2 = (dng)object;
            return this.afe(dng2.SkillType, dng2.hbj);
        }
        return false;
    }

    public String toString() {
        assert (this.SkillType >= 0);
        assert (this.hbj > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillFunctionRule: Skill='");
        stringBuilder.append(SFGamelogicInfo.sbz().dww(this.SkillType));
        stringBuilder.append("' SkillFunction='");
        stringBuilder.append(SFSkillFunctionConstants.anp(this.hbj));
        stringBuilder.append("' ShowDebug=");
        stringBuilder.append(this.quf);
        return stringBuilder.toString();
    }
}

