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

public class SFSpecialEffectMultiLightBurn
extends SFSpecialEffect {
    private SFSpecialEffectSphericalLightAtom SphericalLight1 = null;
    private SFSpecialEffectSphericalLightAtom SphericalLight2 = null;
    private SFSpecialEffectSphericalLightAtom SphericalLight3 = null;
    private int ColorNumber1;
    private int ColorNumber2;
    private int ColorNumber3;
    private float MaxRadius1;
    private float MinRadius1;
    private float MaxRadius2;
    private float MinRadius2;
    private float MaxRadius3;
    private float MinRadius3;
    private boolean Light1On;
    private boolean Light2On;
    private boolean Light3On;
    private float MaxPercentRadiusUpdate1 = 0.01f;
    private float MaxPercentRadiusUpdate2 = 0.01f;
    private float MaxPercentRadiusUpdate3 = 0.01f;
    private SFVector3 TargetPositionOffset;

    SFSpecialEffectMultiLightBurn() {
        this.EffectClassType = 91;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeLights();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateLights();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 6;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        assert (!this.isRelationEffect());
        this.createLights();
    }

    private SFSpecialEffectSphericalLightAtom createLight(int n, float f, float f2) {
        SFSpecialEffectSphericalLightAtom sFSpecialEffectSphericalLightAtom = (SFSpecialEffectSphericalLightAtom)AtomFactory.createSpecialEffectAtom(21);
        sFSpecialEffectSphericalLightAtom.setGUID(this.getNewEffectGuid());
        sFSpecialEffectSphericalLightAtom.setActive(true);
        sFSpecialEffectSphericalLightAtom.setDefaultValues();
        sFSpecialEffectSphericalLightAtom.setInnerColor(SFColorRGBA.BRIGHT_WHITE);
        sFSpecialEffectSphericalLightAtom.setInnerIntensity(0.0f);
        sFSpecialEffectSphericalLightAtom.setInnerOn(false);
        sFSpecialEffectSphericalLightAtom.setOn(true);
        sFSpecialEffectSphericalLightAtom.setOuterOn(true);
        sFSpecialEffectSphericalLightAtom.setOuterColorNumber(n);
        float f3 = (f - f2) * (float)Math.random() + f2;
        sFSpecialEffectSphericalLightAtom.setOuterRadius(f3);
        if (this.getTargetPosition() != null) {
            SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
            sFVector3.add(this.TargetPositionOffset);
            sFSpecialEffectSphericalLightAtom.setPosition(sFVector3);
        } else {
            sFSpecialEffectSphericalLightAtom.setPosition(new SFVector3(this.TargetPositionOffset));
        }
        sFSpecialEffectSphericalLightAtom.setTextureName("");
        this.MessageDelegator.aaa(sFSpecialEffectSphericalLightAtom);
        return sFSpecialEffectSphericalLightAtom;
    }

    private void createLights() {
        if (this.Light1On) {
            this.SphericalLight1 = this.createLight(this.ColorNumber1, this.MaxRadius1, this.MinRadius1);
        }
        if (this.Light2On) {
            this.SphericalLight2 = this.createLight(this.ColorNumber2, this.MaxRadius2, this.MinRadius2);
        }
        if (this.Light3On) {
            this.SphericalLight3 = this.createLight(this.ColorNumber3, this.MaxRadius3, this.MinRadius3);
        }
    }

    private void removeLights() {
        if (this.SphericalLight1 != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.SphericalLight1);
            this.SphericalLight1 = null;
        }
        if (this.SphericalLight2 != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.SphericalLight2);
            this.SphericalLight2 = null;
        }
        if (this.SphericalLight3 != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.SphericalLight3);
            this.SphericalLight3 = null;
        }
    }

    private void calculateRadius(SFSpecialEffectSphericalLightAtom sFSpecialEffectSphericalLightAtom, float f, float f2, float f3) {
        float f4;
        float f5 = sFSpecialEffectSphericalLightAtom.getOuterRadius();
        float f6 = f5 + (f4 = (f - f2) * nhd.sgo() * f3);
        if (f6 > f) {
            f6 = f;
        } else if (f6 < f2) {
            f6 = f2;
        }
        sFSpecialEffectSphericalLightAtom.setOuterRadius(f6);
    }

    private void updateLights() {
        if (this.SphericalLight1 != null) {
            this.calculateRadius(this.SphericalLight1, this.MaxRadius1, this.MinRadius1, this.MaxPercentRadiusUpdate1);
        }
        if (this.SphericalLight2 != null) {
            this.calculateRadius(this.SphericalLight2, this.MaxRadius2, this.MinRadius2, this.MaxPercentRadiusUpdate2);
        }
        if (this.SphericalLight3 != null) {
            this.calculateRadius(this.SphericalLight3, this.MaxRadius3, this.MinRadius3, this.MaxPercentRadiusUpdate3);
        }
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectMultiLightBurn sFSpecialEffectMultiLightBurn = (SFSpecialEffectMultiLightBurn)sFSpecialEffect;
        sFSpecialEffectMultiLightBurn.ColorNumber1 = this.ColorNumber1;
        sFSpecialEffectMultiLightBurn.ColorNumber2 = this.ColorNumber2;
        sFSpecialEffectMultiLightBurn.ColorNumber3 = this.ColorNumber3;
        sFSpecialEffectMultiLightBurn.MaxRadius1 = this.MaxRadius1;
        sFSpecialEffectMultiLightBurn.MinRadius1 = this.MinRadius1;
        sFSpecialEffectMultiLightBurn.MaxRadius2 = this.MaxRadius2;
        sFSpecialEffectMultiLightBurn.MinRadius2 = this.MinRadius2;
        sFSpecialEffectMultiLightBurn.MaxRadius3 = this.MaxRadius3;
        sFSpecialEffectMultiLightBurn.MinRadius3 = this.MinRadius3;
        sFSpecialEffectMultiLightBurn.Light1On = this.Light1On;
        sFSpecialEffectMultiLightBurn.Light2On = this.Light2On;
        sFSpecialEffectMultiLightBurn.Light3On = this.Light3On;
        sFSpecialEffectMultiLightBurn.MaxPercentRadiusUpdate1 = this.MaxPercentRadiusUpdate1;
        sFSpecialEffectMultiLightBurn.MaxPercentRadiusUpdate2 = this.MaxPercentRadiusUpdate2;
        sFSpecialEffectMultiLightBurn.MaxPercentRadiusUpdate3 = this.MaxPercentRadiusUpdate3;
        sFSpecialEffectMultiLightBurn.TargetPositionOffset = this.TargetPositionOffset;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.ColorNumber1 = 0;
        this.ColorNumber2 = 1;
        this.ColorNumber3 = 2;
        this.MaxRadius1 = 1.0f;
        this.MinRadius1 = 0.8f;
        this.MaxRadius2 = 0.9f;
        this.MinRadius2 = 0.8f;
        this.MaxRadius3 = 0.85f;
        this.MinRadius3 = 0.5f;
        this.Light1On = true;
        this.Light2On = true;
        this.Light3On = false;
        this.MaxPercentRadiusUpdate1 = 0.01f;
        this.MaxPercentRadiusUpdate2 = 0.01f;
        this.MaxPercentRadiusUpdate3 = 0.01f;
        this.TargetPositionOffset = new SFVector3();
    }

    public final int getColorNumber1() {
        return this.ColorNumber1;
    }

    public final void setColorNumber1(int n) {
        this.ColorNumber1 = n;
    }

    public final int getColorNumber2() {
        return this.ColorNumber2;
    }

    public final void setColorNumber2(int n) {
        this.ColorNumber2 = n;
    }

    public final int getColorNumber3() {
        return this.ColorNumber3;
    }

    public final void setColorNumber3(int n) {
        this.ColorNumber3 = n;
    }

    public final float getMaxRadius1() {
        return this.MaxRadius1;
    }

    public final void setMaxRadius1(float f) {
        this.MaxRadius1 = f;
    }

    public final float getMinRadius1() {
        return this.MinRadius1;
    }

    public final void setMinRadius1(float f) {
        this.MinRadius1 = f;
    }

    public final float getMaxRadius2() {
        return this.MaxRadius2;
    }

    public final void setMaxRadius2(float f) {
        this.MaxRadius2 = f;
    }

    public final float getMinRadius2() {
        return this.MinRadius2;
    }

    public final void setMinRadius2(float f) {
        this.MinRadius2 = f;
    }

    public final float getMaxRadius3() {
        return this.MaxRadius3;
    }

    public final void setMaxRadius3(float f) {
        this.MaxRadius3 = f;
    }

    public final float getMinRadius3() {
        return this.MinRadius3;
    }

    public final void setMinRadius3(float f) {
        this.MinRadius3 = f;
    }

    public final boolean isLight1On() {
        return this.Light1On;
    }

    public final void setLight1On(boolean bl) {
        this.Light1On = bl;
    }

    public final boolean isLight2On() {
        return this.Light2On;
    }

    public final void setLight2On(boolean bl) {
        this.Light2On = bl;
    }

    public final boolean isLight3On() {
        return this.Light3On;
    }

    public final void setLight3On(boolean bl) {
        this.Light3On = bl;
    }

    public final float getMaxPercentRadiusUpdate1() {
        return this.MaxPercentRadiusUpdate1;
    }

    public final void setMaxPercentRadiusUpdate1(float f) {
        this.MaxPercentRadiusUpdate1 = f;
    }

    public final float getMaxPercentRadiusUpdate2() {
        return this.MaxPercentRadiusUpdate2;
    }

    public final void setMaxPercentRadiusUpdate2(float f) {
        this.MaxPercentRadiusUpdate2 = f;
    }

    public final float getMaxPercentRadiusUpdate3() {
        return this.MaxPercentRadiusUpdate3;
    }

    public final void setMaxPercentRadiusUpdate3(float f) {
        this.MaxPercentRadiusUpdate3 = f;
    }

    public final SFVector3 getTargetPositionOffset() {
        return this.TargetPositionOffset;
    }

    public final void setTargetPositionOffset(SFVector3 sFVector3) {
        this.TargetPositionOffset = sFVector3;
    }
}

