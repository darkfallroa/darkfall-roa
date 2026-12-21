// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomGarbageCollector;
import spenefett.util.SFColor;
import spenefett.util.SFGameTime;

public abstract class SFSpecialEffectAtom
extends esw
implements lct {
    protected int AtomClassType = 0;
    protected double StartTime = 0.0;
    protected double Duration = 0.0;
    private static SFSpecialEffectAtomFactory AtomFactory = new SFSpecialEffectAtomFactory();
    protected static exv SpecialEffectMessageDelegator = null;
    protected boolean ResourceResponseRecieved = true;
    protected boolean ResourceAssembledOK = true;
    protected static SFSpecialEffectAtomGarbageCollector SpecialEffectAtomGarbageCollector = null;

    SFSpecialEffectAtom() {
    }

    public final int getAtomClassType() {
        return this.AtomClassType;
    }

    public final String getAtomClassName() {
        return lut.LP(this.AtomClassType);
    }

    public double getStartTime() {
        return this.StartTime;
    }

    public void setStartTime(double d2) {
        this.StartTime = d2;
    }

    public double getDuration() {
        return this.Duration;
    }

    public boolean hasInfiniteDuration() {
        return this.Duration == -2.0;
    }

    public void setDuration(double d2) {
        this.Duration = d2;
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

    protected float lerp(float f2, float f3, float f4) {
        assert (f2 >= 0.0f && f2 <= 1.0f) : "LerpFactor [" + f2 + "] should be between 0 and 1";
        return f3 + f2 * (f4 - f3);
    }

    protected SFColor lerpSFColor(float f2, SFColor sFColor, SFColor sFColor2) {
        assert (f2 >= 0.0f && f2 <= 1.0f) : "LerpFactor [" + f2 + "] should be between 0 and 1";
        float f3 = sFColor.R + f2 * (sFColor2.R - sFColor.R);
        float f4 = sFColor.G + f2 * (sFColor2.G - sFColor.G);
        float f5 = sFColor.B + f2 * (sFColor2.B - sFColor.B);
        return new SFColor(f3, f4, f5);
    }

    protected float cubicApproximation(float f2, float f3, float f4, float f5) {
        return f4 * f5 * f5 + f3 * 2.0f * f5 * (1.0f - f5) + f2 * (1.0f - f5) * (1.0f - f5);
    }

    protected float cubicApproximationTangent(float f2, float f3, float f4, float f5) {
        return f4 * 2.0f * f5 + f3 * 2.0f * (1.0f - 2.0f * f5) - f2 * 2.0f * (1.0f - f5);
    }

    public static exv getSpecialEffectMessageDelegator() {
        return SpecialEffectMessageDelegator;
    }

    public static void setSpecialEffectMessageDelegator(exv exv2) {
        SpecialEffectMessageDelegator = exv2;
    }

    public boolean canAtomBeRemoved() {
        return this.ResourceResponseRecieved;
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

