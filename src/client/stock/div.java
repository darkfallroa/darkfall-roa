// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class div {
    private final diz xby;
    private SFGameTime CurrentTime = new SFGameTime();
    private final boolean xbz;
    private SFActiveSkill xca = null;
    private double xcb = 0.0;
    private double xcc = 0.0;
    private boolean xcd = false;
    private boolean xce = false;

    public div(diz diz2, SFGameTime sFGameTime) {
        this.xby = diz2;
        this.CurrentTime = sFGameTime;
        this.xbz = this.xby.isy() instanceof cuv ? ((cuv)this.xby.isy()).hal() : false;
    }

    public double ist() {
        return this.xcb;
    }

    public void doTick(SFGameTime sFGameTime) {
        this.CurrentTime = sFGameTime;
        if (this.xca == null || !this.xce) {
            return;
        }
        if (this.CurrentTime.TotalTime >= this.xcc) {
            this.xca.inz();
            this.xce = false;
        } else if (this.xcd && this.xby.isy().hah().goy().dca()) {
            this.xca.akr(this.isw());
        }
    }

    public float isu() {
        assert (this.xca != null);
        return this.isw();
    }

    public void isv() {
        if (this.xca == null) {
            nhv.aav(5, "SFSkillChargingManager", "removeChargingTimer() ChargingSkill is null.");
            return;
        }
        if (this.xbz) {
            this.baw(this.xca.getGUID());
        }
        this.reset();
    }

    public void aaa(SFActiveSkill sFActiveSkill, double d, float f, boolean bl) {
        assert (sFActiveSkill != null);
        assert (d > 0.0);
        assert (f >= 0.0f);
        if (this.xca != null) {
            nhv.aav(5, "SFSkillChargingManager", "startChargingTimer() Starting chargingtimer for skill '" + sFActiveSkill.ioq() + "' while chargingtimer for skill '" + this.xca.ioq() + "' is running.");
            assert (false);
            return;
        }
        this.xce = true;
        this.xca = sFActiveSkill;
        this.xcb = d;
        this.xcc = this.CurrentTime.TotalTime + this.xcb;
        this.xcd = bl;
        double d2 = d * (double)f;
        if (this.xbz && d2 > 0.0) {
            this.aaa(this.xca.getGUID(), this.CurrentTime.TotalTime, this.CurrentTime.TotalTime + d2, this.xcc);
        }
    }

    private float isw() {
        float f = 1.0f;
        if (this.CurrentTime.TotalTime < this.xcc) {
            f = 1.0f - (float)((this.xcc - this.CurrentTime.TotalTime) / this.xcb);
        }
        return f;
    }

    private void reset() {
        this.xca = null;
        this.xcb = 0.0;
        this.xcc = 0.0;
        this.xce = false;
    }

    private void aaa(SFGUID sFGUID, double d, double d2, double d3) {
        this.xby.isy().har().aaa(SFSkillConstants$ProgressTypes.PROGRESS_SKILL, sFGUID, d, d2, d3, false);
    }

    private void baw(SFGUID sFGUID) {
        this.xby.isy().har().aac(SFSkillConstants$ProgressTypes.PROGRESS_SKILL, sFGUID);
    }
}

