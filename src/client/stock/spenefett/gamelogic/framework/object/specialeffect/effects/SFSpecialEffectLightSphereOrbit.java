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

public class SFSpecialEffectLightSphereOrbit
extends SFSpecialEffect {
    private SFSpecialEffectSphericalLightAtom SphericalLight = null;
    private nss Trajectory = null;
    private int NumLoops = 1;
    private SFVector3 Orientation = null;
    private SFVector3 Radius = null;
    private float FullCycleTime = 1.0f;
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
    private dpp TheRelation = null;

    SFSpecialEffectLightSphereOrbit() {
        this.EffectClassType = 21;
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
        SFSpecialEffectLightSphereOrbit sFSpecialEffectLightSphereOrbit = (SFSpecialEffectLightSphereOrbit)sFSpecialEffect;
        sFSpecialEffectLightSphereOrbit.NumLoops = this.NumLoops;
        sFSpecialEffectLightSphereOrbit.Orientation = this.Orientation;
        sFSpecialEffectLightSphereOrbit.Radius = this.Radius;
        sFSpecialEffectLightSphereOrbit.FullCycleTime = this.FullCycleTime;
        sFSpecialEffectLightSphereOrbit.TargetOffset = this.TargetOffset;
        sFSpecialEffectLightSphereOrbit.InnerOn = this.InnerOn;
        sFSpecialEffectLightSphereOrbit.OuterOn = this.OuterOn;
        sFSpecialEffectLightSphereOrbit.OuterRadius = this.OuterRadius;
        sFSpecialEffectLightSphereOrbit.InnerRadius = this.InnerRadius;
        sFSpecialEffectLightSphereOrbit.TextureName = this.TextureName;
        sFSpecialEffectLightSphereOrbit.InnerIntensity = this.InnerIntensity;
        sFSpecialEffectLightSphereOrbit.InnerColor = this.InnerColor;
        sFSpecialEffectLightSphereOrbit.OuterColorNumber = this.OuterColorNumber;
        sFSpecialEffectLightSphereOrbit.ExpandPercentTime = this.ExpandPercentTime;
        sFSpecialEffectLightSphereOrbit.RetractPercentTime = this.RetractPercentTime;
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
        this.Trajectory = new nss();
        this.Trajectory.setRadius(this.Radius);
        this.Trajectory.setNumLoops(this.NumLoops);
        this.Trajectory.setFullCycleTime(this.FullCycleTime);
        nir nir2 = new nir(this.Orientation);
        this.Trajectory.act(nir2);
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
            float f = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            this.SphericalLight.setOuterRadius(f * this.OuterRadius);
            this.SphericalLight.setInnerRadius(f * this.InnerRadius);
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
        this.MessageDelegator.aaa(this.SphericalLight);
    }

    private void updateLight() {
        SFVector3 sFVector3 = this.Trajectory.ajr(this.CurrentTime.TotalTime);
        sFVector3.add(this.TargetOffset);
        if (this.TheRelation != null) {
            this.TheRelation.abu(sFVector3);
        } else {
            sFVector3.add(this.getTargetPosition());
            this.SphericalLight.setPosition(sFVector3);
        }
        if (this.hasInfiniteDuration()) {
            return;
        }
        if (this.ExpandPercentTime != 0.0f || this.RetractPercentTime != 0.0f) {
            float f = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
            this.SphericalLight.setOuterRadius(f * this.OuterRadius);
            this.SphericalLight.setInnerRadius(f * this.InnerRadius);
        }
    }

    private void removeLight() {
        if (this.SphericalLight != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.SphericalLight);
            this.SphericalLight = null;
        }
    }

    public float getExpandPercentTime() {
        return this.ExpandPercentTime;
    }

    public void setExpandPercentTime(float f) {
        this.ExpandPercentTime = f;
    }

    public float getFullCycleTime() {
        return this.FullCycleTime;
    }

    public void setFullCycleTime(float f) {
        this.FullCycleTime = f;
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

    public void setInnerIntensity(float f) {
        this.InnerIntensity = f;
    }

    public boolean isInnerOn() {
        return this.InnerOn;
    }

    public void setInnerOn(boolean bl) {
        this.InnerOn = bl;
    }

    public float getInnerRadius() {
        return this.InnerRadius;
    }

    public void setInnerRadius(float f) {
        this.InnerRadius = f;
    }

    public int getNumLoops() {
        return this.NumLoops;
    }

    public void setNumLoops(int n) {
        this.NumLoops = n;
    }

    public SFVector3 getOrientation() {
        return this.Orientation;
    }

    public void setOrientation(SFVector3 sFVector3) {
        this.Orientation = sFVector3;
    }

    public int getOuterColorNumber() {
        return this.OuterColorNumber;
    }

    public void setOuterColorNumber(int n) {
        this.OuterColorNumber = n;
    }

    public boolean isOuterOn() {
        return this.OuterOn;
    }

    public void setOuterOn(boolean bl) {
        this.OuterOn = bl;
    }

    public float getOuterRadius() {
        return this.OuterRadius;
    }

    public void setOuterRadius(float f) {
        this.OuterRadius = f;
    }

    public SFVector3 getRadius() {
        return this.Radius;
    }

    public void setRadius(SFVector3 sFVector3) {
        this.Radius = sFVector3;
    }

    public float getRetractPercentTime() {
        return this.RetractPercentTime;
    }

    public void setRetractPercentTime(float f) {
        this.RetractPercentTime = f;
    }

    public SFVector3 getTargetOffset() {
        return this.TargetOffset;
    }

    public void setTargetOffset(SFVector3 sFVector3) {
        this.TargetOffset = sFVector3;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }
}

