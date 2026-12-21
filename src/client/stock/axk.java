// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class axk
extends axe {
    private float hca = 0.0f;

    public axk() {
        this.hcb = SFConstraintConstants$ConstraintTypes.ATTRIBUTE_VALUE_CONSTRAINT;
    }

    public float cei() {
        return this.hca;
    }

    public void aca(float f) {
        this.hca = f;
    }

    @Override
    protected float cdx() {
        return this.hca;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        axk axk2 = (axk)axn2;
        axk2.aca(this.hca);
    }
}

