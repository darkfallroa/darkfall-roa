// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;

public class ayv
extends ayu {
    private boolean hbi = true;
    private int hbj = 0;

    public ayv() {
        this.hcb = SFConstraintConstants$ConstraintTypes.SKILL_LEVEL_FUNCTION_VALUE_CONSTRAINT;
    }

    public boolean cdz() {
        return this.hbi;
    }

    public void afg(boolean bl) {
        this.hbi = bl;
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

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        ayv ayv2 = (ayv)axn2;
        ayv2.afg(this.hbi);
        ayv2.anl(this.hbj);
    }

    @Override
    protected float cgw() {
        assert (this.hce != null);
        if (this.hbi) {
            if (!dhk.aef(0, this.hbj)) {
                return 0.0f;
            }
            return dhk.aad((dhf)this.hce, this.hbj);
        }
        if (!dhk.aef(this.hce.aod(), this.hbj)) {
            return 0.0f;
        }
        return dhk.aac((dhf)this.hce, this.hbj);
    }
}

