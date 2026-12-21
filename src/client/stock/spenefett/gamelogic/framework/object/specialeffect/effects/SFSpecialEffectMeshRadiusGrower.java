// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshSimple;

public class SFSpecialEffectMeshRadiusGrower
extends SFSpecialEffectMeshSimple {
    private static final float START_FRACTION = 0.02f;
    private boolean RadiusApplied = false;

    SFSpecialEffectMeshRadiusGrower() {
        this.EffectClassType = 102;
    }

    @Override
    protected void createMesh() {
        float f = this.getPowerRadius();
        if (!this.RadiusApplied && f > 0.0f) {
            float f2 = this.getMeshStartScale() * f;
            this.setMeshEndScale(f2);
            this.setMeshStartScale(f2 * 0.02f);
            this.RadiusApplied = true;
        }
        super.createMesh();
    }
}

