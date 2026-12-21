// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$PhysicalAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class bds
extends SFAITactic {
    public bds(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 2.0;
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
        if (this.dfq()) {
            return true;
        }
        if (this.aen(4.0f)) {
            return true;
        }
        this.dex();
        if (this.deq()) {
            return true;
        }
        if (this.agt(true)) {
            return true;
        }
        if (this.det()) {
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
        if (this.dgb()) {
            this.ikg.aaa(true, null, SFAICombatController$PhysicalAttackType.DISARM);
        } else {
            this.ikg.aaa(true, null);
        }
        this.dfv();
    }

    @Override
    public String ddw() {
        return "DEFENSIVE MELEE";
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

