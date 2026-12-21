// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFGamelogicInfo;

public class dnf {
    public final int xrb;
    public final SFSkillExtension$ExtensionType xrc;

    public dnf(int n, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        this.xrb = n;
        this.xrc = sFSkillExtension$ExtensionType;
    }

    public String getSkillName() {
        return SFGamelogicInfo.sbz().dww(this.xrb);
    }

    public String toString() {
        assert (this.xrb > 0);
        assert (this.xrc != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillExtensionData: SkillType='");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("' ExtensionType=");
        stringBuilder.append((Object)this.xrc);
        return stringBuilder.toString();
    }
}

