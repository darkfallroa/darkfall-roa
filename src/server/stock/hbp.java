// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class hbp
extends cdu
implements jmz {
    private int NF = 0;
    private boolean hRy = false;

    public hbp() {
        this.kXG = SFConstraintConstants$ConstraintTypes.OBJECT_STATE_SENSOR_CONSTRAINT;
    }

    public int Vf() {
        return this.NF;
    }

    public void iP(int n2) {
        this.NF = n2;
    }

    public boolean bnO() {
        return this.hRy;
    }

    public void lb(boolean bl2) {
        this.hRy = bl2;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        hbp hbp2 = (hbp)lfn2;
        hbp2.iP(this.NF);
        hbp2.lb(this.hRy);
    }

    @Override
    public void la(int n2) {
        if (this.hRy) {
            if (this.NF != n2) {
                this.dzT = false;
                this.ace();
            }
        } else if (this.NF == n2) {
            this.dzT = false;
            this.ace();
        }
    }

    @Override
    public int gQ() {
        return this.ezX.gQ();
    }

    @Override
    public void c(lrp lrp2) {
        assert (!this.clO);
        assert (lrp2 != null);
        if (this.ezX.cnX() != null) {
            this.dzU = this.ezX.cnX().TargetObjectGUID;
            if (this.dzU == null) {
                return;
            }
            this.ezX.atU().boC().a(this, this.dzU);
            this.clO = true;
        }
    }

    @Override
    public void bcn() {
    }
}

