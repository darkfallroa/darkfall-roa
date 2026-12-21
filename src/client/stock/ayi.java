// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class ayi
extends axn
implements ays,
ayy {
    private boolean hbi = true;
    private int hbj = 0;
    private double hdy = 0.0;
    private double StartTime = 0.0;

    public ayi() {
        this.hcb = SFConstraintConstants$ConstraintTypes.PERFORMING_TIMER_CONSTRAINT;
    }

    public boolean cdz() {
        return this.hbi;
    }

    public void afg(boolean bl) {
        this.hbi = bl;
    }

    public int cea() {
        return this.hbj;
    }

    public void anl(int n) {
        this.hbj = n;
    }

    @Override
    protected boolean cdn() {
        this.hcf = null;
        this.hcg = null;
        return true;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        ayi ayi2 = (ayi)axn2;
        ayi2.afg(this.hbi);
        ayi2.anl(this.hbj);
    }

    @Override
    public void cef() {
        assert (this.hdy == 0.0);
        assert (this.StartTime == 0.0);
        this.hdy = 0.0;
        this.hdy = this.hbi ? (double)this.hce.bwi(this.hbj) : (double)this.hce.bwj(this.hbj);
        if (this.hdy <= 0.0) {
            return;
        }
        this.StartTime = this.hce.getMessageDelegator().fcs().TotalTime;
    }

    @Override
    public void ceg() {
        if (this.hdy == 0.0) {
            return;
        }
        assert (this.hdy > 0.0);
        assert (this.StartTime > 0.0);
        this.hdy = 0.0;
        this.StartTime = 0.0;
    }

    @Override
    public boolean cft() {
        assert (this.hdy > 0.0);
        assert (this.StartTime > 0.0);
        double d = this.hce.getMessageDelegator().fcs().TotalTime;
        double d2 = d - this.StartTime;
        return d2 >= this.hdy;
    }
}

