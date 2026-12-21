// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class gwp
extends bpe {
    private boolean fyc = true;
    private int egi = 0;

    public gwp() {
        this.kXG = SFConstraintConstants$ConstraintTypes.ATTRIBUTE_FUNCTION_VALUE_CONSTRAINT;
    }

    public boolean aHw() {
        return this.fyc;
    }

    public void hD(boolean bl2) {
        this.fyc = bl2;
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

    @Override
    protected float UB() {
        if (this.fyc) {
            if (!djw.am(0, this.egi)) {
                dkh.c(5, "SFAttributeFunctionValueConstraint", "computeRequiredAttributeValue() General skillfunction '" + this.aqi() + "' is not defined.");
                return 0.0f;
            }
            float f2 = djw.c((kor)this.ezX, this.egi);
            return f2;
        }
        if (!djw.am(this.ezX.gQ(), this.egi)) {
            dkh.c(5, "SFAttributeFunctionValueConstraint", "computeRequiredAttributeValue() SkillFunction '" + this.aqi() + "' is not defined for skill '" + this.ezX.getName() + "'");
            return 0.0f;
        }
        float f3 = djw.b((kor)this.ezX, this.egi);
        return f3;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        gwp gwp2 = (gwp)lfn2;
        gwp2.hD(this.fyc);
        gwp2.nY(this.egi);
    }
}

