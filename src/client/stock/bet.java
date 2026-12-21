// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class bet
extends SFAITactic {
    public bet(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 10.0;
    }

    @Override
    public boolean ddu() {
        this.ikg.cvf();
        this.dfk();
        this.dfw();
        if (this.dfq()) {
            return true;
        }
        if (this.dfm()) {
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
        this.ikg.aaa(false, null);
        this.dfv();
    }

    @Override
    public String ddw() {
        return "SEARCH & DESTROY";
    }

    @Override
    public boolean ddy() {
        return false;
    }
}

