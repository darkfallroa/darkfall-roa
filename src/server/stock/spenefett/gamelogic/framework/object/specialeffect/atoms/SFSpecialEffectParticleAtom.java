// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class SFSpecialEffectParticleAtom
extends SFSpecialEffectAtom {
    euu dNR = null;
    private int ChangeFlags = 0;
    private double GlobalEndTime;
    private double GlobalFadeStartTime;

    SFSpecialEffectParticleAtom() {
        this.AtomClassType = 14;
        assert (SpecialEffectMessageDelegator != null);
        this.dNR = (euu)SpecialEffectMessageDelegator.ef(2563);
        this.ResourceResponseRecieved = false;
        this.ResourceAssembledOK = false;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.updateObject();
    }

    public String getTextureName() {
        return this.dNR.getTextureName();
    }

    public void setTextureName(String string) {
        this.dNR.setTextureName(string);
    }

    public SFVector3 getParticlePosition() {
        return this.dNR.getParticlePosition();
    }

    public void setParticlePosition(SFVector3 sFVector3) {
        this.dNR.setParticlePosition(sFVector3);
        this.ChangeFlags |= 4;
    }

    public float getParticleLifeTime() {
        return this.dNR.getParticleLifeTime();
    }

    public void setParticleLifeTime(float f2) {
        this.dNR.setParticleLifeTime(f2);
        this.ChangeFlags |= 8;
    }

    public float getParticleOffsetScale() {
        return this.dNR.getParticleOffsetScale();
    }

    public void setParticleOffsetScale(float f2) {
        this.dNR.setParticleOffsetScale(f2);
        this.ChangeFlags |= 0x10;
    }

    public float getParticleAcceleration() {
        return this.dNR.getParticleAcceleration();
    }

    public void setParticleAcceleration(float f2) {
        this.dNR.setParticleAcceleration(f2);
        this.ChangeFlags |= 0x20;
    }

    public float getParticleStartSpeed() {
        return this.dNR.getParticleStartSpeed();
    }

    public void setParticleStartSpeed(float f2) {
        this.dNR.setParticleStartSpeed(f2);
        this.ChangeFlags |= 0x40;
    }

    public SFVector3 getParticleStartDirection() {
        return this.dNR.getParticleStartDirection();
    }

    public void setParticleStartDirection(SFVector3 sFVector3) {
        this.dNR.setParticleStartDirection(sFVector3);
        this.ChangeFlags |= 0x80;
    }

    public SFVector3 getPullPoint() {
        return this.dNR.getPullPoint();
    }

    public void setPullPoint(SFVector3 sFVector3) {
        this.dNR.setPullPoint(sFVector3);
        this.ChangeFlags |= 0x100;
    }

    public float getPullAcceleration() {
        return this.dNR.getPullAcceleration();
    }

    public void setPullAcceleration(float f2) {
        this.dNR.setPullAcceleration(f2);
        this.ChangeFlags |= 0x200;
    }

    public float getGravityInfluence() {
        return this.dNR.getGravityInfluence();
    }

    public void setGravityInfluence(float f2) {
        this.dNR.setGravityInfluence(f2);
        this.ChangeFlags |= 0x400;
    }

    public float getWindInfluence() {
        return this.dNR.getWindInfluence();
    }

    public void setWindInfluence(float f2) {
        this.dNR.setWindInfluence(f2);
        this.ChangeFlags |= 0x800;
    }

    public int getNumTextures() {
        return this.dNR.getNumTextures();
    }

    public void setNumTextures(int n2) {
        this.dNR.setNumTextures(n2);
        this.ChangeFlags |= 0x1000;
    }

    public float getStartScale() {
        return this.dNR.getStartScale();
    }

    public void setStartScale(float f2) {
        this.dNR.setStartScale(f2);
        this.ChangeFlags |= 0x2000;
    }

    public float getEndScale() {
        return this.dNR.getEndScale();
    }

    public void setEndScale(float f2) {
        this.dNR.setEndScale(f2);
        this.ChangeFlags |= 0x4000;
    }

    public float getStartRotation() {
        return this.dNR.getStartRotation();
    }

    public void setStartRotation(float f2) {
        this.dNR.setStartRotation(f2);
        this.ChangeFlags |= 0x8000;
    }

    public float getEndRotation() {
        return this.dNR.getEndRotation();
    }

    public void setEndRotation(float f2) {
        this.dNR.setEndRotation(f2);
        this.ChangeFlags |= 0x10000;
    }

    public SFColorRGBA getStartColor() {
        return this.dNR.getStartColor();
    }

    public void setStartColor(SFColorRGBA sFColorRGBA) {
        this.dNR.setStartColor(sFColorRGBA);
        this.ChangeFlags |= 0x20000;
    }

    public SFColorRGBA getEndColor() {
        return this.dNR.getEndColor();
    }

    public void setEndColor(SFColorRGBA sFColorRGBA) {
        this.dNR.setEndColor(sFColorRGBA);
        this.ChangeFlags |= 0x40000;
    }

    public float getScaleTurbulencePercent() {
        return this.dNR.getScaleTurbulencePercent();
    }

    public void setScaleTurbulencePercent(float f2) {
        this.dNR.setScaleTurbulencePercent(f2);
        this.ChangeFlags |= 0x80000;
    }

    public float getRotationTurbulencePercent() {
        return this.dNR.getRotationTurbulencePercent();
    }

    public void setRotationTurbulencePercent(float f2) {
        this.dNR.setRotationTurbulencePercent(f2);
        this.ChangeFlags |= 0x100000;
    }

    public float getColorTurbulencePercent() {
        return this.dNR.getColorTurbulencePercent();
    }

    public void setColorTurbulencePercent(float f2) {
        this.dNR.setColorTurbulencePercent(f2);
        this.ChangeFlags |= 0x200000;
    }

    public int getNumParticles() {
        return this.dNR.getNumParticles();
    }

    public void setNumParticles(int n2) {
        this.dNR.setNumParticles(n2);
        this.ChangeFlags |= 0x400000;
    }

    public float getAnimationFrequency() {
        return this.dNR.getAnimationFrequency();
    }

    public void setAnimationFrequency(float f2) {
        this.dNR.setAnimationFrequency(f2);
        this.ChangeFlags |= 0x800000;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.createParticleSystem();
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
        if (!this.CleanedUp) {
            super.cleanUp();
            if (this.Initialized) {
                this.removeParticleSystem();
            }
            this.CleanedUp = true;
        }
    }

    private void createParticleSystem() {
        this.dNR.i(this.GUID);
        this.dNR.lo(this.GUID);
        this.dNR.b(false);
        this.dNR.ey(false);
        this.dNR.mP(false);
        this.dNR.rC(1);
        this.ChangeFlags = 0;
        euu euu2 = (euu)SpecialEffectMessageDelegator.ef(2563);
        euu2.a(this.dNR);
        euu2.ey(true);
        this.MessageDelegator.a(euu2);
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        super.receiveResourceResponse(sFResourceResponseBase);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 5888) {
            this.ResourceResponseRecieved = true;
            cx cx2 = (cx)sFResponseBase;
            if (cx2.getResult() == 0) {
                this.ResourceAssembledOK = true;
            }
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    private void updateObject() {
        if (this.ChangeFlags == 0) {
            return;
        }
        assert ((this.ChangeFlags & 2) == 0);
        this.dNR.rC(this.ChangeFlags);
        this.MessageDelegator.a(this.dNR);
        this.ChangeFlags = 0;
    }

    protected final void removeParticleSystem() {
        if (!this.ResourceAssembledOK) {
            return;
        }
        euu euu2 = (euu)SpecialEffectMessageDelegator.ef(2563);
        euu2.i(this.GUID);
        euu2.lo(this.GUID);
        euu2.b(false);
        euu2.ey(false);
        euu2.mP(false);
        euu2.rC(2);
        this.MessageDelegator.a(euu2);
        this.ChangeFlags = 0;
    }

    public double getGlobalEndTime() {
        return this.GlobalEndTime;
    }

    public void setGlobalEndTime(double d2) {
        this.GlobalEndTime = d2;
    }

    public double getGlobalFadeStartTime() {
        return this.GlobalFadeStartTime;
    }

    public void setGlobalFadeStartTime(double d2) {
        this.GlobalFadeStartTime = d2;
    }

    public boolean isUseHDRParticles() {
        return this.dNR.isUseHDRParticles();
    }

    public void setUseHDRParticles(boolean bl2) {
        this.dNR.setUseHDRParticles(bl2);
        this.ChangeFlags |= 0x1000000;
    }

    public float getMotionBlurMultiplier() {
        return this.dNR.getMotionBlurMultiplier();
    }

    public void setMotionBlurMultiplier(float f2) {
        this.dNR.setMotionBlurMultiplier(f2);
    }

    public void setScaleY(float f2) {
        this.dNR.setScaleY(f2);
    }

    public float getScaleY() {
        return this.dNR.getScaleY();
    }
}

