// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SpellAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class hoe
extends lqx {
    public hoe(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 1.0;
    }

    @Override
    public boolean execute() {
        this.WU.cud();
        this.WU.csH();
        this.WU.cuk();
        if (!this.WU.ctl().pJ()) {
            return false;
        }
        this.cqi();
        this.cqu();
        this.cqa();
        this.cpM();
        return this.cqm();
    }

    @Override
    public SFVector3 em() {
        return null;
    }

    @Override
    public void initialize() {
        this.WU.cug();
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_FRENZY_MAGIC_LONG) {
            this.WU.a(true, SFAICombatController$SpellAttackType.OFFENSIVE_LONG_RANGE);
        } else {
            this.WU.a(true, SFAICombatController$SpellAttackType.OFFENSIVE_SHORT_RANGE);
        }
        this.cqt();
    }

    @Override
    public String name() {
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_FRENZY_MAGIC_LONG) {
            return "FRENZY MAGIC LONG";
        }
        return "FRENZY MAGIC SHORT";
    }

    @Override
    public boolean en() {
        return true;
    }
}

