// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudioAtom;
import spenefett.util.SFVector3;

public class SFSpecialEffectAudio2DAtom
extends SFSpecialEffectAudioAtom {
    protected boolean EnableModifyFrequency = false;
    protected boolean EnableModifyPan = false;
    protected boolean EnableModifyVolume = false;
    protected int Frequency = 0;
    protected long Pan = 0L;
    protected long Volume = 0L;

    SFSpecialEffectAudio2DAtom() {
        this.AtomClassType = 3;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.EnableModifyFrequency = false;
        this.EnableModifyPan = false;
        this.EnableModifyVolume = false;
        this.Frequency = 1;
        this.Pan = 0L;
        this.Volume = 1L;
    }

    public boolean isEnableModifyFrequency() {
        return this.EnableModifyFrequency;
    }

    public void setEnableModifyFrequency(boolean bl) {
        this.EnableModifyFrequency = bl;
    }

    public boolean isEnableModifyPan() {
        return this.EnableModifyPan;
    }

    public void setEnableModifyPan(boolean bl) {
        this.EnableModifyPan = bl;
    }

    public boolean isEnableModifyVolume() {
        return this.EnableModifyVolume;
    }

    public void setEnableModifyVolume(boolean bl) {
        this.EnableModifyVolume = bl;
    }

    public int getFrequency() {
        return this.Frequency;
    }

    public void setFrequency(int n) {
        this.Frequency = n;
    }

    public long getPan() {
        return this.Pan;
    }

    public void setPan(long l) {
        this.Pan = l;
    }

    public long getVolume() {
        return this.Volume;
    }

    public void setVolume(long l) {
        this.Volume = l;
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

    public final void playAudio() {
        this.sendAudioPlayRequest(1, this.Looping);
    }

    public final void replayAudio() {
        this.sendAudioPlayRequest(5, this.Looping);
    }

    public final void stopAudio() {
        this.sendAudioPlayRequest(2, this.Looping);
    }

    public void sendVolumeDirect(long l) {
        this.Volume = l;
        if (!this.EnableModifyVolume) {
            return;
        }
        mgm mgm2 = (mgm)this.MessageDelegator.aae(1286);
        mgm2.blu(this.GUID);
        mgm2.bme(this.GUID);
        mgm2.dor(8);
        mgm2.aca(l);
        this.MessageDelegator.aaa(mgm2);
    }

    @Override
    protected void onResourceAssembled() {
        if (this.EnableModifyVolume) {
            this.sendVolumeDirect(this.Volume);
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
        mpf2.bns(this.Playing);
        mpf2.axr(this.Looping);
        mpf2.setEnableModifyFrequency(this.EnableModifyFrequency);
        mpf2.setEnableModifyPan(this.EnableModifyPan);
        mpf2.setEnableModifyVolume(this.EnableModifyVolume);
        mpf2.setPosition(new SFVector3());
        mpf2.setConeOrientation(new SFVector3());
        mpf2.setVelocity(new SFVector3());
        this.MessageDelegator.aaa(mpf2);
    }
}

