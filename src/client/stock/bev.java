// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFVector3;

public final class bev
extends SFAITactic {
    private SFVector3 ego;
    public boolean isc;

    public bev(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 1.0;
        this.isu = true;
    }

    @Override
    public boolean ddu() {
        this.dfo();
        return true;
    }

    private SFVector3 dea() {
        if (this.ikg.cte().cbw() == null) {
            return null;
        }
        this.ego = this.ikg.cte().cbw().createCopy();
        float f = (float)(Math.PI * 2 * SFAIConstants.dkv());
        float f2 = 1.0f + SFAIConstants.dkw();
        this.ego.x = (float)((double)this.ego.x + (double)f2 * Math.cos(f));
        this.ego.y += 1.0f;
        this.ego.z = (float)((double)this.ego.z + (double)f2 * Math.sin(f));
        return this.ego;
    }

    @Override
    public boolean aac(SFVector3 sFVector3, boolean bl) {
        if (!this.ego.equals(sFVector3)) {
            return false;
        }
        if (bl) {
            this.ikg.aaa("Shade teleport on target", sFVector3, SFSpecialEffectConstants.yhe, false);
            this.ikg.aag(SFSpecialEffectConstants.yhf, sFVector3);
        } else {
            this.isc = true;
        }
        return true;
    }

    @Override
    public SFVector3 ddv() {
        return null;
    }

    @Override
    public void initialize() {
        this.isc = !this.ikg.aby(this.dea());
    }

    @Override
    public String ddw() {
        return "SHADE TELEPORT";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

