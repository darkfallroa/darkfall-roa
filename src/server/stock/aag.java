// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SpellAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class aag
extends lqx {
    public aag(lzi lzi2, SFAITactic$SFAITacticType sFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITacticType;
        this.lrW = 3.0;
    }

    @Override
    public boolean execute() {
        this.WU.cud();
        this.WU.csH();
        this.WU.cuk();
        this.cqu();
        if (this.cqd()) {
            return true;
        }
        if (this.cqo()) {
            return true;
        }
        if (this.cpQ()) {
            return true;
        }
        return this.cqm();
    }

    @Override
    public SFVector3 em() {
        return null;
    }

    @Override
    public void initialize() {
        this.WU.cug();
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_BUFF_SELF_MAGIC) {
            this.WU.a(true, SFAICombatController$SpellAttackType.BUFF_SELF);
        }
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_HEAL_SELF_MAGIC) {
            this.WU.a(true, SFAICombatController$SpellAttackType.HEAL_SELF);
        }
        this.cqt();
    }

    @Override
    public String name() {
        return "SUPPORT SELF MAGIC";
    }

    @Override
    public boolean rb() {
        return true;
    }

    @Override
    public boolean en() {
        return true;
    }
}

