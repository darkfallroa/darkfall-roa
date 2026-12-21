// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.movement.SFMovementDurationSkill;

public class azb
extends axf
implements aze {
    private static final boolean hfa = false;
    private static final float hfb = 1.0f;
    private static final double cmdv = 1.0;
    private SFMovementDurationSkill hfc = null;
    private boolean hfd = false;
    private double hbv = 0.0;
    private double hfe = 0.0;
    private boolean cmdw = false;
    private double cmdx = 0.0;
    private boolean hff = true;
    private float hfg = 0.9375f;
    private float hfh = 0.0f;

    public azb() {
        this.hcb = SFConstraintConstants$ConstraintTypes.STAMINA_CONSUME_PERFORMING_CONSTRAINT;
    }

    @Override
    protected final boolean cdn() {
        if (this.cgz()) {
            return super.cdn();
        }
        return true;
    }

    private boolean cgz() {
        if (this.hfc == null) {
            return false;
        }
        return this.hfc.cgz();
    }

    @Override
    public void cdy() {
        if (this.hce.ioy() && this.cgz()) {
            super.cdy();
        }
    }

    @Override
    public void bgf() {
        assert (this.hfc != null);
        boolean bl = this.cgz();
        if (bl) {
            double d = this.hce.getMessageDelegator().fcs().TotalTime;
            if (!this.hfd && this.cmdw) {
                this.cmdw = false;
            } else if (!this.hfd) {
                if (this.hbv <= d) {
                    this.hbv += 1.0;
                    super.cdy();
                }
                if (this.hce.ioy() && this.hce.ioi().isy() instanceof cux) {
                    cux cux2 = (cux)this.hce.imh().isz();
                    float f = this.hce.ioi().isy().hao().bih(400);
                    float f2 = cuq.aar(cux2);
                    this.hfh = f - f2 - this.hfg;
                    this.hfe = d + 1.0;
                }
            } else if (this.hbv <= d) {
                if (this.hce.ioy() && this.hce.ioi().isy() instanceof cux) {
                    cux cux3 = (cux)this.hce.imh().isz();
                    cuq.aaq(cux3);
                    float f = cux3.hao().bih(400);
                    float f3 = cuq.aar(cux3);
                    this.hfh = f - f3 - this.hfg;
                    if (!cux3.hao().big(400)) {
                        afu afu2;
                        if (this.hfe <= d && (afu2 = cux3.gvx().adb(400)) != null) {
                            this.hfe += 1.0;
                            afu2.aaj(-this.hfg);
                        }
                    } else {
                        this.hfe = d + 1.0;
                    }
                }
                this.hce.ioi().isy().hao().aar(400, this.hfh);
            }
        } else if (this.hfd) {
            if (this.hfc.xgx() && !this.hfc.xgw() && this.hce.ioy() && this.hce.ioi().isy() instanceof cux) {
                this.cmdw = true;
                this.cmdx = this.hce.getMessageDelegator().fcs().TotalTime + 1.0;
            } else {
                this.wmw();
            }
        } else if (this.cmdw && (this.hfc.xgw() || this.cmdx <= this.hce.getMessageDelegator().fcs().TotalTime)) {
            this.cmdw = false;
            this.wmw();
        }
        this.hfd = bl;
    }

    private void wmw() {
        if (this.hce.ioy() && this.hce.ioi().isy() instanceof cux) {
            cux cux2 = (cux)this.hce.imh().isz();
            cuq.aaq(cux2);
        }
    }

    @Override
    public void cef() {
        this.hfc = (SFMovementDurationSkill)this.hce;
    }

    @Override
    public void ceg() {
        if (this.hce.ioy() && !this.hff && this.hbv > 0.0) {
            this.hff = true;
            this.hce.ioi().isy().hao().aab(400, true, " From Stamina Constraint : " + this.hce.getSkillName());
        }
        if (this.cmdw) {
            this.wmw();
        }
        this.hfc = null;
        this.hfd = false;
        this.hbv = 0.0;
        this.hfe = 0.0;
        this.cmdw = false;
        this.cmdx = 0.0;
    }
}

