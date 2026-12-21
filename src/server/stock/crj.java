// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;
import spenefett.util.SFGUID;

public class crj {
    public SFSkillConstants$ProgressTypes dWn = null;
    public SFGUID bT = null;
    public double anS = 0.0;
    public double btc = 0.0;
    public double btd = 0.0;
    public boolean dWo = false;
    public boolean dWp = false;

    public boolean equals(Object object) {
        if (object instanceof crj) {
            crj crj2 = (crj)object;
            if (crj2.dWn == this.dWn && crj2.bT.equals(this.bT)) {
                return true;
            }
        }
        return false;
    }

    public crj aiU() {
        crj crj2 = new crj();
        crj2.dWn = this.dWn;
        crj2.bT = this.bT;
        crj2.anS = this.anS;
        crj2.btc = this.btc;
        crj2.btd = this.btd;
        crj2.dWp = this.dWp;
        return crj2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFProgressbarInfo: Type='");
        stringBuilder.append((Object)this.dWn);
        stringBuilder.append("' ObjectGUID=");
        stringBuilder.append(this.bT);
        stringBuilder.append(" TimeEnd=");
        stringBuilder.append(this.btd);
        return stringBuilder.toString();
    }
}

