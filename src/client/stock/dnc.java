// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class dnc {
    public int SkillType = 0;
    public boolean xqd = false;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillCheckInfo: SkillType='");
        stringBuilder.append(SFGamelogicInfo.sbz().dww(this.SkillType));
        stringBuilder.append("' SkillAlwaysFails=");
        stringBuilder.append(this.xqd);
        return stringBuilder.toString();
    }
}

