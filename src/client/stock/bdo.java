// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$PhysicalAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class bdo
extends SFAITactic {
    public bdo(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 2.5;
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
        if (this.dfj()) {
            return true;
        }
        if (this.agt(true)) {
            return true;
        }
        if (this.dfq()) {
            return true;
        }
        if (this.aeo(4.0f)) {
            return true;
        }
        this.dex();
        if (this.deq()) {
            return true;
        }
        if (this.det()) {
            return true;
        }
        if (this.aeo(Float.MAX_VALUE)) {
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
        this.ikg.cvj();
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_AGGRESSIVE_MELEE) {
            if (this.dgb()) {
                this.ikg.aaa(true, null, SFAICombatController$PhysicalAttackType.DISARM);
            } else {
                this.ikg.aaa(true, null);
            }
        }
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_ANTITANK_MELEE) {
            this.ikg.aaa(true, null, SFAICombatController$PhysicalAttackType.ANTITANK);
        }
        this.dfv();
    }

    @Override
    public String ddw() {
        return "AGGRESSIVE MELEE";
    }

    @Override
    public boolean ddx() {
        return true;
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

