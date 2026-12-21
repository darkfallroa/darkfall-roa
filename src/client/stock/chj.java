// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;
import spenefett.util.SFGUID;

public class chj {
    public SFSkillConstants$ProgressTypes ogl = null;
    public SFGUID eer = null;
    public double gnu = 0.0;
    public double ogn = 0.0;
    public double ogo = 0.0;
    public boolean ogm = false;
    public boolean pcp = false;

    public boolean equals(Object object) {
        if (object instanceof chj) {
            chj chj2 = (chj)object;
            if (chj2.ogl == this.ogl && chj2.eer.equals(this.eer)) {
                return true;
            }
        }
        return false;
    }

    public chj fwt() {
        chj chj2 = new chj();
        chj2.ogl = this.ogl;
        chj2.eer = this.eer;
        chj2.gnu = this.gnu;
        chj2.ogn = this.ogn;
        chj2.ogo = this.ogo;
        chj2.pcp = this.pcp;
        return chj2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFProgressbarInfo: Type='");
        stringBuilder.append((Object)this.ogl);
        stringBuilder.append("' ObjectGUID=");
        stringBuilder.append(this.eer);
        stringBuilder.append(" TimeEnd=");
        stringBuilder.append(this.ogo);
        return stringBuilder.toString();
    }
}

