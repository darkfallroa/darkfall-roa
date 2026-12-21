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

public class SFSpecialEffectLightExplode
extends SFSpecialEffect {
    private SFSpecialEffectSphericalLightAtom SphericalLight = null;
    private int OuterColorNumber = 7;
    private float OuterMaxRadius = 5.0f;
    private float InnerMaxRadius = 2.0f;
    private float ExpandPercentTime = 0.4f;
    private float RetractPercentTime = 0.0f;
    private boolean InnerOn = false;
    private boolean OuterOn = false;
    private String TextureName = null;
    private float InnerIntensity;
    private SFColorRGBA InnerColor = null;
    private double EndStartTime;
    private double StartEndTime;

    SFSpecialEffectLightExplode() {
        this.EffectClassType = 13;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeLight();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateLight();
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
        SFSpecialEffectLightExplode sFSpecialEffectLightExplode = (SFSpecialEffectLightExplode)sFSpecialEffect;
        sFSpecialEffectLightExplode.OuterColorNumber = this.OuterColorNumber;
        sFSpecialEffectLightExplode.OuterMaxRadius = this.OuterMaxRadius;
        sFSpecialEffectLightExplode.InnerMaxRadius = this.InnerMaxRadius;
        sFSpecialEffectLightExplode.ExpandPercentTime = this.ExpandPercentTime;
        sFSpecialEffectLightExplode.RetractPercentTime = this.RetractPercentTime;
        sFSpecialEffectLightExplode.InnerOn = this.InnerOn;
        sFSpecialEffectLightExplode.OuterOn = this.OuterOn;
        sFSpecialEffectLightExplode.TextureName = this.TextureName;
        sFSpecialEffectLightExplode.InnerIntensity = this.InnerIntensity;
        sFSpecialEffectLightExplode.InnerColor = this.InnerColor;
    }

    private void createLight() {
        this.SphericalLight = (SFSpecialEffectSphericalLightAtom)AtomFactory.createSpecialEffectAtom(21);
        this.SphericalLight.setGUID(this.getMainAtomGuid());
        this.SphericalLight.setActive(true);
        this.SphericalLight.setDefaultValues();
        this.SphericalLight.setInnerColor(this.InnerColor);
        this.SphericalLight.setInnerIntensity(this.InnerIntensity);
        this.SphericalLight.setInnerOn(this.InnerOn);
        if (this.hasInfiniteDuration()) {
            this.SphericalLight.setInnerRadius(this.InnerMaxRadius);
            this.SphericalLight.setOuterRadius(this.OuterMaxRadius);
        } else {
            this.SphericalLight.setInnerRadius(0.0f);
            this.SphericalLight.setOuterRadius(0.0f);
            this.EndStartTime = this.getDuration() * (double)this.ExpandPercentTime;
            this.StartEndTime = this.getDuration() * (double)(1.0f - this.RetractPercentTime);
        }
        this.SphericalLight.setOn(true);
        this.SphericalLight.setOuterColorNumber(this.OuterColorNumber);
        this.SphericalLight.setOuterOn(this.OuterOn);
        if (this.getTargetPosition() != null) {
            this.SphericalLight.setPosition(this.getTargetPosition());
        } else {
            this.SphericalLight.setPosition(new SFVector3());
        }
        this.SphericalLight.setTextureName(this.TextureName);
        this.MessageDelegator.a(this.SphericalLight);
    }

    private void removeLight() {
        if (this.SphericalLight != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.SphericalLight);
            this.SphericalLight = null;
        }
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.OuterColorNumber = 7;
        this.OuterMaxRadius = 5.0f;
        this.InnerMaxRadius = 2.0f;
        this.ExpandPercentTime = 0.4f;
        this.RetractPercentTime = 0.4f;
        this.InnerOn = false;
        this.OuterOn = true;
        this.TextureName = null;
        this.InnerIntensity = 1.0f;
        this.InnerColor = SFColorRGBA.BRIGHT_WHITE;
    }

    private void updateLight() {
        float f2;
        float f3;
        if (this.hasInfiniteDuration()) {
            return;
        }
        float f4 = this.calculateTimeVal(this.EndStartTime, this.StartEndTime);
        if (f4 == 1.0f) {
            float f5 = (float)Math.random() - 0.5f;
            f3 = this.OuterMaxRadius * 0.5f + this.OuterMaxRadius * 0.5f * f5;
            f2 = this.InnerMaxRadius * 0.5f + this.InnerMaxRadius * 0.5f * f5;
        } else {
            f3 = this.OuterMaxRadius * f4;
            f2 = this.InnerMaxRadius * f4;
        }
        this.SphericalLight.setOuterRadius(f3);
        this.SphericalLight.setInnerRadius(f2);
    }

    public float getExpandPercentTime() {
        return this.ExpandPercentTime;
    }

    public void setExpandPercentTime(float f2) {
        this.ExpandPercentTime = f2;
    }

    public SFColorRGBA getInnerColor() {
        return this.InnerColor;
    }

    public void setInnerColor(SFColorRGBA sFColorRGBA) {
        this.InnerColor = sFColorRGBA;
    }

    public float getInnerIntensity() {
        return this.InnerIntensity;
    }

    public void setInnerIntensity(float f2) {
        this.InnerIntensity = f2;
    }

    public float getInnerMaxRadius() {
        return this.InnerMaxRadius;
    }

    public void setInnerMaxRadius(float f2) {
        this.InnerMaxRadius = f2;
    }

    public boolean isInnerOn() {
        return this.InnerOn;
    }

    public void setInnerOn(boolean bl2) {
        this.InnerOn = bl2;
    }

    public int getOuterColorNumber() {
        return this.OuterColorNumber;
    }

    public void setOuterColorNumber(int n2) {
        this.OuterColorNumber = n2;
    }

    public float getOuterMaxRadius() {
        return this.OuterMaxRadius;
    }

    public void setOuterMaxRadius(float f2) {
        this.OuterMaxRadius = f2;
    }

    public boolean isOuterOn() {
        return this.OuterOn;
    }

    public void setOuterOn(boolean bl2) {
        this.OuterOn = bl2;
    }

    public float getRetractPercentTime() {
        return this.RetractPercentTime;
    }

    public void setRetractPercentTime(float f2) {
        this.RetractPercentTime = f2;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }
}

