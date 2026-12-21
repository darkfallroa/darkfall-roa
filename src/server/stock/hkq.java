// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;

public class hkq
extends hoz {
    public final SFSkillConstants$BlockingGroupTypes emb;
    public final boolean inN;
    private static dux Xl = hsj.bvK();

    public hkq(int n2, double d2, double d3, SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes) {
        super(n2, d2, d3);
        this.emb = sFSkillConstants$BlockingGroupTypes;
        this.inN = false;
    }

    public hkq(int n2, double d2, double d3, SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes, boolean bl2) {
        super(n2, d2, d3);
        this.emb = sFSkillConstants$BlockingGroupTypes;
        this.inN = bl2;
    }

    @Override
    public boolean kU(int n2) {
        dbd dbd2 = lji.b(this.emb);
        if (dbd2 == null) {
            dkh.c(5, "SFBlockingItemTimedGroup", "isBlockingSkill() Could not find skillblockinggroup " + (Object)((Object)this.emb));
            return true;
        }
        int[] nArray = dbd2.aCq;
        int n3 = nArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (nArray[i2] == this.SkillType || !Xl.isDescendant(n2, nArray[i2])) continue;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" BlockingGroupType='");
        stringBuilder.append((Object)this.emb);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

