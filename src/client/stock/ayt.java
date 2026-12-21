// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;

public class ayt
extends axy {
    private int hbj = -1;
    private int SkillType = -1;

    public ayt() {
        this.hcb = SFConstraintConstants$ConstraintTypes.SKILL_FUNCTION_CHECK_EVENT_CONSTRAINT;
    }

    public int cea() {
        return this.hbj;
    }

    public void anl(int n) {
        this.hbj = n;
    }

    public String ceb() {
        return SFSkillFunctionConstants.anp(this.hbj);
    }

    public int aod() {
        return this.SkillType;
    }

    public void aep(int n) {
        this.SkillType = n;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        ayt ayt2 = (ayt)axn2;
        ayt2.anl(this.hbj);
        ayt2.aep(this.SkillType);
    }
}

