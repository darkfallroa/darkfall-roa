// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectParticleMultiEmitter;
import spenefett.util.SFVector3;

public class SFSpecialEffectParticleMultiEmitterRadius
extends SFSpecialEffectParticleMultiEmitter {
    private boolean RadiusApplied = false;

    SFSpecialEffectParticleMultiEmitterRadius() {
        this.EffectClassType = 103;
    }

    @Override
    protected void initializeSpecialEffect() {
        SFVector3 sFVector3;
        float f = this.getPowerRadius();
        if (!this.RadiusApplied && f > 0.0f && (sFVector3 = this.getEmitterRadius()) != null) {
            this.setEmitterRadius(new SFVector3(sFVector3.x * f, sFVector3.y, sFVector3.z * f));
            this.RadiusApplied = true;
        }
        super.initializeSpecialEffect();
    }
}

