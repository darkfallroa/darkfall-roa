// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class div
extends bty {
    private int egi = -1;
    private int SkillType = -1;

    public div() {
        this.kXG = SFConstraintConstants$ConstraintTypes.SKILL_FUNCTION_CHECK_EVENT_CONSTRAINT;
    }

    public int aqh() {
        return this.egi;
    }

    public void nY(int n2) {
        this.egi = n2;
    }

    public String aqi() {
        return dzg.nv(this.egi);
    }

    public int gQ() {
        return this.SkillType;
    }

    public void au(int n2) {
        this.SkillType = n2;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        div div2 = (div)lfn2;
        div2.nY(this.egi);
        div2.au(this.SkillType);
    }
}

