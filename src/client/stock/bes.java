// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public class bes
extends SFAITactic {
    public bes(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 4.0;
    }

    @Override
    public boolean ddu() {
        this.ikg.cvf();
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_ANTITANK_RANGE) {
            this.ikg.afy(true);
        }
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_RANGE) {
            this.ikg.cru();
        }
        this.ikg.cvm();
        if (!this.ikg.cte().cye()) {
            return false;
        }
        this.dfk();
        this.dfw();
        if (this.dfl()) {
            return true;
        }
        if (this.dfq()) {
            return true;
        }
        if (this.aen(7.5f)) {
            return true;
        }
        this.dex();
        if (this.deq()) {
            return true;
        }
        if (this.det()) {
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
        return this.ikg.cte().cbw();
    }

    @Override
    public void initialize() {
        this.ikg.cvk();
        this.ikg.aaa(true, null);
        this.dfv();
    }

    @Override
    public String ddw() {
        return "RANGE";
    }

    @Override
    public boolean dee() {
        return true;
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

