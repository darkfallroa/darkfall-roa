// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$CheckTypes;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.util.SFGamelogicInfo;

public class dmk {
    public final int xof;
    public final axn[] xog;

    public dmk(int n, axn[] axnArray) {
        assert (n > 0);
        assert (axnArray != null);
        assert (axnArray.length > 0);
        this.xof = n;
        this.xog = axnArray;
    }

    public dmk izd() {
        axn[] axnArray = new axn[this.xog.length];
        int n = axnArray.length;
        for (int i = 0; i < n; ++i) {
            axnArray[i] = this.xog[i].cep();
        }
        return new dmk(this.xof, axnArray);
    }

    public void ize() {
        int n = this.xog.length;
        for (int i = 0; i < n; ++i) {
            if (!SFConstraintConstants$ConstraintTypes.isPreventPerformingStateCheck(this.xog[i].cej())) continue;
            this.xog[i].aaa(SFConstraintConstants$CheckTypes.CHECK_INITIAL);
        }
    }

    public String getSkillName() {
        return SFGamelogicInfo.sbz().dww(this.xof);
    }
}

