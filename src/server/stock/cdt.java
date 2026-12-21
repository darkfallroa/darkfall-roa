// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$PhysicalAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class cdt
extends lqx {
    public cdt(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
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
        if (this.v(this.WU.ctl().py()) && this.cqn()) {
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
        this.WU.cuh();
        if (this.pm(false)) {
            this.WU.a(true, null, SFAICombatController$PhysicalAttackType.DISARM);
        } else {
            this.WU.a(true, null);
        }
        this.cqt();
    }

    @Override
    public String name() {
        return "FRENZY MELEE";
    }

    @Override
    public boolean en() {
        return true;
    }
}

