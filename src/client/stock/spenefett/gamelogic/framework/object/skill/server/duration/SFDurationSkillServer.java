// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.server.duration;

import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.framework.object.skill.util.SFSkillTimer;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class SFDurationSkillServer
extends djq
implements cgj {
    private boolean xfu = false;
    private dmo[] wzl = null;
    private double wzm = 0.0;
    private boolean wzn = false;

    public final boolean iuq() {
        return this.xfu;
    }

    public final void arf(boolean bl) {
        this.xfu = bl;
    }

    public final dmo[] iur() {
        return this.wzl;
    }

    public final void aab(dmo[] dmoArray) {
        this.wzl = dmoArray;
        if (this.wzl != null) {
            int n = this.wzl.length;
            for (int i = 0; i < n; ++i) {
                this.wzl[i].aao(this);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ilr() != SFActiveSkill$SkillStates.PERFORMING) {
            return;
        }
        if (this.vun) {
            return;
        }
        SFSkillTimer sFSkillTimer = this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        if (sFSkillTimer == null) {
            return;
        }
        if (kps.adz(this.SkillType, SFSkillConstants.wdf) && this.rcs.isy().haf().wyn != this.SkillType) {
            this.imi();
            this.aaa(SFActiveSkill$SkillStates.POST_ATTACK);
            return;
        }
        if (this.wzm == 0.0) {
            this.wzm = sFGameTime.TotalTime;
        } else if (sFGameTime.TotalTime >= this.wzm + 0.1) {
            assert (sFSkillTimer.jai());
            assert (sFSkillTimer.jaj() != null);
            this.wzm = sFGameTime.TotalTime;
            if (!this.inr()) {
                this.iri();
                this.aab(sFSkillTimer.jaj(), sFSkillTimer.jaf(), false);
                sFSkillTimer.jan();
                this.aaa(SFActiveSkill$SkillStates.POST_ATTACK);
            }
        }
        if (this.wzn) {
            this.irl();
            this.iro();
        }
    }

    @Override
    public float bwk(int n) {
        switch (n) {
            case 24: {
                return this.inp();
            }
        }
        return super.bwk(n);
    }

    @Override
    public String iou() {
        return "SFDurationSkillServer";
    }

    @Override
    public final void are(boolean bl) {
        if (this.ilr() != SFActiveSkill$SkillStates.PERFORMING) {
            nhv.aav(5, "SFDurationSkillServer", "stopPerformingSkill() Skill '" + this.ioq() + "' is not in performing state: " + String.valueOf((Object)this.ilr()));
            return;
        }
        if (bl) {
            this.iri();
        }
        this.aaa(SFActiveSkill$SkillStates.POST_ATTACK);
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        SFDurationSkillServer sFDurationSkillServer = (SFDurationSkillServer)dhf2;
        sFDurationSkillServer.arf(this.xfu);
        if (this.wzl != null) {
            dmo[] dmoArray = new dmo[this.wzl.length];
            int n = this.wzl.length;
            for (int i = 0; i < n; ++i) {
                dmoArray[i] = this.wzl[i].izi();
            }
            sFDurationSkillServer.aab(dmoArray);
        }
    }

    protected void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME || sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.NTH_TIME || sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            // empty if block
        }
    }

    @Override
    public final void aqv(boolean bl) {
        boolean bl2;
        boolean bl3;
        SFSkillTimer sFSkillTimer;
        dnm dnm2 = (dnm)this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
        if (dnm2 != null && dnm2.jai() && !dnm2.inn()) {
            assert (dnm2.jaj() != null);
            this.aab(dnm2.jaj(), dnm2.jaf(), false);
            dnm2.jan();
        }
        this.aab(SFActiveSkill$SkillStates.PERFORMING);
        if (!this.inr()) {
            this.iri();
            this.aaa(SFActiveSkill$SkillStates.POST_ATTACK);
            return;
        }
        if (this.iut()) {
            this.iul();
            if (this.xfo) {
                this.iuk();
            } else {
                this.imi();
                this.aaa(SFActiveSkill$SkillStates.POST_ATTACK);
                return;
            }
        }
        if ((sFSkillTimer = this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING)) != null) {
            assert (!sFSkillTimer.jai());
            assert (sFSkillTimer.jaj() == null);
            if (!this.xfu) {
                this.imq();
            }
            double d = this.inp();
            if (SFGamelogicInfo.sbz().adz(this.aod(), SFSkillConstants.wdc) || this.aod() == SFSkillConstants.wdp) {
                d *= (double)(this.vul.xeq + 1);
            }
            if (sFSkillTimer.jam()) {
                sFSkillTimer.afh(d);
                this.aab(sFSkillTimer.jaf(), d, 0);
                this.aab(SFDurationSkillServer$PerformingStates.FIRST_TIME);
            } else {
                sFSkillTimer.afh(d);
                this.aab(sFSkillTimer.jaf(), d, sFSkillTimer.jah());
                this.aab(SFDurationSkillServer$PerformingStates.FIRST_TIME);
            }
            this.irj();
            this.irm();
        } else {
            this.imq();
            this.imp();
            if (this.ilr() == SFActiveSkill$SkillStates.IDLE) {
                return;
            }
            this.aaa(SFActiveSkill$SkillStates.POST_ATTACK, bl);
        }
        this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        if (kps.adz(this.SkillType, SFSkillConstants.wdl) && !this.rcs.isy().haf().jby() ? (bl3 = this.imh().aac(this)) : kps.adz(this.SkillType, SFSkillConstants.wdf) && (bl2 = this.imh().aac(this))) {
            return;
        }
    }

    @Override
    public final void aqw(boolean bl) {
        this.irk();
        this.irn();
        if (this.ino()) {
            this.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, true);
        } else {
            this.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, false);
        }
        super.aqw(bl);
    }

    protected void iri() {
    }

    @Override
    public void ing() {
        SFSkillTimer sFSkillTimer = this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        if (sFSkillTimer != null) {
            if (sFSkillTimer.jai()) {
                if (sFSkillTimer.jaj() != null) {
                    this.aab(sFSkillTimer.jaj(), sFSkillTimer.jaf(), false);
                    sFSkillTimer.jan();
                } else {
                    nhv.aav(5, "SFDurationSkillServer", "handleSkillStoppedPerforming() Stopping skill '" + this.ioq() + "' but missing performing timerGUID.");
                    nhv.aav(5, "SFDurationSkillServer", "handleSkillStoppedPerforming() " + String.valueOf(sFSkillTimer));
                    sFSkillTimer.jan();
                }
            } else assert (sFSkillTimer.jaj() == null);
        }
        super.ing();
    }

    @Override
    public void aaa(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.PERFORMING && this.inq()) {
            if (this.iuo()) {
                return;
            }
            if (this.SkillType == SFSkillConstants.vyc) {
                return;
            }
            this.aad(sFActiveSkill$SkillStates2);
        }
        super.aaa(sFActiveSkill$SkillStates, sFActiveSkill$SkillStates2);
    }

    @Override
    public final void aaa(hbt hbt2) {
        if (hbt2.evk == null) {
            nhv.aav(5, "SFDurationSkillServer", "handleTimerTimeoutMessage() TimerGUID is null in state '" + this.ink() + "'");
            return;
        }
        if (this.ilr() == SFActiveSkill$SkillStates.PERFORMING) {
            SFSkillTimer sFSkillTimer = this.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, hbt2.evk);
            if (sFSkillTimer == null) {
                nhv.aav(5, "SFDurationSkillServer", "handleTimerTimeoutMessage() No performing skilltimer found.");
                return;
            }
            if (sFSkillTimer.jaf() == 4) {
                if (hbt2.aawt == sFSkillTimer.jah() + 1) {
                    sFSkillTimer.jan();
                    if (this.inr()) {
                        this.aab(SFDurationSkillServer$PerformingStates.LAST_TIME);
                    } else {
                        this.iri();
                    }
                    this.aaa(SFActiveSkill$SkillStates.POST_ATTACK);
                } else {
                    this.aab(SFDurationSkillServer$PerformingStates.NTH_TIME);
                }
            } else if (sFSkillTimer.jam()) {
                this.aab(SFDurationSkillServer$PerformingStates.NTH_TIME);
            } else {
                nhv.aav(5, "SFDurationSkillServer", "handleTimerTimeoutMessage() Skill '" + this.ioq() + "' has invalid performing timertype: " + sFSkillTimer.jaf());
                assert (false);
            }
        } else {
            super.aaa(hbt2);
        }
    }

    @Override
    public void imm() {
        super.imm();
        this.wzm = 0.0;
        this.wzn = false;
    }

    protected final void ius() {
        this.xfo = false;
        this.inh();
    }

    private void aab(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME && this.xfu) {
            this.imq();
        }
        this.aaa(sFDurationSkillServer$PerformingStates);
        if (this.wzl != null) {
            int n = this.wzl.length;
            for (int i = 0; i < n; ++i) {
                this.wzl[i].aaa(sFDurationSkillServer$PerformingStates);
            }
        }
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            this.wzn = true;
        } else if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            this.wzn = false;
        }
    }

    private boolean iut() {
        return kps.adz(this.SkillType, SFSkillConstants.wdl);
    }

    private void irj() {
        if (this.wzl == null) {
            return;
        }
        int n = this.wzl.length;
        for (int i = 0; i < n; ++i) {
            this.wzl[i].izk();
        }
    }

    private void irk() {
        if (this.wzl == null) {
            return;
        }
        int n = this.wzl.length;
        for (int i = 0; i < n; ++i) {
            this.wzl[i].inh();
        }
    }

    private void irl() {
        if (this.wzl == null) {
            return;
        }
        int n = this.wzl.length;
        for (int i = 0; i < n; ++i) {
            this.wzl[i].bgf();
        }
    }

    private void irm() {
        if (this.vui == null) {
            return;
        }
        int n = this.vui.length;
        for (int i = 0; i < n; ++i) {
            if (!(this.vui[i] instanceof ays)) continue;
            if (!this.vui[i].ces()) {
                nhv.aav(5, "SFDurationSkillServer", "startSessionConstraints() Constraint " + i + " is a session constraint but is not a performing constraint.");
                nhv.aav(5, "SFDurationSkillServer", "startSessionConstraints() " + String.valueOf(this.vui[i]));
                continue;
            }
            ((ays)((Object)this.vui[i])).cef();
        }
    }

    private void irn() {
        if (this.vui == null) {
            return;
        }
        int n = this.vui.length;
        for (int i = 0; i < n; ++i) {
            if (!(this.vui[i] instanceof ays) || !this.vui[i].ces()) continue;
            ((ays)((Object)this.vui[i])).ceg();
        }
    }

    private void iro() {
        if (this.vui == null) {
            return;
        }
        int n = this.vui.length;
        for (int i = 0; i < n; ++i) {
            if (!(this.vui[i] instanceof aze) || !this.vui[i].ces()) continue;
            ((aze)((Object)this.vui[i])).bgf();
        }
    }
}

