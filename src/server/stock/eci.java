// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SpellAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class eci
extends lqx {
    public eci(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 4.0;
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
        this.cqi();
        if (this.cqc()) {
            return true;
        }
        if (this.cqo()) {
            return true;
        }
        if (this.ke(7.5f)) {
            return true;
        }
        this.cpU();
        if (this.cpN()) {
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
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_LONG_RANGE_MAGIC) {
            this.WU.a(true, SFAICombatController$SpellAttackType.OFFENSIVE_LONG_RANGE);
        }
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_OFFENSIVE_SHORT_RANGE_MAGIC) {
            this.WU.a(true, SFAICombatController$SpellAttackType.OFFENSIVE_SHORT_RANGE);
        }
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_DEBUFF_RANGE_MAGIC) {
            this.WU.a(true, SFAICombatController$SpellAttackType.DEBUFF_RANGE);
        }
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_ANTITANK_MAGIC) {
            this.WU.a(true, SFAICombatController$SpellAttackType.ANTITANK);
        }
        this.cqt();
    }

    @Override
    public String name() {
        switch (this.lrZ) {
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
    public boolean aAh() {
        return true;
    }

    @Override
    public boolean en() {
        return true;
    }
}

