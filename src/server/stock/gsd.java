// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAIDiggerIdleTactic$SFAITeleportState;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class gsd
extends lqx {
    private final fjl ki;
    private final double StartTime;
    private boolean hCD;
    private SFVector3 gfc;
    private SFAIDiggerIdleTactic$SFAITeleportState hCE;

    public gsd(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType, boolean bl2) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 4.0;
        this.StartTime = this.WU.ayN().TotalTime;
        this.hCD = false;
        if (!bl2 && this.WU.ctF()) {
            this.WU.hl(65908);
            int n2 = (int)(this.WU.getGUID().getGUID() + (long)(31 * lft.kYt));
            this.WU.Mh(n2);
            ie.fF().a(n2, lft.kYt, this.WU.getPosition().createCopy(), this.WU.getRotation().bPd());
            this.ki = new fjl(n2, 4.0, 0.0, -0.3f, -2.5f);
            this.ki.ax(1.0);
        } else {
            this.ki = null;
        }
        this.WU.HY(2);
    }

    private SFVector3 aQn() {
        if (this.WU.ctl().pB() == null) {
            return null;
        }
        SFVector3 sFVector3 = this.WU.ctl().pB().createCopy();
        float f2 = (float)(Math.PI * 2 * hpf.btR());
        float f3 = 1.0f + hpf.btS();
        sFVector3.x = (float)((double)sFVector3.x + (double)f3 * Math.cos(f2));
        sFVector3.y += 1.0f;
        sFVector3.z = (float)((double)sFVector3.z + (double)f3 * Math.sin(f2));
        return sFVector3;
    }

    void bjc() {
        this.WU.a("Digger teleport random", null, -1, false);
        this.hCE = SFAIDiggerIdleTactic$SFAITeleportState.COMPLETED;
    }

    void bQ(SFVector3 sFVector3) {
        this.WU.a("Digger teleport on target", sFVector3, -1, false);
        this.hCE = SFAIDiggerIdleTactic$SFAITeleportState.COMPLETED;
    }

    @Override
    public boolean a(SFVector3 sFVector3, boolean bl2) {
        if (this.hCE != SFAIDiggerIdleTactic$SFAITeleportState.WAITING) {
            return false;
        }
        if (this.gfc == null) {
            return false;
        }
        if (!this.gfc.equals(sFVector3)) {
            return false;
        }
        if (bl2) {
            this.bQ(this.gfc);
        } else {
            this.bjc();
        }
        return true;
    }

    @Override
    public boolean execute() {
        if (this.ki != null) {
            this.ki.b(this.WU.getPosition(), true);
        }
        if (this.WU.ctE()) {
            if (this.WU.ayN().TotalTime < this.StartTime + 0.8) {
                return this.cqm();
            }
            if (!this.hCD) {
                this.WU.hl(65908);
                this.hCD = true;
            }
        }
        if (this.WU.ayN().TotalTime < this.StartTime + 2.5) {
            return true;
        }
        this.WU.cud();
        this.WU.cuj();
        if (this.WU.ayN().TotalTime < this.StartTime + 3.0) {
            return true;
        }
        if (this.hCE == SFAIDiggerIdleTactic$SFAITeleportState.READY) {
            this.gfc = this.aQn();
            if (!this.WU.dj(this.gfc)) {
                this.bjc();
            } else {
                this.hCE = SFAIDiggerIdleTactic$SFAITeleportState.WAITING;
            }
        }
        return this.cqm();
    }

    @Override
    public SFVector3 em() {
        return null;
    }

    @Override
    public void initialize() {
        this.WU.a(false, null);
        this.cqt();
        this.hCE = SFAIDiggerIdleTactic$SFAITeleportState.READY;
    }

    @Override
    public String name() {
        return "DIGGER IDLE";
    }

    @Override
    public boolean en() {
        return true;
    }
}

