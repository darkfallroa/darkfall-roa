// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class axj
extends axf
implements aze {
    private static final float hbw = 1.0f;
    private boolean hbx = false;
    private double hbv = 0.0;
    private boolean hby = true;

    public axj() {
        this.hcb = SFConstraintConstants$ConstraintTypes.ATTRIBUTE_PERFORMING_CONSTRAINT;
    }

    public boolean ceh() {
        return this.hbx;
    }

    public void afh(boolean bl) {
        this.hbx = bl;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        axj axj2 = (axj)axn2;
        axj2.afh(this.hbx);
    }

    @Override
    public void bgf() {
        if (this.hbv == 0.0) {
            return;
        }
        double d = this.hce.getMessageDelegator().fcs().TotalTime;
        while (this.hbv <= d) {
            this.hbv += 1.0;
            this.cdy();
        }
    }

    @Override
    public void cef() {
        this.hbv = this.hce.getMessageDelegator().fcs().TotalTime + 1.0;
        if (this.hbx) {
            this.aaa(this.cdr(), false, "Deactivating Regeneration Manager : ");
            this.hby = false;
        }
    }

    @Override
    public void ceg() {
        if (this.hbx && this.hbv > 0.0 && !this.hby) {
            this.aaa(this.cdr(), true, "Activating Regeneration Manager : ");
            this.hby = true;
        }
        this.hbv = 0.0;
    }

    private void aaa(int n, boolean bl, String string) {
        assert (n > 0);
        if (this.hce.ioy()) {
            this.hce.ioi().isy().hao().aab(n, bl, string + " From Attribute Performing Constraint : " + this.hce.getSkillName());
        }
    }
}

