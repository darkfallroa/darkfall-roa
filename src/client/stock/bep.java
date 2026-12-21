// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class bep
extends SFAITactic {
    public bep(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 6.0;
    }

    @Override
    public boolean ddu() {
        if (this.dfs()) {
            return false;
        }
        this.ikg.cvf();
        this.ikg.cru();
        this.ikg.cvm();
        this.der();
        if (this.dfq()) {
            return true;
        }
        if (this.dew()) {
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
        this.ikg.aaa(true, null);
        this.dfv();
    }

    @Override
    public String ddw() {
        return "PANIC";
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

