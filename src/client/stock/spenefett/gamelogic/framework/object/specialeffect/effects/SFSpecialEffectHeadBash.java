// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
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
        mjb mjb2 = (mjb)this.MessageDelegator.aae(1028);
        mjb2.bjk(false);
        mjb2.avf(false);
        mjb2.cqm(4);
        mjb2.blu(this.getGUID());
        mjb2.ahm(this.getTargetObjectGUID());
        mjb2.dqm(0);
        mjb2.setVisible(false);
        this.MessageDelegator.aaa(mjb2);
        cjc cjc2 = (cjc)this.MessageDelegator.kbw().kbs().aad(this.getTargetObjectGUID());
        assert (cjc2 != null);
        SFPhysicalObject sFPhysicalObject = cjc2.gbc();
        cuv cuv2 = (cuv)sFPhysicalObject;
        if (cuv2.hfu() != null) {
            cuv2.hfu().hlx();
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
        gsk gsk2;
        assert (this.getTargetObjectGUID() != null);
        int n = SFSpecialEffectConstants.ago(this.SplatEffectName);
        if (n >= 0) {
            gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
            gsk2.setSpecialEffectType(n);
            gsk2.setStartTime(0.0);
            gsk2.adm(this.getTargetPosition());
            gsk2.setTargetObjectGUID(this.getTargetObjectGUID());
            gsk2.ays(true);
            this.MessageDelegator.abd(gsk2);
        }
        n = SFSpecialEffectConstants.ago(this.SoundEffectName);
        if (n >= 0) {
            gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
            gsk2.setSpecialEffectType(n);
            gsk2.setStartTime(0.0);
            gsk2.adm(this.getTargetPosition());
            gsk2.setTargetObjectGUID(this.getTargetObjectGUID());
            gsk2.ays(true);
            this.MessageDelegator.abd(gsk2);
        }
        n = SFSpecialEffectConstants.ago(this.BloodFountaintEffectName);
        if (n >= 0) {
            gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
            gsk2.setSpecialEffectType(n);
            gsk2.setStartTime(0.0);
            gsk2.adm(this.getTargetPosition());
            gsk2.setTargetObjectGUID(this.getTargetObjectGUID());
            gsk2.ays(true);
            this.MessageDelegator.abd(gsk2);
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

