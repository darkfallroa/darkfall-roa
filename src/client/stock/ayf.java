// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class ayf
extends ayq
implements dlz {
    private int hdt = 0;
    private boolean hdu = false;

    public ayf() {
        this.hcb = SFConstraintConstants$ConstraintTypes.OBJECT_STATE_SENSOR_CONSTRAINT;
    }

    public int cfr() {
        return this.hdt;
    }

    public void any(int n) {
        this.hdt = n;
    }

    public boolean cfs() {
        return this.hdu;
    }

    public void afk(boolean bl) {
        this.hdu = bl;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        ayf ayf2 = (ayf)axn2;
        ayf2.any(this.hdt);
        ayf2.afk(this.hdu);
    }

    @Override
    public void anz(int n) {
        if (this.hdu) {
            if (this.hdt != n) {
                this.heq = false;
                this.cgo();
            }
        } else if (this.hdt == n) {
            this.heq = false;
            this.cgo();
        }
    }

    @Override
    public int aod() {
        return this.hce.aod();
    }

    @Override
    public void aaa(dog dog2) {
        assert (!this.her);
        assert (dog2 != null);
        if (this.hce.ime() != null) {
            this.hes = this.hce.ime().TargetObjectGUID;
            if (this.hes == null) {
                return;
            }
            this.hce.imh().iua().aaa(this, this.hes);
            this.her = true;
        }
    }

    @Override
    public void cfc() {
    }
}

