// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class hec
extends lfn
implements anc,
cau {
    private boolean fyc = true;
    private int egi = 0;
    private double hVy = 0.0;
    private double StartTime = 0.0;

    public hec() {
        this.kXG = SFConstraintConstants$ConstraintTypes.PERFORMING_TIMER_CONSTRAINT;
    }

    public boolean aHw() {
        return this.fyc;
    }

    public void hD(boolean bl2) {
        this.fyc = bl2;
    }

    public int aqh() {
        return this.egi;
    }

    public void nY(int n2) {
        this.egi = n2;
    }

    @Override
    protected boolean o() {
        this.bG = null;
        this.bH = null;
        return true;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        hec hec2 = (hec)lfn2;
        hec2.hD(this.fyc);
        hec2.nY(this.egi);
    }

    @Override
    public void nz() {
        assert (this.hVy == 0.0);
        assert (this.StartTime == 0.0);
        this.hVy = 0.0;
        this.hVy = this.fyc ? (double)this.ezX.HG(this.egi) : (double)this.ezX.nu(this.egi);
        if (this.hVy <= 0.0) {
            return;
        }
        this.StartTime = this.ezX.getMessageDelegator().yx().TotalTime;
    }

    @Override
    public void nA() {
        if (this.hVy == 0.0) {
            return;
        }
        assert (this.hVy > 0.0);
        assert (this.StartTime > 0.0);
        this.hVy = 0.0;
        this.StartTime = 0.0;
    }

    @Override
    public boolean aaW() {
        assert (this.hVy > 0.0);
        assert (this.StartTime > 0.0);
        double d2 = this.ezX.getMessageDelegator().yx().TotalTime;
        double d3 = d2 - this.StartTime;
        return d3 >= this.hVy;
    }
}

