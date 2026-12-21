// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectLightBurn;

public class SFSpecialEffectLightBurnRadius
extends SFSpecialEffectLightBurn {
    private boolean RadiusApplied = false;

    SFSpecialEffectLightBurnRadius() {
        this.EffectClassType = 107;
    }

    @Override
    protected void initializeSpecialEffect() {
        float f = this.getPowerRadius();
        if (!this.RadiusApplied && f > 0.0f) {
            this.setMaxOuterRadius(this.getMaxOuterRadius() * f);
            this.setMinOuterRadius(this.getMinOuterRadius() * f);
            this.setMaxInnerRadius(this.getMaxInnerRadius() * f);
            this.setMinInnerRadius(this.getMinInnerRadius() * f);
            this.RadiusApplied = true;
        }
        super.initializeSpecialEffect();
    }
}

