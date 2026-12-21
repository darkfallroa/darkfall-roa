// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIWaterMovementState$PairDirection;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class ifv
extends lqx {
    public ifv(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 25.0;
    }

    @Override
    public boolean execute() {
        this.WU.cud();
        this.WU.csH();
        this.WU.cuk();
        this.cqu();
        if (!this.WU.l(this.WU.lDg.Qu(), 40.0f)) {
            return false;
        }
        if (!this.WU.ctl().pJ()) {
            return false;
        }
        this.WU.lDg.cY(this.WU.ctl().ao(30.0f));
        boolean bl2 = this.lrR > 40.0f ? this.WU.lDg.a(this.lrU, 20.0f, 1.0f, 10.0f, 0.0f) : this.WU.lDg.a(this.lrU, 10.0f, 1.5f * hpf.btS() * 1.0f, 6.0f, 0.0f);
        if (!bl2) {
            return false;
        }
        this.WU.lDg.a(SFAIWaterMovementState$PairDirection.SIMILAR);
        this.kh(5.0f);
        return this.cqp();
    }

    @Override
    public SFVector3 em() {
        return this.WU.ctl().pB();
    }

    @Override
    public void initialize() {
        this.WU.cuh();
        this.WU.a(true, null);
        this.cqt();
    }

    @Override
    public String name() {
        return "SWIM ATTACK";
    }

    @Override
    public boolean en() {
        return true;
    }
}

