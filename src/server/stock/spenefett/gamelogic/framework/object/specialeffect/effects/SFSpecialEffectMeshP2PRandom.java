// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectTracerAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class SFSpecialEffectMeshP2PRandom
extends SFSpecialEffect {
    private SFSpecialEffectMeshAtom MeshAtom = null;
    private SFVector3 StartRotation = null;
    private String MeshXML = null;
    private SFColorRGBA MeshColor = null;
    private boolean RotateMeshY = false;
    private float MaxYRot = 0.5f;
    private float MaxYRotPrSec = 0.1f;
    private float CurrentYRot = 0.0f;
    private boolean CurrentYRotIncreasing = true;
    private kaj Trajectory = null;
    private SFSpecialEffectTracerAtom Tracer = null;
    private SFVector3 Point1 = null;
    private SFVector3 Point2 = null;
    private float Speed = 0.2f;
    private float StepLengthMin = 1.0f;
    private float StepLengthMax = 2.0f;
    private float Radius = 2.0f;
    private float MaxTurnAngle = 1.0f;
    private float MaxRadiusDelta = 1.0f;
    private boolean LinearInterpolation = false;
    private boolean UseTracer = false;
    private float TracerScale = 0.2f;
    private SFColorRGBA TracerColorStart = null;
    private SFColorRGBA TracerColorEnd = null;
    private int NumberOfTracerPoints = 10;
    private boolean TracerFaceCamera = false;
    private boolean UseSourceAndTargetPosition = false;
    private boolean SetupSourceAndTargetSensors = false;
    private kli TheRelation = null;
    private bds TargetObjectSensor = null;
    private bds SourceObjectSensor = null;
    private SFVector3 PreviousSamplePos = null;

    public SFSpecialEffectMeshP2PRandom() {
        this.EffectClassType = 34;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeObject();
        if (this.Tracer != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.Tracer);
            this.Tracer = null;
        }
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.setupTrajectory();
        this.createObject();
        if (this.isRelationEffect()) {
            this.TheRelation = this.setupPositionalRelation(this.getTargetObjectGUID(), this.MeshAtom.getGUID(), this.getMainEffectObjectType());
        }
        if (this.SetupSourceAndTargetSensors) {
            assert (this.getTargetObjectGUID() != null);
            assert (this.getSourceObjectGUID() != null);
            this.TargetObjectSensor = this.setupPositionalSensorOnTargetObject();
            this.SourceObjectSensor = this.setupPositionalSensorOnSourceObject();
        }
        if (this.UseTracer) {
            this.setupTracer();
        }
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateTrajectory();
        if (!this.UpdateOutsideCameraRange && this.isCameraReady() && this.TheRelation == null) {
            float f2;
            if (this.CheckRangeTimeBased) {
                if (this.LastRangeCheckTime + this.RecheckTime > this.CurrentTime.TotalTime) {
                    if (this.InsideLastCheck) {
                        this.updateObject();
                    }
                    return;
                }
                this.updateRangeCheckTime();
            }
            if ((f2 = kno.d(this.getCameraReadOnlyPosition(), this.Trajectory.bWp(), this.Trajectory.bWq())) < this.getMaxCamDistUpdateSpecialEffect()) {
                this.InsideLastCheck = true;
                this.updateObject();
            } else {
                this.InsideLastCheck = false;
            }
        } else {
            this.updateObject();
        }
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    protected void removeObject() {
        if (this.MeshAtom != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.MeshAtom);
            this.MeshAtom = null;
        }
        if (this.Tracer != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.Tracer);
            this.Tracer = null;
        }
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
        this.Trajectory.setMaxRadiusDelta(this.MaxRadiusDelta);
    }

    private void setupTracer() {
        this.Tracer = (SFSpecialEffectTracerAtom)AtomFactory.createSpecialEffectAtom(19);
        assert (this.Tracer != null);
        this.Tracer.setGUID(this.getNewEffectGuid());
        this.Tracer.setTracerTargetObjectGUID(this.MeshAtom.getGUID());
        this.Tracer.setActive(true);
        this.Tracer.setTracerCreationType(0);
        SFVector3 sFVector3 = new SFVector3(0.5f, 0.0f, 0.0f);
        SFVector3 sFVector32 = new SFVector3(-0.5f, 0.0f, 0.0f);
        sFVector3.multiply(this.TracerScale);
        sFVector32.multiply(this.TracerScale);
        this.Tracer.setFirstPoint(sFVector3);
        this.Tracer.setSecondPoint(sFVector32);
        this.Tracer.setOffset(new SFVector3());
        this.Tracer.setFallOff(true);
        this.Tracer.setTracerColorStart(this.TracerColorStart);
        this.Tracer.setTracerColorEnd(this.TracerColorEnd);
        this.Tracer.setMaxNumberOfTracePoints(this.NumberOfTracerPoints);
        this.Tracer.setUpperTransparencyEnd(this.TracerColorEnd.a);
        this.Tracer.setUpperTransparencyStart(this.TracerColorStart.a);
        this.Tracer.setLowerTransparencyEnd(this.TracerColorEnd.a);
        this.Tracer.setLowerTransparencyStart(this.TracerColorStart.a);
        this.Tracer.setScale(1.0f);
        this.Tracer.setFaceCamera(this.TracerFaceCamera);
        this.Tracer.setEnabled(true);
        this.MessageDelegator.a(this.Tracer);
    }

    private jei getMeshRotation() {
        SFVector3 sFVector3 = null;
        if (this.Trajectory.bWr()) {
            sFVector3 = this.Trajectory.bWo();
            sFVector3.subtract(this.Trajectory.getPoint1());
        } else {
            sFVector3 = this.Trajectory.getPoint1();
            sFVector3.subtract(this.Trajectory.bWo());
        }
        sFVector3.normalize();
        jei jei2 = jei.o(new SFVector3(0.0f, 0.0f, 1.0f), sFVector3);
        jei jei3 = new jei(this.StartRotation);
        jei3.P(jei2);
        if (this.RotateMeshY) {
            float f2 = (float)(Math.random() * (double)this.MaxYRotPrSec * this.CurrentTime.FrameTime);
            if (this.CurrentYRotIncreasing) {
                this.CurrentYRot += f2;
                if (this.CurrentYRot > this.MaxYRot) {
                    this.CurrentYRot = this.MaxYRot;
                    this.CurrentYRotIncreasing = false;
                }
            } else {
                this.CurrentYRot -= f2;
                if (this.CurrentYRot < -this.MaxYRot) {
                    this.CurrentYRot = -this.MaxYRot;
                    this.CurrentYRotIncreasing = true;
                }
            }
            SFVector3 sFVector32 = new SFVector3(0.0f, this.CurrentYRot, 0.0f);
            jei jei4 = new jei(sFVector32);
            jei3.P(jei4);
        }
        return jei3;
    }

    protected void createObject() {
        jei jei2 = this.getMeshRotation();
        this.MeshAtom = (SFSpecialEffectMeshAtom)AtomFactory.createSpecialEffectAtom(11);
        this.MeshAtom.setGUID(this.getMainAtomGuid());
        this.MeshAtom.setActive(true);
        this.MeshAtom.setDefaultValues();
        this.MeshAtom.setMeshXML(this.MeshXML);
        this.MeshAtom.setPosition(this.getTargetPosition());
        this.MeshAtom.setRotation(jei2);
        this.MeshAtom.setDiffuseColor(this.MeshColor);
        this.MessageDelegator.a(this.MeshAtom);
    }

    protected void updateObject() {
        SFVector3 sFVector3 = this.Trajectory.u(this.MessageDelegator.yx().TotalTime);
        jei jei2 = this.getMeshRotation();
        if (this.TheRelation != null) {
            this.TheRelation.setDeltaPos(sFVector3);
            this.TheRelation.setDeltaRot(jei2);
        } else {
            this.MeshAtom.setPosition(sFVector3);
        }
        this.MeshAtom.setRotation(jei2);
        this.PreviousSamplePos = sFVector3;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectMeshP2PRandom sFSpecialEffectMeshP2PRandom = (SFSpecialEffectMeshP2PRandom)sFSpecialEffect;
        sFSpecialEffectMeshP2PRandom.StartRotation = this.StartRotation;
        sFSpecialEffectMeshP2PRandom.MeshXML = this.MeshXML;
        sFSpecialEffectMeshP2PRandom.RotateMeshY = this.RotateMeshY;
        sFSpecialEffectMeshP2PRandom.MaxYRot = this.MaxYRot;
        sFSpecialEffectMeshP2PRandom.MaxYRotPrSec = this.MaxYRotPrSec;
        sFSpecialEffectMeshP2PRandom.Point1 = this.Point1;
        sFSpecialEffectMeshP2PRandom.Point2 = this.Point2;
        sFSpecialEffectMeshP2PRandom.Speed = this.Speed;
        sFSpecialEffectMeshP2PRandom.StepLengthMin = this.StepLengthMin;
        sFSpecialEffectMeshP2PRandom.StepLengthMax = this.StepLengthMax;
        sFSpecialEffectMeshP2PRandom.Radius = this.Radius;
        sFSpecialEffectMeshP2PRandom.MaxTurnAngle = this.MaxTurnAngle;
        sFSpecialEffectMeshP2PRandom.MaxRadiusDelta = this.MaxRadiusDelta;
        sFSpecialEffectMeshP2PRandom.LinearInterpolation = this.LinearInterpolation;
        sFSpecialEffectMeshP2PRandom.UseTracer = this.UseTracer;
        sFSpecialEffectMeshP2PRandom.TracerScale = this.TracerScale;
        sFSpecialEffectMeshP2PRandom.TracerColorStart = this.TracerColorStart;
        sFSpecialEffectMeshP2PRandom.TracerColorEnd = this.TracerColorEnd;
        sFSpecialEffectMeshP2PRandom.NumberOfTracerPoints = this.NumberOfTracerPoints;
        sFSpecialEffectMeshP2PRandom.TracerFaceCamera = this.TracerFaceCamera;
        sFSpecialEffectMeshP2PRandom.UseSourceAndTargetPosition = this.UseSourceAndTargetPosition;
        sFSpecialEffectMeshP2PRandom.SetupSourceAndTargetSensors = this.SetupSourceAndTargetSensors;
        sFSpecialEffectMeshP2PRandom.MeshColor = this.MeshColor;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.StartRotation = new SFVector3();
        this.MeshXML = "";
        this.RotateMeshY = true;
        this.MaxYRot = 0.5f;
        this.MaxYRotPrSec = 0.1f;
        this.Point1 = new SFVector3();
        this.Point2 = new SFVector3(0.0f, 1.0f, 0.0f);
        this.Speed = 0.2f;
        this.StepLengthMin = 1.0f;
        this.StepLengthMax = 2.0f;
        this.Radius = 2.0f;
        this.MaxTurnAngle = 1.0f;
        this.MaxRadiusDelta = 1.0f;
        this.LinearInterpolation = false;
        this.UseTracer = false;
        this.TracerScale = 0.2f;
        this.TracerColorStart = SFColorRGBA.BRIGHT_WHITE;
        this.TracerColorEnd = SFColorRGBA.BRIGHT_WHITE;
        this.NumberOfTracerPoints = 10;
        this.TracerFaceCamera = false;
        this.UseSourceAndTargetPosition = false;
        this.SetupSourceAndTargetSensors = false;
        this.MeshColor = SFColorRGBA.BRIGHT_WHITE;
    }

    public boolean isLinearInterpolation() {
        return this.LinearInterpolation;
    }

    public void setLinearInterpolation(boolean bl2) {
        this.LinearInterpolation = bl2;
    }

    public float getMaxRadiusDelta() {
        return this.MaxRadiusDelta;
    }

    public void setMaxRadiusDelta(float f2) {
        this.MaxRadiusDelta = f2;
    }

    public float getMaxTurnAngle() {
        return this.MaxTurnAngle;
    }

    public void setMaxTurnAngle(float f2) {
        this.MaxTurnAngle = f2;
    }

    public float getMaxYRot() {
        return this.MaxYRot;
    }

    public void setMaxYRot(float f2) {
        this.MaxYRot = f2;
    }

    public float getMaxYRotPrSec() {
        return this.MaxYRotPrSec;
    }

    public void setMaxYRotPrSec(float f2) {
        this.MaxYRotPrSec = f2;
    }

    public String getMeshXML() {
        return this.MeshXML;
    }

    public void setMeshXML(String string) {
        this.MeshXML = string;
    }

    public int getNumberOfTracerPoints() {
        return this.NumberOfTracerPoints;
    }

    public void setNumberOfTracerPoints(int n2) {
        this.NumberOfTracerPoints = n2;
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

    public SFVector3 getStartRotation() {
        return this.StartRotation;
    }

    public void setStartRotation(SFVector3 sFVector3) {
        this.StartRotation = sFVector3;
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

    public SFColorRGBA getTracerColorEnd() {
        return this.TracerColorEnd;
    }

    public void setTracerColorEnd(SFColorRGBA sFColorRGBA) {
        this.TracerColorEnd = sFColorRGBA;
    }

    public SFColorRGBA getTracerColorStart() {
        return this.TracerColorStart;
    }

    public void setTracerColorStart(SFColorRGBA sFColorRGBA) {
        this.TracerColorStart = sFColorRGBA;
    }

    public boolean isTracerFaceCamera() {
        return this.TracerFaceCamera;
    }

    public void setTracerFaceCamera(boolean bl2) {
        this.TracerFaceCamera = bl2;
    }

    public float getTracerScale() {
        return this.TracerScale;
    }

    public void setTracerScale(float f2) {
        this.TracerScale = f2;
    }

    public boolean isUseSourceAndTargetPosition() {
        return this.UseSourceAndTargetPosition;
    }

    public void setUseSourceAndTargetPosition(boolean bl2) {
        this.UseSourceAndTargetPosition = bl2;
    }

    public boolean isUseTracer() {
        return this.UseTracer;
    }

    public void setUseTracer(boolean bl2) {
        this.UseTracer = bl2;
    }

    public boolean isRotateMeshY() {
        return this.RotateMeshY;
    }

    public void setRotateMeshY(boolean bl2) {
        this.RotateMeshY = bl2;
    }

    public SFColorRGBA getMeshColor() {
        return this.MeshColor;
    }

    public void setMeshColor(SFColorRGBA sFColorRGBA) {
        this.MeshColor = sFColorRGBA;
    }

    @Override
    public SFSpecialEffectAtom getAtom(int n2) {
        return this.MeshAtom;
    }

    @Override
    public int getAtomCount() {
        return 1;
    }
}

