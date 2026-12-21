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

public class SFSpecialEffectSingleLightFlash
extends SFSpecialEffect {
    private SFSpecialEffectSphericalLightAtom SphericalLight = null;
    private int OuterColorNumber = 5;
    private float Radius = 5.0f;
    private float TimeDelay = 0.0f;
    private float FlashDuration = 0.001f;
    private double TimeStarted = -1.0;

    SFSpecialEffectSingleLightFlash() {
        this.EffectClassType = 50;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeLight();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.checkLight();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 2;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createLight();
        if (this.isRelationEffect()) {
            this.setupPositionalRelation(this.getTargetObjectGUID(), this.SphericalLight.getGUID(), this.getMainEffectObjectType());
        }
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectSingleLightFlash sFSpecialEffectSingleLightFlash = (SFSpecialEffectSingleLightFlash)sFSpecialEffect;
        sFSpecialEffectSingleLightFlash.OuterColorNumber = this.OuterColorNumber;
        sFSpecialEffectSingleLightFlash.Radius = this.Radius;
        sFSpecialEffectSingleLightFlash.TimeDelay = this.TimeDelay;
        sFSpecialEffectSingleLightFlash.FlashDuration = this.FlashDuration;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.OuterColorNumber = 5;
        this.Radius = 5.0f;
        this.FlashDuration = 0.001f;
        this.TimeDelay = 0.0f;
    }

    private void createLight() {
        this.SphericalLight = (SFSpecialEffectSphericalLightAtom)AtomFactory.createSpecialEffectAtom(21);
        this.SphericalLight.setGUID(this.getMainAtomGuid());
        this.SphericalLight.setActive(true);
        this.SphericalLight.setDefaultValues();
        this.SphericalLight.setInnerColor(SFColorRGBA.BRIGHT_WHITE);
        this.SphericalLight.setInnerIntensity(0.0f);
        this.SphericalLight.setInnerOn(false);
        this.SphericalLight.setInnerRadius(0.0f);
        this.SphericalLight.setOn(true);
        if (this.TimeDelay <= 0.0f) {
            this.TimeStarted = this.MessageDelegator.yx().TotalTime;
            this.SphericalLight.setOuterOn(true);
        } else {
            this.SphericalLight.setOuterOn(false);
            this.SphericalLight.setOn(false);
        }
        this.SphericalLight.setOuterColorNumber(this.OuterColorNumber);
        this.SphericalLight.setOuterRadius(this.Radius);
        if (this.getTargetPosition() != null) {
            this.SphericalLight.setPosition(this.getTargetPosition());
        } else {
            this.SphericalLight.setPosition(new SFVector3());
        }
        this.SphericalLight.setTextureName("");
        this.MessageDelegator.a(this.SphericalLight);
    }

    private void removeLight() {
        if (this.SphericalLight != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.SphericalLight);
            this.SphericalLight = null;
        }
    }

    private void checkLight() {
        if (this.TimeStarted < 0.0) {
            double d2 = this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime;
            if (d2 >= (double)this.TimeDelay) {
                this.TimeStarted = this.MessageDelegator.yx().TotalTime;
                this.SphericalLight.setOuterOn(true);
            }
        } else {
            double d3 = this.MessageDelegator.yx().TotalTime - this.TimeStarted;
            if (d3 >= (double)this.FlashDuration) {
                this.removeLight();
            }
        }
    }

    public float getFlashDuration() {
        return this.FlashDuration;
    }

    public void setFlashDuration(float f2) {
        this.FlashDuration = f2;
    }

    public int getOuterColorNumber() {
        return this.OuterColorNumber;
    }

    public void setOuterColorNumber(int n2) {
        this.OuterColorNumber = n2;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f2) {
        this.Radius = f2;
    }

    public SFSpecialEffectSphericalLightAtom getSphericalLight() {
        return this.SphericalLight;
    }

    public void setSphericalLight(SFSpecialEffectSphericalLightAtom sFSpecialEffectSphericalLightAtom) {
        this.SphericalLight = sFSpecialEffectSphericalLightAtom;
    }

    public float getTimeDelay() {
        return this.TimeDelay;
    }

    public void setTimeDelay(float f2) {
        this.TimeDelay = f2;
    }
}

