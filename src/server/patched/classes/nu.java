// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class nu {
    private final kcf HM;
    private SFGameTime CurrentTime = new SFGameTime();
    private final boolean HN;
    private loa HO = null;
    private double HP = 0.0;
    private double HQ = 0.0;
    private boolean HR = false;
    private boolean HS = false;

    public nu(kcf kcf2, SFGameTime sFGameTime) {
        this.HM = kcf2;
        this.CurrentTime = sFGameTime;
        this.HN = this.HM.bWI() instanceof dll ? ((dll)this.HM.bWI()).eS() : false;
    }

    public double kK() {
        return this.HP;
    }

    public void doTick(SFGameTime sFGameTime) {
        DfBowDraw.tick();
        this.CurrentTime = sFGameTime;
        if (this.HO == null || !this.HS) {
            return;
        }
        if (this.CurrentTime.TotalTime >= this.HQ) {
            this.HO.cow();
            this.HS = false;
        } else if (this.HR && this.HM.bWI().iH().LI().abG()) {
            this.HO.kd(this.kN());
        }
    }

    public float kL() {
        assert (this.HO != null);
        return this.kN();
    }

    public void kM() {
        if (this.HO == null) {
            dkh.c((int)5, (String)"SFSkillChargingManager", (String)"removeChargingTimer() ChargingSkill is null.");
            return;
        }
        if (this.HN) {
            this.U(this.HO.getGUID());
        }
        this.reset();
    }

    public void a(loa loa2, double d, float f, boolean bl) {
        assert (loa2 != null);
        assert (d > 0.0);
        assert (f >= 0.0f);
        if (this.HO != null) {
            dkh.c((int)5, (String)"SFSkillChargingManager", (String)("startChargingTimer() Starting chargingtimer for skill '" + loa2.getName() + "' while chargingtimer for skill '" + this.HO.getName() + "' is running."));
            assert (false);
            return;
        }
        this.HS = true;
        this.HO = loa2;
        this.HP = d;
        this.HQ = this.CurrentTime.TotalTime + this.HP;
        this.HR = bl;
        double d2 = d * (double)f;
        if (this.HN && d2 > 0.0) {
            this.a(this.HO.getGUID(), this.CurrentTime.TotalTime, this.CurrentTime.TotalTime + d2, this.HQ);
        }
    }

    private float kN() {
        float f = 1.0f;
        if (this.CurrentTime.TotalTime < this.HQ) {
            f = 1.0f - (float)((this.HQ - this.CurrentTime.TotalTime) / this.HP);
        }
        return f;
    }

    private void reset() {
        this.HO = null;
        this.HP = 0.0;
        this.HQ = 0.0;
        this.HS = false;
    }

    private void a(SFGUID sFGUID, double d, double d2, double d3) {
        this.HM.bWI().aqJ().a(SFSkillConstants.ProgressTypes.PROGRESS_SKILL, sFGUID, d, d2, d3, false);
    }

    private void U(SFGUID sFGUID) {
        this.HM.bWI().aqJ().c(SFSkillConstants.ProgressTypes.PROGRESS_SKILL, sFGUID);
    }
}

