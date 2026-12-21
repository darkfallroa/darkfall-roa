// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class dil
extends dik {
    public final SFSkillConstants$BlockingGroupTypes xaw;
    public final boolean xax;
    private static SFListItemTree kps = SFGamelogicInfo.sbz();

    public dil(int n, double d, double d2, SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes) {
        super(n, d, d2);
        this.xaw = sFSkillConstants$BlockingGroupTypes;
        this.xax = false;
    }

    public dil(int n, double d, double d2, SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes, boolean bl) {
        super(n, d, d2);
        this.xaw = sFSkillConstants$BlockingGroupTypes;
        this.xax = bl;
    }

    @Override
    public boolean bzg(int n) {
        dnb dnb2 = dho.aab(this.xaw);
        if (dnb2 == null) {
            nhv.aav(5, "SFBlockingItemTimedGroup", "isBlockingSkill() Could not find skillblockinggroup " + String.valueOf((Object)this.xaw));
            return true;
        }
        int[] nArray = dnb2.xqc;
        int n2 = nArray.length;
        for (int i = 0; i < n2; ++i) {
            if (nArray[i] == this.xap || !kps.adz(n, nArray[i])) continue;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" BlockingGroupType='");
        stringBuilder.append((Object)this.xaw);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

