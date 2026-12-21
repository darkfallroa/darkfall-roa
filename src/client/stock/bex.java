// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SpellAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class bex
extends SFAITactic {
    public bex(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 3.0;
    }

    @Override
    public boolean ddu() {
        this.ikg.cvf();
        this.ikg.cru();
        this.ikg.cvm();
        if (!this.ikg.cte().cye()) {
            return false;
        }
        this.dfw();
        if (this.dfh()) {
            return true;
        }
        if (this.dfq()) {
            return true;
        }
        if (this.det()) {
            return true;
        }
        if (this.agt(false)) {
            return true;
        }
        this.dep();
        return this.dfo();
    }

    @Override
    public SFVector3 ddv() {
        return this.ikg.cte().cbw();
    }

    @Override
    public void initialize() {
        this.ikg.cvi();
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_BUFF_RANGE_MAGIC) {
            this.ikg.aaa(true, SFAICombatController$SpellAttackType.BUFF_RANGE);
        }
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_HEAL_RANGE_MAGIC) {
            this.ikg.aaa(true, SFAICombatController$SpellAttackType.HEAL_RANGE);
        }
        this.dfv();
    }

    @Override
    public String ddw() {
        return "SUPPORT RANGE MAGIC";
    }

    @Override
    public boolean ddx() {
        return true;
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

