// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;

public class bdg
extends bdf {
    public bdg(SFAIMonster sFAIMonster) {
        super(sFAIMonster);
    }

    @Override
    protected SFAITactic$SFAITacticType czc() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.czl();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.czm();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.czn();
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType czl() {
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (!this.ikg.csj()) {
            return null;
        }
        if (this.ina == null) {
            return null;
        }
        if (SFAIConstants.dkv() < 0.2) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_SWIMATTACK;
    }

    private SFAITactic$SFAITacticType czm() {
        if (this.ina == null) {
            return SFAITactic$SFAITacticType.TACTIC_SWIMSPIRAL;
        }
        if (this.ina instanceof bfb) {
            return null;
        }
        if (this.ina instanceof bez) {
            return null;
        }
        if (SFAIConstants.dkv() < 0.8) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_SWIMSPIRAL;
    }

    private SFAITactic$SFAITacticType czn() {
        return SFAITactic$SFAITacticType.TACTIC_SWIMRANDOM;
    }
}

