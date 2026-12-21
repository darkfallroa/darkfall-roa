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
    mjs yjw = null;
    private int ChangeFlags = 0;
    private double GlobalEndTime;
    private double GlobalFadeStartTime;
    protected long[] nativeAddress;
    ncy yjx = new ncy();
    ncy yjy = new ncy();
    final SFVector3 yjz = new SFVector3();

    SFSpecialEffectParticleAtom() {
        this.AtomClassType = 14;
        assert (SpecialEffectMessageDelegator != null);
        this.yjw = (mjs)SpecialEffectMessageDelegator.aae(2563);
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
        return this.yjw.getTextureName();
    }

    public void setTextureName(String string) {
        this.yjw.setTextureName(string);
    }

    public SFVector3 getParticlePosition() {
        return this.yjz;
    }

    public void setParticlePosition(SFVector3 sFVector3) {
        this.yjz.set(sFVector3);
        this.ChangeFlags |= 4;
    }

    public float getParticleLifeTime() {
        return this.yjw.getParticleLifeTime();
    }

    public void setParticleLifeTime(float f) {
        this.yjw.setParticleLifeTime(f);
        this.ChangeFlags |= 8;
    }

    public float getParticleOffsetScale() {
        return this.yjw.getParticleOffsetScale();
    }

    public void setParticleOffsetScale(float f) {
        this.yjw.setParticleOffsetScale(f);
        this.ChangeFlags |= 0x10;
    }

    public float getParticleAcceleration() {
        return this.yjw.getParticleAcceleration();
    }

    public void setParticleAcceleration(float f) {
        this.yjw.setParticleAcceleration(f);
        this.ChangeFlags |= 0x20;
    }

    public float getParticleStartSpeed() {
        return this.yjw.getParticleStartSpeed();
    }

    public void setParticleStartSpeed(float f) {
        this.yjw.setParticleStartSpeed(f);
        this.ChangeFlags |= 0x40;
    }

    public SFVector3 getParticleStartDirection() {
        return this.yjw.getParticleStartDirection();
    }

    public void setParticleStartDirection(SFVector3 sFVector3) {
        this.yjw.setParticleStartDirection(sFVector3);
        this.ChangeFlags |= 0x80;
    }

    public void setPullPoint(SFVector3 sFVector3) {
        if (this.yjw.rgb() == null) {
            this.yjw.setPullPoint(new SFVector3(sFVector3));
        } else {
            this.yjw.rgb().set(sFVector3);
        }
        this.ChangeFlags |= 0x100;
    }

    public float getPullAcceleration() {
        return this.yjw.getPullAcceleration();
    }

    public void setPullAcceleration(float f) {
        this.yjw.setPullAcceleration(f);
        this.ChangeFlags |= 0x200;
    }

    public float getGravityInfluence() {
        return this.yjw.getGravityInfluence();
    }

    public void setGravityInfluence(float f) {
        this.yjw.setGravityInfluence(f);
        this.ChangeFlags |= 0x400;
    }

    public float getWindInfluence() {
        return this.yjw.getWindInfluence();
    }

    public void setWindInfluence(float f) {
        this.yjw.setWindInfluence(f);
        this.ChangeFlags |= 0x800;
    }

    public int getNumTextures() {
        return this.yjw.getNumTextures();
    }

    public void setNumTextures(int n) {
        this.yjw.setNumTextures(n);
        this.ChangeFlags |= 0x1000;
    }

    public float getStartScale() {
        return this.yjw.getStartScale();
    }

    public void setStartScale(float f) {
        this.yjw.setStartScale(f);
        this.ChangeFlags |= 0x2000;
    }

    public float getEndScale() {
        return this.yjw.getEndScale();
    }

    public void setEndScale(float f) {
        this.yjw.setEndScale(f);
        this.ChangeFlags |= 0x4000;
    }

    public float getStartRotation() {
        return this.yjw.getStartRotation();
    }

    public void setStartRotation(float f) {
        this.yjw.setStartRotation(f);
        this.ChangeFlags |= 0x8000;
    }

    public float getEndRotation() {
        return this.yjw.getEndRotation();
    }

    public void setEndRotation(float f) {
        this.yjw.setEndRotation(f);
        this.ChangeFlags |= 0x10000;
    }

    public ncy getStartColor() {
        return this.yjx;
    }

    public void setStartColor(SFColorRGBA sFColorRGBA) {
        this.yjx.aco(sFColorRGBA);
        this.ChangeFlags |= 0x20000;
    }

    public void setStartColor(ncy ncy2) {
        this.setStartColor(ncy2.boob, ncy2.ifl, ncy2.ifl, ncy2.bood);
    }

    public void setStartColor(float f, float f2, float f3, float f4) {
        this.yjx.boob = f;
        this.yjx.ifl = f2;
        this.yjx.booc = f3;
        this.yjx.bood = f4;
        this.ChangeFlags |= 0x20000;
    }

    public ncy getEndColor() {
        return this.yjy;
    }

    public void setEndColor(SFColorRGBA sFColorRGBA) {
        this.yjy.aco(sFColorRGBA);
        this.ChangeFlags |= 0x40000;
    }

    public void setEndColor(ncy ncy2) {
        this.setEndColor(ncy2.boob, ncy2.ifl, ncy2.ifl, ncy2.bood);
    }

    public void setEndColor(float f, float f2, float f3, float f4) {
        this.yjy.boob = f;
        this.yjy.ifl = f2;
        this.yjy.booc = f3;
        this.yjy.bood = f4;
        this.ChangeFlags |= 0x40000;
    }

    public float getScaleTurbulencePercent() {
        return this.yjw.getScaleTurbulencePercent();
    }

    public void setScaleTurbulencePercent(float f) {
        this.yjw.setScaleTurbulencePercent(f);
        this.ChangeFlags |= 0x80000;
    }

    public float getRotationTurbulencePercent() {
        return this.yjw.getRotationTurbulencePercent();
    }

    public void setRotationTurbulencePercent(float f) {
        this.yjw.setRotationTurbulencePercent(f);
        this.ChangeFlags |= 0x100000;
    }

    public float getColorTurbulencePercent() {
        return this.yjw.getColorTurbulencePercent();
    }

    public void setColorTurbulencePercent(float f) {
        this.yjw.setColorTurbulencePercent(f);
        this.ChangeFlags |= 0x200000;
    }

    public int getNumParticles() {
        return this.yjw.getNumParticles();
    }

    public void setNumParticles(int n) {
        this.yjw.setNumParticles(n);
        this.ChangeFlags |= 0x400000;
    }

    public float getAnimationFrequency() {
        return this.yjw.getAnimationFrequency();
    }

    public void setAnimationFrequency(float f) {
        this.yjw.setAnimationFrequency(f);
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
        this.yjw.blu(this.GUID);
        this.yjw.bic(this.GUID);
        this.yjw.ayg(false);
        this.yjw.bjk(false);
        this.yjw.avf(false);
        this.yjw.dqz(1);
        this.yjw.setStartColor(new SFColorRGBA(this.yjx));
        this.yjw.setEndColor(new SFColorRGBA(this.yjy));
        this.yjw.setParticlePosition(new SFVector3(this.yjz));
        this.ChangeFlags = 0;
        mjs mjs2 = (mjs)SpecialEffectMessageDelegator.aae(2563);
        mjs2.aaa(this.yjw);
        mjs2.bjk(true);
        this.MessageDelegator.aaa(mjs2);
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        super.receiveResourceResponse(sFResourceResponseBase);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 5888) {
            this.ResourceResponseRecieved = true;
            msd msd2 = (msd)sFResponseBase;
            if (msd2.kph() == 0) {
                this.ResourceAssembledOK = true;
            }
            this.nativeAddress = nse.aaf(1, this.GUID.getGUID());
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    private void updateObject() {
        if (this.ChangeFlags == 0) {
            return;
        }
        assert ((this.ChangeFlags & 2) == 0);
        if (this.nativeAddress != null) {
            if ((this.ChangeFlags & 0x2000) != 0) {
                nse.aaa(this.nativeAddress, this.yjw.getStartScale());
                this.ChangeFlags &= 0xFFFFDFFF;
            }
            if ((this.ChangeFlags & 0x4000) != 0) {
                nse.aab(this.nativeAddress, this.yjw.getEndScale());
                this.ChangeFlags &= 0xFFFFBFFF;
            }
            if ((this.ChangeFlags & 0x20000) != 0) {
                nse.aaa(this.nativeAddress, this.yjx);
                this.ChangeFlags &= 0xFFFDFFFF;
            }
            if ((this.ChangeFlags & 0x40000) != 0) {
                nse.aab(this.nativeAddress, this.yjy);
                this.ChangeFlags &= 0xFFFBFFFF;
            }
        }
        if (this.ChangeFlags == 4) {
            nse.aaa(this.yjw.lig().getGUID(), this.getParticlePosition());
            this.ChangeFlags = 0;
            return;
        }
        if (this.ChangeFlags == 0) {
            return;
        }
        this.yjw.setStartColor(new SFColorRGBA(this.yjx));
        this.yjw.setEndColor(new SFColorRGBA(this.yjy));
        this.yjw.setParticlePosition(new SFVector3(this.yjz));
        this.yjw.dqz(this.ChangeFlags);
        this.MessageDelegator.aaa(this.yjw);
        this.ChangeFlags = 0;
    }

    protected final void removeParticleSystem() {
        if (!this.ResourceAssembledOK) {
            return;
        }
        this.nativeAddress = null;
        mjs mjs2 = (mjs)SpecialEffectMessageDelegator.aae(2563);
        mjs2.blu(this.GUID);
        mjs2.bic(this.GUID);
        mjs2.ayg(false);
        mjs2.bjk(false);
        mjs2.avf(false);
        mjs2.dqz(2);
        this.MessageDelegator.aaa(mjs2);
        this.ChangeFlags = 0;
    }

    public double getGlobalEndTime() {
        return this.GlobalEndTime;
    }

    public void setGlobalEndTime(double d) {
        this.GlobalEndTime = d;
    }

    public double getGlobalFadeStartTime() {
        return this.GlobalFadeStartTime;
    }

    public void setGlobalFadeStartTime(double d) {
        this.GlobalFadeStartTime = d;
    }

    public boolean isUseHDRParticles() {
        return this.yjw.isUseHDRParticles();
    }

    public void setUseHDRParticles(boolean bl) {
        this.yjw.setUseHDRParticles(bl);
        this.ChangeFlags |= 0x1000000;
    }

    public float getMotionBlurMultiplier() {
        return this.yjw.getMotionBlurMultiplier();
    }

    public void setMotionBlurMultiplier(float f) {
        this.yjw.setMotionBlurMultiplier(f);
    }

    public void setScaleY(float f) {
        this.yjw.setScaleY(f);
    }

    public float getScaleY() {
        return this.yjw.getScaleY();
    }
}

