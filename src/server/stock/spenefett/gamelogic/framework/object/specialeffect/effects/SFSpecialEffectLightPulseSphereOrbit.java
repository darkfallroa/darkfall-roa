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

public class SFSpecialEffectLightPulseSphereOrbit
extends SFSpecialEffect {
    private SFSpecialEffectSphericalLightAtom SphericalLight = null;
    private ikg Trajectory = null;
    private int NumLoops = 1;
    private SFVector3 Orientation = null;
    private SFVector3 Radius = null;
    private float FullCycleTime = 1.0f;
    private SFVector3 TargetOffset = null;
    private boolean InnerOn = false;
    private boolean OuterOn = true;
    private String TextureName = null;
    private float InnerIntensity = 0.0f;
    private SFColorRGBA InnerColor = null;
    private int OuterColorNumber = 7;
    private float ExpandPercentTime = 0.0f;
    private float RetractPercentTime = 0.0f;
    private float OuterRadiusMax = 2.0f;
    private float OuterRadiusMin = 0.5f;
    private float InnerRadiusMax = 3.0f;
    private float InnerRadiusMin = 1.0f;
    private float PulseSpeed = 1.0f;
    private static final int SIN_PULSE = 0;
    private static final int LN_PULSE = 1;
    private static final int LN_SQUARE_PULSE = 2;
    private static final int RANDOM_PULSE = 3;
    private int PulseType = 0;
    private double EndStartTime;
    private double StartEndTime;
    private kli TheRelation = null;

    public SFSpecialEffectLightPulseSphereOrbit() {
        this.EffectClassType = 67;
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
        SFSpecialEffectLightPulseSphereOrbit sFSpecialEffectLightPulseSphereOrbit = (SFSpecialEffectLightPulseSphereOrbit)sFSpecialEffect;
        sFSpecialEffectLightPulseSphereOrbit.NumLoops = this.NumLoops;
        sFSpecialEffectLightPulseSphereOrbit.Orientation = this.Orientation;
        sFSpecialEffectLightPulseSphereOrbit.Radius = this.Radius;
        sFSpecialEffectLightPulseSphereOrbit.FullCycleTime = this.FullCycleTime;
        sFSpecialEffectLightPulseSphereOrbit.TargetOffset = this.TargetOffset;
        sFSpecialEffectLightPulseSphereOrbit.InnerOn = this.InnerOn;
        sFSpecialEffectLightPulseSphereOrbit.OuterOn = this.OuterOn;
        sFSpecialEffectLightPulseSphereOrbit.TextureName = this.TextureName;
        sFSpecialEffectLightPulseSphereOrbit.InnerIntensity = this.InnerIntensity;
        sFSpecialEffectLightPulseSphereOrbit.InnerColor = this.InnerColor;
        sFSpecialEffectLightPulseSphereOrbit.OuterColorNumber = this.OuterColorNumber;
        sFSpecialEffectLightPulseSphereOrbit.ExpandPercentTime = this.ExpandPercentTime;
        sFSpecialEffectLightPulseSphereOrbit.RetractPercentTime = this.RetractPercentTime;
        sFSpecialEffectLightPulseSphereOrbit.OuterRadiusMax = this.OuterRadiusMax;
        sFSpecialEffectLightPulseSphereOrbit.OuterRadiusMin = this.OuterRadiusMin;
        sFSpecialEffectLightPulseSphereOrbit.InnerRadiusMax = this.InnerRadiusMax;
        sFSpecialEffectLightPulseSphereOrbit.InnerRadiusMin = this.InnerRadiusMin;
        sFSpecialEffectLightPulseSphereOrbit.PulseType = this.PulseType;
        sFSpecialEffectLightPulseSphereOrbit.PulseSpeed = this.PulseSpeed;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.NumLoops = 2;
        this.Orientation = new SFVector3(0.0f, 3.14f, 0.0f);
        this.Radius = new SFVector3(1.0f, 1.0f, 1.0f);
        this.FullCycleTime = 1.0f;
        this.TargetOffset = new SFVector3(0.0f, 0.0f, 0.0f);
        this.InnerOn = false;
        this.OuterOn = true;
        this.TextureName = null;
        this.InnerIntensity = 1.0f;
        this.InnerColor = SFColorRGBA.BRIGHT_WHITE;
        this.OuterColorNumber = 7;
        this.ExpandPercentTime = 0.0f;
        this.RetractPercentTime = 0.0f;
        this.OuterRadiusMax = 2.0f;
        this.OuterRadiusMin = 0.5f;
        this.InnerRadiusMax = 3.0f;
        this.InnerRadiusMin = 1.0f;
        this.PulseType = 0;
        this.PulseSpeed = 1.0f;
    }

    private void setupTrajectory() {
        this.Trajectory = new ikg();
        this.Trajectory.setRadius(this.Radius);
        this.Trajectory.setNumLoops(this.NumLoops);
        this.Trajectory.setFullCycleTime(this.FullCycleTime);
        jei jei2 = new jei(this.Orientation);
        this.Trajectory.M(jei2);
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
            this.SphericalLight.setInnerRadius(this.InnerRadiusMax);
            this.SphericalLight.setOuterRadius(this.OuterRadiusMax);
        } else {
            this.EndStartTime = this.getDuration() * (double)this.ExpandPercentTime;
            this.StartEndTime = this.getDuration() * (double)(1.0f - this.RetractPercentTime);
            float f2 = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            if (this.OuterOn) {
                this.SphericalLight.setOuterRadius(f2 * this.OuterRadiusMax);
            }
            if (this.InnerOn) {
                this.SphericalLight.setInnerRadius(f2 * this.InnerRadiusMax);
            }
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
        SFVector3 sFVector3 = this.Trajectory.u(this.CurrentTime.TotalTime);
        sFVector3.add(this.TargetOffset);
        if (this.TheRelation != null) {
            this.TheRelation.setDeltaPos(sFVector3);
        } else {
            sFVector3.add(this.getTargetPosition());
            this.SphericalLight.setPosition(sFVector3);
        }
        float f2 = (float)(this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime) * this.PulseSpeed;
        float f3 = 1.0f;
        switch (this.PulseType) {
            case 0: {
                f3 = (float)Math.sin(f2);
                break;
            }
            case 1: {
                f3 = (float)Math.abs(Math.sin(Math.abs(Math.log(f2) * Math.abs(Math.sin(f2)))));
                break;
            }
            case 2: {
                f3 = (float)Math.sin(Math.abs(Math.log(f2)) * Math.abs(Math.sin(f2)));
                break;
            }
            case 3: {
                f3 = (float)Math.random();
                break;
            }
            default: {
                f3 = (float)Math.sin(f2);
            }
        }
        this.SphericalLight.setOuterRadius(koz.lerp(this.OuterRadiusMin, this.OuterRadiusMax, f3));
        this.SphericalLight.setInnerRadius(koz.lerp(this.InnerRadiusMin, this.InnerRadiusMax, f3));
        if (this.hasInfiniteDuration()) {
            return;
        }
        if (this.ExpandPercentTime != 0.0f || this.RetractPercentTime != 0.0f) {
            float f4 = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            if (f4 >= 0.99f) {
                return;
            }
            this.SphericalLight.setOuterRadius(f4 * this.OuterRadiusMax);
            this.SphericalLight.setInnerRadius(f4 * this.InnerRadiusMax);
        }
    }

    private void removeLight() {
        if (this.SphericalLight != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.SphericalLight);
            this.SphericalLight = null;
        }
    }

    public int getNumLoops() {
        return this.NumLoops;
    }

    public void setNumLoops(int n2) {
        this.NumLoops = n2;
    }

    public SFVector3 getOrientation() {
        return this.Orientation;
    }

    public void setOrientation(SFVector3 sFVector3) {
        this.Orientation = sFVector3;
    }

    public SFVector3 getRadius() {
        return this.Radius;
    }

    public void setRadius(SFVector3 sFVector3) {
        this.Radius = sFVector3;
    }

    public float getFullCycleTime() {
        return this.FullCycleTime;
    }

    public void setFullCycleTime(float f2) {
        this.FullCycleTime = f2;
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

    public float getOuterRadiusMax() {
        return this.OuterRadiusMax;
    }

    public void setOuterRadiusMax(float f2) {
        this.OuterRadiusMax = f2;
    }

    public float getOuterRadiusMin() {
        return this.OuterRadiusMin;
    }

    public void setOuterRadiusMin(float f2) {
        this.OuterRadiusMin = f2;
    }

    public float getInnerRadiusMax() {
        return this.InnerRadiusMax;
    }

    public void setInnerRadiusMax(float f2) {
        this.InnerRadiusMax = f2;
    }

    public float getInnerRadiusMin() {
        return this.InnerRadiusMin;
    }

    public void setInnerRadiusMin(float f2) {
        this.InnerRadiusMin = f2;
    }

    public float getPulseSpeed() {
        return this.PulseSpeed;
    }

    public void setPulseSpeed(float f2) {
        this.PulseSpeed = f2;
    }

    public int getPulseType() {
        return this.PulseType;
    }

    public void setPulseType(int n2) {
        this.PulseType = n2;
    }
}

