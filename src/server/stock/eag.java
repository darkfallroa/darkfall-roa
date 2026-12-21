// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class eag
extends kk {
    private float fbf = 0.0f;

    public eag() {
        this.kXG = SFConstraintConstants$ConstraintTypes.SKILL_LEVEL_VALUE_CONSTRAINT;
    }

    public float ayp() {
        return this.fbf;
    }

    public void fp(float f2) {
        this.fbf = f2;
    }

    @Override
    protected float gS() {
        return this.fbf;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        eag eag2 = (eag)lfn2;
        eag2.fp(this.fbf);
    }
}

