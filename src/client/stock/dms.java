// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;
import spenefett.util.SFGamelogicInfo;

public class dms
extends dmo {
    private SFSkillConstants$ProgressTypes ogl = null;
    private boolean hbi = true;
    private int hbj = 0;
    private boolean pcp = false;

    public dms() {
        super(SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_PROGRESSBAR);
    }

    public SFSkillConstants$ProgressTypes izm() {
        return this.ogl;
    }

    public void aab(SFSkillConstants$ProgressTypes sFSkillConstants$ProgressTypes) {
        this.ogl = sFSkillConstants$ProgressTypes;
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

    public boolean izn() {
        return this.pcp;
    }

    public void arr(boolean bl) {
        this.pcp = bl;
    }

    @Override
    public void izk() {
        Object object;
        assert (!this.hce.ioy());
        assert (this.hbj > 0);
        double d = 0.0;
        d = this.hbi ? (double)this.hce.bwi(this.hbj) : (double)this.hce.bwj(this.hbj);
        if (d <= 0.0) {
            nhv.aav(5, "SFPerformingObjectProgressbar", "startPerforming() ProgressBarTimeRequired is invalid.");
            return;
        }
        double d2 = this.hce.getMessageDelegator().fcs().TotalTime;
        if (SFGamelogicInfo.sbz().adz(this.hce.aod(), SFSkillConstants.wdd)) {
            object = this.hce.imd();
            d *= (double)(((dml)object).xeq + 1);
            this.ogl = SFSkillConstants$ProgressTypes.PROGRESS_CRAFTING_SKILL;
        } else if (this.hce.aod() == SFSkillConstants.wdp) {
            d *= (double)(this.hce.imd().xeq + 1);
        }
        d += d2;
        object = this.hce.ioi().isy().har();
        if (object != null) {
            ((chk)object).aaa(this.ogl, this.hce.getGUID(), d2, d, this.pcp);
        }
    }

    @Override
    public void inh() {
        chk chk2 = this.hce.ioi().isy().har();
        if (chk2 != null) {
            chk2.aac(this.ogl, this.hce.getGUID());
        }
    }

    @Override
    protected void aaa(dmo dmo2) {
        super.aaa(dmo2);
        dms dms2 = (dms)dmo2;
        dms2.aab(this.ogl);
        dms2.afg(this.hbi);
        dms2.anl(this.hbj);
        dms2.arr(this.pcp);
    }
}

