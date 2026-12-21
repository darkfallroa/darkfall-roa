// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFVector3;

public class SFSpecialEffectComponentOffset
extends SFSpecialEffect {
    private SFVector3 OffsetPos = null;
    private boolean Finished = false;

    public SFSpecialEffectComponentOffset() {
        this.EffectClassType = 95;
    }

    @Override
    public void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        if (this.ParentEffect == null) {
            return;
        }
        if (!this.ParentEffect.isRelationEffect()) {
            SFVector3 sFVector3 = this.ParentEffect.getTargetPosition().createCopy();
            sFVector3.add(this.OffsetPos);
            this.ParentEffect.setTargetPosition(sFVector3);
            this.Finished = true;
        } else {
            this.ParentEffect.setDeltaPos(this.OffsetPos);
        }
    }

    @Override
    public void doTickSpecialEffect() {
        super.doTickSpecialEffect();
    }

    @Override
    public void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectComponentOffset sFSpecialEffectComponentOffset = (SFSpecialEffectComponentOffset)sFSpecialEffect;
        sFSpecialEffectComponentOffset.setOffsetPos(this.OffsetPos.createCopy());
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.setInheritDuration(true);
        this.OffsetPos = new SFVector3();
    }

    public void setOffsetPos(SFVector3 sFVector3) {
        this.OffsetPos = sFVector3;
    }

    public SFVector3 getOffsetPos() {
        return this.OffsetPos;
    }
}

