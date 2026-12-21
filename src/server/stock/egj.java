// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;

public class egj
extends ggh {
    public egj(lzi lzi2) {
        super(lzi2);
    }

    @Override
    protected SFAITactic$SFAITacticType vs() {
        SFAITactic$SFAITacticType sFAITactic$SFAITacticType = null;
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.aCm();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.aCn();
        }
        if (sFAITactic$SFAITacticType == null) {
            sFAITactic$SFAITacticType = this.aCo();
        }
        return sFAITactic$SFAITacticType;
    }

    private SFAITactic$SFAITacticType aCm() {
        if (this.WU.ctl().py() == null) {
            return null;
        }
        if (!this.WU.csW()) {
            return null;
        }
        if (this.hjO == null) {
            return null;
        }
        if (hpf.btR() < 0.2) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_SWIMATTACK;
    }

    private SFAITactic$SFAITacticType aCn() {
        if (this.hjO == null) {
            return SFAITactic$SFAITacticType.TACTIC_SWIMSPIRAL;
        }
        if (this.hjO instanceof kcr) {
            return null;
        }
        if (this.hjO instanceof ifv) {
            return null;
        }
        if (hpf.btR() < 0.8) {
            return null;
        }
        return SFAITactic$SFAITacticType.TACTIC_SWIMSPIRAL;
    }

    private SFAITactic$SFAITacticType aCo() {
        return SFAITactic$SFAITacticType.TACTIC_SWIMRANDOM;
    }
}

