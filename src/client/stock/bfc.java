// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$PhysicalAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class bfc
extends SFAITactic {
    private float ita;

    public bfc(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 6.0;
    }

    @Override
    public boolean ddu() {
        this.ikg.cvf();
        this.ikg.cru();
        this.ikg.cvm();
        if (!this.ikg.cte().cye()) {
            return false;
        }
        this.dfw();
        if (this.aeq(this.ita)) {
            return true;
        }
        if (this.deo()) {
            return true;
        }
        this.dep();
        return this.dfo();
    }

    @Override
    public SFVector3 ddv() {
        return this.ikg.cte().cbw();
    }

    @Override
    public void initialize() {
        this.ita = 1.0f;
        this.ikg.cvj();
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_ANTITANK_WATER_AGGRESSIVE_MELEE) {
            this.ikg.aaa(true, null, SFAICombatController$PhysicalAttackType.ANTITANK);
        } else {
            this.ita = 0.2f;
            if (this.isw == SFAITactic$SFAITacticType.TACTIC_COMPLEX_WATER_AGGRESSIVE_MELEE && this.dgc()) {
                this.ikg.aaa(true, null, SFAICombatController$PhysicalAttackType.DISARM);
            } else {
                this.ikg.aaa(true, null);
            }
        }
        this.dfv();
    }

    @Override
    public String ddw() {
        return "WATER AGGRESSIVE MELEE";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

