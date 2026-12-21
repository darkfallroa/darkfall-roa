// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.util.SFVector3;

public final class kon
extends lqx {
    public kon(lzi lzi2, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.WU = lzi2;
        this.lrZ = sFAITactic$SFAITacticType;
        this.lrW = 15.0;
        this.lrX = true;
        if (sFAITactic$SFAITacticType == SFAITactic$SFAITacticType.TACTIC_SHADE_HIDE_AND_TELEPORT) {
            this.WU.a("Shade teleport random", null, lut.lyK, false);
        } else {
            this.WU.cue();
        }
    }

    @Override
    public boolean execute() {
        this.cqm();
        return true;
    }

    @Override
    public SFVector3 em() {
        return null;
    }

    @Override
    public void initialize() {
        this.WU.a(lut.lyM, this.WU.getPosition());
        this.WU.pL(false);
        this.WU.pK(false);
        float f2 = this.WU.cts().bZF();
        f2 += 0.15f;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        this.WU.g(352, Float.valueOf(f2 * this.WU.cts().bZE()));
    }

    @Override
    public void end() {
        this.WU.pL(true);
        this.WU.pK(true);
    }

    @Override
    public String name() {
        if (this.lrZ == SFAITactic$SFAITacticType.TACTIC_SHADE_HIDE_AND_TELEPORT) {
            return "SHADE HIDE & TELEPORT";
        }
        return "SHADE HIDE";
    }

    @Override
    public boolean en() {
        return true;
    }
}

