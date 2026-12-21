// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$PhysicalAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class beh
extends SFAITactic {
    public beh(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 1.0;
    }

    @Override
    public boolean ddu() {
        this.ikg.cvf();
        this.ikg.cru();
        this.ikg.cvm();
        if (!this.ikg.cte().cye()) {
            return false;
        }
        this.dfk();
        this.dfw();
        if (this.aau(this.ikg.cte().cxu()) && this.dfp()) {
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
        this.ikg.cvj();
        if (this.agu(false)) {
            this.ikg.aaa(true, null, SFAICombatController$PhysicalAttackType.DISARM);
        } else {
            this.ikg.aaa(true, null);
        }
        this.dfv();
    }

    @Override
    public String ddw() {
        return "FRENZY MELEE";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

