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

public class SFSpecialEffectFlashingLight
extends SFSpecialEffect {
    private SFSpecialEffectSphericalLightAtom SphericalLight = null;
    private int OuterColorNumber = 7;
    private float OuterRadius = 5.0f;
    private float InnerRadius = 2.0f;
    private boolean RandomOuterRadius = false;
    private float MaxOuterRadius = 0.0f;
    private float MinOuterRadius = 0.0f;
    private boolean RandomInnerRadius = false;
    private float MaxInnerRadius = 0.0f;
    private float MinInnerRadius = 0.0f;
    private float FlashFrequency = 50.0f;
    private boolean RandomFlashFrequency = false;
    private float MinFlashFrequency = 10.0f;
    private float MaxFlashFrequency = 50.0f;
    private boolean InnerOn = false;
    private boolean OuterOn = false;
    private String TextureName = null;
    private float InnerIntensity = 1.0f;
    private SFColorRGBA InnerColor = null;
    private SFVector3 TargetPositionOffset = null;
    private double LastFlash = 0.0;

    SFSpecialEffectFlashingLight() {
        this.EffectClassType = 19;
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
            this.setupPositionalRelation(this.getTargetObjectGUID(), this.SphericalLight.getGUID(), this.getMainEffectObjectType());
        }
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectFlashingLight sFSpecialEffectFlashingLight = (SFSpecialEffectFlashingLight)sFSpecialEffect;
        sFSpecialEffectFlashingLight.OuterColorNumber = this.OuterColorNumber;
        sFSpecialEffectFlashingLight.OuterRadius = this.OuterRadius;
        sFSpecialEffectFlashingLight.InnerRadius = this.InnerRadius;
        sFSpecialEffectFlashingLight.RandomOuterRadius = this.RandomOuterRadius;
        sFSpecialEffectFlashingLight.MaxOuterRadius = this.MaxOuterRadius;
        sFSpecialEffectFlashingLight.MinOuterRadius = this.MinOuterRadius;
        sFSpecialEffectFlashingLight.RandomInnerRadius = this.RandomInnerRadius;
        sFSpecialEffectFlashingLight.MaxInnerRadius = this.MaxInnerRadius;
        sFSpecialEffectFlashingLight.MinInnerRadius = this.MinInnerRadius;
        sFSpecialEffectFlashingLight.FlashFrequency = this.FlashFrequency;
        sFSpecialEffectFlashingLight.RandomFlashFrequency = this.RandomFlashFrequency;
        sFSpecialEffectFlashingLight.MinFlashFrequency = this.MinFlashFrequency;
        sFSpecialEffectFlashingLight.MaxFlashFrequency = this.MaxFlashFrequency;
        sFSpecialEffectFlashingLight.InnerOn = this.InnerOn;
        sFSpecialEffectFlashingLight.OuterOn = this.OuterOn;
        sFSpecialEffectFlashingLight.TextureName = this.TextureName;
        sFSpecialEffectFlashingLight.InnerIntensity = this.InnerIntensity;
        sFSpecialEffectFlashingLight.InnerColor = this.InnerColor;
        sFSpecialEffectFlashingLight.TargetPositionOffset = this.TargetPositionOffset;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.OuterColorNumber = 7;
        this.OuterRadius = 5.0f;
        this.InnerRadius = 2.0f;
        this.RandomOuterRadius = false;
        this.MaxOuterRadius = 0.0f;
        this.MinOuterRadius = 0.0f;
        this.RandomInnerRadius = false;
        this.MaxInnerRadius = 0.0f;
        this.MinInnerRadius = 0.0f;
        this.FlashFrequency = 50.0f;
        this.RandomFlashFrequency = false;
        this.MinFlashFrequency = 10.0f;
        this.MaxFlashFrequency = 50.0f;
        this.InnerOn = false;
        this.OuterOn = true;
        this.TextureName = null;
        this.InnerIntensity = 1.0f;
        this.InnerColor = SFColorRGBA.BRIGHT_WHITE;
        this.TargetPositionOffset = new SFVector3();
    }

    private void createLight() {
        float f2;
        this.SphericalLight = (SFSpecialEffectSphericalLightAtom)AtomFactory.createSpecialEffectAtom(21);
        this.SphericalLight.setGUID(this.getMainAtomGuid());
        this.SphericalLight.setActive(true);
        this.SphericalLight.setDefaultValues();
        this.SphericalLight.setInnerColor(this.InnerColor);
        this.SphericalLight.setInnerIntensity(this.InnerIntensity);
        this.SphericalLight.setInnerOn(this.InnerOn);
        if (this.RandomInnerRadius) {
            f2 = this.MinInnerRadius + (float)Math.random() * (this.MaxInnerRadius - this.MinInnerRadius);
            this.SphericalLight.setInnerRadius(f2);
        } else {
            this.SphericalLight.setInnerRadius(this.InnerRadius);
        }
        if (this.RandomOuterRadius) {
            f2 = this.MinOuterRadius + (float)Math.random() * (this.MaxOuterRadius - this.MinOuterRadius);
            this.SphericalLight.setOuterRadius(f2);
        } else {
            this.SphericalLight.setOuterRadius(this.OuterRadius);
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
        if (this.RandomFlashFrequency) {
            float f3 = this.MaxFlashFrequency - this.MinFlashFrequency;
            this.FlashFrequency = this.MinFlashFrequency + f3 * (float)Math.random();
        }
    }

    private void removeLight() {
        if (this.SphericalLight != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.SphericalLight);
            this.SphericalLight = null;
        }
    }

    private void updateLight() {
        double d2 = this.CurrentTime.TotalTime - this.LastFlash;
        float f2 = 1.0f / this.FlashFrequency;
        if (d2 >= (double)f2) {
            float f3;
            if (this.SphericalLight.isOn()) {
                this.SphericalLight.setOn(false);
            } else {
                this.SphericalLight.setOn(true);
            }
            this.LastFlash = this.CurrentTime.TotalTime;
            if (this.RandomFlashFrequency) {
                f3 = this.MaxFlashFrequency - this.MinFlashFrequency;
                this.FlashFrequency = this.MinFlashFrequency + f3 * (float)Math.random();
            }
            if (this.SphericalLight.isOn()) {
                if (this.RandomInnerRadius && this.InnerOn) {
                    f3 = this.MinInnerRadius + (float)Math.random() * (this.MaxInnerRadius - this.MinInnerRadius);
                    this.SphericalLight.setInnerRadius(f3);
                }
                if (this.RandomOuterRadius && this.OuterOn) {
                    f3 = this.MinOuterRadius + (float)Math.random() * (this.MaxOuterRadius - this.MinOuterRadius);
                    this.SphericalLight.setOuterRadius(f3);
                }
            }
        }
    }

    public float getFlashFrequency() {
        return this.FlashFrequency;
    }

    public void setFlashFrequency(float f2) {
        this.FlashFrequency = f2;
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

    public float getInnerRadius() {
        return this.InnerRadius;
    }

    public void setInnerRadius(float f2) {
        this.InnerRadius = f2;
    }

    public float getMaxFlashFrequency() {
        return this.MaxFlashFrequency;
    }

    public void setMaxFlashFrequency(float f2) {
        this.MaxFlashFrequency = f2;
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

    public float getMinFlashFrequency() {
        return this.MinFlashFrequency;
    }

    public void setMinFlashFrequency(float f2) {
        this.MinFlashFrequency = f2;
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

    public float getOuterRadius() {
        return this.OuterRadius;
    }

    public void setOuterRadius(float f2) {
        this.OuterRadius = f2;
    }

    public boolean isRandomFlashFrequency() {
        return this.RandomFlashFrequency;
    }

    public void setRandomFlashFrequency(boolean bl2) {
        this.RandomFlashFrequency = bl2;
    }

    public boolean isRandomInnerRadius() {
        return this.RandomInnerRadius;
    }

    public void setRandomInnerRadius(boolean bl2) {
        this.RandomInnerRadius = bl2;
    }

    public boolean isRandomOuterRadius() {
        return this.RandomOuterRadius;
    }

    public void setRandomOuterRadius(boolean bl2) {
        this.RandomOuterRadius = bl2;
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
}

