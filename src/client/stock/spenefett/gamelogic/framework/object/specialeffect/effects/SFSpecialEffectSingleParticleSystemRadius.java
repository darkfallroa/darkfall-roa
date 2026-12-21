// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectSingleParticleSystem;

public class SFSpecialEffectSingleParticleSystemRadius
extends SFSpecialEffectSingleParticleSystem {
    private boolean RadiusApplied = false;

    SFSpecialEffectSingleParticleSystemRadius() {
        this.EffectClassType = 106;
    }

    @Override
    protected void initializeSpecialEffect() {
        float f = this.getPowerRadius();
        if (!this.RadiusApplied && f > 0.0f) {
            this.setOffsetScale(this.getOffsetScale() * f);
            this.RadiusApplied = true;
        }
        super.initializeSpecialEffect();
    }
}

