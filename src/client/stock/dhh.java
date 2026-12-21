// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;

public class dhh {
    public final int wrd;
    public final String wre;
    public final float wrf;

    public dhh(SFSkillConstants sFSkillConstants, int n, String string, float f) {
        this.wrd = n;
        this.wre = string;
        this.wrf = f;
    }

    public String toString() {
        return "SFGlobalConstant: Type=" + this.wrd + " Name='" + this.wre + " Value=" + this.wrf;
    }
}

