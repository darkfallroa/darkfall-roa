// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;

public class dbd {
    public final SFSkillConstants$BlockingGroupTypes emb;
    public final int[] aCq;
    private static dux Xl = hsj.bvK();

    public dbd(SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes, int[] nArray) {
        this.emb = sFSkillConstants$BlockingGroupTypes;
        this.aCq = nArray;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillBlockingGroup: BlockingGroup='");
        stringBuilder.append((Object)this.emb);
        stringBuilder.append("' Skills=[");
        int n2 = this.aCq.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append("'");
            stringBuilder.append(Xl.getName(this.aCq[i2]));
            stringBuilder.append("'");
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

