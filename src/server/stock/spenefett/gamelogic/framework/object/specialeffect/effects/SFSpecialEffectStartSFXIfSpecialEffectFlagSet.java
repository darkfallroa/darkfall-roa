// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectFlags;

public class SFSpecialEffectStartSFXIfSpecialEffectFlagSet
extends SFSpecialEffect {
    private String NewSpecialEffectName = null;
    private int SpecialEffectFlag = 0;

    SFSpecialEffectStartSFXIfSpecialEffectFlagSet() {
        this.EffectClassType = 88;
    }

    @Override
    protected int getMainEffectObjectType() {
        return 6;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        if (!SFSpecialEffectFlags.isFlagEnabled(this.SpecialEffectFlag)) {
            return;
        }
        this.startGenericMainEffect(this.NewSpecialEffectName, this.getTargetPosition());
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectStartSFXIfSpecialEffectFlagSet sFSpecialEffectStartSFXIfSpecialEffectFlagSet = (SFSpecialEffectStartSFXIfSpecialEffectFlagSet)sFSpecialEffect;
        sFSpecialEffectStartSFXIfSpecialEffectFlagSet.NewSpecialEffectName = this.NewSpecialEffectName;
        sFSpecialEffectStartSFXIfSpecialEffectFlagSet.SpecialEffectFlag = this.SpecialEffectFlag;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.NewSpecialEffectName = "";
        this.SpecialEffectFlag = 0;
    }

    public String getNewSpecialEffectName() {
        return this.NewSpecialEffectName;
    }

    public void setNewSpecialEffectName(String string) {
        this.NewSpecialEffectName = string;
    }

    public int getSpecialEffectFlag() {
        return this.SpecialEffectFlag;
    }

    public void setSpecialEffectFlag(int n2) {
        this.SpecialEffectFlag = n2;
    }
}

