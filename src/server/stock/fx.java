// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class fx
extends gty {
    private int jW = 0;

    public fx() {
        this.kXG = SFConstraintConstants$ConstraintTypes.RESOURCE_QUANTITY_CONSTRAINT;
    }

    public int eo() {
        return this.jW;
    }

    public void aa(int n2) {
        this.jW = n2;
    }

    @Override
    protected int ep() {
        return this.jW;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        fx fx2 = (fx)lfn2;
        fx2.aa(this.jW);
    }
}

