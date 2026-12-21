// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFGUID;

class cuf {
    public final SFSkillExtension$ExtensionType rlk;
    public SFGUID rll = null;
    public List rlm = null;
    public List rln = null;
    public List rlo = null;
    public int rlp = 0;

    public cuf(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        this.rlk = sFSkillExtension$ExtensionType;
    }

    public boolean hee() {
        if (this.rll != null) {
            return false;
        }
        if (this.rlm != null) {
            return false;
        }
        if (this.rln != null) {
            return false;
        }
        if (this.rlo != null) {
            return false;
        }
        return this.rlp <= 0;
    }
}

