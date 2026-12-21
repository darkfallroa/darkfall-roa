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

public class SFSpecialEffectPulsatingLight
extends SFSpecialEffect {
    private SFSpecialEffectSphericalLightAtom SphericalLight = null;
    private boolean OuterOn = true;
    private boolean InnerOn = false;
    private String TextureName = null;
    private int OuterColorNumber = 5;
    private float InnerStartRadius = 0.0f;
    private float OuterStartRadius = 0.0f;
    private float InnerEndRadius = 1.0f;
    private float OuterEndRadius = 1.0f;
    private SFColorRGBA InnerStartColor = SFColorRGBA.BRIGHT_WHITE;
    private SFColorRGBA InnerEndColor = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
    private float InnerStartIntensity = 1.0f;
    private float InnerEndIntensity = 1.0f;
    private float LerpFrequency = 1.0f;
    private float TimeSeed = 1.0f;
    private int LerpType = 0;
    private float ExpandPercentTime = 0.0f;
    private float RetractPercentTime = 0.0f;
    private double EndStartTime;
    private double StartEndTime;

    SFSpecialEffectPulsatingLight() {
        this.EffectClassType = 77;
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
        this.updateLight();
        if (this.isRelationEffect()) {
            this.setupPositionalRelation(this.getTargetObjectGUID(), this.SphericalLight.getGUID(), this.getMainEffectObjectType());
        }
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectPulsatingLight sFSpecialEffectPulsatingLight = (SFSpecialEffectPulsatingLight)sFSpecialEffect;
        sFSpecialEffectPulsatingLight.OuterOn = this.OuterOn;
        sFSpecialEffectPulsatingLight.InnerOn = this.InnerOn;
        sFSpecialEffectPulsatingLight.TextureName = this.TextureName;
        sFSpecialEffectPulsatingLight.OuterColorNumber = this.OuterColorNumber;
        sFSpecialEffectPulsatingLight.InnerStartRadius = this.InnerStartRadius;
        sFSpecialEffectPulsatingLight.OuterStartRadius = this.OuterStartRadius;
        sFSpecialEffectPulsatingLight.InnerEndRadius = this.InnerEndRadius;
        sFSpecialEffectPulsatingLight.OuterEndRadius = this.OuterEndRadius;
        sFSpecialEffectPulsatingLight.InnerStartColor = this.InnerStartColor;
        sFSpecialEffectPulsatingLight.InnerEndColor = this.InnerEndColor;
        sFSpecialEffectPulsatingLight.InnerStartIntensity = this.InnerStartIntensity;
        sFSpecialEffectPulsatingLight.InnerEndIntensity = this.InnerEndIntensity;
        sFSpecialEffectPulsatingLight.LerpFrequency = this.LerpFrequency;
        sFSpecialEffectPulsatingLight.TimeSeed = this.TimeSeed;
        sFSpecialEffectPulsatingLight.LerpType = this.LerpType;
        sFSpecialEffectPulsatingLight.ExpandPercentTime = this.ExpandPercentTime;
        sFSpecialEffectPulsatingLight.RetractPercentTime = this.RetractPercentTime;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.OuterOn = true;
        this.InnerOn = false;
        this.TextureName = null;
        this.OuterColorNumber = 5;
        this.InnerStartRadius = 0.0f;
        this.OuterStartRadius = 0.0f;
        this.InnerEndRadius = 1.0f;
        this.OuterEndRadius = 1.0f;
        this.InnerStartColor = SFColorRGBA.BRIGHT_WHITE;
        this.InnerEndColor = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
        this.InnerStartIntensity = 1.0f;
        this.InnerEndIntensity = 1.0f;
        this.LerpFrequency = 1.0f;
        this.TimeSeed = 1.0f;
        this.LerpType = 0;
        this.ExpandPercentTime = 0.0f;
        this.RetractPercentTime = 0.0f;
    }

    private void createLight() {
        this.SphericalLight = (SFSpecialEffectSphericalLightAtom)AtomFactory.createSpecialEffectAtom(21);
        this.SphericalLight.setGUID(this.getMainAtomGuid());
        this.SphericalLight.setActive(true);
        this.SphericalLight.setDefaultValues();
        this.SphericalLight.setInnerColor(this.InnerStartColor);
        this.SphericalLight.setInnerIntensity(this.InnerStartIntensity);
        this.SphericalLight.setInnerOn(this.InnerOn);
        this.SphericalLight.setInnerRadius(this.InnerStartRadius);
        this.SphericalLight.setOn(true);
        this.SphericalLight.setOuterColorNumber(this.OuterColorNumber);
        this.SphericalLight.setOuterOn(this.OuterOn);
        this.SphericalLight.setOuterRadius(this.OuterStartRadius);
        if (this.getTargetPosition() != null) {
            this.SphericalLight.setPosition(this.getTargetPosition());
        } else {
            this.SphericalLight.setPosition(new SFVector3());
        }
        this.SphericalLight.setTextureName(this.TextureName);
        if (!this.hasInfiniteDuration()) {
            this.EndStartTime = this.getDuration() * (double)this.ExpandPercentTime;
            this.StartEndTime = this.getDuration() * (double)(1.0f - this.RetractPercentTime);
            float f2 = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            this.SphericalLight.setOuterRadius(f2 * this.SphericalLight.getOuterRadius());
            this.SphericalLight.setInnerRadius(f2 * this.SphericalLight.getInnerRadius());
        }
        this.MessageDelegator.a(this.SphericalLight);
    }

    private void removeLight() {
        if (this.SphericalLight != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.SphericalLight);
            this.SphericalLight = null;
        }
    }

    private void updateLight() {
        float f2;
        if (this.SphericalLight == null) {
            return;
        }
        float f3 = ((float)(this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime) + this.TimeSeed) * this.LerpFrequency;
        float f4 = gas.q(this.LerpType, f3);
        f4 = izc.r(f4, 0.0f, 1.0f);
        if (this.OuterOn) {
            f2 = koz.lerp(this.OuterStartRadius, this.OuterEndRadius, f4);
            this.SphericalLight.setOuterRadius(f2);
        }
        if (this.InnerOn) {
            f2 = koz.lerp(this.InnerStartRadius, this.InnerEndRadius, f4);
            SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.InnerStartColor, this.InnerEndColor, f4);
            float f5 = koz.lerp(this.InnerStartIntensity, this.InnerEndIntensity, f4);
            this.SphericalLight.setInnerRadius(f2);
            this.SphericalLight.setInnerColor(sFColorRGBA);
            this.SphericalLight.setInnerIntensity(f5);
        }
        if (this.hasInfiniteDuration()) {
            return;
        }
        if (this.ExpandPercentTime != 0.0f || this.RetractPercentTime != 0.0f) {
            f2 = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            this.SphericalLight.setOuterRadius(f2 * this.SphericalLight.getOuterRadius());
            this.SphericalLight.setInnerRadius(f2 * this.SphericalLight.getInnerRadius());
        }
    }

    public boolean isOuterOn() {
        return this.OuterOn;
    }

    public void setOuterOn(boolean bl2) {
        this.OuterOn = bl2;
    }

    public boolean isInnerOn() {
        return this.InnerOn;
    }

    public void setInnerOn(boolean bl2) {
        this.InnerOn = bl2;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public int getOuterColorNumber() {
        return this.OuterColorNumber;
    }

    public void setOuterColorNumber(int n2) {
        this.OuterColorNumber = n2;
    }

    public float getInnerStartRadius() {
        return this.InnerStartRadius;
    }

    public void setInnerStartRadius(float f2) {
        this.InnerStartRadius = f2;
    }

    public float getOuterStartRadius() {
        return this.OuterStartRadius;
    }

    public void setOuterStartRadius(float f2) {
        this.OuterStartRadius = f2;
    }

    public float getInnerEndRadius() {
        return this.InnerEndRadius;
    }

    public void setInnerEndRadius(float f2) {
        this.InnerEndRadius = f2;
    }

    public float getOuterEndRadius() {
        return this.OuterEndRadius;
    }

    public void setOuterEndRadius(float f2) {
        this.OuterEndRadius = f2;
    }

    public SFColorRGBA getInnerStartColor() {
        return this.InnerStartColor;
    }

    public void setInnerStartColor(SFColorRGBA sFColorRGBA) {
        this.InnerStartColor = sFColorRGBA;
    }

    public SFColorRGBA getInnerEndColor() {
        return this.InnerEndColor;
    }

    public void setInnerEndColor(SFColorRGBA sFColorRGBA) {
        this.InnerEndColor = sFColorRGBA;
    }

    public float getInnerStartIntensity() {
        return this.InnerStartIntensity;
    }

    public void setInnerStartIntensity(float f2) {
        this.InnerStartIntensity = f2;
    }

    public float getInnerEndIntensity() {
        return this.InnerEndIntensity;
    }

    public void setInnerEndIntensity(float f2) {
        this.InnerEndIntensity = f2;
    }

    public float getLerpFrequency() {
        return this.LerpFrequency;
    }

    public void setLerpFrequency(float f2) {
        this.LerpFrequency = f2;
    }

    public float getTimeSeed() {
        return this.TimeSeed;
    }

    public void setTimeSeed(float f2) {
        this.TimeSeed = f2;
    }

    public int getLerpType() {
        return this.LerpType;
    }

    public void setLerpType(int n2) {
        this.LerpType = n2;
    }

    public float getExpandPercentTime() {
        return this.ExpandPercentTime;
    }

    public void setExpandPercentTime(float f2) {
        this.ExpandPercentTime = f2;
    }

    public float getRetractPercentTime() {
        return this.RetractPercentTime;
    }

    public void setRetractPercentTime(float f2) {
        this.RetractPercentTime = f2;
    }
}

