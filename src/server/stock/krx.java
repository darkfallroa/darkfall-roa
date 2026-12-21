// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$PhysicalAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class krx
extends lqx {
    private float lHd;

    public krx(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 6.0;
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
        if (this.kv(this.lHd)) {
            return true;
        }
        if (this.cpL()) {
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
        this.lHd = 1.0f;
        this.WU.cuh();
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_ANTITANK_WATER_AGGRESSIVE_MELEE) {
            this.WU.a(true, null, SFAICombatController$PhysicalAttackType.ANTITANK);
        } else {
            this.lHd = 0.2f;
            if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_COMPLEX_WATER_AGGRESSIVE_MELEE && this.cqA()) {
                this.WU.a(true, null, SFAICombatController$PhysicalAttackType.DISARM);
            } else {
                this.WU.a(true, null);
            }
        }
        this.cqt();
    }

    @Override
    public String name() {
        return "WATER AGGRESSIVE MELEE";
    }

    @Override
    public boolean en() {
        return true;
    }
}

