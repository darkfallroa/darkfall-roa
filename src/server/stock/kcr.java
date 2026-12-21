// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIWaterMovementState$PairDirection;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class kcr
extends lqx {
    public kcr(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 25.0;
    }

    @Override
    public boolean execute() {
        this.WU.cud();
        this.WU.cuj();
        if (!this.WU.l(this.WU.lDg.Qu(), 40.0f)) {
            return false;
        }
        this.WU.lDg.cY(this.WU.ctl().ao(30.0f));
        return this.cqp();
    }

    @Override
    public SFVector3 em() {
        return null;
    }

    @Override
    public void initialize() {
        this.WU.a(false, null);
        this.cqt();
        this.WU.lDg.a(this.WU.getPosition(), 20.0f, 20.0f, 8.0f, 5.0f);
        this.WU.lDg.a(SFAIWaterMovementState$PairDirection.OPPOSITE);
    }

    @Override
    public String name() {
        return "SWIM SPIRAL";
    }

    @Override
    public boolean en() {
        return true;
    }
}

