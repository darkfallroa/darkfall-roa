// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

public class jgj {
    public final int SkillType;
    public final SFSkillExtension$ExtensionType fmD;

    public jgj(int n2, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        this.SkillType = n2;
        this.fmD = sFSkillExtension$ExtensionType;
    }

    public String getSkillName() {
        return hsj.bvK().getName(this.SkillType);
    }

    public String toString() {
        assert (this.SkillType > 0);
        assert (this.fmD != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillExtensionData: SkillType='");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("' ExtensionType=");
        stringBuilder.append((Object)this.fmD);
        return stringBuilder.toString();
    }
}

