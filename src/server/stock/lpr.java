// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIAirMovementState$PairDirection;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class lpr
extends lqx {
    private SFVector3 lqB;
    private final int lqC;
    private final int lqD;
    private final float jQn;
    private final float lqE;
    private final double lqF;
    private double lqG;

    public lpr(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 14.0;
        this.lrX = true;
        this.lqC = hsj.bvG().getType("Cold Damage");
        this.lqD = hsj.bvG().getType("Impact Damage");
        this.jQn = 35.0f;
        this.lqE = 30.0f;
        this.lqF = 1.0 + 0.3 * hpf.btR();
    }

    @Override
    public boolean execute() {
        this.WU.cud();
        this.WU.cuj();
        if (!this.WU.l(this.WU.lDe.abF(), 160.0f)) {
            return false;
        }
        if (this.WU.ayN().TotalTime > this.lqG + this.lqF) {
            this.lqG = this.WU.ayN().TotalTime;
            Collection collection = this.WU.ctl().f(this.lqB, this.lqE);
            for (kfz kfz2 : collection) {
                if (kfz2.bZS()) {
                    this.WU.a(kfz2, this.lqD, this.jQn);
                    continue;
                }
                this.WU.a(kfz2, this.lqC, this.jQn);
            }
        }
        this.WU.lDe.b(this.lqB, 85.0f, -15.0f, 25.0f, 0.0f);
        this.WU.lDe.a(SFAIAirMovementState$PairDirection.DIRECT);
        return this.pk(false);
    }

    @Override
    public SFVector3 em() {
        return this.WU.ctl().pB();
    }

    @Override
    public void initialize() {
        this.WU.a(false, null);
        this.cqt();
        this.WU.stop();
        this.lqB = this.WU.ctl().pB().createCopy();
        float f2 = this.WU.ctu().g(this.lqB, 85.0f);
        if (f2 != -3.4028235E38f) {
            this.lqB.y = f2;
        }
        this.WU.a(lut.lyS, this.lqB);
        this.lqG = this.WU.ayN().TotalTime;
    }

    @Override
    public String name() {
        return "FLY DIVE";
    }

    @Override
    public boolean en() {
        return true;
    }
}

