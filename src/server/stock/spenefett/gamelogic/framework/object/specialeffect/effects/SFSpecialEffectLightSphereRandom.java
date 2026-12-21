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

public class SFSpecialEffectLightSphereRandom
extends SFSpecialEffect {
    private SFSpecialEffectSphericalLightAtom SphericalLight = null;
    private zl Trajectory = null;
    private float MoveAngle = 1.57f;
    private float Speed = 0.07961783f;
    private SFVector3 Radius = null;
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

    SFSpecialEffectLightSphereRandom() {
        this.EffectClassType = 20;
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
        SFSpecialEffectLightSphereRandom sFSpecialEffectLightSphereRandom = (SFSpecialEffectLightSphereRandom)sFSpecialEffect;
        sFSpecialEffectLightSphereRandom.MoveAngle = this.MoveAngle;
        sFSpecialEffectLightSphereRandom.Speed = this.MoveAngle;
        sFSpecialEffectLightSphereRandom.Radius = this.Radius;
        sFSpecialEffectLightSphereRandom.TargetOffset = this.TargetOffset;
        sFSpecialEffectLightSphereRandom.InnerOn = this.InnerOn;
        sFSpecialEffectLightSphereRandom.OuterOn = this.OuterOn;
        sFSpecialEffectLightSphereRandom.OuterRadius = this.OuterRadius;
        sFSpecialEffectLightSphereRandom.InnerRadius = this.InnerRadius;
        sFSpecialEffectLightSphereRandom.TextureName = this.TextureName;
        sFSpecialEffectLightSphereRandom.InnerIntensity = this.InnerIntensity;
        sFSpecialEffectLightSphereRandom.InnerColor = this.InnerColor;
        sFSpecialEffectLightSphereRandom.OuterColorNumber = this.OuterColorNumber;
        sFSpecialEffectLightSphereRandom.ExpandPercentTime = this.ExpandPercentTime;
        sFSpecialEffectLightSphereRandom.RetractPercentTime = this.RetractPercentTime;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.MoveAngle = 1.57f;
        this.Speed = 0.07961783f;
        this.Radius = new SFVector3(1.0f, 1.0f, 1.0f);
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
        this.Trajectory = new zl();
        this.Trajectory.c(this.Radius.x, this.Radius.y, this.Radius.z);
        this.Trajectory.setSpeed(this.Speed);
        this.Trajectory.setMoveAngle(this.MoveAngle);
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
        SFVector3 sFVector3 = this.Trajectory.u(this.CurrentTime.TotalTime);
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

    public float getExpandPercentTime() {
        return this.ExpandPercentTime;
    }

    public void setExpandPercentTime(float f2) {
        this.ExpandPercentTime = f2;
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

    public float getMoveAngle() {
        return this.MoveAngle;
    }

    public void setMoveAngle(float f2) {
        this.MoveAngle = f2;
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

    public SFVector3 getRadius() {
        return this.Radius;
    }

    public void setRadius(SFVector3 sFVector3) {
        this.Radius = sFVector3;
    }

    public float getRetractPercentTime() {
        return this.RetractPercentTime;
    }

    public void setRetractPercentTime(float f2) {
        this.RetractPercentTime = f2;
    }

    public float getSpeed() {
        return this.Speed;
    }

    public void setSpeed(float f2) {
        this.Speed = f2;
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

