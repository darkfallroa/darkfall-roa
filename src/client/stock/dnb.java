// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class dnb {
    public final SFSkillConstants$BlockingGroupTypes xqb;
    public final int[] xqc;
    private static SFListItemTree kps = SFGamelogicInfo.sbz();

    public dnb(SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes, int[] nArray) {
        this.xqb = sFSkillConstants$BlockingGroupTypes;
        this.xqc = nArray;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillBlockingGroup: BlockingGroup='");
        stringBuilder.append((Object)this.xqb);
        stringBuilder.append("' Skills=[");
        int n = this.xqc.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append("'");
            stringBuilder.append(kps.dww(this.xqc[i]));
            stringBuilder.append("'");
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

