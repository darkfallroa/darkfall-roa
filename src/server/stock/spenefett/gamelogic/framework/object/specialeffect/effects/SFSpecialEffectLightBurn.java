// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectSphericalLightAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class SFSpecialEffectLightBurn
extends SFSpecialEffect {
    private SFSpecialEffectSphericalLightAtom SphericalLight = null;
    private int OuterColorNumber = 7;
    private float MaxOuterRadius = 5.0f;
    private float MinOuterRadius = 1.0f;
    private float MaxInnerRadius = 1.0f;
    private float MinInnerRadius = 0.0f;
    private float MaxPercentRadiusUpdate = 0.01f;
    private boolean InnerOn = false;
    private boolean OuterOn = true;
    private String TextureName = null;
    private float InnerIntensity = 1.0f;
    private SFColorRGBA InnerColor = null;
    private SFVector3 TargetPositionOffset = null;
    private float IntroPercentTime = 0.1f;
    private float ExtroPercentTime = 0.1f;
    private boolean UseTargetPositionAsDeltaPos = false;
    private double EndStartTime;
    private double StartEndTime;

    SFSpecialEffectLightBurn() {
        this.EffectClassType = 28;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeLight();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateLight();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 2;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createLight();
        if (this.TargetPositionOffset != null && !this.TargetPositionOffset.isAbsoluteZero()) {
            this.DeltaPos = this.TargetPositionOffset;
        }
        if (this.isRelationEffect()) {
            SFVector3 sFVector3 = new SFVector3(this.TargetPositionOffset);
            if (this.UseTargetPositionAsDeltaPos) {
                sFVector3.add(this.getTargetPosition());
            }
            this.setDeltaPos(sFVector3);
            this.setupPositionalRelation(this.getTargetObjectGUID(), this.SphericalLight.getGUID(), this.getMainEffectObjectType());
        }
    }

    private void createLight() {
        this.SphericalLight = (SFSpecialEffectSphericalLightAtom)AtomFactory.createSpecialEffectAtom(21);
        this.SphericalLight.setGUID(this.getMainAtomGuid());
        this.SphericalLight.setActive(true);
        this.SphericalLight.setDefaultValues();
        this.SphericalLight.setInnerColor(this.InnerColor);
        this.SphericalLight.setInnerIntensity(this.InnerIntensity);
        this.SphericalLight.setInnerOn(this.InnerOn);
        if (this.hasInfiniteDuration() || this.IntroPercentTime == 0.0f) {
            float f2 = (this.MaxInnerRadius - this.MinInnerRadius) * (float)Math.random() + this.MinInnerRadius;
            float f3 = (this.MaxOuterRadius - this.MinOuterRadius) * (float)Math.random() + this.MinOuterRadius;
            this.SphericalLight.setInnerRadius(f2);
            this.SphericalLight.setOuterRadius(f3);
            this.EndStartTime = this.getDuration() * (double)this.IntroPercentTime;
            this.StartEndTime = this.getDuration() * (double)(1.0f - this.ExtroPercentTime);
        } else {
            this.EndStartTime = this.getDuration() * (double)this.IntroPercentTime;
            this.StartEndTime = this.getDuration() * (double)(1.0f - this.ExtroPercentTime);
            this.SphericalLight.setInnerRadius(0.0f);
            this.SphericalLight.setOuterRadius(0.0f);
        }
        this.SphericalLight.setOn(true);
        this.SphericalLight.setOuterColorNumber(this.OuterColorNumber);
        this.SphericalLight.setOuterOn(this.OuterOn);
        if (this.getTargetPosition() != null) {
            SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
            sFVector3.add(this.TargetPositionOffset);
            this.SphericalLight.setPosition(sFVector3);
        } else {
            this.SphericalLight.setPosition(new SFVector3());
        }
        this.SphericalLight.setTextureName(this.TextureName);
        this.MessageDelegator.a(this.SphericalLight);
    }

    private void removeLight() {
        if (this.SphericalLight != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.SphericalLight);
            this.SphericalLight = null;
        }
    }

    private void updateLight() {
        float f2 = 1.0f;
        if (this.hasInfiniteDuration()) {
            f2 = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
        }
        if (f2 < 1.0f) {
            float f3;
            if (this.OuterOn) {
                f3 = this.MinOuterRadius * f2;
                this.SphericalLight.setOuterRadius(f3);
            }
            if (this.InnerOn) {
                f3 = this.MinInnerRadius * f2;
                this.SphericalLight.setInnerRadius(f3);
            }
        } else {
            float f4;
            float f5;
            float f6;
            if (this.OuterOn) {
                f6 = this.SphericalLight.getOuterRadius();
                f4 = f6 + (f5 = (this.MaxOuterRadius - this.MinOuterRadius) * izc.bLP() * this.MaxPercentRadiusUpdate);
                if (f4 > this.MaxOuterRadius) {
                    f4 = this.MaxOuterRadius;
                } else if (f4 < this.MinOuterRadius) {
                    f4 = this.MinOuterRadius;
                }
                this.SphericalLight.setOuterRadius(f4);
            }
            if (this.InnerOn) {
                f6 = this.SphericalLight.getInnerRadius();
                f4 = f6 + (f5 = (this.MaxInnerRadius - this.MinInnerRadius) * izc.bLP() * this.MaxPercentRadiusUpdate);
                if (f4 > this.MaxInnerRadius) {
                    f4 = this.MaxInnerRadius;
                } else if (f4 < this.MinInnerRadius) {
                    f4 = this.MinInnerRadius;
                }
                this.SphericalLight.setInnerRadius(f4);
            }
        }
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectLightBurn sFSpecialEffectLightBurn = (SFSpecialEffectLightBurn)sFSpecialEffect;
        sFSpecialEffectLightBurn.OuterColorNumber = this.OuterColorNumber;
        sFSpecialEffectLightBurn.MaxOuterRadius = this.MaxOuterRadius;
        sFSpecialEffectLightBurn.MinOuterRadius = this.MinOuterRadius;
        sFSpecialEffectLightBurn.MaxInnerRadius = this.MaxInnerRadius;
        sFSpecialEffectLightBurn.MinInnerRadius = this.MinInnerRadius;
        sFSpecialEffectLightBurn.MaxPercentRadiusUpdate = this.MaxPercentRadiusUpdate;
        sFSpecialEffectLightBurn.InnerOn = this.InnerOn;
        sFSpecialEffectLightBurn.OuterOn = this.OuterOn;
        sFSpecialEffectLightBurn.TextureName = this.TextureName;
        sFSpecialEffectLightBurn.InnerIntensity = this.InnerIntensity;
        sFSpecialEffectLightBurn.InnerColor = this.InnerColor;
        sFSpecialEffectLightBurn.TargetPositionOffset = this.TargetPositionOffset;
        sFSpecialEffectLightBurn.IntroPercentTime = this.IntroPercentTime;
        sFSpecialEffectLightBurn.ExtroPercentTime = this.ExtroPercentTime;
        sFSpecialEffectLightBurn.UseTargetPositionAsDeltaPos = this.UseTargetPositionAsDeltaPos;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.OuterColorNumber = 7;
        this.MaxOuterRadius = 5.0f;
        this.MinOuterRadius = 1.0f;
        this.MaxInnerRadius = 1.0f;
        this.MinInnerRadius = 0.0f;
        this.MaxPercentRadiusUpdate = 0.01f;
        this.InnerOn = false;
        this.OuterOn = true;
        this.TextureName = null;
        this.InnerIntensity = 1.0f;
        this.InnerColor = SFColorRGBA.BRIGHT_WHITE;
        this.TargetPositionOffset = new SFVector3();
        this.IntroPercentTime = 0.1f;
        this.ExtroPercentTime = 0.1f;
        this.UseTargetPositionAsDeltaPos = false;
    }

    public SFColorRGBA getInnerColor() {
        return this.InnerColor;
    }

    public void setInnerColor(SFColorRGBA sFColorRGBA) {
        this.InnerColor = sFColorRGBA;
    }

    public float getInnerIntensity() {
        return this.InnerIntensity;
    }

    public void setInnerIntensity(float f2) {
        this.InnerIntensity = f2;
    }

    public boolean isInnerOn() {
        return this.InnerOn;
    }

    public void setInnerOn(boolean bl2) {
        this.InnerOn = bl2;
    }

    public float getMaxInnerRadius() {
        return this.MaxInnerRadius;
    }

    public void setMaxInnerRadius(float f2) {
        this.MaxInnerRadius = f2;
    }

    public float getMaxOuterRadius() {
        return this.MaxOuterRadius;
    }

    public void setMaxOuterRadius(float f2) {
        this.MaxOuterRadius = f2;
    }

    public float getMaxPercentRadiusUpdate() {
        return this.MaxPercentRadiusUpdate;
    }

    public void setMaxPercentRadiusUpdate(float f2) {
        this.MaxPercentRadiusUpdate = f2;
    }

    public float getMinInnerRadius() {
        return this.MinInnerRadius;
    }

    public void setMinInnerRadius(float f2) {
        this.MinInnerRadius = f2;
    }

    public float getMinOuterRadius() {
        return this.MinOuterRadius;
    }

    public void setMinOuterRadius(float f2) {
        this.MinOuterRadius = f2;
    }

    public int getOuterColorNumber() {
        return this.OuterColorNumber;
    }

    public void setOuterColorNumber(int n2) {
        this.OuterColorNumber = n2;
    }

    public boolean isOuterOn() {
        return this.OuterOn;
    }

    public void setOuterOn(boolean bl2) {
        this.OuterOn = bl2;
    }

    public SFVector3 getTargetPositionOffset() {
        return this.TargetPositionOffset;
    }

    public void setTargetPositionOffset(SFVector3 sFVector3) {
        this.TargetPositionOffset = sFVector3;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public float getExtroPercentTime() {
        return this.ExtroPercentTime;
    }

    public void setExtroPercentTime(float f2) {
        this.ExtroPercentTime = f2;
    }

    public float getIntroPercentTime() {
        return this.IntroPercentTime;
    }

    public void setIntroPercentTime(float f2) {
        this.IntroPercentTime = f2;
    }

    public boolean isUseTargetPositionAsDeltaPos() {
        return this.UseTargetPositionAsDeltaPos;
    }

    public void setUseTargetPositionAsDeltaPos(boolean bl2) {
        this.UseTargetPositionAsDeltaPos = bl2;
    }
}

