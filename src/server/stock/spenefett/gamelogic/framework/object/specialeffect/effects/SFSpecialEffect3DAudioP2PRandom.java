// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio3DAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFVector3;

public class SFSpecialEffect3DAudioP2PRandom
extends SFSpecialEffect {
    private SFSpecialEffectAudio3DAtom Audio3D = null;
    private kaj Trajectory = null;
    private SFVector3 Point1 = null;
    private SFVector3 Point2 = null;
    private float Speed = 1.0f;
    private float StepLengthMin = 1.0f;
    private float StepLengthMax = 2.0f;
    private float Radius = 2.0f;
    private float MaxTurnAngle = 1.0f;
    private boolean LinearInterpolation = false;
    private boolean UseSourceAndTargetPosition = false;
    private boolean SetupSourceAndTargetSensors = false;
    private float MaxDistance = 0.0f;
    private float MinDistance = 0.0f;
    private int InsideConeAngle = 360;
    private int OutsideConeAngle = 360;
    private SFVector3 ConeOrientation = null;
    private long ConeOutsideVolume = 0L;
    private boolean Looping = true;
    private boolean PlayingOnce = false;
    private String XMLFileName = null;
    private kli TheRelation = null;
    private bds TargetObjectSensor = null;
    private bds SourceObjectSensor = null;

    SFSpecialEffect3DAudioP2PRandom() {
        this.EffectClassType = 27;
        this.AudioDuration = Float.valueOf(-1.0f);
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeAudio();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateTrajectory();
        if (!this.UpdateOutsideCameraRange && this.isCameraReady()) {
            float f2 = kno.d(this.getCameraReadOnlyPosition(), this.Trajectory.bWp(), this.Trajectory.bWq());
            if (f2 < this.getMaxCamDistUpdateSpecialEffect()) {
                this.updateAudio();
            }
        } else {
            this.updateAudio();
        }
    }

    @Override
    protected int getMainEffectObjectType() {
        return 3;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.setupTrajectory();
        this.createAudio();
        if (this.isRelationEffect()) {
            this.TheRelation = this.setupPositionalRelation(this.getTargetObjectGUID(), this.Audio3D.getGUID(), this.getMainEffectObjectType());
        }
        if (this.SetupSourceAndTargetSensors) {
            assert (this.getTargetObjectGUID() != null);
            assert (this.getSourceObjectGUID() != null);
            this.TargetObjectSensor = this.setupPositionalSensorOnTargetObject();
            this.SourceObjectSensor = this.setupPositionalSensorOnSourceObject();
        }
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffect3DAudioP2PRandom sFSpecialEffect3DAudioP2PRandom = (SFSpecialEffect3DAudioP2PRandom)sFSpecialEffect;
        sFSpecialEffect3DAudioP2PRandom.MaxDistance = this.MaxDistance;
        sFSpecialEffect3DAudioP2PRandom.MinDistance = this.MinDistance;
        sFSpecialEffect3DAudioP2PRandom.InsideConeAngle = this.InsideConeAngle;
        sFSpecialEffect3DAudioP2PRandom.OutsideConeAngle = this.OutsideConeAngle;
        sFSpecialEffect3DAudioP2PRandom.ConeOrientation = this.ConeOrientation;
        sFSpecialEffect3DAudioP2PRandom.ConeOutsideVolume = this.ConeOutsideVolume;
        sFSpecialEffect3DAudioP2PRandom.Looping = this.Looping;
        sFSpecialEffect3DAudioP2PRandom.PlayingOnce = this.PlayingOnce;
        sFSpecialEffect3DAudioP2PRandom.XMLFileName = this.XMLFileName;
        sFSpecialEffect3DAudioP2PRandom.Point1 = this.Point1;
        sFSpecialEffect3DAudioP2PRandom.Point2 = this.Point2;
        sFSpecialEffect3DAudioP2PRandom.Speed = this.Speed;
        sFSpecialEffect3DAudioP2PRandom.StepLengthMin = this.StepLengthMin;
        sFSpecialEffect3DAudioP2PRandom.StepLengthMax = this.StepLengthMax;
        sFSpecialEffect3DAudioP2PRandom.Radius = this.Radius;
        sFSpecialEffect3DAudioP2PRandom.MaxTurnAngle = this.MaxTurnAngle;
        sFSpecialEffect3DAudioP2PRandom.LinearInterpolation = this.LinearInterpolation;
        sFSpecialEffect3DAudioP2PRandom.UseSourceAndTargetPosition = this.UseSourceAndTargetPosition;
        sFSpecialEffect3DAudioP2PRandom.SetupSourceAndTargetSensors = this.SetupSourceAndTargetSensors;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.MaxDistance = 100.0f;
        this.MinDistance = 0.0f;
        this.InsideConeAngle = 360;
        this.OutsideConeAngle = 360;
        this.ConeOrientation = new SFVector3(0.0f, 1.0f, 0.0f);
        this.ConeOutsideVolume = 0L;
        this.Looping = true;
        this.PlayingOnce = false;
        this.XMLFileName = null;
        this.Point1 = new SFVector3(1.0f, 0.0f, 0.0f);
        this.Point2 = new SFVector3(-1.0f, 0.0f, 0.0f);
        this.Speed = 0.2f;
        this.StepLengthMin = 0.1f;
        this.StepLengthMax = 0.3f;
        this.Radius = 2.0f;
        this.MaxTurnAngle = 1.5707964f;
        this.LinearInterpolation = true;
        this.UseSourceAndTargetPosition = true;
        this.SetupSourceAndTargetSensors = true;
    }

    protected void createAudio() {
        this.Audio3D = (SFSpecialEffectAudio3DAtom)AtomFactory.createSpecialEffectAtom(4);
        this.Audio3D.setGUID(this.getMainAtomGuid());
        this.Audio3D.setActive(true);
        this.Audio3D.setConeOrientation(this.ConeOrientation);
        this.Audio3D.setConeOutsideVolume(this.ConeOutsideVolume);
        this.Audio3D.setInsideConeAngle(this.InsideConeAngle);
        this.Audio3D.setLooping(this.Looping);
        this.Audio3D.setPlaying(true);
        this.Audio3D.setMaxDistance(this.MaxDistance);
        this.Audio3D.setMinDistance(this.MinDistance);
        this.Audio3D.setMode(0);
        this.Audio3D.setOutsideConeAngle(this.OutsideConeAngle);
        this.Audio3D.setPlayingOnce(this.PlayingOnce);
        this.Audio3D.setVelocity(new SFVector3());
        this.Audio3D.setXMLFileName(this.XMLFileName);
        SFVector3 sFVector3 = this.Trajectory.u(this.CurrentTime.TotalTime);
        this.Audio3D.setAudioPosition(sFVector3);
        this.Audio3D.setDurationWaiter(this);
        this.MessageDelegator.a(this.Audio3D);
    }

    protected void removeAudio() {
        if (this.Audio3D == null) {
            return;
        }
        SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.Audio3D);
        this.Audio3D = null;
    }

    private void setupTrajectory() {
        this.Trajectory = new kaj();
        if (this.UseSourceAndTargetPosition) {
            SFVector3 sFVector3 = new SFVector3(this.Point1);
            if (this.getSourcePosition() != null) {
                sFVector3.add(this.getSourcePosition());
            } else {
                sFVector3.add(this.getTargetPosition());
            }
            SFVector3 sFVector32 = new SFVector3(this.Point2);
            sFVector32.add(this.getTargetPosition());
            this.Trajectory.p(sFVector3, sFVector32);
        } else if (this.isRelationEffect()) {
            this.Trajectory.p(this.Point1, this.Point2);
        } else {
            SFVector3 sFVector3 = new SFVector3(this.Point1);
            sFVector3.add(this.getTargetPosition());
            SFVector3 sFVector33 = new SFVector3(this.Point2);
            sFVector33.add(this.getTargetPosition());
            this.Trajectory.p(sFVector3, sFVector33);
        }
        this.Trajectory.setMaxTurnAngle(this.MaxTurnAngle);
        this.Trajectory.setRadius(this.Radius);
        this.Trajectory.setSpeed(this.Speed);
        this.Trajectory.setStepLengthMax(this.StepLengthMax);
        this.Trajectory.setStepLengthMin(this.StepLengthMin);
        this.Trajectory.setLinearInterpolation(this.LinearInterpolation);
    }

    private void updateTrajectory() {
        if (this.SetupSourceAndTargetSensors) {
            SFVector3 sFVector3;
            if (this.SourceObjectSensor != null) {
                sFVector3 = new SFVector3(this.SourceObjectSensor.getPosition());
                sFVector3.add(this.Point1);
                this.Trajectory.cM(sFVector3);
            }
            if (this.TargetObjectSensor != null) {
                sFVector3 = new SFVector3(this.TargetObjectSensor.getPosition());
                sFVector3.add(this.Point2);
                this.Trajectory.setPoint1(sFVector3);
            }
        }
    }

    private void updateAudio() {
        SFVector3 sFVector3 = this.Trajectory.u(this.CurrentTime.TotalTime);
        if (this.TheRelation != null) {
            this.TheRelation.setDeltaPos(sFVector3);
        } else {
            this.Audio3D.setAudioPosition(sFVector3);
        }
    }

    public SFVector3 getConeOrientation() {
        return this.ConeOrientation;
    }

    public void setConeOrientation(SFVector3 sFVector3) {
        this.ConeOrientation = sFVector3;
    }

    public long getConeOutsideVolume() {
        return this.ConeOutsideVolume;
    }

    public void setConeOutsideVolume(long l2) {
        this.ConeOutsideVolume = l2;
    }

    public int getInsideConeAngle() {
        return this.InsideConeAngle;
    }

    public void setInsideConeAngle(int n2) {
        this.InsideConeAngle = n2;
    }

    public boolean isLinearInterpolation() {
        return this.LinearInterpolation;
    }

    public void setLinearInterpolation(boolean bl2) {
        this.LinearInterpolation = bl2;
    }

    public boolean isLooping() {
        return this.Looping;
    }

    public void setLooping(boolean bl2) {
        this.Looping = bl2;
    }

    public float getMaxDistance() {
        return this.MaxDistance;
    }

    public void setMaxDistance(float f2) {
        this.MaxDistance = f2;
    }

    public float getMaxTurnAngle() {
        return this.MaxTurnAngle;
    }

    public void setMaxTurnAngle(float f2) {
        this.MaxTurnAngle = f2;
    }

    public float getMinDistance() {
        return this.MinDistance;
    }

    public void setMinDistance(float f2) {
        this.MinDistance = f2;
    }

    public int getOutsideConeAngle() {
        return this.OutsideConeAngle;
    }

    public void setOutsideConeAngle(int n2) {
        this.OutsideConeAngle = n2;
    }

    public boolean isPlayingOnce() {
        return this.PlayingOnce;
    }

    public void setPlayingOnce(boolean bl2) {
        this.PlayingOnce = bl2;
    }

    public SFVector3 getPoint1() {
        return this.Point1;
    }

    public void setPoint1(SFVector3 sFVector3) {
        this.Point1 = sFVector3;
    }

    public SFVector3 getPoint2() {
        return this.Point2;
    }

    public void setPoint2(SFVector3 sFVector3) {
        this.Point2 = sFVector3;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f2) {
        this.Radius = f2;
    }

    public boolean isSetupSourceAndTargetSensors() {
        return this.SetupSourceAndTargetSensors;
    }

    public void setSetupSourceAndTargetSensors(boolean bl2) {
        this.SetupSourceAndTargetSensors = bl2;
    }

    public float getSpeed() {
        return this.Speed;
    }

    public void setSpeed(float f2) {
        this.Speed = f2;
    }

    public float getStepLengthMax() {
        return this.StepLengthMax;
    }

    public void setStepLengthMax(float f2) {
        this.StepLengthMax = f2;
    }

    public float getStepLengthMin() {
        return this.StepLengthMin;
    }

    public void setStepLengthMin(float f2) {
        this.StepLengthMin = f2;
    }

    public boolean isUseSourceAndTargetPosition() {
        return this.UseSourceAndTargetPosition;
    }

    public void setUseSourceAndTargetPosition(boolean bl2) {
        this.UseSourceAndTargetPosition = bl2;
    }

    public String getXMLFileName() {
        return this.XMLFileName;
    }

    public void setXMLFileName(String string) {
        this.XMLFileName = string;
    }
}

