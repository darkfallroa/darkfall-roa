// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SpellAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class fgg
extends lqx {
    public fgg(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 3.0;
    }

    @Override
    public boolean execute() {
        this.WU.cud();
        this.WU.csH();
        this.WU.cuk();
        if (!this.WU.ctl().pJ()) {
            return false;
        }
        this.cqu();
        if (this.cqe()) {
            return true;
        }
        if (this.cqo()) {
            return true;
        }
        if (this.cpQ()) {
            return true;
        }
        if (this.pl(false)) {
            return true;
        }
        this.cpM();
        return this.cqm();
    }

    @Override
    public SFVector3 em() {
        return this.WU.ctl().pB();
    }

    @Override
    public void initialize() {
        this.WU.cug();
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_BUFF_RANGE_MAGIC) {
            this.WU.a(true, SFAICombatController$SpellAttackType.BUFF_RANGE);
        }
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_HEAL_RANGE_MAGIC) {
            this.WU.a(true, SFAICombatController$SpellAttackType.HEAL_RANGE);
        }
        this.cqt();
    }

    @Override
    public String name() {
        return "SUPPORT RANGE MAGIC";
    }

    @Override
    public boolean gP() {
        return true;
    }

    @Override
    public boolean en() {
        return true;
    }
}

