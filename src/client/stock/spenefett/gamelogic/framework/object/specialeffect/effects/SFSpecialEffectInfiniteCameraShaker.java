// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

public class SFSpecialEffectInfiniteCameraShaker
extends SFSpecialEffect {
    private float SingleCameraShakeDuration = 0.0f;
    private boolean ShakeAtStart = false;
    private float StartShakeMultiplier = 1.0f;
    private boolean ShakeAtEnd = false;
    private float EndShakeMultiplier = 1.0f;
    private double NextShakeTime = 0.0;

    SFSpecialEffectInfiniteCameraShaker() {
        this.EffectClassType = 58;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.checkLastShake();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.checkShakeUpdate();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 6;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.startShake();
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectInfiniteCameraShaker sFSpecialEffectInfiniteCameraShaker = (SFSpecialEffectInfiniteCameraShaker)sFSpecialEffect;
        sFSpecialEffectInfiniteCameraShaker.SingleCameraShakeDuration = this.SingleCameraShakeDuration;
        sFSpecialEffectInfiniteCameraShaker.ShakeAtStart = this.ShakeAtStart;
        sFSpecialEffectInfiniteCameraShaker.StartShakeMultiplier = this.StartShakeMultiplier;
        sFSpecialEffectInfiniteCameraShaker.ShakeAtEnd = this.ShakeAtEnd;
        sFSpecialEffectInfiniteCameraShaker.EndShakeMultiplier = this.EndShakeMultiplier;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.SingleCameraShakeDuration = 0.0f;
        this.ShakeAtStart = true;
        this.StartShakeMultiplier = 1.0f;
        this.ShakeAtEnd = true;
        this.EndShakeMultiplier = 1.0f;
    }

    private void startShake() {
        this.NextShakeTime = this.CurrentTime.TotalTime + (double)this.SingleCameraShakeDuration;
        float f = this.getAffectCameraPower();
        if (this.ShakeAtStart) {
            f *= this.StartShakeMultiplier;
        }
        SpecialEffectCameraManager.aaa(this.getTargetPosition(), f, this.getMaxAffectCameraDistance(), this.getGUID(), this.SingleCameraShakeDuration);
    }

    private void checkShakeUpdate() {
        if (this.CurrentTime.TotalTime < this.NextShakeTime) {
            return;
        }
        SpecialEffectCameraManager.aab(this.getTargetPosition(), this.getAffectCameraPower(), this.getMaxAffectCameraDistance(), this.getGUID(), this.SingleCameraShakeDuration);
    }

    private void checkLastShake() {
        if (!this.ShakeAtEnd) {
            return;
        }
        SpecialEffectCameraManager.aab(this.getTargetPosition(), this.getAffectCameraPower() * this.EndShakeMultiplier, this.getMaxAffectCameraDistance(), this.getGUID(), this.SingleCameraShakeDuration);
    }

    public float getEndShakeMultiplier() {
        return this.EndShakeMultiplier;
    }

    public void setEndShakeMultiplier(float f) {
        this.EndShakeMultiplier = f;
    }

    public boolean isShakeAtEnd() {
        return this.ShakeAtEnd;
    }

    public void setShakeAtEnd(boolean bl) {
        this.ShakeAtEnd = bl;
    }

    public boolean isShakeAtStart() {
        return this.ShakeAtStart;
    }

    public void setShakeAtStart(boolean bl) {
        this.ShakeAtStart = bl;
    }

    public float getSingleCameraShakeDuration() {
        return this.SingleCameraShakeDuration;
    }

    public void setSingleCameraShakeDuration(float f) {
        this.SingleCameraShakeDuration = f;
    }

    public float getStartShakeMultiplier() {
        return this.StartShakeMultiplier;
    }

    public void setStartShakeMultiplier(float f) {
        this.StartShakeMultiplier = f;
    }
}

