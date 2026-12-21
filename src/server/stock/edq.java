// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;
import spenefett.util.SFGUID;

class edq {
    public SFSkillConstants$ProgressTypes dWn = null;
    public SFGUID bT = null;
    public boolean dWo = false;
    public double anS = 0.0;
    public double btc = 0.0;
    public double btd = 0.0;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ProgressbarInfo: Type='");
        stringBuilder.append((Object)this.dWn);
        stringBuilder.append("' ObjectGUID=");
        stringBuilder.append(this.bT);
        stringBuilder.append(" TimeEnd=");
        stringBuilder.append(this.btd);
        return stringBuilder.toString();
    }
}

