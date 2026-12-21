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

public class SFSpecialEffectExplosionParticleAtom
extends SFSpecialEffectAtom {
    private mjp Request = null;
    private int ChangeFlags = 0;

    SFSpecialEffectExplosionParticleAtom() {
        this.AtomClassType = 25;
        this.Request = (mjp)SpecialEffectMessageDelegator.aae(2564);
        this.ResourceResponseRecieved = false;
        this.ResourceAssembledOK = false;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.updateObject();
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.createExplosionParticleSystem();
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

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        super.receiveResourceResponse(sFResourceResponseBase);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 5888) {
            msd msd2 = (msd)sFResponseBase;
            this.ResourceResponseRecieved = true;
            if (msd2.kph() == 0) {
                this.ResourceAssembledOK = true;
            }
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    private void createExplosionParticleSystem() {
        this.Request.blu(this.GUID);
        this.Request.ayg(false);
        this.Request.bjk(false);
        this.Request.avf(false);
        this.Request.bic(this.GUID);
        this.Request.dqx(1);
        this.ChangeFlags = 0;
        mjp mjp2 = (mjp)SpecialEffectMessageDelegator.aae(2564);
        mjp2.aaa(this.Request);
        mjp2.bjk(true);
        this.MessageDelegator.aaa(mjp2);
    }

    private void updateObject() {
        if (this.ChangeFlags == 0) {
            return;
        }
        assert ((this.ChangeFlags & 2) == 0);
        this.Request.dqx(this.ChangeFlags);
        this.MessageDelegator.aaa(this.Request);
        this.ChangeFlags = 0;
    }

    protected final void removeParticleSystem() {
        if (!this.ResourceAssembledOK) {
            return;
        }
        mjp mjp2 = (mjp)SpecialEffectMessageDelegator.aae(2564);
        mjp2.dqx(2);
        mjp2.blu(this.GUID);
        mjp2.ayg(false);
        mjp2.bjk(false);
        mjp2.avf(false);
        mjp2.bic(this.GUID);
        this.MessageDelegator.aaa(mjp2);
        this.ChangeFlags = 0;
    }

    public SFColorRGBA getEndColor() {
        return this.Request.getEndColor();
    }

    public void setEndColor(SFColorRGBA sFColorRGBA) {
        this.Request.setEndColor(sFColorRGBA);
        this.ChangeFlags |= 0x400;
    }

    public float getEndRotation() {
        return this.Request.getEndRotation();
    }

    public void setEndRotation(float f) {
        this.Request.setEndRotation(f);
        this.ChangeFlags |= 0x100;
    }

    public float getEndScale() {
        return this.Request.getEndScale();
    }

    public void setEndScale(float f) {
        this.Request.setEndScale(f);
        this.ChangeFlags |= 0x40;
    }

    public int getNumTextures() {
        return this.Request.getNumTextures();
    }

    public void setNumTextures(int n) {
        this.Request.setNumTextures(n);
        this.ChangeFlags |= 0x10;
    }

    public float getParticleLifeTime() {
        return this.Request.getParticleLifeTime();
    }

    public void setParticleLifeTime(float f) {
        this.Request.setParticleLifeTime(f);
        this.ChangeFlags |= 8;
    }

    public SFVector3 getParticlePosition() {
        return this.Request.getParticlePosition();
    }

    public void setParticlePosition(SFVector3 sFVector3) {
        this.Request.setParticlePosition(sFVector3);
        this.ChangeFlags |= 4;
    }

    public SFColorRGBA getStartColor() {
        return this.Request.getStartColor();
    }

    public void setStartColor(SFColorRGBA sFColorRGBA) {
        this.Request.setStartColor(sFColorRGBA);
        this.ChangeFlags |= 0x200;
    }

    public float getStartRotation() {
        return this.Request.getStartRotation();
    }

    public void setStartRotation(float f) {
        this.Request.setStartRotation(f);
        this.ChangeFlags |= 0x80;
    }

    public float getStartScale() {
        return this.Request.getStartScale();
    }

    public void setStartScale(float f) {
        this.Request.setStartScale(f);
        this.ChangeFlags |= 0x20;
    }

    public String getTextureName() {
        return this.Request.getTextureName();
    }

    public void setTextureName(String string) {
        this.Request.setTextureName(string);
    }

    public boolean isUseHDRParticles() {
        return this.Request.isUseHDRParticles();
    }

    public void setUseHDRParticles(boolean bl) {
        this.Request.setUseHDRParticles(bl);
        this.ChangeFlags |= 0x800;
    }

    public float getExplosionStartTime() {
        return this.Request.getStartTime();
    }

    public void setExplosionStartTime(float f) {
        this.Request.setStartTime(f);
        this.ChangeFlags |= 0x1000;
    }

    public float getDepthModifier() {
        return this.Request.getDepthModifier();
    }

    public void setDepthModifier(float f) {
        this.Request.setDepthModifier(f);
        this.ChangeFlags |= 0x2000;
    }

    public void setMotionBlurMultiplier(float f) {
        this.Request.setMotionBlurMultiplier(f);
        this.ChangeFlags |= 0x4000;
    }

    public float getMotionBlurMultiplier() {
        return this.Request.getMotionBlurMultiplier();
    }
}

