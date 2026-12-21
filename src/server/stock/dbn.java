// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.client.duration.SFDurationSkillClient$PerformingStates;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGameTime;

public class dbn
extends evf
implements lct {
    private lmt[] emj = null;
    private double emk = 0.0;
    private boolean eml = false;

    public lmt[] anD() {
        return this.emj;
    }

    public void a(lmt[] lmtArray) {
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
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 1024: {
                if (this.emj == null) {
                    dkh.c(5, "SFDurationSkillClient", "receiveResponse() No performingobject to handle objectresponse.");
                    return;
                }
                int n2 = this.emj.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    if (this.emj[i2].cnC() != SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_GET_UNSTUCK || sFResponseBase.cW == 0) continue;
                    dkh.c(5, "SFDurationSkillClient", "receiveResponse() ObjectStuckRequest failed.");
                }
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        dbn dbn2 = (dbn)kor2;
        if (this.emj != null) {
            lmt[] lmtArray = new lmt[this.emj.length];
            int n2 = this.emj.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                lmtArray[i2] = this.emj[i2].cnD();
            }
            dbn2.a(lmtArray);
        }
    }

    protected void a(SFDurationSkillClient$PerformingStates sFDurationSkillClient$PerformingStates) {
        if (sFDurationSkillClient$PerformingStates == SFDurationSkillClient$PerformingStates.FIRST_TIME || sFDurationSkillClient$PerformingStates == SFDurationSkillClient$PerformingStates.NTH_TIME || sFDurationSkillClient$PerformingStates == SFDurationSkillClient$PerformingStates.LAST_TIME) {
            // empty if block
        }
    }

    @Override
    protected void fc(boolean bl2) {
        this.c(SFActiveSkill$SkillStates.PERFORMING);
        if (!this.cos()) {
            this.Ng();
            this.b(SFActiveSkill$SkillStates.POST_ATTACK);
            return;
        }
        hda hda2 = this.k(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        if (hda2 != null) {
            assert (!hda2.bov());
            assert (hda2.Ic() == null);
            double d2 = this.coq();
            if (hda2.boy()) {
                hda2.aL(d2);
                this.b(hda2.bos(), d2, 0);
                this.b(SFDurationSkillClient$PerformingStates.FIRST_TIME);
            } else {
                hda2.aL(d2);
                this.b(hda2.bos(), d2, hda2.bou());
                this.b(SFDurationSkillClient$PerformingStates.FIRST_TIME);
            }
            this.anE();
        } else {
            this.Ne();
            this.a(SFActiveSkill$SkillStates.POST_ATTACK, bl2);
        }
        this.b(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
    }

    @Override
    protected final void fd(boolean bl2) {
        this.anF();
        this.anI();
        if (this.cop()) {
            this.a(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, true);
            hda hda2 = this.k(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
            if (hda2.bov()) {
                assert (hda2.Ic() != null);
                this.a(hda2.Ic(), hda2.bos(), false);
                hda2.reset();
            }
        } else {
            this.a(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, false);
        }
        super.fd(bl2);
    }

    protected final void Ng() {
        lfn lfn2 = this.cou();
        if (lfn2 == null) {
            dkh.c(5, "SFDurationSkillClient", "handleBreakableConstraintsBroken() Could not find an unsatisfied constraint.");
            return;
        }
        if (SFConstraintConstants$ConstraintTypes.isPreventPerformingStateCheck(lfn2.ckS())) {
            dkh.c(5, "SFDurationSkillClient", "handleBreakableConstraintsBroken() Unsatisfied constraint: " + lfn2);
            return;
        }
        kas kas2 = (kas)this.MessageDelegator.a(4625, this.GUID, this.atT().cjD());
        kas2.SkillType = this.SkillType;
        kas2.hQ = this.hQ;
        kas2.jYc = true;
        this.MessageDelegator.d(kas2);
    }

    @Override
    protected void Ei() {
        hda hda2 = this.k(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        if (hda2 != null) {
            if (hda2.bov()) {
                if (hda2.Ic() != null) {
                    this.a(hda2.Ic(), hda2.bos(), false);
                    hda2.reset();
                    this.b(SFDurationSkillClient$PerformingStates.LAST_TIME);
                } else {
                    dkh.c(5, "SFDurationSkillClient", "handleSkillStoppedPerforming() Stopping skill '" + this.getName() + "' but missing performing timerGUID.");
                    dkh.c(5, "SFDurationSkillClient", "handleSkillStoppedPerforming() " + hda2);
                    hda2.reset();
                }
            } else assert (hda2.Ic() == null);
        } else {
            dkh.c(5, "SFDurationSkillClient", "handleSkillStoppedPerforming() Could not find a performing timer in skill '" + this.getName() + "'");
            assert (false);
        }
        super.Ei();
    }

    @Override
    protected final void a(idt idt2) {
        if (idt2.dt == null) {
            dkh.c(5, "SFDurationSkillClient", "handleTimerTimeoutMessage() TimerGUID is null in state '" + this.coo() + "'");
            return;
        }
        if (this.cnO() == SFActiveSkill$SkillStates.PERFORMING) {
            hda hda2 = this.a(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, idt2.dt);
            if (hda2 == null) {
                dkh.c(5, "SFDurationSkillClient", "handleTimerTimeoutMessage() No performing skilltimer found.");
                return;
            }
            if (hda2.bos() == 4) {
                if (idt2.iLS == hda2.bou() + 1) {
                    hda2.reset();
                    if (this.cos()) {
                        this.b(SFDurationSkillClient$PerformingStates.LAST_TIME);
                    } else {
                        this.Ng();
                    }
                    this.b(SFActiveSkill$SkillStates.POST_ATTACK);
                } else {
                    this.b(SFDurationSkillClient$PerformingStates.NTH_TIME);
                }
            } else if (hda2.boy()) {
                this.b(SFDurationSkillClient$PerformingStates.NTH_TIME);
            } else {
                dkh.c(5, "SFDurationSkillClient", "handleTimerTimeoutMessage() Skill '" + this.getName() + "' has invalid performing timertype: " + hda2.bos());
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

    private void b(SFDurationSkillClient$PerformingStates sFDurationSkillClient$PerformingStates) {
        this.a(sFDurationSkillClient$PerformingStates);
        if (sFDurationSkillClient$PerformingStates == SFDurationSkillClient$PerformingStates.FIRST_TIME) {
            this.eml = true;
        } else if (sFDurationSkillClient$PerformingStates == SFDurationSkillClient$PerformingStates.LAST_TIME) {
            this.eml = false;
        }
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
                dkh.c(5, "SFDurationSkillClient", "startSessionConstraints() Constraint " + i2 + " is a session constraint but is not a performing constraint.");
                dkh.c(5, "SFDurationSkillClient", "startSessionConstraints() " + this.dMO[i2]);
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

