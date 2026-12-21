// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;
import spenefett.util.SFGUID;

class ccm {
    public SFSkillConstants$ProgressTypes ogl = null;
    public SFGUID eer = null;
    public boolean ogm = false;
    public double gnu = 0.0;
    public double ogn = 0.0;
    public double ogo = 0.0;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ProgressbarInfo: Type='");
        stringBuilder.append((Object)this.ogl);
        stringBuilder.append("' ObjectGUID=");
        stringBuilder.append(this.eer);
        stringBuilder.append(" TimeEnd=");
        stringBuilder.append(this.ogo);
        return stringBuilder.toString();
    }
}

