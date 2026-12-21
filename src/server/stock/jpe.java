// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class jpe
extends cdu {
    public jpe() {
        this.kXG = SFConstraintConstants$ConstraintTypes.UNSPAWNABLE_SENSOR_CONSTRAINT;
    }

    @Override
    public void acf() {
        if (this.dzU != null) {
            this.dzT = false;
            this.ace();
        }
    }

    @Override
    public final void nz() {
        assert (this.dC != null);
        assert (this.ezX.cdE());
        assert (!this.clO);
        assert (this.dzT);
        this.dzU = this.ezX.cnW().TargetObjectGUID;
        if (this.dzU == null) {
            dkh.c(5, "SFUnspawnableSensorConstraint", "startSession() InputParams.TargetObjectGUID is null for skill '" + this.ezX.getName() + "'");
            this.dzT = false;
            return;
        }
        this.ezX.atU().boC().a(this, this.dzU);
        this.clO = true;
    }
}

