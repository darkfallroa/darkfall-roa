// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class ayl
extends ayj {
    private int gjm = 0;

    public ayl() {
        this.hcb = SFConstraintConstants$ConstraintTypes.RESOURCE_COMBINATION_QUANTITY_CONSTRAINT;
    }

    public int byd() {
        return this.gjm;
    }

    public void akx(int n) {
        this.gjm = n;
    }

    @Override
    protected int cgb() {
        return this.gjm;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        ayl ayl2 = (ayl)axn2;
        ayl2.akx(this.gjm);
    }
}

