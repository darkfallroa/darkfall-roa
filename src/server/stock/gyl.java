// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.util.SFGameTime;

public class gyl
extends fgx
implements lct {
    private boolean hNH = false;
    private lmt[] emj = null;
    private double emk = 0.0;
    private boolean eml = false;

    public final boolean blQ() {
        return this.hNH;
    }

    public final void kW(boolean bl2) {
        this.hNH = bl2;
    }

    public final lmt[] anD() {
        return this.emj;
    }

    public final void a(lmt[] lmtArray) {
        this.emj = lmtArray;
        if (this.emj != null) {
            int n2 = this.emj.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                this.emj[i2].n(this);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.cnO() != SFActiveSkill$SkillStates.PERFORMING) {
            return;
        }
        if (this.loP) {
            return;
        }
        hda hda2 = this.k(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        if (hda2 == null) {
            return;
        }
        if (this.emk == 0.0) {
            this.emk = sFGameTime.TotalTime;
        } else if (sFGameTime.TotalTime >= this.emk + 0.1) {
            assert (hda2.bov());
            assert (hda2.Ic() != null);
            this.emk = sFGameTime.TotalTime;
            if (!this.cos()) {
                this.Ng();
                this.a(hda2.Ic(), hda2.bos(), false);
                hda2.reset();
                this.b(SFActiveSkill$SkillStates.POST_ATTACK);
            }
        }
        if (this.eml) {
            this.anG();
            this.anJ();
        }
    }

    @Override
    public float D(int n2) {
        switch (n2) {
            case 24: {
                return this.coq();
            }
        }
        return super.D(n2);
    }

    @Override
    public String aYo() {
        return "SFDurationSkillServer";
    }

    @Override
    public final void iG(boolean bl2) {
        if (this.cnO() != SFActiveSkill$SkillStates.PERFORMING) {
            dkh.c(5, "SFDurationSkillServer", "stopPerformingSkill() Skill '" + this.getName() + "' is not in performing state: " + (Object)((Object)this.cnO()));
            return;
        }
        if (bl2) {
            this.Ng();
        }
        this.b(SFActiveSkill$SkillStates.POST_ATTACK);
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        gyl gyl2 = (gyl)kor2;
        gyl2.kW(this.hNH);
        if (this.emj != null) {
            lmt[] lmtArray = new lmt[this.emj.length];
            int n2 = this.emj.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                lmtArray[i2] = this.emj[i2].cnD();
            }
            gyl2.a(lmtArray);
        }
    }

    protected void a(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME || sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.NTH_TIME || sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            // empty if block
        }
    }

    @Override
    protected final void fc(boolean bl2) {
        boolean bl3;
        boolean bl4;
        hda hda2;
        bdk bdk2 = (bdk)this.k(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
        if (bdk2 != null && bdk2.bov() && !bdk2.JG()) {
            assert (bdk2.Ic() != null);
            this.a(bdk2.Ic(), bdk2.bos(), false);
            bdk2.reset();
        }
        this.c(SFActiveSkill$SkillStates.PERFORMING);
        if (!this.cos()) {
            this.Ng();
            this.b(SFActiveSkill$SkillStates.POST_ATTACK);
            return;
        }
        if (this.blS()) {
            this.aOM();
            if (this.gcm) {
                this.aOL();
            } else {
                this.cnZ();
                this.b(SFActiveSkill$SkillStates.POST_ATTACK);
                return;
            }
        }
        if ((hda2 = this.k(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING)) != null) {
            assert (!hda2.bov());
            assert (hda2.Ic() == null);
            if (!this.hNH) {
                this.cod();
            }
            double d2 = this.coq();
            if (hda2.boy()) {
                hda2.aL(d2);
                this.b(hda2.bos(), d2, 0);
                this.b(SFDurationSkillServer$PerformingStates.FIRST_TIME);
            } else {
                hda2.aL(d2);
                this.b(hda2.bos(), d2, hda2.bou());
                this.b(SFDurationSkillServer$PerformingStates.FIRST_TIME);
            }
            this.anE();
            this.anH();
        } else {
            this.cod();
            this.Ne();
            if (this.cnO() == SFActiveSkill$SkillStates.IDLE) {
                return;
            }
            this.a(SFActiveSkill$SkillStates.POST_ATTACK, bl2);
        }
        this.b(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        if (Xl.isDescendant(this.SkillType, arc.aSL) && !this.HM.bWI().atA().bGm() ? (bl4 = this.atU().c(this)) : Xl.isDescendant(this.SkillType, arc.aSF) && (bl3 = this.atU().c(this))) {
            return;
        }
    }

    @Override
    protected final void fd(boolean bl2) {
        this.anF();
        this.anI();
        if (this.cop()) {
            this.a(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, true);
        } else {
            this.a(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, false);
        }
        super.fd(bl2);
    }

    protected void Ng() {
    }

    @Override
    protected void Ei() {
        hda hda2 = this.k(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        if (hda2 != null) {
            if (hda2.bov()) {
                if (hda2.Ic() != null) {
                    this.a(hda2.Ic(), hda2.bos(), false);
                    hda2.reset();
                } else {
                    dkh.c(5, "SFDurationSkillServer", "handleSkillStoppedPerforming() Stopping skill '" + this.getName() + "' but missing performing timerGUID.");
                    dkh.c(5, "SFDurationSkillServer", "handleSkillStoppedPerforming() " + hda2);
                    hda2.reset();
                }
            } else assert (hda2.Ic() == null);
        }
        super.Ei();
    }

    @Override
    protected void b(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.PERFORMING && this.cor()) {
            if (this.aIN()) {
                return;
            }
            if (this.SkillType == arc.aQI) {
                return;
            }
            this.a(sFActiveSkill$SkillStates2);
        }
        super.b(sFActiveSkill$SkillStates, sFActiveSkill$SkillStates2);
    }

    @Override
    protected final void a(idt idt2) {
        if (idt2.dt == null) {
            dkh.c(5, "SFDurationSkillServer", "handleTimerTimeoutMessage() TimerGUID is null in state '" + this.coo() + "'");
            return;
        }
        if (this.cnO() == SFActiveSkill$SkillStates.PERFORMING) {
            hda hda2 = this.a(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, idt2.dt);
            if (hda2 == null) {
                dkh.c(5, "SFDurationSkillServer", "handleTimerTimeoutMessage() No performing skilltimer found.");
                return;
            }
            if (hda2.bos() == 4) {
                if (idt2.iLS == hda2.bou() + 1) {
                    hda2.reset();
                    if (this.cos()) {
                        this.b(SFDurationSkillServer$PerformingStates.LAST_TIME);
                    } else {
                        this.Ng();
                    }
                    this.b(SFActiveSkill$SkillStates.POST_ATTACK);
                } else {
                    this.b(SFDurationSkillServer$PerformingStates.NTH_TIME);
                }
            } else if (hda2.boy()) {
                this.b(SFDurationSkillServer$PerformingStates.NTH_TIME);
            } else {
                dkh.c(5, "SFDurationSkillServer", "handleTimerTimeoutMessage() Skill '" + this.getName() + "' has invalid performing timertype: " + hda2.bos());
                assert (false);
            }
        } else {
            super.a(idt2);
        }
    }

    @Override
    protected void ce() {
        super.ce();
        this.emk = 0.0;
        this.eml = false;
    }

    protected final void blR() {
        this.gcm = false;
        this.jZ();
    }

    private void b(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME && this.hNH) {
            this.cod();
        }
        this.a(sFDurationSkillServer$PerformingStates);
        if (this.emj != null) {
            int n2 = this.emj.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                this.emj[i2].a(sFDurationSkillServer$PerformingStates);
            }
        }
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            this.eml = true;
        } else if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            this.eml = false;
        }
    }

    private boolean blS() {
        return Xl.isDescendant(this.SkillType, arc.aSL);
    }

    private void anE() {
        if (this.emj == null) {
            return;
        }
        int n2 = this.emj.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.emj[i2].jY();
        }
    }

    private void anF() {
        if (this.emj == null) {
            return;
        }
        int n2 = this.emj.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.emj[i2].jZ();
        }
    }

    private void anG() {
        if (this.emj == null) {
            return;
        }
        int n2 = this.emj.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.emj[i2].xc();
        }
    }

    private void anH() {
        if (this.dMO == null) {
            return;
        }
        int n2 = this.dMO.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!(this.dMO[i2] instanceof anc)) continue;
            if (!this.dMO[i2].cla()) {
                dkh.c(5, "SFDurationSkillServer", "startSessionConstraints() Constraint " + i2 + " is a session constraint but is not a performing constraint.");
                dkh.c(5, "SFDurationSkillServer", "startSessionConstraints() " + this.dMO[i2]);
                continue;
            }
            ((anc)((Object)this.dMO[i2])).nz();
        }
    }

    private void anI() {
        if (this.dMO == null) {
            return;
        }
        int n2 = this.dMO.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!(this.dMO[i2] instanceof anc) || !this.dMO[i2].cla()) continue;
            ((anc)((Object)this.dMO[i2])).nA();
        }
    }

    private void anJ() {
        if (this.dMO == null) {
            return;
        }
        int n2 = this.dMO.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!(this.dMO[i2] instanceof kwm) || !this.dMO[i2].cla()) continue;
            ((kwm)((Object)this.dMO[i2])).xc();
        }
    }
}

