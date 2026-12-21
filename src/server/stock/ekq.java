// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class ekq
extends lqx {
    private final fjl ki;
    private double wU;
    SFVector3 fqt;
    private boolean fqu;

    public ekq(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 4.0;
        this.lrX = true;
        int n2 = (int)(this.WU.getGUID().getGUID() + (long)(31 * lft.kYs));
        this.WU.Mh(n2);
        ie.fF().a(n2, lft.kYs, this.WU.getPosition().createCopy(), this.WU.getRotation().bPd());
        this.ki = new fjl(n2, 2.0, 0.5, -15.0f, 6.0f + 2.0f * hpf.btS());
    }

    @Override
    public boolean execute() {
        this.cqi();
        if (this.ki.bg(this.fqt)) {
            this.wU = this.WU.ayN().TotalTime;
            this.fqu = true;
            this.WU.a(lut.lyT, this.fqt);
        }
        if (this.fqu && this.WU.ayN().TotalTime > this.wU + 0.9) {
            this.WU.a(this.WU.ctl().py(), hsj.bvG().getType("Cold Damage"), 30.0f + 10.0f * hpf.btS());
            this.fqu = false;
        }
        this.cpM();
        return this.cqm();
    }

    @Override
    public SFVector3 em() {
        return null;
    }

    @Override
    public void i(double d2) {
    }

    @Override
    public void initialize() {
        this.cqt();
        this.fqu = false;
        this.fqt = this.WU.ctl().pB().createCopy();
        SFVector3 sFVector3 = this.WU.ctl().pG();
        sFVector3.y = 0.0f;
        if (sFVector3.length() > 1.0f) {
            sFVector3.normalize();
            sFVector3.multiply(2.0f);
        } else {
            double d2 = hpf.btR() * Math.PI * 2.0;
            sFVector3.x = (float)Math.cos(d2);
            sFVector3.z = (float)Math.sin(d2);
        }
        this.fqt.add(sFVector3);
    }

    @Override
    public String name() {
        return "DUEL MAGIC";
    }

    @Override
    public void end() {
        if (this.ki.aQp()) {
            this.WU.a(lut.lyT, this.fqt);
        }
    }

    @Override
    public boolean en() {
        return true;
    }
}

