// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshBezierStacker;

public class SFSpecialEffectMeshBezierStackerRadius
extends SFSpecialEffectMeshBezierStacker {
    private boolean RadiusApplied = false;

    SFSpecialEffectMeshBezierStackerRadius() {
        this.EffectClassType = 105;
    }

    @Override
    protected void initializeSpecialEffect() {
        float f = this.getPowerRadius();
        if (!this.RadiusApplied && f > 0.0f) {
            this.setMinStartScale(this.getMinStartScale() * f);
            this.setMaxStartScale(this.getMaxStartScale() * f);
            this.setMinMidScale(this.getMinMidScale() * f);
            this.setMaxMidScale(this.getMaxMidScale() * f);
            this.setMinEndScale(this.getMinEndScale() * f);
            this.setMaxEndScale(this.getMaxEndScale() * f);
            this.RadiusApplied = true;
        }
        super.initializeSpecialEffect();
    }
}

