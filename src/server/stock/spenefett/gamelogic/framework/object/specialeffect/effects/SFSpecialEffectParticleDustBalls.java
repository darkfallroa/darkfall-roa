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
        double d2 = this.DustBallLifeTime * this.FadeOffPercentTimeStart;
        SpecialEffectParticleManager.a(sFSpecialEffectParticleAtom, this.CurrentTime.TotalTime + (double)this.DustBallLifeTime, this.CurrentTime.TotalTime + d2);
        this.NextTimeToSpawn = this.CurrentTime.TotalTime + ((double)this.MinTimeForSpawn + Math.random() * (double)(this.MaxTimeForSpawn - this.MinTimeForSpawn));
    }

    private void setupPositionalReportSensor() {
        this.PositionalReportSensorGUID = this.MessageDelegator.DT();
        kef kef2 = (kef)this.MessageDelegator.ef(517);
        kef2.GS(1);
        kef2.GT(1 | 2);
        kef2.GU(1);
        kef2.GV(1);
        kef2.b(false);
        kef2.mP(false);
        kef2.ey(false);
        kef2.i(this.getGUID());
        kef2.a(this.PositionalReportSensorGUID);
        kef2.eq(this.getTargetObjectGUID());
        kef2.ep(10);
        this.MessageDelegator.a(kef2);
    }

    private void removePositionalReportSensor() {
        if (this.PositionalReportSensorGUID == null) {
            return;
        }
        kef kef2 = (kef)this.MessageDelegator.ef(517);
        kef2.mP(false);
        kef2.ey(false);
        kef2.i(this.getGUID());
        kef2.a(this.PositionalReportSensorGUID);
        kef2.eq(this.getTargetObjectGUID());
        kef2.GS(2);
        this.MessageDelegator.a(kef2);
        this.PositionalReportSensorGUID = null;
    }

    private void decreasePositionalReportWindowCounter() {
        if (this.PositionalReportSensorGUID == null) {
            return;
        }
        kef kef2 = (kef)this.MessageDelegator.ef(517);
        kef2.mP(false);
        kef2.ey(false);
        kef2.i(this.getGUID());
        kef2.a(this.PositionalReportSensorGUID);
        kef2.eq(this.getTargetObjectGUID());
        kef2.GS(4);
        this.MessageDelegator.a(kef2);
    }

    private void setupPhysicsStateSensor() {
        this.PhysicsStateSensorGUID = this.MessageDelegator.DT();
        diu diu2 = (diu)this.MessageDelegator.ef(519);
        diu2.mP(false);
        diu2.ey(false);
        diu2.i(this.getGUID());
        diu2.b(false);
        diu2.eq(this.getTargetObjectGUID());
        diu2.a(this.PhysicsStateSensorGUID);
        diu2.nW(1);
        diu2.nX(1);
        this.MessageDelegator.a(diu2);
    }

    private void removePhysicsStateSensor() {
        if (this.PhysicsStateSensorGUID == null) {
            return;
        }
        diu diu2 = (diu)this.MessageDelegator.ef(519);
        diu2.mP(false);
        diu2.ey(false);
        diu2.i(this.getGUID());
        diu2.b(false);
        diu2.eq(this.getTargetObjectGUID());
        diu2.a(this.PhysicsStateSensorGUID);
        diu2.nW(2);
        this.MessageDelegator.a(diu2);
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
        switch (sFResponseBase.azW()) {
            case 516: {
                dit dit2 = (dit)sFResponseBase;
                this.LastPosRecieved = dit2.getPosition();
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
                hyz hyz2 = (hyz)sFResponseBase;
                this.InContact = hyz2.brO;
                this.decreasePhysicsStateSensorWindowCounter();
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private double getNewSpawnTime(double d2) {
        double d3 = (double)this.MinTimeForSpawn + Math.random() * (double)(this.MaxTimeForSpawn - this.MinTimeForSpawn);
        return d3 + d2;
    }

    public float getAcceleration() {
        return this.Acceleration;
    }

    public void setAcceleration(float f2) {
        this.Acceleration = f2;
    }

    public float getAnimationFrequency() {
        return this.AnimationFrequency;
    }

    public void setAnimationFrequency(float f2) {
        this.AnimationFrequency = f2;
    }

    public float getColorTurbulencePercent() {
        return this.ColorTurbulencePercent;
    }

    public void setColorTurbulencePercent(float f2) {
        this.ColorTurbulencePercent = f2;
    }

    public float getDustBallLifeTime() {
        return this.DustBallLifeTime;
    }

    public void setDustBallLifeTime(float f2) {
        this.DustBallLifeTime = f2;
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

    public void setEndRotation(float f2) {
        this.EndRotation = f2;
    }

    public float getEndScale() {
        return this.EndScale;
    }

    public void setEndScale(float f2) {
        this.EndScale = f2;
    }

    public float getFadeOffPercentTimeStart() {
        return this.FadeOffPercentTimeStart;
    }

    public void setFadeOffPercentTimeStart(float f2) {
        this.FadeOffPercentTimeStart = f2;
    }

    public float getLifeTime() {
        return this.LifeTime;
    }

    public void setLifeTime(float f2) {
        this.LifeTime = f2;
    }

    public float getMaxTimeForSpawn() {
        return this.MaxTimeForSpawn;
    }

    public void setMaxTimeForSpawn(float f2) {
        this.MaxTimeForSpawn = f2;
    }

    public float getMinTimeForSpawn() {
        return this.MinTimeForSpawn;
    }

    public void setMinTimeForSpawn(float f2) {
        this.MinTimeForSpawn = f2;
    }

    public int getNumParticles() {
        return this.NumParticles;
    }

    public void setNumParticles(int n2) {
        this.NumParticles = n2;
    }

    public int getNumTextures() {
        return this.NumTextures;
    }

    public void setNumTextures(int n2) {
        this.NumTextures = n2;
    }

    public float getOffsetScale() {
        return this.OffsetScale;
    }

    public void setOffsetScale(float f2) {
        this.OffsetScale = f2;
    }

    public float getRotationTurbulencePercent() {
        return this.RotationTurbulencePercent;
    }

    public void setRotationTurbulencePercent(float f2) {
        this.RotationTurbulencePercent = f2;
    }

    public float getScaleTurbulencePercent() {
        return this.ScaleTurbulencePercent;
    }

    public void setScaleTurbulencePercent(float f2) {
        this.ScaleTurbulencePercent = f2;
    }

    public boolean isSpawnOnlyIfMoving() {
        return this.SpawnOnlyIfMoving;
    }

    public void setSpawnOnlyIfMoving(boolean bl2) {
        this.SpawnOnlyIfMoving = bl2;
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

    public void setStartRotation(float f2) {
        this.StartRotation = f2;
    }

    public float getStartScale() {
        return this.StartScale;
    }

    public void setStartScale(float f2) {
        this.StartScale = f2;
    }

    public float getStartSpeed() {
        return this.StartSpeed;
    }

    public void setStartSpeed(float f2) {
        this.StartSpeed = f2;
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

    public void setWindInfluence(float f2) {
        this.WindInfluence = f2;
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

    public void setOnlyActivateIfInContact(boolean bl2) {
        this.OnlyActivateIfInContact = bl2;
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

    public void setUseHDRLParticles(boolean bl2) {
        this.UseHDRLParticles = bl2;
    }

    public float getMotionBlurModifier() {
        return this.MotionBlurModifier;
    }

    public void setMotionBlurModifier(float f2) {
        this.MotionBlurModifier = f2;
    }
}

