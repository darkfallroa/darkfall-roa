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

public class SFSpecialEffectDynamicTracer
extends SFSpecialEffect {
    SFSpecialEffectTracerAtom Tracer = null;
    private SFVector3 FirstPointStart = null;
    private SFVector3 FirstPointEnd = null;
    private SFVector3 SecondPointStart = null;
    private SFVector3 SecondPointEnd = null;
    private SFVector3 FirstPointRotationStart = null;
    private SFVector3 FirstPointRotationEnd = null;
    private SFVector3 SencondPointRotationStart = null;
    private SFVector3 SeconddPointRotationEnd = null;
    private boolean FallOff = true;
    private SFColorRGBA TracerColorStartStart = null;
    private SFColorRGBA TracerColorStartEnd = null;
    private SFColorRGBA TracerColorEndStart = null;
    private SFColorRGBA TracerColorEndEnd = null;
    private int MaxNumberOfTracePoints = 0;
    private float UpperTransparancyStartStart = 0.9f;
    private float UpperTransparancyStartEnd = 0.9f;
    private float UpperTransparancyEndStart = 0.0f;
    private float UpperTransparancyEndEnd = 0.0f;
    private float LowerTransparancyStartStart = 0.0f;
    private float LowerTransparancyStartEnd = 0.0f;
    private float LowerTransparancyEndStart = 0.0f;
    private float LowerTransparancyEndEnd = 0.0f;
    private float StartScale = 1.0f;
    private float EndScale = 1.0f;
    private boolean FaceCamera = false;
    private float MinDistanceBetweenTracePointsStart = 0.0f;
    private float MinDistanceBetweenTracePointsEnd = 0.0f;
    private float MaxTracerPointLifeTimeStart = 0.0f;
    private float MaxTracerPointLifeTimeEnd = 0.0f;
    private float DynamicFrequency = 1.0f;
    private static final int SIN_LERP = 0;
    private static final int LN_EXP_LERP = 1;
    private static final int RANDOM_LERP = 2;
    private int LerpType = 0;
    private nir QFirstPointRotationStart = null;
    private nir QFirstPointRotationEnd = null;
    private nir QSencondPointRotationStart = null;
    private nir QSeconddPointRotationEnd = null;
    private SFVector3 FirstPoint = new SFVector3();
    private SFVector3 SecondPoint = new SFVector3();
    private nir FirstPointRotation = new nir();
    private nir SecondPointRotation = new nir();

    public SFSpecialEffectDynamicTracer() {
        this.EffectClassType = 68;
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateTracer();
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
        this.QFirstPointRotationStart = new nir(this.FirstPointRotationStart);
        this.QFirstPointRotationEnd = new nir(this.FirstPointRotationEnd);
        this.QSencondPointRotationStart = new nir(this.SencondPointRotationStart);
        this.QSeconddPointRotationEnd = new nir(this.SeconddPointRotationEnd);
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectDynamicTracer sFSpecialEffectDynamicTracer = (SFSpecialEffectDynamicTracer)sFSpecialEffect;
        sFSpecialEffectDynamicTracer.FirstPointStart = this.FirstPointStart;
        sFSpecialEffectDynamicTracer.FirstPointEnd = this.FirstPointEnd;
        sFSpecialEffectDynamicTracer.SecondPointStart = this.SecondPointStart;
        sFSpecialEffectDynamicTracer.SecondPointEnd = this.SecondPointEnd;
        sFSpecialEffectDynamicTracer.FirstPointRotationStart = this.FirstPointRotationStart;
        sFSpecialEffectDynamicTracer.FirstPointRotationEnd = this.FirstPointRotationEnd;
        sFSpecialEffectDynamicTracer.SencondPointRotationStart = this.SencondPointRotationStart;
        sFSpecialEffectDynamicTracer.SeconddPointRotationEnd = this.SeconddPointRotationEnd;
        sFSpecialEffectDynamicTracer.FallOff = this.FallOff;
        sFSpecialEffectDynamicTracer.TracerColorStartStart = this.TracerColorStartStart;
        sFSpecialEffectDynamicTracer.TracerColorStartEnd = this.TracerColorStartEnd;
        sFSpecialEffectDynamicTracer.TracerColorEndStart = this.TracerColorEndStart;
        sFSpecialEffectDynamicTracer.TracerColorEndEnd = this.TracerColorEndEnd;
        sFSpecialEffectDynamicTracer.MaxNumberOfTracePoints = this.MaxNumberOfTracePoints;
        sFSpecialEffectDynamicTracer.UpperTransparancyStartStart = this.UpperTransparancyStartStart;
        sFSpecialEffectDynamicTracer.UpperTransparancyStartEnd = this.UpperTransparancyStartEnd;
        sFSpecialEffectDynamicTracer.UpperTransparancyEndStart = this.UpperTransparancyEndStart;
        sFSpecialEffectDynamicTracer.UpperTransparancyEndEnd = this.UpperTransparancyEndEnd;
        sFSpecialEffectDynamicTracer.LowerTransparancyStartStart = this.LowerTransparancyStartStart;
        sFSpecialEffectDynamicTracer.LowerTransparancyStartEnd = this.LowerTransparancyStartEnd;
        sFSpecialEffectDynamicTracer.LowerTransparancyEndStart = this.LowerTransparancyEndStart;
        sFSpecialEffectDynamicTracer.LowerTransparancyEndEnd = this.LowerTransparancyEndEnd;
        sFSpecialEffectDynamicTracer.StartScale = this.StartScale;
        sFSpecialEffectDynamicTracer.EndScale = this.EndScale;
        sFSpecialEffectDynamicTracer.FaceCamera = this.FaceCamera;
        sFSpecialEffectDynamicTracer.MinDistanceBetweenTracePointsStart = this.MinDistanceBetweenTracePointsStart;
        sFSpecialEffectDynamicTracer.MinDistanceBetweenTracePointsEnd = this.MinDistanceBetweenTracePointsEnd;
        sFSpecialEffectDynamicTracer.MaxTracerPointLifeTimeStart = this.MaxTracerPointLifeTimeStart;
        sFSpecialEffectDynamicTracer.MaxTracerPointLifeTimeEnd = this.MaxTracerPointLifeTimeEnd;
        sFSpecialEffectDynamicTracer.DynamicFrequency = this.DynamicFrequency;
        sFSpecialEffectDynamicTracer.LerpType = this.LerpType;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.FirstPointStart = new SFVector3();
        this.FirstPointEnd = new SFVector3();
        this.SecondPointStart = new SFVector3();
        this.SecondPointEnd = new SFVector3();
        this.FirstPointRotationStart = new SFVector3();
        this.FirstPointRotationEnd = new SFVector3();
        this.SencondPointRotationStart = new SFVector3();
        this.SeconddPointRotationEnd = new SFVector3();
        this.FallOff = true;
        this.TracerColorStartStart = SFColorRGBA.BRIGHT_WHITE;
        this.TracerColorStartEnd = SFColorRGBA.BRIGHT_WHITE;
        this.TracerColorEndStart = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
        this.TracerColorEndEnd = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
        this.MaxNumberOfTracePoints = 20;
        this.UpperTransparancyStartStart = 0.9f;
        this.UpperTransparancyStartEnd = 0.9f;
        this.UpperTransparancyEndStart = 0.0f;
        this.UpperTransparancyEndEnd = 0.0f;
        this.LowerTransparancyStartStart = 0.9f;
        this.LowerTransparancyStartEnd = 0.9f;
        this.LowerTransparancyEndStart = 0.0f;
        this.LowerTransparancyEndEnd = 0.0f;
        this.StartScale = 1.0f;
        this.EndScale = 1.0f;
        this.FaceCamera = false;
        this.MinDistanceBetweenTracePointsStart = 0.2f;
        this.MinDistanceBetweenTracePointsEnd = 0.2f;
        this.MaxTracerPointLifeTimeStart = 1.0f;
        this.MaxTracerPointLifeTimeEnd = 1.0f;
        this.DynamicFrequency = 1.0f;
        this.LerpType = 0;
    }

    private void createTracer() {
        assert (this.Tracer == null);
        this.Tracer = (SFSpecialEffectTracerAtom)AtomFactory.createSpecialEffectAtom(19);
        this.Tracer.setGUID(this.getMainAtomGuid());
        this.Tracer.setTracerTargetObjectGUID(this.getTargetObjectGUID());
        this.Tracer.setActive(true);
        this.Tracer.setEnabled(true);
        this.Tracer.setTracerCreationType(0);
        this.Tracer.setFirstPoint(this.FirstPointStart);
        this.Tracer.setSecondPoint(this.SecondPointStart);
        this.Tracer.setOffset(new SFVector3());
        this.Tracer.setFallOff(this.FallOff);
        this.Tracer.setTracerColorStart(this.TracerColorStartStart);
        this.Tracer.setTracerColorEnd(this.TracerColorEndStart);
        this.Tracer.setMaxNumberOfTracePoints(this.MaxNumberOfTracePoints);
        this.Tracer.setUpperTransparencyStart(this.UpperTransparancyStartStart);
        this.Tracer.setUpperTransparencyEnd(this.UpperTransparancyEndStart);
        this.Tracer.setLowerTransparencyStart(this.LowerTransparancyStartStart);
        this.Tracer.setLowerTransparencyEnd(this.LowerTransparancyEndStart);
        this.Tracer.setScale(this.StartScale);
        this.Tracer.setFaceCamera(this.FaceCamera);
        this.Tracer.setMaxTracerPointLifeTime(this.MaxTracerPointLifeTimeStart);
        this.Tracer.setMinDistanceBetweenTracePoints(this.MinDistanceBetweenTracePointsStart);
        this.MessageDelegator.aaa(this.Tracer);
    }

    private void removeTracer() {
        if (this.Tracer != null && this.Tracer.getGUID() != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.Tracer);
            this.Tracer = null;
        }
    }

    private void updateTracer() {
        if (this.Tracer == null) {
            return;
        }
        float f = this.getLerpValue();
        f = nhd.aax(f, 0.0f, 1.0f);
        SFVector3.lerpOut(this.FirstPointStart, this.FirstPointEnd, f, this.FirstPoint);
        SFVector3.lerpOut(this.SecondPointStart, this.SecondPointEnd, f, this.SecondPoint);
        this.FirstPointRotation.aac(this.QFirstPointRotationStart, this.QFirstPointRotationEnd, f);
        this.SecondPointRotation.aac(this.QSencondPointRotationStart, this.QSeconddPointRotationEnd, f);
        this.FirstPoint = this.FirstPointRotation.akc(this.FirstPoint);
        this.SecondPoint = this.SecondPointRotation.akc(this.SecondPoint);
        this.Tracer.setFirstPoint(this.FirstPoint);
        this.Tracer.setSecondPoint(this.SecondPoint);
        SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.TracerColorStartStart, this.TracerColorStartEnd, f);
        SFColorRGBA sFColorRGBA2 = SFColorRGBA.newLerp(this.TracerColorEndStart, this.TracerColorEndEnd, f);
        this.Tracer.setTracerColorStart(sFColorRGBA);
        this.Tracer.setTracerColorEnd(sFColorRGBA2);
        float f2 = nfu.lerp(this.UpperTransparancyStartStart, this.UpperTransparancyStartEnd, f);
        float f3 = nfu.lerp(this.UpperTransparancyEndStart, this.UpperTransparancyEndEnd, f);
        float f4 = nfu.lerp(this.LowerTransparancyStartStart, this.LowerTransparancyStartEnd, f);
        float f5 = nfu.lerp(this.LowerTransparancyEndStart, this.LowerTransparancyEndEnd, f);
        this.Tracer.setUpperTransparencyStart(f2);
        this.Tracer.setUpperTransparencyEnd(f3);
        this.Tracer.setLowerTransparencyStart(f4);
        this.Tracer.setLowerTransparencyEnd(f5);
        float f6 = nfu.lerp(this.StartScale, this.EndScale, f);
        this.Tracer.setScale(f6);
        float f7 = nfu.lerp(this.MinDistanceBetweenTracePointsStart, this.MinDistanceBetweenTracePointsEnd, f);
        this.Tracer.setMinDistanceBetweenTracePoints(f7);
        float f8 = nfu.lerp(this.MaxTracerPointLifeTimeStart, this.MaxTracerPointLifeTimeEnd, f);
        this.Tracer.setMaxTracerPointLifeTime(f8);
    }

    private float getLerpValue() {
        float f = (float)(this.MessageDelegator.fcs().TotalTime - this.StartTime.TotalTime) * this.DynamicFrequency;
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        if (Float.isInfinite(f)) {
            return 0.0f;
        }
        switch (this.LerpType) {
            case 0: {
                return (float)Math.abs(Math.sin(f));
            }
            case 1: {
                if (f <= Float.MIN_VALUE) {
                    return 0.0f;
                }
                return (float)Math.abs(Math.sin(Math.abs(Math.log(f) * Math.abs(Math.sin(f)))));
            }
            case 2: {
                return (float)Math.random();
            }
        }
        return (float)Math.random();
    }

    public SFVector3 getFirstPointStart() {
        return this.FirstPointStart;
    }

    public void setFirstPointStart(SFVector3 sFVector3) {
        this.FirstPointStart = sFVector3;
    }

    public SFVector3 getFirstPointEnd() {
        return this.FirstPointEnd;
    }

    public void setFirstPointEnd(SFVector3 sFVector3) {
        this.FirstPointEnd = sFVector3;
    }

    public SFVector3 getSecondPointStart() {
        return this.SecondPointStart;
    }

    public void setSecondPointStart(SFVector3 sFVector3) {
        this.SecondPointStart = sFVector3;
    }

    public SFVector3 getSecondPointEnd() {
        return this.SecondPointEnd;
    }

    public void setSecondPointEnd(SFVector3 sFVector3) {
        this.SecondPointEnd = sFVector3;
    }

    public SFVector3 getFirstPointRotationStart() {
        return this.FirstPointRotationStart;
    }

    public void setFirstPointRotationStart(SFVector3 sFVector3) {
        this.FirstPointRotationStart = sFVector3;
    }

    public SFVector3 getFirstPointRotationEnd() {
        return this.FirstPointRotationEnd;
    }

    public void setFirstPointRotationEnd(SFVector3 sFVector3) {
        this.FirstPointRotationEnd = sFVector3;
    }

    public SFVector3 getSencondPointRotationStart() {
        return this.SencondPointRotationStart;
    }

    public void setSencondPointRotationStart(SFVector3 sFVector3) {
        this.SencondPointRotationStart = sFVector3;
    }

    public SFVector3 getSeconddPointRotationEnd() {
        return this.SeconddPointRotationEnd;
    }

    public void setSeconddPointRotationEnd(SFVector3 sFVector3) {
        this.SeconddPointRotationEnd = sFVector3;
    }

    public boolean isFallOff() {
        return this.FallOff;
    }

    public void setFallOff(boolean bl) {
        this.FallOff = bl;
    }

    public SFColorRGBA getTracerColorStartStart() {
        return this.TracerColorStartStart;
    }

    public void setTracerColorStartStart(SFColorRGBA sFColorRGBA) {
        this.TracerColorStartStart = sFColorRGBA;
    }

    public SFColorRGBA getTracerColorStartEnd() {
        return this.TracerColorStartEnd;
    }

    public void setTracerColorStartEnd(SFColorRGBA sFColorRGBA) {
        this.TracerColorStartEnd = sFColorRGBA;
    }

    public SFColorRGBA getTracerColorEndStart() {
        return this.TracerColorEndStart;
    }

    public void setTracerColorEndStart(SFColorRGBA sFColorRGBA) {
        this.TracerColorEndStart = sFColorRGBA;
    }

    public SFColorRGBA getTracerColorEndEnd() {
        return this.TracerColorEndEnd;
    }

    public void setTracerColorEndEnd(SFColorRGBA sFColorRGBA) {
        this.TracerColorEndEnd = sFColorRGBA;
    }

    public int getMaxNumberOfTracePoints() {
        return this.MaxNumberOfTracePoints;
    }

    public void setMaxNumberOfTracePoints(int n) {
        this.MaxNumberOfTracePoints = n;
    }

    public float getUpperTransparancyStartStart() {
        return this.UpperTransparancyStartStart;
    }

    public void setUpperTransparancyStartStart(float f) {
        this.UpperTransparancyStartStart = f;
    }

    public float getUpperTransparancyStartEnd() {
        return this.UpperTransparancyStartEnd;
    }

    public void setUpperTransparancyStartEnd(float f) {
        this.UpperTransparancyStartEnd = f;
    }

    public float getUpperTransparancyEndStart() {
        return this.UpperTransparancyEndStart;
    }

    public void setUpperTransparancyEndStart(float f) {
        this.UpperTransparancyEndStart = f;
    }

    public float getUpperTransparancyEndEnd() {
        return this.UpperTransparancyEndEnd;
    }

    public void setUpperTransparancyEndEnd(float f) {
        this.UpperTransparancyEndEnd = f;
    }

    public float getLowerTransparancyStartStart() {
        return this.LowerTransparancyStartStart;
    }

    public void setLowerTransparancyStartStart(float f) {
        this.LowerTransparancyStartStart = f;
    }

    public float getLowerTransparancyStartEnd() {
        return this.LowerTransparancyStartEnd;
    }

    public void setLowerTransparancyStartEnd(float f) {
        this.LowerTransparancyStartEnd = f;
    }

    public float getLowerTransparancyEndStart() {
        return this.LowerTransparancyEndStart;
    }

    public void setLowerTransparancyEndStart(float f) {
        this.LowerTransparancyEndStart = f;
    }

    public float getLowerTransparancyEndEnd() {
        return this.LowerTransparancyEndEnd;
    }

    public void setLowerTransparancyEndEnd(float f) {
        this.LowerTransparancyEndEnd = f;
    }

    public float getStartScale() {
        return this.StartScale;
    }

    public void setStartScale(float f) {
        this.StartScale = f;
    }

    public float getEndScale() {
        return this.EndScale;
    }

    public void setEndScale(float f) {
        this.EndScale = f;
    }

    public boolean isFaceCamera() {
        return this.FaceCamera;
    }

    public void setFaceCamera(boolean bl) {
        this.FaceCamera = bl;
    }

    public float getMinDistanceBetweenTracePointsStart() {
        return this.MinDistanceBetweenTracePointsStart;
    }

    public void setMinDistanceBetweenTracePointsStart(float f) {
        this.MinDistanceBetweenTracePointsStart = f;
    }

    public float getMinDistanceBetweenTracePointsEnd() {
        return this.MinDistanceBetweenTracePointsEnd;
    }

    public void setMinDistanceBetweenTracePointsEnd(float f) {
        this.MinDistanceBetweenTracePointsEnd = f;
    }

    public float getMaxTracerPointLifeTimeStart() {
        return this.MaxTracerPointLifeTimeStart;
    }

    public void setMaxTracerPointLifeTimeStart(float f) {
        this.MaxTracerPointLifeTimeStart = f;
    }

    public float getMaxTracerPointLifeTimeEnd() {
        return this.MaxTracerPointLifeTimeEnd;
    }

    public void setMaxTracerPointLifeTimeEnd(float f) {
        this.MaxTracerPointLifeTimeEnd = f;
    }

    public float getDynamicFrequency() {
        return this.DynamicFrequency;
    }

    public void setDynamicFrequency(float f) {
        this.DynamicFrequency = f;
    }

    public int getLerpType() {
        return this.LerpType;
    }

    public void setLerpType(int n) {
        this.LerpType = n;
    }
}

