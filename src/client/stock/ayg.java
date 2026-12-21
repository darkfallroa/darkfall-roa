// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class ayg
extends ayd {
    private int hdt = 0;

    public ayg() {
        this.hcb = SFConstraintConstants$ConstraintTypes.OBJECT_STATE_VALUE_CONSTRAINT;
    }

    public int cfr() {
        return this.hdt;
    }

    public void any(int n) {
        this.hdt = n;
    }

    @Override
    protected boolean cdn() {
        assert (this.hdt > 0);
        this.hcf = null;
        this.hcg = null;
        cnw cnw2 = this.hce.ioi().isy().hah().goy();
        boolean bl = this.aab(cnw2, this.hdt);
        if (bl) {
            return true;
        }
        this.anv(this.hdt);
        return false;
    }

    @Override
    protected boolean cev() {
        assert (this.hdt > 0);
        this.hcf = null;
        this.hcg = null;
        cnw cnw2 = this.hce.ioi().isy().hah().goy();
        boolean bl = this.aaa(cnw2, this.hdt);
        if (bl) {
            return true;
        }
        this.anw(this.hdt);
        return false;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        ayg ayg2 = (ayg)axn2;
        ayg2.any(this.hdt);
    }
}

