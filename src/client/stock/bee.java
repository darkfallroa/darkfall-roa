// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SpellAttackType;
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIAirMovementState$PairDirection;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class bee
extends SFAITactic {
    public bee(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 40.0;
    }

    @Override
    public boolean ddu() {
        this.ikg.cvf();
        this.ikg.cru();
        this.ikg.cvm();
        this.dfw();
        if (!this.ikg.aab(this.ikg.ifq.dbz(), 160.0f)) {
            return false;
        }
        if (!this.ikg.cte().cye()) {
            return false;
        }
        this.ikg.ifq.aaa(this.isr, 85.0f, 15.0f, 10.0f, 0.0f);
        this.aep(0.4f);
        return this.dez();
    }

    @Override
    public SFVector3 ddv() {
        return this.ikg.cte().cbw();
    }

    @Override
    public void czk() {
        this.ikg.aag(16, 30.0f);
        this.ikg.ifq.dcc();
    }

    @Override
    public void initialize() {
        this.ikg.cvi();
        this.ikg.aaa(true, SFAICombatController$SpellAttackType.OFFENSIVE_SHORT_RANGE);
        this.dfv();
        this.ikg.aag(16, 10.0f);
        this.ikg.ifq.dcd();
        this.ikg.stop();
        this.ikg.ifq.aaa(SFAIAirMovementState$PairDirection.SIMILAR);
    }

    @Override
    public String ddw() {
        return "FLY STOP";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

