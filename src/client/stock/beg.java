// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SpellAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class beg
extends SFAITactic {
    public beg(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 1.0;
    }

    @Override
    public boolean ddu() {
        this.ikg.cvf();
        this.ikg.cru();
        this.ikg.cvm();
        if (!this.ikg.cte().cye()) {
            return false;
        }
        this.dfk();
        this.dfw();
        this.dfd();
        this.dep();
        return this.dfo();
    }

    @Override
    public SFVector3 ddv() {
        return null;
    }

    @Override
    public void initialize() {
        this.ikg.cvi();
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_FRENZY_MAGIC_LONG) {
            this.ikg.aaa(true, SFAICombatController$SpellAttackType.OFFENSIVE_LONG_RANGE);
        } else {
            this.ikg.aaa(true, SFAICombatController$SpellAttackType.OFFENSIVE_SHORT_RANGE);
        }
        this.dfv();
    }

    @Override
    public String ddw() {
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_FRENZY_MAGIC_LONG) {
            return "FRENZY MAGIC LONG";
        }
        return "FRENZY MAGIC SHORT";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

