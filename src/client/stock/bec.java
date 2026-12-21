// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIAirMovementState$PairDirection;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;

public class bec
extends bed {
    public bec(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType, boolean bl) {
        super(sFAIMonster, sFAITactic$SFAITacticType, bl);
        this.ist = 15.0;
        this.iru = -1.0f;
        this.irv = -15.0f;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.ikg.ifq.aaa(this.ikg.getPosition(), 85.0f, -15.0f, 35.0f, 0.0f);
        this.ikg.ifq.aaa(SFAIAirMovementState$PairDirection.DIRECT);
    }

    @Override
    public String ddw() {
        return "FLY SPIRAL DOWN";
    }
}

