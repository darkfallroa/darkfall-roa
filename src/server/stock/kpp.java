// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIAirMovementState$PairDirection;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;

public class kpp
extends bex {
    public kpp(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType, boolean bl2) {
        super(lzi2, sFAITactic$SFAITacticType, bl2);
        this.lrW = 15.0;
        this.coh = -1.0f;
        this.coi = -15.0f;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.WU.lDe.b(this.WU.getPosition(), 85.0f, -15.0f, 35.0f, 0.0f);
        this.WU.lDe.a(SFAIAirMovementState$PairDirection.DIRECT);
    }

    @Override
    public String name() {
        return "FLY SPIRAL DOWN";
    }
}

