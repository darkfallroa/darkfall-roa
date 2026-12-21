// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SpellAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class bey
extends SFAITactic {
    public bey(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 3.0;
    }

    @Override
    public boolean ddu() {
        this.ikg.cvf();
        this.ikg.cru();
        this.ikg.cvm();
        this.dfw();
        if (this.dfg()) {
            return true;
        }
        if (this.dfq()) {
            return true;
        }
        if (this.det()) {
            return true;
        }
        return this.dfo();
    }

    @Override
    public SFVector3 ddv() {
        return null;
    }

    @Override
    public void initialize() {
        this.ikg.cvi();
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_BUFF_SELF_MAGIC) {
            this.ikg.aaa(true, SFAICombatController$SpellAttackType.BUFF_SELF);
        }
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_HEAL_SELF_MAGIC) {
            this.ikg.aaa(true, SFAICombatController$SpellAttackType.HEAL_SELF);
        }
        this.dfv();
    }

    @Override
    public String ddw() {
        return "SUPPORT SELF MAGIC";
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

