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
    private izd Request = null;
    private int ChangeFlags = 0;

    SFSpecialEffectExplosionParticleAtom() {
        this.AtomClassType = 25;
        this.Request = (izd)SpecialEffectMessageDelegator.ef(2564);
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
        if (sFResponseBase.azW() == 5888) {
            cx cx2 = (cx)sFResponseBase;
            this.ResourceResponseRecieved = true;
            if (cx2.getResult() == 0) {
                this.ResourceAssembledOK = true;
            }
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    private void createExplosionParticleSystem() {
        this.Request.i(this.GUID);
        this.Request.b(false);
        this.Request.ey(false);
        this.Request.mP(false);
        this.Request.lo(this.GUID);
        this.Request.Ex(1);
        this.ChangeFlags = 0;
        izd izd2 = (izd)SpecialEffectMessageDelegator.ef(2564);
        izd2.a(this.Request);
        izd2.ey(true);
        this.MessageDelegator.a(izd2);
    }

    private void updateObject() {
        if (this.ChangeFlags == 0) {
            return;
        }
        assert ((this.ChangeFlags & 2) == 0);
        this.Request.Ex(this.ChangeFlags);
        this.MessageDelegator.a(this.Request);
        this.ChangeFlags = 0;
    }

    protected final void removeParticleSystem() {
        if (!this.ResourceAssembledOK) {
            return;
        }
        izd izd2 = (izd)SpecialEffectMessageDelegator.ef(2564);
        izd2.Ex(2);
        izd2.i(this.GUID);
        izd2.b(false);
        izd2.ey(false);
        izd2.mP(false);
        izd2.lo(this.GUID);
        this.MessageDelegator.a(izd2);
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

    public void setEndRotation(float f2) {
        this.Request.setEndRotation(f2);
        this.ChangeFlags |= 0x100;
    }

    public float getEndScale() {
        return this.Request.getEndScale();
    }

    public void setEndScale(float f2) {
        this.Request.setEndScale(f2);
        this.ChangeFlags |= 0x40;
    }

    public int getNumTextures() {
        return this.Request.getNumTextures();
    }

    public void setNumTextures(int n2) {
        this.Request.setNumTextures(n2);
        this.ChangeFlags |= 0x10;
    }

    public float getParticleLifeTime() {
        return this.Request.getParticleLifeTime();
    }

    public void setParticleLifeTime(float f2) {
        this.Request.setParticleLifeTime(f2);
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

    public void setStartRotation(float f2) {
        this.Request.setStartRotation(f2);
        this.ChangeFlags |= 0x80;
    }

    public float getStartScale() {
        return this.Request.getStartScale();
    }

    public void setStartScale(float f2) {
        this.Request.setStartScale(f2);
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

    public void setUseHDRParticles(boolean bl2) {
        this.Request.setUseHDRParticles(bl2);
        this.ChangeFlags |= 0x800;
    }

    public float getExplosionStartTime() {
        return this.Request.getStartTime();
    }

    public void setExplosionStartTime(float f2) {
        this.Request.setStartTime(f2);
        this.ChangeFlags |= 0x1000;
    }

    public float getDepthModifier() {
        return this.Request.getDepthModifier();
    }

    public void setDepthModifier(float f2) {
        this.Request.setDepthModifier(f2);
        this.ChangeFlags |= 0x2000;
    }

    public void setMotionBlurMultiplier(float f2) {
        this.Request.setMotionBlurMultiplier(f2);
        this.ChangeFlags |= 0x4000;
    }

    public float getMotionBlurMultiplier() {
        return this.Request.getMotionBlurMultiplier();
    }
}

