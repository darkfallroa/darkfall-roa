// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$PhysicalAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class bvl
extends lqx {
    public bvl(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 5.0;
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
        if (this.cqo()) {
            return true;
        }
        if (!this.cqq() && this.cpR()) {
            return true;
        }
        if (this.cpS()) {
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
        this.WU.cuh();
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_COWARD_MELEE) {
            this.WU.a(true, null);
        }
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_ANTITANK_COWARD_MELEE) {
            this.WU.a(true, null, SFAICombatController$PhysicalAttackType.ANTITANK);
        }
        this.cqt();
    }

    @Override
    public String name() {
        return "COWARD MELEE";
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

