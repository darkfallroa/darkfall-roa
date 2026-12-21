// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$PhysicalAttackType;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class bdq
extends SFAITactic {
    public bdq(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 5.0;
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
        if (this.dfq()) {
            return true;
        }
        if (!this.dfs() && this.deu()) {
            return true;
        }
        if (this.dev()) {
            return true;
        }
        this.dep();
        return this.dfo();
    }

    @Override
    public SFVector3 ddv() {
        return null;
    }

    @Override
    public void initialize() {
        this.ikg.cvj();
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_COWARD_MELEE) {
            this.ikg.aaa(true, null);
        }
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_ANTITANK_COWARD_MELEE) {
            this.ikg.aaa(true, null, SFAICombatController$PhysicalAttackType.ANTITANK);
        }
        this.dfv();
    }

    @Override
    public String ddw() {
        return "COWARD MELEE";
    }

    @Override
    public boolean ddz() {
        return true;
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

