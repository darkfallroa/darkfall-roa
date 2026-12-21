// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIAirMovementState$PairDirection;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class jqn
extends lqx {
    public jqn(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 25.0;
    }

    @Override
    public boolean execute() {
        this.WU.lDe.abL();
        this.WU.cud();
        this.WU.cuj();
        if (!this.WU.l(this.WU.lDe.abF(), 160.0f)) {
            return false;
        }
        return this.cpW();
    }

    @Override
    public SFVector3 em() {
        return null;
    }

    @Override
    public void initialize() {
        this.WU.a(false, null);
        this.cqt();
        this.WU.lDe.b(this.WU.kp(160.0f), 100.0f, 50.0f, 25.0f, 0.0f);
        this.WU.lDe.a(SFAIAirMovementState$PairDirection.RANDOM);
        this.WU.stop();
    }

    @Override
    public String name() {
        return "FLY RANDOM";
    }

    @Override
    public boolean en() {
        return true;
    }
}

