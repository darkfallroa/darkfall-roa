// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class azi
extends ayq {
    public azi() {
        this.hcb = SFConstraintConstants$ConstraintTypes.UNSPAWNABLE_SENSOR_CONSTRAINT;
    }

    @Override
    public void cgq() {
        if (this.hes != null) {
            this.heq = false;
            this.cgo();
        }
    }

    @Override
    public final void cef() {
        assert (this.hep != null);
        assert (this.hce.ioy());
        assert (!this.her);
        assert (this.heq);
        this.hes = this.hce.imd().TargetObjectGUID;
        if (this.hes == null) {
            nhv.aav(5, "SFUnspawnableSensorConstraint", "startSession() InputParams.TargetObjectGUID is null for skill '" + this.hce.ioq() + "'");
            this.heq = false;
            return;
        }
        this.hce.imh().iua().aaa(this, this.hes);
        this.her = true;
    }
}

