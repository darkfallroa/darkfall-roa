// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SpellAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class bej
extends SFAITactic {
    public bej(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 5.0;
    }

    @Override
    public boolean ddu() {
        this.ikg.cvf();
        this.ikg.cru();
        this.ikg.cvm();
        if (this.dfs()) {
            return false;
        }
        if (!this.ikg.cte().cye()) {
            return false;
        }
        this.dfk();
        this.dfw();
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_HITANDRUN_RANGE && this.dfa()) {
            return true;
        }
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_HITANDRUN_MAGIC && this.dfc()) {
            return true;
        }
        if (this.dfq()) {
            return true;
        }
        if (this.deq()) {
            return true;
        }
        if (this.dew()) {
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
        return null;
    }

    @Override
    public void initialize() {
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_HITANDRUN_RANGE) {
            this.ikg.cvk();
            this.ikg.aaa(true, null);
        }
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_HITANDRUN_MAGIC) {
            this.ikg.cvi();
            this.ikg.aaa(true, SFAICombatController$SpellAttackType.OFFENSIVE_LONG_RANGE);
        }
        this.dfv();
    }

    @Override
    public String ddw() {
        switch (this.isw) {
            case TACTIC_HITANDRUN_RANGE: {
                return "HIT AND RUN RANGE";
            }
            case TACTIC_HITANDRUN_MAGIC: {
                return "HIT AND RUN MAGIC";
            }
        }
        return "HIT AND RUN";
    }

    @Override
    public boolean ddz() {
        return true;
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

