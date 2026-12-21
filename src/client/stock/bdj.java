// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;

public class bdj
extends bdf {
    public bdj(SFAIMonster sFAIMonster) {
        super(sFAIMonster);
    }

    @Override
    protected SFAITactic$SFAITacticType czc() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbw();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbv();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.dbx();
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType dbv() {
        if (this.ikg.cte().cxu() == null) {
            return null;
        }
        if (this.ikg.cte().cxu().dow()) {
            if (SFAIConstants.dkv() < 0.2 && this.ikg.csj()) {
                return SFAITactic$SFAITacticType.TACTIC_SIMPLE_WATER_AGGRESSIVE_MELEE;
            }
            if (this.ikg.csk()) {
                return SFAITactic$SFAITacticType.TACTIC_ANTITANK_WATER_AGGRESSIVE_MELEE;
            }
            return null;
        }
        if (this.ikg.csj()) {
            return SFAITactic$SFAITacticType.TACTIC_COMPLEX_WATER_AGGRESSIVE_MELEE;
        }
        return null;
    }

    private SFAITactic$SFAITacticType dbw() {
        if (!this.ikg.cuy()) {
            return SFAITactic$SFAITacticType.TACTIC_WATER_FLEE;
        }
        if (this.ikg.cte().cxu() == null ? SFAIConstants.dkv() < 0.1 : !this.ikg.abx(this.ikg.cte().cbw()) && SFAIConstants.dkv() < 0.8) {
            return SFAITactic$SFAITacticType.TACTIC_WATER_FLEE;
        }
        return null;
    }

    private SFAITactic$SFAITacticType dbx() {
        return SFAITactic$SFAITacticType.TACTIC_WATER_IDLE;
    }
}

