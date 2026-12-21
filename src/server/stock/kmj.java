// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class kmj
extends bpe {
    private float fbf = 0.0f;

    public kmj() {
        this.kXG = SFConstraintConstants$ConstraintTypes.ATTRIBUTE_VALUE_CONSTRAINT;
    }

    public float ayp() {
        return this.fbf;
    }

    public void fp(float f2) {
        this.fbf = f2;
    }

    @Override
    protected float UB() {
        return this.fbf;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        kmj kmj2 = (kmj)lfn2;
        kmj2.fp(this.fbf);
    }
}

