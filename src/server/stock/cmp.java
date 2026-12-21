// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$CheckTypes;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class cmp {
    public final int SkillType;
    public final lfn[] dMO;

    public cmp(int n2, lfn[] lfnArray) {
        assert (n2 > 0);
        assert (lfnArray != null);
        assert (lfnArray.length > 0);
        this.SkillType = n2;
        this.dMO = lfnArray;
    }

    public cmp ahg() {
        lfn[] lfnArray = new lfn[this.dMO.length];
        int n2 = lfnArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            lfnArray[i2] = this.dMO[i2].ckX();
        }
        return new cmp(this.SkillType, lfnArray);
    }

    public void ahh() {
        int n2 = this.dMO.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!SFConstraintConstants$ConstraintTypes.isPreventPerformingStateCheck(this.dMO[i2].ckS())) continue;
            this.dMO[i2].a(SFConstraintConstants$CheckTypes.CHECK_INITIAL);
        }
    }

    public String getSkillName() {
        return hsj.bvK().getName(this.SkillType);
    }
}

