// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;

public class gof
extends lmt {
    private SFSkillConstants$ProgressTypes dWn = null;
    private boolean fyc = true;
    private int egi = 0;
    private boolean dWp = false;

    public gof() {
        super(SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_PROGRESSBAR);
    }

    public SFSkillConstants$ProgressTypes bho() {
        return this.dWn;
    }

    public void b(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes) {
        this.dWn = sFSkillConstants$ProgressTypes;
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

    public boolean bhp() {
        return this.dWp;
    }

    public void kG(boolean bl2) {
        this.dWp = bl2;
    }

    @Override
    public void jY() {
        assert (!this.ezX.cdE());
        assert (this.egi > 0);
        double d2 = 0.0;
        d2 = this.fyc ? (double)this.ezX.HG(this.egi) : (double)this.ezX.nu(this.egi);
        if (d2 <= 0.0) {
            dkh.c(5, "SFPerformingObjectProgressbar", "startPerforming() ProgressBarTimeRequired is invalid.");
            return;
        }
        double d3 = this.ezX.getMessageDelegator().yx().TotalTime;
        d2 += d3;
        bxn bxn2 = this.ezX.aty().bWI().aqJ();
        if (bxn2 != null) {
            bxn2.a(this.dWn, this.ezX.getGUID(), d3, d2, this.dWp);
        }
    }

    @Override
    public void jZ() {
        bxn bxn2 = this.ezX.aty().bWI().aqJ();
        if (bxn2 != null) {
            bxn2.c(this.dWn, this.ezX.getGUID());
        }
    }

    @Override
    protected void a(lmt lmt2) {
        super.a(lmt2);
        gof gof2 = (gof)lmt2;
        gof2.b(this.dWn);
        gof2.hD(this.fyc);
        gof2.nY(this.egi);
        gof2.kG(this.dWp);
    }
}

