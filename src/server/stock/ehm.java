// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFGUID;

class ehm {
    public final SFSkillExtension$ExtensionType fmD;
    public SFGUID fmE = null;
    public List fmF = null;
    public List fmG = null;
    public List fmH = null;
    public int fmI = 0;

    public ehm(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        this.fmD = sFSkillExtension$ExtensionType;
    }

    public boolean aCT() {
        if (this.fmE != null) {
            return false;
        }
        if (this.fmF != null) {
            return false;
        }
        if (this.fmG != null) {
            return false;
        }
        if (this.fmH != null) {
            return false;
        }
        return this.fmI <= 0;
    }
}

