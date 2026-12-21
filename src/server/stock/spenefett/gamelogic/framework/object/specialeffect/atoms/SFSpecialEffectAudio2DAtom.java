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

    public void setEnableModifyFrequency(boolean bl2) {
        this.EnableModifyFrequency = bl2;
    }

    public boolean isEnableModifyPan() {
        return this.EnableModifyPan;
    }

    public void setEnableModifyPan(boolean bl2) {
        this.EnableModifyPan = bl2;
    }

    public boolean isEnableModifyVolume() {
        return this.EnableModifyVolume;
    }

    public void setEnableModifyVolume(boolean bl2) {
        this.EnableModifyVolume = bl2;
    }

    public int getFrequency() {
        return this.Frequency;
    }

    public void setFrequency(int n2) {
        this.Frequency = n2;
    }

    public long getPan() {
        return this.Pan;
    }

    public void setPan(long l2) {
        this.Pan = l2;
    }

    public long getVolume() {
        return this.Volume;
    }

    public void setVolume(long l2) {
        this.Volume = l2;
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

    private void sendResourceAudioAssembleRequest() {
        byn byn2 = new byn();
        byn2.i(this.GUID);
        byn2.kx(1);
        byn2.ky(2);
        byn2.aH(true);
        byn2.c(this.GUID);
        byn2.bt(this.XMLFileName);
        byn2.dU(this.Playing);
        byn2.aJ(this.Looping);
        byn2.setEnableModifyFrequency(this.EnableModifyFrequency);
        byn2.setEnableModifyPan(this.EnableModifyPan);
        byn2.setEnableModifyVolume(this.EnableModifyVolume);
        byn2.setPosition(new SFVector3());
        byn2.setConeOrientation(new SFVector3());
        byn2.setVelocity(new SFVector3());
        this.MessageDelegator.a(byn2);
    }
}

