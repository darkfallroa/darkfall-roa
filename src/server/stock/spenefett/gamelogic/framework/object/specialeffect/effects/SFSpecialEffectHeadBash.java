// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

public class SFSpecialEffectHeadBash
extends SFSpecialEffect {
    private String SplatEffectName = null;
    private String SoundEffectName = null;
    private String BloodFountaintEffectName = null;

    SFSpecialEffectHeadBash() {
        this.EffectClassType = 39;
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 6;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.removeHead();
        this.startSpecialEffects();
    }

    private void removeHead() {
        kwa kwa2 = (kwa)this.MessageDelegator.ef(1028);
        kwa2.ey(false);
        kwa2.mP(false);
        kwa2.Fs(4);
        kwa2.i(this.getGUID());
        kwa2.c(this.getTargetObjectGUID());
        kwa2.Iq(0);
        kwa2.setVisible(false);
        this.MessageDelegator.a(kwa2);
        bdf bdf2 = (bdf)this.MessageDelegator.aKm().bkz().br(this.getTargetObjectGUID());
        assert (bdf2 != null);
        gcu gcu2 = bdf2.Jv();
        dll dll2 = (dll)gcu2;
        if (dll2.aqH() != null) {
            dll2.aqH().aeb();
        }
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectHeadBash sFSpecialEffectHeadBash = (SFSpecialEffectHeadBash)sFSpecialEffect;
        sFSpecialEffectHeadBash.SplatEffectName = this.SplatEffectName;
        sFSpecialEffectHeadBash.SoundEffectName = this.SoundEffectName;
        sFSpecialEffectHeadBash.BloodFountaintEffectName = this.BloodFountaintEffectName;
    }

    @Override
    public void setDefaultValues() {
        this.SplatEffectName = "";
        this.SoundEffectName = "";
        this.BloodFountaintEffectName = "";
    }

    private void startSpecialEffects() {
        gmp gmp2;
        assert (this.getTargetObjectGUID() != null);
        int n2 = lut.Q(this.SplatEffectName);
        if (n2 >= 0) {
            gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZb);
            gmp2.setSpecialEffectType(n2);
            gmp2.setStartTime(0.0);
            gmp2.setTargetPosition(this.getTargetPosition());
            gmp2.setTargetObjectGUID(this.getTargetObjectGUID());
            gmp2.kt(true);
            this.MessageDelegator.w(gmp2);
        }
        n2 = lut.Q(this.SoundEffectName);
        if (n2 >= 0) {
            gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZb);
            gmp2.setSpecialEffectType(n2);
            gmp2.setStartTime(0.0);
            gmp2.setTargetPosition(this.getTargetPosition());
            gmp2.setTargetObjectGUID(this.getTargetObjectGUID());
            gmp2.kt(true);
            this.MessageDelegator.w(gmp2);
        }
        n2 = lut.Q(this.BloodFountaintEffectName);
        if (n2 >= 0) {
            gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZb);
            gmp2.setSpecialEffectType(n2);
            gmp2.setStartTime(0.0);
            gmp2.setTargetPosition(this.getTargetPosition());
            gmp2.setTargetObjectGUID(this.getTargetObjectGUID());
            gmp2.kt(true);
            this.MessageDelegator.w(gmp2);
        }
    }

    public String getBloodFountaintEffectName() {
        return this.BloodFountaintEffectName;
    }

    public void setBloodFountaintEffectName(String string) {
        this.BloodFountaintEffectName = string;
    }

    public String getSoundEffectName() {
        return this.SoundEffectName;
    }

    public void setSoundEffectName(String string) {
        this.SoundEffectName = string;
    }

    public String getSplatEffectName() {
        return this.SplatEffectName;
    }

    public void setSplatEffectName(String string) {
        this.SplatEffectName = string;
    }
}

