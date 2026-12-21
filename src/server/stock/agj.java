// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;

public class agj
extends ggh {
    public agj(lzi lzi2) {
        super(lzi2);
    }

    @Override
    protected SFAITactic$SFAITacticType vs() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.vu();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.vt();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.vv();
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType vt() {
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (this.WU.ctl().py().bZS()) {
            if (hpf.btR() < 0.2 && this.WU.csW()) {
                return SFAITactic$SFAITacticType.TACTIC_SIMPLE_WATER_AGGRESSIVE_MELEE;
            }
            if (this.WU.csX()) {
                return SFAITactic$SFAITacticType.TACTIC_ANTITANK_WATER_AGGRESSIVE_MELEE;
            }
            return null;
        }
        if (this.WU.csW()) {
            return SFAITactic$SFAITacticType.TACTIC_COMPLEX_WATER_AGGRESSIVE_MELEE;
        }
        return null;
    }

    private SFAITactic$SFAITacticType vu() {
        if (!this.WU.ctX()) {
            return SFAITactic$SFAITacticType.TACTIC_WATER_FLEE;
        }
        if (this.WU.ctl().py() == null ? hpf.btR() < 0.1 : !this.WU.di(this.WU.ctl().pB()) && hpf.btR() < 0.8) {
            return SFAITactic$SFAITacticType.TACTIC_WATER_FLEE;
        }
        return null;
    }

    private SFAITactic$SFAITacticType vv() {
        return SFAITactic$SFAITacticType.TACTIC_WATER_IDLE;
    }
}

