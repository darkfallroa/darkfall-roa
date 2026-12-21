// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class cse
extends blk {
    private int jW = 0;

    public cse() {
        this.kXG = SFConstraintConstants$ConstraintTypes.RESOURCE_COMBINATION_QUANTITY_CONSTRAINT;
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
        cse cse2 = (cse)lfn2;
        cse2.aa(this.jW);
    }
}

