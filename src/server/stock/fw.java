// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class fw
extends lqx {
    private final fjl ki;
    private double kj;

    public fw(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 7.0;
        int n2 = (int)(this.WU.getGUID().getGUID() + (long)(31 * lft.kYr));
        this.WU.Mh(n2);
        ie.fF().a(n2, lft.kYr, this.WU.getPosition().createCopy(), this.WU.getRotation().bPd());
        this.ki = new fjl(n2, 1.5, 0.5, -15.0f, 0.0f);
    }

    @Override
    public boolean execute() {
        this.WU.cud();
        this.WU.csH();
        this.WU.cuk();
        this.cqi();
        this.cqu();
        if (this.WU.ctl().py() == null) {
            return false;
        }
        if (this.lrS < 4.0f) {
            this.kj = this.WU.ayN().TotalTime;
        } else if (this.WU.ayN().TotalTime > this.kj + this.ki.aQr() + this.ki.getDuration()) {
            return false;
        }
        if (!this.WU.lDf.abG() && this.ki.bg(this.WU.getPosition())) {
            this.WU.a(lut.lyU, this.ki.aQq());
        }
        this.v(this.WU.ctl().py());
        return this.cqm();
    }

    @Override
    public SFVector3 em() {
        return null;
    }

    @Override
    public void i(double d2) {
        if (d2 < this.ki.getDuration() - this.ki.aQr()) {
            this.end();
        }
    }

    @Override
    public void initialize() {
        this.WU.cuh();
        this.WU.a(true, null);
        this.cqt();
        this.kj = this.WU.ayN().TotalTime;
    }

    @Override
    public String name() {
        return "DUEL MELEE";
    }

    @Override
    public void end() {
        if (this.ki.aQp()) {
            this.WU.a(lut.lyV, this.ki.aQq());
        }
    }

    @Override
    public boolean en() {
        return true;
    }
}

