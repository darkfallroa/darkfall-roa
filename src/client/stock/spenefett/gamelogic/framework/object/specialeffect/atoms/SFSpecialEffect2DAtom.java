// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;

public class SFSpecialEffect2DAtom
extends SFSpecialEffectAtom {
    SFSpecialEffect2DAtom() {
        this.AtomClassType = 1;
    }

    protected void copyValues(SFSpecialEffectAtom sFSpecialEffectAtom) {
        super.copyValues(sFSpecialEffectAtom);
    }

    @Override
    public void cleanUp() {
        if (!this.CleanedUp) {
            super.cleanUp();
            this.send2DLifeRequest();
            this.CleanedUp = true;
        }
    }

    protected void send2DLifeRequest() {
        mlp mlp2 = (mlp)this.MessageDelegator.aae(260);
        mlp2.blu(this.GUID);
        mlp2.ahm(this.GUID);
        mlp2.drz(1);
        this.MessageDelegator.aaa(mlp2);
    }
}

