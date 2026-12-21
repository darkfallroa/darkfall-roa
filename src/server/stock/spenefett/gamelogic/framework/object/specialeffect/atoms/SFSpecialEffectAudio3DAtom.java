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
    private dcl AudioRequest = null;

    public Object clone() {
        SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = new SFSpecialEffectAudio3DAtom();
        this.copyValues(sFSpecialEffectAudio3DAtom);
        return sFSpecialEffectAudio3DAtom;
    }

    SFSpecialEffectAudio3DAtom() {
        this.AtomClassType = 4;
        this.AudioRequest = (dcl)SpecialEffectMessageDelegator.ef(1283);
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

    public void setMaxDistance(float f2) {
        this.AudioRequest.setMaxDistance(f2);
        this.ChangeFlags |= 1;
    }

    public float getMinDistance() {
        return this.AudioRequest.getMinDistance();
    }

    public void setMinDistance(float f2) {
        this.AudioRequest.setMinDistance(f2);
        this.ChangeFlags |= 2;
    }

    public int getInsideConeAngle() {
        return this.AudioRequest.getInsideConeAngle();
    }

    public void setInsideConeAngle(int n2) {
        this.AudioRequest.setInsideConeAngle(n2);
        this.ChangeFlags |= 8;
    }

    public int getOutsideConeAngle() {
        return this.AudioRequest.getOutsideConeAngle();
    }

    public void setOutsideConeAngle(int n2) {
        this.AudioRequest.setOutsideConeAngle(n2);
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

    public void setConeOutsideVolume(long l2) {
        this.AudioRequest.setConeOutsideVolume(l2);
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
        return (int)this.AudioRequest.aoy();
    }

    public void setMode(int n2) {
        this.AudioRequest.l(n2);
        this.ChangeFlags |= 0x80;
    }

    public int getRollOffType() {
        return this.AudioRequest.getRollOffType();
    }

    public void setRollOffType(int n2) {
        this.AudioRequest.setRollOffType(n2);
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
        byn byn2 = new byn();
        byn2.i(this.GUID);
        byn2.kx(1);
        byn2.ky(2);
        byn2.aH(true);
        byn2.c(this.GUID);
        byn2.bt(this.XMLFileName);
        byn2.dU(false);
        byn2.aJ(this.Looping);
        byn2.setMaxDistance(this.getMaxDistance());
        byn2.setMinDistance(this.getMinDistance());
        byn2.setPosition(this.getAudioPosition());
        byn2.setInsideConeAngle(this.getInsideConeAngle());
        byn2.setOutsideConeAngle(this.getOutsideConeAngle());
        byn2.setConeOrientation(this.getConeOrientation());
        byn2.setConeOutsideVolume(this.getConeOutsideVolume());
        byn2.setVelocity(this.getVelocity());
        byn2.setMode(this.getMode());
        byn2.setRollOffType(this.getRollOffType());
        this.MessageDelegator.a(byn2);
        this.AudioRequest.i(this.GUID);
        this.AudioRequest.gH(this.GUID);
        this.AudioRequest.ey(false);
        this.AudioRequest.mP(false);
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
        this.AudioRequest.nz(this.ChangeFlags);
        this.MessageDelegator.a(this.AudioRequest);
        this.ChangeFlags = 0;
    }
}

