// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectTracerAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class SFSpecialEffectTracer
extends SFSpecialEffect {
    SFSpecialEffectTracerAtom Tracer = null;
    private int TracerCreationType = 0;
    private SFVector3 FirstPoint = null;
    private SFVector3 SecondPoint = null;
    private SFVector3 Offset = null;
    private boolean FallOff = true;
    private SFColorRGBA TracerColorStart = null;
    private SFColorRGBA TracerColorEnd = null;
    private int MaxNumberOfTracePoints = 0;
    private float UpperTransparencyStart = 0.0f;
    private float UpperTransparencyEnd = 0.0f;
    private float LowerTransparencyStart = 0.0f;
    private float LowerTransparencyEnd = 0.0f;
    private float Scale = 0.0f;
    private boolean FaceCamera = false;
    private float MinDistanceBetweenTracePoints = 0.0f;
    private float MaxTracerPointLifeTime = 0.0f;

    SFSpecialEffectTracer() {
        this.EffectClassType = 12;
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeTracer();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 5;
    }

    @Override
    protected void initializeSpecialEffect() {
        assert (!this.isMainEffect()) : "A Tracer Effect can NOT be the maineffect";
        assert (this.isRelationEffect()) : "A Tracer MUST be a relationeffect";
        super.initializeSpecialEffect();
        this.createTracer();
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectTracer sFSpecialEffectTracer = (SFSpecialEffectTracer)sFSpecialEffect;
        sFSpecialEffectTracer.TracerCreationType = this.TracerCreationType;
        sFSpecialEffectTracer.FirstPoint = this.FirstPoint;
        sFSpecialEffectTracer.SecondPoint = this.SecondPoint;
        sFSpecialEffectTracer.Offset = this.Offset;
        sFSpecialEffectTracer.FallOff = this.FallOff;
        sFSpecialEffectTracer.TracerColorStart = this.TracerColorStart;
        sFSpecialEffectTracer.TracerColorEnd = this.TracerColorEnd;
        sFSpecialEffectTracer.MaxNumberOfTracePoints = this.MaxNumberOfTracePoints;
        sFSpecialEffectTracer.UpperTransparencyStart = this.UpperTransparencyStart;
        sFSpecialEffectTracer.UpperTransparencyEnd = this.UpperTransparencyEnd;
        sFSpecialEffectTracer.LowerTransparencyStart = this.LowerTransparencyStart;
        sFSpecialEffectTracer.LowerTransparencyEnd = this.LowerTransparencyEnd;
        sFSpecialEffectTracer.Scale = this.Scale;
        sFSpecialEffectTracer.FaceCamera = this.FaceCamera;
        sFSpecialEffectTracer.MaxTracerPointLifeTime = this.MaxTracerPointLifeTime;
        sFSpecialEffectTracer.MinDistanceBetweenTracePoints = this.MinDistanceBetweenTracePoints;
    }

    private void createTracer() {
        assert (this.Tracer == null);
        this.Tracer = (SFSpecialEffectTracerAtom)AtomFactory.createSpecialEffectAtom(19);
        this.Tracer.setGUID(this.getMainAtomGuid());
        this.Tracer.setTracerTargetObjectGUID(this.getTargetObjectGUID());
        this.Tracer.setActive(true);
        this.Tracer.setEnabled(true);
        this.Tracer.setTracerCreationType(this.TracerCreationType);
        this.Tracer.setFirstPoint(this.FirstPoint);
        this.Tracer.setSecondPoint(this.SecondPoint);
        this.Tracer.setOffset(this.Offset);
        this.Tracer.setFallOff(this.FallOff);
        this.Tracer.setTracerColorStart(this.TracerColorStart);
        this.Tracer.setTracerColorEnd(this.TracerColorEnd);
        this.Tracer.setMaxNumberOfTracePoints(this.MaxNumberOfTracePoints);
        this.Tracer.setUpperTransparencyEnd(this.UpperTransparencyEnd);
        this.Tracer.setUpperTransparencyStart(this.UpperTransparencyStart);
        this.Tracer.setLowerTransparencyEnd(this.LowerTransparencyEnd);
        this.Tracer.setLowerTransparencyStart(this.LowerTransparencyStart);
        this.Tracer.setScale(this.Scale);
        this.Tracer.setFaceCamera(this.FaceCamera);
        this.Tracer.setMaxTracerPointLifeTime(this.MaxTracerPointLifeTime);
        this.Tracer.setMinDistanceBetweenTracePoints(this.MinDistanceBetweenTracePoints);
        this.MessageDelegator.a(this.Tracer);
    }

    private void removeTracer() {
        if (this.Tracer != null && this.Tracer.getGUID() != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.Tracer);
            this.Tracer = null;
        }
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.TracerCreationType = 0;
        this.FirstPoint = new SFVector3();
        this.SecondPoint = new SFVector3();
        this.Offset = new SFVector3();
        this.FallOff = true;
        this.TracerColorStart = SFColorRGBA.BRIGHT_WHITE;
        this.TracerColorEnd = SFColorRGBA.BRIGHT_WHITE;
        this.MaxNumberOfTracePoints = 10;
        this.UpperTransparencyStart = 0.9f;
        this.UpperTransparencyEnd = 0.0f;
        this.LowerTransparencyStart = 0.9f;
        this.LowerTransparencyEnd = 0.0f;
        this.Scale = 1.0f;
        this.FaceCamera = false;
        this.MaxTracerPointLifeTime = 0.0f;
        this.MinDistanceBetweenTracePoints = 0.0f;
    }

    public boolean isFaceCamera() {
        return this.FaceCamera;
    }

    public void setFaceCamera(boolean bl2) {
        this.FaceCamera = bl2;
    }

    public boolean isFallOff() {
        return this.FallOff;
    }

    public void setFallOff(boolean bl2) {
        this.FallOff = bl2;
    }

    public SFVector3 getFirstPoint() {
        return this.FirstPoint;
    }

    public void setFirstPoint(SFVector3 sFVector3) {
        this.FirstPoint = sFVector3;
    }

    public float getLowerTransparencyEnd() {
        return this.LowerTransparencyEnd;
    }

    public void setLowerTransparencyEnd(float f2) {
        this.LowerTransparencyEnd = f2;
    }

    public float getLowerTransparencyStart() {
        return this.LowerTransparencyStart;
    }

    public void setLowerTransparencyStart(float f2) {
        this.LowerTransparencyStart = f2;
    }

    public int getMaxNumberOfTracePoints() {
        return this.MaxNumberOfTracePoints;
    }

    public void setMaxNumberOfTracePoints(int n2) {
        this.MaxNumberOfTracePoints = n2;
    }

    public SFVector3 getOffset() {
        return this.Offset;
    }

    public void setOffset(SFVector3 sFVector3) {
        this.Offset = sFVector3;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f2) {
        this.Scale = f2;
    }

    public SFVector3 getSecondPoint() {
        return this.SecondPoint;
    }

    public void setSecondPoint(SFVector3 sFVector3) {
        this.SecondPoint = sFVector3;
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

    public int getTracerCreationType() {
        return this.TracerCreationType;
    }

    public void setTracerCreationType(int n2) {
        this.TracerCreationType = n2;
    }

    public float getUpperTransparencyEnd() {
        return this.UpperTransparencyEnd;
    }

    public void setUpperTransparencyEnd(float f2) {
        this.UpperTransparencyEnd = f2;
    }

    public float getUpperTransparencyStart() {
        return this.UpperTransparencyStart;
    }

    public void setUpperTransparencyStart(float f2) {
        this.UpperTransparencyStart = f2;
    }

    public float getMaxTracerPointLifeTime() {
        return this.MaxTracerPointLifeTime;
    }

    public void setMaxTracerPointLifeTime(float f2) {
        this.MaxTracerPointLifeTime = f2;
    }

    public float getMinDistanceBetweenTracePoints() {
        return this.MinDistanceBetweenTracePoints;
    }

    public void setMinDistanceBetweenTracePoints(float f2) {
        this.MinDistanceBetweenTracePoints = f2;
    }
}

