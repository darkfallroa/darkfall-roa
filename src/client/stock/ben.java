// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SpellAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class ben
extends SFAITactic {
    public ben(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 4.0;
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
        if (this.won()) {
            return true;
        }
        this.dfk();
        if (this.dff()) {
            return true;
        }
        if (this.dfq()) {
            return true;
        }
        if (this.aen(7.5f)) {
            return true;
        }
        this.dex();
        if (this.deq()) {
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
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC) {
            this.ikg.aaa(true, SFAICombatController$SpellAttackType.OFFENSIVE_LONG_RANGE);
        }
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC) {
            this.ikg.aaa(true, SFAICombatController$SpellAttackType.OFFENSIVE_SHORT_RANGE);
        }
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_DEBUFF_RANGE_MAGIC) {
            this.ikg.aaa(true, SFAICombatController$SpellAttackType.DEBUFF_RANGE);
        }
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_ANTITANK_MAGIC) {
            this.ikg.aaa(true, SFAICombatController$SpellAttackType.ANTITANK);
        }
        this.dfv();
    }

    @Override
    public String ddw() {
        switch (this.isw) {
            case TACTIC_OFFENSIVE_LONG_RANGE_MAGIC: {
                return "OFFENSIVE LONG RANGE MAGIC";
            }
            case TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC: {
                return "OFFENSIVE SHORT RANGE MAGIC";
            }
            case TACTIC_DEBUFF_RANGE_MAGIC: {
                return "OFFENSIVE DEBUFF RANGE MAGIC";
            }
            case TACTIC_ANTITANK_MAGIC: {
                return "OFFENSIVE ANTITANK RANGE MAGIC";
            }
        }
        return "OFFENSIVE RANGE MAGIC";
    }

    @Override
    public boolean dee() {
        return true;
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

