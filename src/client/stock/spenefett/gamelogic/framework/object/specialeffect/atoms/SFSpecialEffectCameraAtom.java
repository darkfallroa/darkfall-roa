// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.util.SFGameTime;

public class SFSpecialEffectCameraAtom
extends SFSpecialEffectAtom {
    private dpv Camera = null;

    public SFSpecialEffectCameraAtom() {
        this.AtomClassType = 6;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.doEffect();
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.Initialized = true;
        }
    }

    protected void copyValues(SFSpecialEffectAtom sFSpecialEffectAtom) {
        super.copyValues(sFSpecialEffectAtom);
    }

    private void doEffect() {
    }
}

