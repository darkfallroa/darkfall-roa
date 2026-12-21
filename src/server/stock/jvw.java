// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$PhysicalAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class jvw
extends lqx {
    public jvw(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 2.0;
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
        if (this.cqh()) {
            return true;
        }
        if (this.cqo()) {
            return true;
        }
        if (this.ke(4.0f)) {
            return true;
        }
        this.cpU();
        if (this.cpN()) {
            return true;
        }
        if (this.pl(true)) {
            return true;
        }
        if (this.cpQ()) {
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
        this.WU.cuh();
        if (this.cqz()) {
            this.WU.a(true, null, SFAICombatController$PhysicalAttackType.DISARM);
        } else {
            this.WU.a(true, null);
        }
        this.cqt();
    }

    @Override
    public String name() {
        return "DEFENSIVE MELEE";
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

