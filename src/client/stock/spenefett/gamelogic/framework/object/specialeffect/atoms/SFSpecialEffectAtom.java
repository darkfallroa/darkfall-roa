// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomGarbageCollector;
import spenefett.util.SFColor;
import spenefett.util.SFGameTime;

public abstract class SFSpecialEffectAtom
extends cgf
implements cgj {
    protected int AtomClassType = 0;
    protected double StartTime = 0.0;
    protected double Duration = 0.0;
    private static SFSpecialEffectAtomFactory AtomFactory = new SFSpecialEffectAtomFactory();
    protected static ekm SpecialEffectMessageDelegator = null;
    protected boolean ResourceResponseRecieved = true;
    protected boolean ResourceAssembledOK = true;
    protected long PostponedAtMs = 0L;
    protected static SFSpecialEffectAtomGarbageCollector SpecialEffectAtomGarbageCollector = null;

    SFSpecialEffectAtom() {
    }

    public final int getAtomClassType() {
        return this.AtomClassType;
    }

    public final String getAtomClassName() {
        return SFSpecialEffectConstants.ccb(this.AtomClassType);
    }

    public double getStartTime() {
        return this.StartTime;
    }

    public void setStartTime(double d) {
        this.StartTime = d;
    }

    public double getDuration() {
        return this.Duration;
    }

    public boolean hasInfiniteDuration() {
        return this.Duration == -2.0;
    }

    public void setDuration(double d) {
        this.Duration = d;
    }

    @Override
    public void cleanUp() {
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    public void setDefaultValues() {
        this.StartTime = 0.0;
        this.Duration = 1.0;
    }

    @Override
    public String toString() {
        return "SFSpecialEffectAtom: Type='" + this.getAtomClassName() + "' StartTime=" + this.StartTime + " Duration=" + this.Duration;
    }

    protected float lerp(float f, float f2, float f3) {
        assert (f >= 0.0f && f <= 1.0f) : "LerpFactor [" + f + "] should be between 0 and 1";
        return f2 + f * (f3 - f2);
    }

    protected SFColor lerpSFColor(float f, SFColor sFColor, SFColor sFColor2) {
        assert (f >= 0.0f && f <= 1.0f) : "LerpFactor [" + f + "] should be between 0 and 1";
        float f2 = sFColor.R + f * (sFColor2.R - sFColor.R);
        float f3 = sFColor.G + f * (sFColor2.G - sFColor.G);
        float f4 = sFColor.B + f * (sFColor2.B - sFColor.B);
        return new SFColor(f2, f3, f4);
    }

    protected float cubicApproximation(float f, float f2, float f3, float f4) {
        return f3 * f4 * f4 + f2 * 2.0f * f4 * (1.0f - f4) + f * (1.0f - f4) * (1.0f - f4);
    }

    protected float cubicApproximationTangent(float f, float f2, float f3, float f4) {
        return f3 * 2.0f * f4 + f2 * 2.0f * (1.0f - 2.0f * f4) - f * 2.0f * (1.0f - f4);
    }

    public static ekm getSpecialEffectMessageDelegator() {
        return SpecialEffectMessageDelegator;
    }

    public static void setSpecialEffectMessageDelegator(ekm ekm2) {
        SpecialEffectMessageDelegator = ekm2;
    }

    public boolean canAtomBeRemoved() {
        return this.ResourceResponseRecieved;
    }

    public long getPostponedAtMs() {
        return this.PostponedAtMs;
    }

    public void setPostponedAtMs(long l) {
        this.PostponedAtMs = l;
    }

    public static SFSpecialEffectAtomGarbageCollector getSpecialEffectAtomGarbageCollector() {
        return SpecialEffectAtomGarbageCollector;
    }

    public static void setSpecialEffectAtomGarbageCollector(SFSpecialEffectAtomGarbageCollector sFSpecialEffectAtomGarbageCollector) {
        SpecialEffectAtomGarbageCollector = sFSpecialEffectAtomGarbageCollector;
    }

    public boolean isResourceAssembledOK() {
        return this.ResourceAssembledOK;
    }
}

