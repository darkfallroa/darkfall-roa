// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshSimple;

public class SFSpecialEffectMeshRadius
extends SFSpecialEffectMeshSimple {
    private boolean RadiusApplied = false;

    SFSpecialEffectMeshRadius() {
        this.EffectClassType = 101;
    }

    @Override
    protected void createMesh() {
        float f = this.getPowerRadius();
        float f2 = this.getWearerScale();
        if (!this.RadiusApplied && (f > 0.0f || f2 != 1.0f)) {
            float f3 = this.getMeshStartScale() * (f > 0.0f ? f : 1.0f) * f2;
            this.setMeshStartScale(f3);
            this.setMeshEndScale(f3);
            this.RadiusApplied = true;
        }
        super.createMesh();
    }
}

