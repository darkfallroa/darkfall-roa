// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class bdx
extends SFAITactic {
    public bdx(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 9.0;
    }

    @Override
    public boolean ddu() {
        if (!this.ikg.cte().cye()) {
            return false;
        }
        this.ikg.cvf();
        this.ikg.cru();
        this.ikg.cvm();
        this.dfk();
        this.dfw();
        this.der();
        if (this.dfn()) {
            return true;
        }
        if (this.dfs()) {
            return false;
        }
        if (this.dfq()) {
            return true;
        }
        if (this.dew()) {
            return true;
        }
        if (this.agt(false)) {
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
        this.ikg.aaa(true, null);
        this.dfv();
    }

    @Override
    public String ddw() {
        return "FIND COVER";
    }

    @Override
    public boolean ded() {
        return true;
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

