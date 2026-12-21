// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFSpecialEffectParticleDustBalls
extends SFSpecialEffect {
    private SFGUID PositionalReportSensorGUID = null;
    private SFGUID PhysicsStateSensorGUID = null;
    private String TextureName = null;
    private int NumTextures = 1;
    private SFColorRGBA StartColor = null;
    private SFColorRGBA EndColor = null;
    private int NumParticles = 20;
    private float LifeTime = 1.0f;
    private float AnimationFrequency = 1.0f;
    private float WindInfluence = 0.0f;
    private float StartScale = 1.0f;
    private float EndScale = 1.0f;
    private float StartRotation = 0.0f;
    private float EndRotation = 0.0f;
    private float RotationTurbulencePercent = 0.0f;
    private float ScaleTurbulencePercent = 0.0f;
    private float ColorTurbulencePercent = 0.0f;
    private float OffsetScale = 0.5f;
    private float StartSpeed = 1.0f;
    private float Acceleration = 1.0f;
    private SFVector3 StartDirection = null;
    private boolean UseHDRLParticles = false;
    private float MotionBlurModifier = 0.0f;
    private float DustBallLifeTime = 1.0f;
    private float FadeOffPercentTimeStart = 0.8f;
    private float MinTimeForSpawn = 0.5f;
    private float MaxTimeForSpawn = 1.0f;
    private boolean SpawnOnlyIfMoving = true;
    private SFVector3 TargetPosOffset = null;
    private boolean OnlyActivateIfInContact = false;
    private SFVector3 LastPosRecieved = null;
    private boolean InContact = false;
    private double NextTimeToSpawn = 0.0;

    SFSpecialEffectParticleDustBalls() {
        this.EffectClassType = 31;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removePositionalReportSensor();
        if (this.OnlyActivateIfInContact) {
            this.removePhysicsStateSensor();
        }
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        if (!this.isRelationEffect()) {
            return;
        }
        this.LastPosRecieved = this.getTargetPosition();
        this.setupPositionalReportSensor();
        if (this.OnlyActivateIfInContact) {
            this.setupPhysicsStateSensor();
        }
    }

    private void spawnNewParticle() {
        SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)AtomFactory.createSpecialEffectAtom(14);
        sFSpecialEffectParticleAtom.setGUID(this.getNewEffectGuid());
        sFSpecialEffectParticleAtom.setActive(true);
        sFSpecialEffectParticleAtom.setEndColor(this.EndColor);
        sFSpecialEffectParticleAtom.setEndRotation(this.EndRotation);
        sFSpecialEffectParticleAtom.setEndScale(this.EndScale);
        sFSpecialEffectParticleAtom.setGravityInfluence(0.0f);
        sFSpecialEffectParticleAtom.setNumParticles(this.NumParticles);
        sFSpecialEffectParticleAtom.setNumTextures(this.NumTextures);
        sFSpecialEffectParticleAtom.setParticleAcceleration(this.Acceleration);
        sFSpecialEffectParticleAtom.setParticleLifeTime(this.LifeTime);
        sFSpecialEffectParticleAtom.setAnimationFrequency(this.AnimationFrequency);
        sFSpecialEffectParticleAtom.setParticleOffsetScale(this.OffsetScale);
        SFVector3 sFVector3 = new SFVector3(this.LastPosRecieved);
        sFVector3.add(this.TargetPosOffset);
        sFSpecialEffectParticleAtom.setParticlePosition(sFVector3);
        sFSpecialEffectParticleAtom.setParticleStartDirection(this.StartDirection);
        sFSpecialEffectParticleAtom.setParticleStartSpeed(this.StartSpeed);
        sFSpecialEffectParticleAtom.setPullAcceleration(0.0f);
        sFSpecialEffectParticleAtom.setPullPoint(new SFVector3());
        sFSpecialEffectParticleAtom.setRotationTurbulencePercent(this.RotationTurbulencePercent);
        sFSpecialEffectParticleAtom.setScaleTurbulencePercent(this.ScaleTurbulencePercent);
        sFSpecialEffectParticleAtom.setColorTurbulencePercent(this.ColorTurbulencePercent);
        sFSpecialEffectParticleAtom.setStartColor(this.StartColor);
        sFSpecialEffectParticleAtom.setStartRotation(this.StartRotation);
        sFSpecialEffectParticleAtom.setStartScale(this.StartScale);
        sFSpecialEffectParticleAtom.setTextureName(this.TextureName);
        sFSpecialEffectParticleAtom.setWindInfluence(this.WindInfluence);
        sFSpecialEffectParticleAtom.setUseHDRParticles(this.UseHDRLParticles);
        sFSpecialEffectParticleAtom.setMotionBlurMultiplier(this.MotionBlurModifier);
        double d = this.DustBallLifeTime * this.FadeOffPercentTimeStart;
        SpecialEffectParticleManager.aaa(sFSpecialEffectParticleAtom, this.CurrentTime.TotalTime + (double)this.DustBallLifeTime, this.CurrentTime.TotalTime + d);
        this.NextTimeToSpawn = this.CurrentTime.TotalTime + ((double)this.MinTimeForSpawn + Math.random() * (double)(this.MaxTimeForSpawn - this.MinTimeForSpawn));
    }

    private void setupPositionalReportSensor() {
        this.PositionalReportSensorGUID = this.MessageDelegator.kbu();
        mnc mnc2 = (mnc)this.MessageDelegator.aae(517);
        mnc2.dth(1);
        mnc2.dti(1 | 2);
        mnc2.dtj(1);
        mnc2.dtk(1);
        mnc2.ayg(false);
        mnc2.avf(false);
        mnc2.bjk(false);
        mnc2.blu(this.getGUID());
        mnc2.bll(this.PositionalReportSensorGUID);
        mnc2.apw(this.getTargetObjectGUID());
        mnc2.cby(10);
        this.MessageDelegator.aaa(mnc2);
    }

    private void removePositionalReportSensor() {
        if (this.PositionalReportSensorGUID == null) {
            return;
        }
        mnc mnc2 = (mnc)this.MessageDelegator.aae(517);
        mnc2.avf(false);
        mnc2.bjk(false);
        mnc2.blu(this.getGUID());
        mnc2.bll(this.PositionalReportSensorGUID);
        mnc2.apw(this.getTargetObjectGUID());
        mnc2.dth(2);
        this.MessageDelegator.aaa(mnc2);
        this.MessageDelegator.bel(this.PositionalReportSensorGUID);
        this.PositionalReportSensorGUID = null;
    }

    private void decreasePositionalReportWindowCounter() {
        if (this.PositionalReportSensorGUID == null) {
            return;
        }
        mnc mnc2 = (mnc)this.MessageDelegator.aae(517);
        mnc2.avf(false);
        mnc2.bjk(false);
        mnc2.blu(this.getGUID());
        mnc2.bll(this.PositionalReportSensorGUID);
        mnc2.apw(this.getTargetObjectGUID());
        mnc2.dth(4);
        this.MessageDelegator.aaa(mnc2);
    }

    private void setupPhysicsStateSensor() {
        this.PhysicsStateSensorGUID = this.MessageDelegator.kbu();
        mnb mnb2 = (mnb)this.MessageDelegator.aae(519);
        mnb2.avf(false);
        mnb2.bjk(false);
        mnb2.blu(this.getGUID());
        mnb2.ayg(false);
        mnb2.apw(this.getTargetObjectGUID());
        mnb2.bll(this.PhysicsStateSensorGUID);
        mnb2.dtf(1);
        mnb2.dtg(1);
        this.MessageDelegator.aaa(mnb2);
    }

    private void removePhysicsStateSensor() {
        if (this.PhysicsStateSensorGUID == null) {
            return;
        }
        mnb mnb2 = (mnb)this.MessageDelegator.aae(519);
        mnb2.avf(false);
        mnb2.bjk(false);
        mnb2.blu(this.getGUID());
        mnb2.ayg(false);
        mnb2.apw(this.getTargetObjectGUID());
        mnb2.bll(this.PhysicsStateSensorGUID);
        mnb2.dtf(2);
        this.MessageDelegator.aaa(mnb2);
        this.MessageDelegator.bel(this.PhysicsStateSensorGUID);
        this.PhysicsStateSensorGUID = null;
    }

    private void decreasePhysicsStateSensorWindowCounter() {
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (!this.SpawnOnlyIfMoving) {
            if (this.OnlyActivateIfInContact) {
                if (this.InContact && this.NextTimeToSpawn <= this.CurrentTime.TotalTime) {
                    this.spawnNewParticle();
                }
            } else if (this.NextTimeToSpawn <= this.CurrentTime.TotalTime) {
                this.spawnNewParticle();
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 516: {
                mtk mtk2 = (mtk)sFResponseBase;
                this.LastPosRecieved = mtk2.getPosition();
                if (this.SpawnOnlyIfMoving && this.NextTimeToSpawn <= this.CurrentTime.TotalTime) {
                    if (this.OnlyActivateIfInContact) {
                        if (this.InContact) {
                            this.spawnNewParticle();
                        }
                    } else {
                        this.spawnNewParticle();
                    }
                }
                this.decreasePositionalReportWindowCounter();
                break;
            }
            case 518: {
                mtj mtj2 = (mtj)sFResponseBase;
                this.InContact = mtj2.qkh;
                this.decreasePhysicsStateSensorWindowCounter();
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private double getNewSpawnTime(double d) {
        double d2 = (double)this.MinTimeForSpawn + Math.random() * (double)(this.MaxTimeForSpawn - this.MinTimeForSpawn);
        return d2 + d;
    }

    public float getAcceleration() {
        return this.Acceleration;
    }

    public void setAcceleration(float f) {
        this.Acceleration = f;
    }

    public float getAnimationFrequency() {
        return this.AnimationFrequency;
    }

    public void setAnimationFrequency(float f) {
        this.AnimationFrequency = f;
    }

    public float getColorTurbulencePercent() {
        return this.ColorTurbulencePercent;
    }

    public void setColorTurbulencePercent(float f) {
        this.ColorTurbulencePercent = f;
    }

    public float getDustBallLifeTime() {
        return this.DustBallLifeTime;
    }

    public void setDustBallLifeTime(float f) {
        this.DustBallLifeTime = f;
    }

    public SFColorRGBA getEndColor() {
        return this.EndColor;
    }

    public void setEndColor(SFColorRGBA sFColorRGBA) {
        this.EndColor = sFColorRGBA;
    }

    public float getEndRotation() {
        return this.EndRotation;
    }

    public void setEndRotation(float f) {
        this.EndRotation = f;
    }

    public float getEndScale() {
        return this.EndScale;
    }

    public void setEndScale(float f) {
        this.EndScale = f;
    }

    public float getFadeOffPercentTimeStart() {
        return this.FadeOffPercentTimeStart;
    }

    public void setFadeOffPercentTimeStart(float f) {
        this.FadeOffPercentTimeStart = f;
    }

    public float getLifeTime() {
        return this.LifeTime;
    }

    public void setLifeTime(float f) {
        this.LifeTime = f;
    }

    public float getMaxTimeForSpawn() {
        return this.MaxTimeForSpawn;
    }

    public void setMaxTimeForSpawn(float f) {
        this.MaxTimeForSpawn = f;
    }

    public float getMinTimeForSpawn() {
        return this.MinTimeForSpawn;
    }

    public void setMinTimeForSpawn(float f) {
        this.MinTimeForSpawn = f;
    }

    public int getNumParticles() {
        return this.NumParticles;
    }

    public void setNumParticles(int n) {
        this.NumParticles = n;
    }

    public int getNumTextures() {
        return this.NumTextures;
    }

    public void setNumTextures(int n) {
        this.NumTextures = n;
    }

    public float getOffsetScale() {
        return this.OffsetScale;
    }

    public void setOffsetScale(float f) {
        this.OffsetScale = f;
    }

    public float getRotationTurbulencePercent() {
        return this.RotationTurbulencePercent;
    }

    public void setRotationTurbulencePercent(float f) {
        this.RotationTurbulencePercent = f;
    }

    public float getScaleTurbulencePercent() {
        return this.ScaleTurbulencePercent;
    }

    public void setScaleTurbulencePercent(float f) {
        this.ScaleTurbulencePercent = f;
    }

    public boolean isSpawnOnlyIfMoving() {
        return this.SpawnOnlyIfMoving;
    }

    public void setSpawnOnlyIfMoving(boolean bl) {
        this.SpawnOnlyIfMoving = bl;
    }

    public SFColorRGBA getStartColor() {
        return this.StartColor;
    }

    public void setStartColor(SFColorRGBA sFColorRGBA) {
        this.StartColor = sFColorRGBA;
    }

    public SFVector3 getStartDirection() {
        return this.StartDirection;
    }

    public void setStartDirection(SFVector3 sFVector3) {
        this.StartDirection = sFVector3;
    }

    public float getStartRotation() {
        return this.StartRotation;
    }

    public void setStartRotation(float f) {
        this.StartRotation = f;
    }

    public float getStartScale() {
        return this.StartScale;
    }

    public void setStartScale(float f) {
        this.StartScale = f;
    }

    public float getStartSpeed() {
        return this.StartSpeed;
    }

    public void setStartSpeed(float f) {
        this.StartSpeed = f;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public float getWindInfluence() {
        return this.WindInfluence;
    }

    public void setWindInfluence(float f) {
        this.WindInfluence = f;
    }

    public SFVector3 getTargetPosOffset() {
        return this.TargetPosOffset;
    }

    public void setTargetPosOffset(SFVector3 sFVector3) {
        this.TargetPosOffset = sFVector3;
    }

    public boolean isOnlyActivateIfInContact() {
        return this.OnlyActivateIfInContact;
    }

    public void setOnlyActivateIfInContact(boolean bl) {
        this.OnlyActivateIfInContact = bl;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectParticleDustBalls sFSpecialEffectParticleDustBalls = (SFSpecialEffectParticleDustBalls)sFSpecialEffect;
        sFSpecialEffectParticleDustBalls.TextureName = this.TextureName;
        sFSpecialEffectParticleDustBalls.NumTextures = this.NumTextures;
        sFSpecialEffectParticleDustBalls.StartColor = this.StartColor;
        sFSpecialEffectParticleDustBalls.EndColor = this.EndColor;
        sFSpecialEffectParticleDustBalls.NumParticles = this.NumParticles;
        sFSpecialEffectParticleDustBalls.LifeTime = this.LifeTime;
        sFSpecialEffectParticleDustBalls.AnimationFrequency = this.AnimationFrequency;
        sFSpecialEffectParticleDustBalls.WindInfluence = this.WindInfluence;
        sFSpecialEffectParticleDustBalls.StartScale = this.StartScale;
        sFSpecialEffectParticleDustBalls.EndScale = this.EndScale;
        sFSpecialEffectParticleDustBalls.StartRotation = this.StartRotation;
        sFSpecialEffectParticleDustBalls.EndRotation = this.EndRotation;
        sFSpecialEffectParticleDustBalls.RotationTurbulencePercent = this.RotationTurbulencePercent;
        sFSpecialEffectParticleDustBalls.ScaleTurbulencePercent = this.ScaleTurbulencePercent;
        sFSpecialEffectParticleDustBalls.ColorTurbulencePercent = this.ColorTurbulencePercent;
        sFSpecialEffectParticleDustBalls.OffsetScale = this.OffsetScale;
        sFSpecialEffectParticleDustBalls.StartSpeed = this.StartSpeed;
        sFSpecialEffectParticleDustBalls.Acceleration = this.Acceleration;
        sFSpecialEffectParticleDustBalls.StartDirection = this.StartDirection;
        sFSpecialEffectParticleDustBalls.DustBallLifeTime = this.DustBallLifeTime;
        sFSpecialEffectParticleDustBalls.FadeOffPercentTimeStart = this.FadeOffPercentTimeStart;
        sFSpecialEffectParticleDustBalls.MinTimeForSpawn = this.MinTimeForSpawn;
        sFSpecialEffectParticleDustBalls.MaxTimeForSpawn = this.MaxTimeForSpawn;
        sFSpecialEffectParticleDustBalls.SpawnOnlyIfMoving = this.SpawnOnlyIfMoving;
        sFSpecialEffectParticleDustBalls.TargetPosOffset = this.TargetPosOffset;
        sFSpecialEffectParticleDustBalls.OnlyActivateIfInContact = this.OnlyActivateIfInContact;
        sFSpecialEffectParticleDustBalls.UseHDRLParticles = this.UseHDRLParticles;
        sFSpecialEffectParticleDustBalls.MotionBlurModifier = this.MotionBlurModifier;
    }

    @Override
    public void setDefaultValues() {
        this.TextureName = null;
        this.NumTextures = 1;
        this.StartColor = SFColorRGBA.BRIGHT_WHITE;
        this.EndColor = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
        this.NumParticles = 20;
        this.LifeTime = 0.5f;
        this.AnimationFrequency = 1.0f;
        this.WindInfluence = 0.0f;
        this.StartScale = 1.0f;
        this.EndScale = 1.0f;
        this.StartRotation = 0.0f;
        this.EndRotation = 0.0f;
        this.RotationTurbulencePercent = 0.0f;
        this.ScaleTurbulencePercent = 0.0f;
        this.ColorTurbulencePercent = 0.0f;
        this.OffsetScale = 0.5f;
        this.StartSpeed = 1.0f;
        this.Acceleration = 1.0f;
        this.StartDirection = new SFVector3();
        this.DustBallLifeTime = 1.0f;
        this.FadeOffPercentTimeStart = 0.8f;
        this.MinTimeForSpawn = 0.2f;
        this.MaxTimeForSpawn = 0.5f;
        this.SpawnOnlyIfMoving = true;
        this.TargetPosOffset = new SFVector3();
        this.OnlyActivateIfInContact = false;
        this.UseHDRLParticles = false;
        this.MotionBlurModifier = 0.0f;
    }

    public boolean isUseHDRLParticles() {
        return this.UseHDRLParticles;
    }

    public void setUseHDRLParticles(boolean bl) {
        this.UseHDRLParticles = bl;
    }

    public float getMotionBlurModifier() {
        return this.MotionBlurModifier;
    }

    public void setMotionBlurModifier(float f) {
        this.MotionBlurModifier = f;
    }
}

