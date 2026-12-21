// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudioAtom;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class SFSpecialEffectAudio3DAtom
extends SFSpecialEffectAudioAtom {
    private int ChangeFlags = 0;
    private mgn AudioRequest = null;

    public Object clone() {
        SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = new SFSpecialEffectAudio3DAtom();
        this.copyValues(sFSpecialEffectAudio3DAtom);
        return sFSpecialEffectAudio3DAtom;
    }

    SFSpecialEffectAudio3DAtom() {
        this.AtomClassType = 4;
        this.AudioRequest = (mgn)SpecialEffectMessageDelegator.aae(1283);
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

    public float getMaxDistance() {
        return this.AudioRequest.getMaxDistance();
    }

    public void setMaxDistance(float f) {
        this.AudioRequest.setMaxDistance(f);
        this.ChangeFlags |= 1;
    }

    public float getMinDistance() {
        return this.AudioRequest.getMinDistance();
    }

    public void setMinDistance(float f) {
        this.AudioRequest.setMinDistance(f);
        this.ChangeFlags |= 2;
    }

    public int getInsideConeAngle() {
        return this.AudioRequest.getInsideConeAngle();
    }

    public void setInsideConeAngle(int n) {
        this.AudioRequest.setInsideConeAngle(n);
        this.ChangeFlags |= 8;
    }

    public int getOutsideConeAngle() {
        return this.AudioRequest.getOutsideConeAngle();
    }

    public void setOutsideConeAngle(int n) {
        this.AudioRequest.setOutsideConeAngle(n);
        this.ChangeFlags |= 8;
    }

    public SFVector3 getConeOrientation() {
        return this.AudioRequest.getConeOrientation();
    }

    public void setConeOrientation(SFVector3 sFVector3) {
        this.AudioRequest.setConeOrientation(sFVector3);
        this.ChangeFlags |= 0x10;
    }

    public long getConeOutsideVolume() {
        return this.AudioRequest.getConeOutsideVolume();
    }

    public void setConeOutsideVolume(long l) {
        this.AudioRequest.setConeOutsideVolume(l);
        this.ChangeFlags |= 0x20;
    }

    public SFVector3 getVelocity() {
        return this.AudioRequest.getVelocity();
    }

    public void setVelocity(SFVector3 sFVector3) {
        this.AudioRequest.setVelocity(sFVector3);
        this.ChangeFlags |= 0x40;
    }

    public int getMode() {
        return (int)this.AudioRequest.rbd();
    }

    public void setMode(int n) {
        this.AudioRequest.acb(n);
        this.ChangeFlags |= 0x80;
    }

    public int getRollOffType() {
        return this.AudioRequest.getRollOffType();
    }

    public void setRollOffType(int n) {
        this.AudioRequest.setRollOffType(n);
        this.ChangeFlags |= 0x100;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.sendResourceAudioAssembleRequest();
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
        if (!this.CleanedUp) {
            super.cleanUp();
            if (this.Initialized) {
                this.sendAudioLifeRequest();
            }
            this.CleanedUp = true;
        }
    }

    private void sendResourceAudioAssembleRequest() {
        mpf mpf2 = new mpf();
        mpf2.blu(this.GUID);
        mpf2.dud(1);
        mpf2.due(2);
        mpf2.bnr(true);
        mpf2.ahm(this.GUID);
        mpf2.bmk(this.XMLFileName);
        mpf2.bns(false);
        mpf2.axr(this.Looping);
        mpf2.setMaxDistance(this.getMaxDistance());
        mpf2.setMinDistance(this.getMinDistance());
        mpf2.setPosition(this.getAudioPosition());
        mpf2.setInsideConeAngle(this.getInsideConeAngle());
        mpf2.setOutsideConeAngle(this.getOutsideConeAngle());
        mpf2.setConeOrientation(this.getConeOrientation());
        mpf2.setConeOutsideVolume(this.getConeOutsideVolume());
        mpf2.setVelocity(this.getVelocity());
        mpf2.setMode(this.getMode());
        mpf2.setRollOffType(this.getRollOffType());
        this.MessageDelegator.aaa(mpf2);
        this.AudioRequest.blu(this.GUID);
        this.AudioRequest.bme(this.GUID);
        this.AudioRequest.bjk(false);
        this.AudioRequest.avf(false);
        this.ChangeFlags = 0;
    }

    public SFVector3 getAudioPosition() {
        return this.AudioRequest.getPosition();
    }

    public void setAudioPosition(SFVector3 sFVector3) {
        this.AudioRequest.setPosition(sFVector3);
        this.ChangeFlags |= 4;
    }

    public void updateObject() {
        if (this.ChangeFlags == 0) {
            return;
        }
        this.AudioRequest.dos(this.ChangeFlags);
        this.MessageDelegator.aaa(this.AudioRequest);
        this.ChangeFlags = 0;
    }
}

