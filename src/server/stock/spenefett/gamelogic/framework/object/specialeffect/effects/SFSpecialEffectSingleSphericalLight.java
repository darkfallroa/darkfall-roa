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

public class SFSpecialEffectSingleSphericalLight
extends SFSpecialEffect {
    private SFSpecialEffectSphericalLightAtom SphericalLight = null;
    private boolean OuterOn = true;
    private boolean InnerOn = false;
    private String TextureName = null;
    private int OuterColorNumber = 5;
    private float InnerRadius = 4.0f;
    private float OuterRadius = 5.0f;
    private SFColorRGBA InnerColor = SFColorRGBA.BRIGHT_WHITE;
    private float InnerIntensity = 1.0f;

    SFSpecialEffectSingleSphericalLight() {
        this.EffectClassType = 5;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeLight();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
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
        SFSpecialEffectSingleSphericalLight sFSpecialEffectSingleSphericalLight = (SFSpecialEffectSingleSphericalLight)sFSpecialEffect;
        sFSpecialEffectSingleSphericalLight.setOuterOn(this.OuterOn);
        sFSpecialEffectSingleSphericalLight.setInnerOn(this.InnerOn);
        sFSpecialEffectSingleSphericalLight.setTextureName(this.TextureName);
        sFSpecialEffectSingleSphericalLight.setOuterColorNumber(this.OuterColorNumber);
        sFSpecialEffectSingleSphericalLight.setInnerRadius(this.InnerRadius);
        sFSpecialEffectSingleSphericalLight.setOuterRadius(this.OuterRadius);
        sFSpecialEffectSingleSphericalLight.setInnerColor(new SFColorRGBA(this.InnerColor));
        sFSpecialEffectSingleSphericalLight.setInnerIntensity(this.InnerIntensity);
    }

    private void createLight() {
        this.SphericalLight = (SFSpecialEffectSphericalLightAtom)AtomFactory.createSpecialEffectAtom(21);
        this.SphericalLight.setGUID(this.getMainAtomGuid());
        this.SphericalLight.setActive(true);
        this.SphericalLight.setDefaultValues();
        this.SphericalLight.setInnerColor(this.InnerColor);
        this.SphericalLight.setInnerIntensity(this.InnerIntensity);
        this.SphericalLight.setInnerOn(this.InnerOn);
        this.SphericalLight.setInnerRadius(this.InnerRadius);
        this.SphericalLight.setOn(true);
        this.SphericalLight.setOuterColorNumber(this.OuterColorNumber);
        this.SphericalLight.setOuterOn(this.OuterOn);
        this.SphericalLight.setOuterRadius(this.OuterRadius);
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

    public boolean isOuterOn() {
        return this.OuterOn;
    }

    public void setOuterOn(boolean bl2) {
        this.OuterOn = bl2;
    }

    public boolean isInnerOn() {
        return this.InnerOn;
    }

    public void setInnerOn(boolean bl2) {
        this.InnerOn = bl2;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public int getOuterColorNumber() {
        return this.OuterColorNumber;
    }

    public void setOuterColorNumber(int n2) {
        this.OuterColorNumber = n2;
    }

    public float getInnerRadius() {
        return this.InnerRadius;
    }

    public void setInnerRadius(float f2) {
        this.InnerRadius = f2;
    }

    public float getOuterRadius() {
        return this.OuterRadius;
    }

    public void setOuterRadius(float f2) {
        this.OuterRadius = f2;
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

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.OuterOn = true;
        this.InnerOn = false;
        this.TextureName = null;
        this.OuterColorNumber = 0;
        this.InnerRadius = 1.0f;
        this.OuterRadius = 10.0f;
        this.InnerColor = SFColorRGBA.BRIGHT_WHITE;
        this.InnerIntensity = 1.0f;
    }
}

