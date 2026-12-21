// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class ayw
extends ayu {
    private float hca = 0.0f;

    public ayw() {
        this.hcb = SFConstraintConstants$ConstraintTypes.SKILL_LEVEL_VALUE_CONSTRAINT;
    }

    public float cei() {
        return this.hca;
    }

    public void aca(float f) {
        this.hca = f;
    }

    @Override
    protected float cgw() {
        return this.hca;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        ayw ayw2 = (ayw)axn2;
        ayw2.aca(this.hca);
    }
}

