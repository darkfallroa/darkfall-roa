// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$PhysicalAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class ewl
extends lqx {
    private final fjl ki;
    private final double StartTime;
    private boolean fFR;
    private boolean fFS;
    private boolean fFT;

    public ewl(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType, boolean bl2) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 2.3;
        this.StartTime = this.WU.ayN().TotalTime;
        this.WU.hl(65907);
        if (this.WU.ctF()) {
            int n2 = (int)(this.WU.getGUID().getGUID() + (long)(31 * lft.kYt));
            this.WU.Mh(n2);
            ie.fF().a(n2, lft.kYt, this.WU.getPosition().createCopy(), this.WU.getRotation().bPd());
            this.ki = new fjl(n2, 0.5, 0.0, -2.5f, -0.3f);
        } else {
            this.ki = null;
        }
        this.fFR = false;
    }

    @Override
    public void i(double d2) {
        if (d2 < 1.5) {
            this.fFT = true;
        }
    }

    @Override
    public boolean execute() {
        if (this.ki != null) {
            this.ki.b(this.WU.getPosition(), true);
        }
        if (this.WU.ayN().TotalTime < this.StartTime + 1.8) {
            return this.cpM();
        }
        if (!this.fFS) {
            if (this.WU.ctl().pz() > 4.0f) {
                this.WU.a(true, null, SFAICombatController$PhysicalAttackType.ALTSPECIAL);
            } else if (this.cqz()) {
                this.WU.a(true, null, SFAICombatController$PhysicalAttackType.DISARM);
            } else {
                this.WU.a(true, null);
            }
            this.fFS = true;
        }
        if (!this.fFR) {
            this.WU.HY(1);
            this.fFR = true;
        }
        this.WU.cud();
        this.WU.csH();
        this.WU.cuk();
        if (!this.WU.ctl().pJ()) {
            return false;
        }
        this.cqu();
        if (this.fFT) {
            this.cpM();
        } else {
            this.v(this.WU.ctl().py());
        }
        return this.cqm();
    }

    @Override
    public SFVector3 em() {
        return null;
    }

    @Override
    public void initialize() {
        this.WU.cuh();
        this.fFS = false;
        this.fFT = false;
        this.cqt();
    }

    @Override
    public String name() {
        return "DIGGER MELEE";
    }

    @Override
    public boolean en() {
        return true;
    }
}

