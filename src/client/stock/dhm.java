// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;

public class dhm {
    public final int wwt;
    public final String wwu;

    public dhm(SFSkillFunctionConstants sFSkillFunctionConstants, int n, String string) {
        this.wwt = n;
        this.wwu = string;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SkillFunction: Name='");
        stringBuilder.append(this.wwu);
        stringBuilder.append("' Type=");
        stringBuilder.append(this.wwt);
        return stringBuilder.toString();
    }
}

