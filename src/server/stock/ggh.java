// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public abstract class ggh {
    protected lqx hjO;
    protected lzi WU;
    protected double hjP = 0.0;
    protected boolean hjQ;

    protected abstract SFAITactic$SFAITacticType vs();

    public ggh(lzi lzi2) {
        this.WU = lzi2;
        this.hjO = null;
    }

    public void aeF() {
    }

    public void aeG() {
    }

    public void aeE() {
    }

    public void bdQ() {
        if (this.hjO != null) {
            this.hjO.cpy();
        }
    }

    public void t(kfz kfz2) {
        if (this.hjO == null) {
            return;
        }
        if (kfz2.equals(this.WU.ctl().py())) {
            this.hjO.cpz();
        }
    }

    public void terminate() {
        this.WU = null;
        if (this.hjO != null) {
            this.hjO.terminate();
        }
        this.hjO = null;
    }

    public void z(SFGameTime sFGameTime) {
        if (this.hjO != null && !this.hjO.execute()) {
            this.end();
        }
    }

    public void P(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime < this.hjP) {
            return;
        }
        if (this.hjO != null) {
            this.hjO.end();
        }
        if (!this.WU.ctl().px()) {
            return;
        }
        this.WU.ctl().g(this.WU.ayN());
        this.WU.ctl().pw();
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = this.vs();
        if (this.hjO == null || this.hjO.cpK() != sFAITactic$SFAITacticType) {
            this.hjO = lqx.a(sFAITactic$SFAITacticType, this.WU, this.hjO == null);
        }
        this.hjO.initialize();
        this.hjO.cqr();
        this.hjO.cpP();
        double d2 = hpf.btR();
        if (this.hjO.cpx()) {
            d2 = 0.0;
        }
        this.hjP = sFGameTime.TotalTime + (d2 + 1.0) * this.hjO.cpJ();
        if (this.hjO.gP()) {
            this.WU.d(this.hjO.em(), false);
        } else if (this.hjO.aAh()) {
            this.WU.d(this.hjO.em(), true);
        } else if (this.hjO.aDH()) {
            this.WU.pJ(false);
        } else if (this.hjO.rb()) {
            this.WU.pJ(true);
        }
    }

    public boolean a(SFVector3 sFVector3, boolean bl2) {
        if (this.hjO == null) {
            return false;
        }
        return this.hjO.a(sFVector3, bl2);
    }

    public boolean bdR() {
        return this.hjQ;
    }

    protected void end() {
        this.hjP = 0.0;
    }
}

