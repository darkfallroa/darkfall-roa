// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;

public class axf
extends axe {
    private boolean hbi = true;
    private int hbj = 0;

    public axf() {
        this.hcb = SFConstraintConstants$ConstraintTypes.ATTRIBUTE_FUNCTION_VALUE_CONSTRAINT;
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
    protected float cdx() {
        if (this.hbi) {
            if (!dhk.aef(0, this.hbj)) {
                nhv.aav(5, "SFAttributeFunctionValueConstraint", "computeRequiredAttributeValue() General skillfunction '" + this.ceb() + "' is not defined.");
                return 0.0f;
            }
            float f = dhk.aad((dhf)this.hce, this.hbj);
            return f;
        }
        if (!dhk.aef(this.hce.aod(), this.hbj)) {
            nhv.aav(5, "SFAttributeFunctionValueConstraint", "computeRequiredAttributeValue() SkillFunction '" + this.ceb() + "' is not defined for skill '" + this.hce.ioq() + "'");
            return 0.0f;
        }
        float f = dhk.aac((dhf)this.hce, this.hbj);
        return f;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        axf axf2 = (axf)axn2;
        axf2.afg(this.hbi);
        axf2.anl(this.hbj);
    }
}

