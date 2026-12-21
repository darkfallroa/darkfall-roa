// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.util.SFVector3;

public class bel
extends SFAITactic {
    public bel(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 2.0;
    }

    @Override
    public boolean ddu() {
        this.ikg.cvf();
        this.ikg.cvl();
        if (!SFAIConstants.jac && this.abt(0.01)) {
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
        return "IDLE";
    }

    @Override
    public boolean ddy() {
        return false;
    }
}

