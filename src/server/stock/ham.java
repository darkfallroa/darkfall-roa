// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class ham
extends gwp
implements kwm {
    private static final float dwz = 1.0f;
    private boolean hQq = false;
    private double dwC = 0.0;

    public ham() {
        this.kXG = SFConstraintConstants$ConstraintTypes.ATTRIBUTE_PERFORMING_CONSTRAINT;
    }

    public boolean bnd() {
        return this.hQq;
    }

    public void kZ(boolean bl2) {
        this.hQq = bl2;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        ham ham2 = (ham)lfn2;
        ham2.kZ(this.hQq);
    }

    @Override
    public void xc() {
        if (this.dwC == 0.0) {
            return;
        }
        double d2 = this.ezX.getMessageDelegator().yx().TotalTime;
        while (this.dwC <= d2) {
            this.dwC += 1.0;
            this.P();
        }
    }

    @Override
    public void nz() {
        this.dwC = this.ezX.getMessageDelegator().yx().TotalTime + 1.0;
        if (this.hQq) {
            this.B(this.DY(), false);
        }
    }

    @Override
    public void nA() {
        if (this.hQq && this.dwC > 0.0) {
            this.B(this.DY(), true);
        }
        this.dwC = 0.0;
    }

    private void B(int n2, boolean bl2) {
        assert (n2 > 0);
        if (this.ezX.cdE()) {
            this.ezX.aty().bWI().yf().l(n2, bl2);
        }
    }
}

