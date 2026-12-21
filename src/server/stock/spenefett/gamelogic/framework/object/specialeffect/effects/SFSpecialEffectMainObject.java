// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGUID;

public class SFSpecialEffectMainObject
extends SFSpecialEffect {
    private SFGUID MainObjectGUID = null;

    public SFSpecialEffectMainObject() {
        this.ObjectType = 73;
        this.EffectClassType = 2;
    }

    public SFGUID getMainObjectGUID() {
        return this.MainObjectGUID;
    }

    public void setMainObjectGUID(SFGUID sFGUID) {
        this.MainObjectGUID = sFGUID;
    }

    @Override
    protected void initializeSpecialEffect() {
        assert (this.MainObjectGUID != null);
        assert (this.TargetObjectGUID == null);
        super.initializeSpecialEffect();
        this.TargetObjectGUID = this.MainObjectGUID;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
    }
}

