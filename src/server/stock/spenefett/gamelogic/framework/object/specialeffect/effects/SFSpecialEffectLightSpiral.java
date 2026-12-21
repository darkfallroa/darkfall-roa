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

public class SFSpecialEffectLightSpiral
extends SFSpecialEffect {
    private SFSpecialEffectSphericalLightAtom SphericalLight = null;
    private kup TrajectorySpiral = null;
    private float Radius_1;
    private float Radius_2;
    private float TimeOfOneRevolution;
    private float SpiralFrequency_1;
    private float SpiralFrequency_2;
    private int TrajectoryPlane = 0;
    private SFVector3 TargetOffset = null;
    private boolean InnerOn = false;
    private boolean OuterOn = true;
    private float OuterRadius = 10.0f;
    private float InnerRadius = 3.0f;
    private String TextureName = null;
    private float InnerIntensity = 0.0f;
    private SFColorRGBA InnerColor = null;
    private int OuterColorNumber = 7;
    private float ExpandPercentTime = 0.0f;
    private float RetractPercentTime = 0.0f;
    private double EndStartTime;
    private double StartEndTime;
    private kli TheRelation = null;

    SFSpecialEffectLightSpiral() {
        this.EffectClassType = 74;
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
        this.setupTrajectory();
        this.setupLight();
        if (this.isRelationEffect()) {
            this.TheRelation = this.setupPositionalRelation(this.getTargetObjectGUID(), this.SphericalLight.getGUID(), this.getMainEffectObjectType());
        }
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectLightSpiral sFSpecialEffectLightSpiral = (SFSpecialEffectLightSpiral)sFSpecialEffect;
        sFSpecialEffectLightSpiral.Radius_1 = this.Radius_1;
        sFSpecialEffectLightSpiral.Radius_2 = this.Radius_2;
        sFSpecialEffectLightSpiral.TimeOfOneRevolution = this.TimeOfOneRevolution;
        sFSpecialEffectLightSpiral.SpiralFrequency_1 = this.SpiralFrequency_1;
        sFSpecialEffectLightSpiral.SpiralFrequency_2 = this.SpiralFrequency_2;
        sFSpecialEffectLightSpiral.TrajectoryPlane = this.TrajectoryPlane;
        sFSpecialEffectLightSpiral.TargetOffset = this.TargetOffset;
        sFSpecialEffectLightSpiral.InnerOn = this.InnerOn;
        sFSpecialEffectLightSpiral.OuterOn = this.OuterOn;
        sFSpecialEffectLightSpiral.OuterRadius = this.OuterRadius;
        sFSpecialEffectLightSpiral.InnerRadius = this.InnerRadius;
        sFSpecialEffectLightSpiral.TextureName = this.TextureName;
        sFSpecialEffectLightSpiral.InnerIntensity = this.InnerIntensity;
        sFSpecialEffectLightSpiral.InnerColor = this.InnerColor;
        sFSpecialEffectLightSpiral.OuterColorNumber = this.OuterColorNumber;
        sFSpecialEffectLightSpiral.ExpandPercentTime = this.ExpandPercentTime;
        sFSpecialEffectLightSpiral.RetractPercentTime = this.RetractPercentTime;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.Radius_1 = 1.0f;
        this.Radius_2 = 1.0f;
        this.TimeOfOneRevolution = 0.1f;
        this.SpiralFrequency_1 = 1.0f;
        this.SpiralFrequency_2 = 1.0f;
        this.TrajectoryPlane = 0;
        this.TargetOffset = new SFVector3(0.0f, 0.0f, 0.0f);
        this.InnerOn = false;
        this.OuterOn = true;
        this.OuterRadius = 10.0f;
        this.InnerRadius = 3.0f;
        this.TextureName = null;
        this.InnerIntensity = 1.0f;
        this.InnerColor = SFColorRGBA.BRIGHT_WHITE;
        this.OuterColorNumber = 7;
        this.ExpandPercentTime = 0.0f;
        this.RetractPercentTime = 0.0f;
    }

    private void setupTrajectory() {
        this.TrajectorySpiral = new kup();
        this.TrajectorySpiral.setRadius_1(this.Radius_1);
        this.TrajectorySpiral.setRadius_2(this.Radius_2);
        this.TrajectorySpiral.setTimeOfOneRevolution(this.TimeOfOneRevolution);
        this.TrajectorySpiral.setSpiralFrequency_1(this.SpiralFrequency_1);
        this.TrajectorySpiral.setSpiralFrequency_2(this.SpiralFrequency_2);
        this.TrajectorySpiral.setTrajectoryPlane(this.TrajectoryPlane);
    }

    private void setupLight() {
        this.SphericalLight = (SFSpecialEffectSphericalLightAtom)AtomFactory.createSpecialEffectAtom(21);
        this.SphericalLight.setGUID(this.getMainAtomGuid());
        this.SphericalLight.setActive(true);
        this.SphericalLight.setDefaultValues();
        this.SphericalLight.setInnerColor(this.InnerColor);
        this.SphericalLight.setInnerIntensity(this.InnerIntensity);
        this.SphericalLight.setInnerOn(this.InnerOn);
        if (this.hasInfiniteDuration()) {
            this.SphericalLight.setInnerRadius(this.InnerRadius);
            this.SphericalLight.setOuterRadius(this.OuterRadius);
        } else {
            this.EndStartTime = this.getDuration() * (double)this.ExpandPercentTime;
            this.StartEndTime = this.getDuration() * (double)(1.0f - this.RetractPercentTime);
            float f2 = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            this.SphericalLight.setOuterRadius(f2 * this.OuterRadius);
            this.SphericalLight.setInnerRadius(f2 * this.InnerRadius);
        }
        this.SphericalLight.setOn(true);
        this.SphericalLight.setOuterColorNumber(this.OuterColorNumber);
        this.SphericalLight.setOuterOn(this.OuterOn);
        if (this.getTargetPosition() != null) {
            SFVector3 sFVector3 = new SFVector3(this.TargetOffset);
            sFVector3.add(this.getTargetPosition());
            this.SphericalLight.setPosition(sFVector3);
        } else {
            this.SphericalLight.setPosition(this.TargetOffset);
        }
        this.SphericalLight.setTextureName(this.TextureName);
        this.MessageDelegator.a(this.SphericalLight);
    }

    private void updateLight() {
        SFVector3 sFVector3 = this.TrajectorySpiral.u(this.CurrentTime.TotalTime);
        sFVector3.add(this.TargetOffset);
        if (this.TheRelation != null) {
            this.TheRelation.setDeltaPos(sFVector3);
        } else {
            sFVector3.add(this.getTargetPosition());
            this.SphericalLight.setPosition(sFVector3);
        }
        if (this.hasInfiniteDuration()) {
            return;
        }
        if (this.ExpandPercentTime != 0.0f || this.RetractPercentTime != 0.0f) {
            float f2 = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            this.SphericalLight.setOuterRadius(f2 * this.OuterRadius);
            this.SphericalLight.setInnerRadius(f2 * this.InnerRadius);
        }
    }

    private void removeLight() {
        if (this.SphericalLight != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.SphericalLight);
            this.SphericalLight = null;
        }
    }

    public float getRadius_1() {
        return this.Radius_1;
    }

    public void setRadius_1(float f2) {
        this.Radius_1 = f2;
    }

    public float getRadius_2() {
        return this.Radius_2;
    }

    public void setRadius_2(float f2) {
        this.Radius_2 = f2;
    }

    public float getTimeOfOneRevolution() {
        return this.TimeOfOneRevolution;
    }

    public void setTimeOfOneRevolution(float f2) {
        this.TimeOfOneRevolution = f2;
    }

    public float getSpiralFrequency_1() {
        return this.SpiralFrequency_1;
    }

    public void setSpiralFrequency_1(float f2) {
        this.SpiralFrequency_1 = f2;
    }

    public float getSpiralFrequency_2() {
        return this.SpiralFrequency_2;
    }

    public void setSpiralFrequency_2(float f2) {
        this.SpiralFrequency_2 = f2;
    }

    public int getTrajectoryPlane() {
        return this.TrajectoryPlane;
    }

    public void setTrajectoryPlane(int n2) {
        this.TrajectoryPlane = n2;
    }

    public SFVector3 getTargetOffset() {
        return this.TargetOffset;
    }

    public void setTargetOffset(SFVector3 sFVector3) {
        this.TargetOffset = sFVector3;
    }

    public boolean isInnerOn() {
        return this.InnerOn;
    }

    public void setInnerOn(boolean bl2) {
        this.InnerOn = bl2;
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

    public float getInnerRadius() {
        return this.InnerRadius;
    }

    public void setInnerRadius(float f2) {
        this.InnerRadius = f2;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public float getInnerIntensity() {
        return this.InnerIntensity;
    }

    public void setInnerIntensity(float f2) {
        this.InnerIntensity = f2;
    }

    public SFColorRGBA getInnerColor() {
        return this.InnerColor;
    }

    public void setInnerColor(SFColorRGBA sFColorRGBA) {
        this.InnerColor = sFColorRGBA;
    }

    public int getOuterColorNumber() {
        return this.OuterColorNumber;
    }

    public void setOuterColorNumber(int n2) {
        this.OuterColorNumber = n2;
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

