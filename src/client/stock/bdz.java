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

public class bdz
extends SFAITactic {
    public bdz(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 30.0;
    }

    @Override
    public boolean ddu() {
        this.ikg.ifq.dcg();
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
        float f = 15.0f;
        float f2 = 130.0f;
        if (this.ikg.cuc()) {
            f = 50.0f;
            f2 = 150.0f;
        }
        this.ikg.ifq.aaa(this.isr, f2, f, 25.0f, 0.0f);
        this.ikg.ifq.aaa(SFAIAirMovementState$PairDirection.SIMILAR);
        this.aep(0.3f);
        return this.dez();
    }

    @Override
    public SFVector3 ddv() {
        return this.ikg.cte().cbw();
    }

    @Override
    public void initialize() {
        this.ikg.cvi();
        this.ikg.aaa(true, SFAICombatController$SpellAttackType.OFFENSIVE_LONG_RANGE);
        this.dfv();
        this.ikg.stop();
    }

    @Override
    public String ddw() {
        return "FLY ATTACK";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

