// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFVector3;

public final class beu
extends SFAITactic {
    public beu(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 15.0;
        this.isu = true;
        if (sFAITactic$SFAITacticType == SFAITactic$SFAITacticType.TACTIC_SHADE_HIDE_AND_TELEPORT) {
            this.ikg.aaa("Shade teleport random", null, SFSpecialEffectConstants.yhe, false);
        } else {
            this.ikg.cvg();
        }
    }

    @Override
    public boolean ddu() {
        this.dfo();
        return true;
    }

    @Override
    public SFVector3 ddv() {
        return null;
    }

    @Override
    public void initialize() {
        this.ikg.aag(SFSpecialEffectConstants.yhg, this.ikg.getPosition());
        this.ikg.agb(false);
        this.ikg.aga(false);
        float f = this.ikg.ctq().doi();
        f += 0.15f;
        if (f > 1.0f) {
            f = 1.0f;
        }
        this.ikg.aac(352, Float.valueOf(f * this.ikg.ctq().ctn()));
    }

    @Override
    public void czk() {
        this.ikg.agb(true);
        this.ikg.aga(true);
    }

    @Override
    public String ddw() {
        if (this.isw == SFAITactic$SFAITacticType.TACTIC_SHADE_HIDE_AND_TELEPORT) {
            return "SHADE HIDE & TELEPORT";
        }
        return "SHADE HIDE";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

