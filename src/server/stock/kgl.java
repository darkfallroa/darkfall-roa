// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SpellAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class kgl
extends lqx {
    public kgl(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 5.0;
    }

    @Override
    public boolean execute() {
        this.WU.cud();
        this.WU.csH();
        this.WU.cuk();
        if (this.cqq()) {
            return false;
        }
        if (!this.WU.ctl().pJ()) {
            return false;
        }
        this.cqi();
        this.cqu();
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_HITANDRUN_RANGE && this.cpX()) {
            return true;
        }
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_HITANDRUN_MAGIC && this.cpZ()) {
            return true;
        }
        if (this.cqo()) {
            return true;
        }
        if (this.cpN()) {
            return true;
        }
        if (this.cpT()) {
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
        return null;
    }

    @Override
    public void initialize() {
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_HITANDRUN_RANGE) {
            this.WU.cui();
            this.WU.a(true, null);
        }
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_HITANDRUN_MAGIC) {
            this.WU.cug();
            this.WU.a(true, SFAICombatController$SpellAttackType.OFFENSIVE_LONG_RANGE);
        }
        this.cqt();
    }

    @Override
    public String name() {
        switch (this.lrZ) {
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
    public boolean rb() {
        return true;
    }

    @Override
    public boolean en() {
        return true;
    }
}

