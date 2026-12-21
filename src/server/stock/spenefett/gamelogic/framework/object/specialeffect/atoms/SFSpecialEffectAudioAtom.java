// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.resource.response.SFResourceResponseBase;

public abstract class SFSpecialEffectAudioAtom
extends SFSpecialEffectAtom {
    protected String XMLFileName = null;
    protected boolean Looping = false;
    protected boolean Playing = false;
    protected boolean PlayingOnce = false;
    protected boolean AutoStartPlayWhenAssembled = true;
    protected SFSpecialEffect DurationWaiter = null;

    SFSpecialEffectAudioAtom() {
        this.ResourceResponseRecieved = false;
        this.ResourceAssembledOK = false;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.XMLFileName = "Default.xml";
        this.Looping = false;
        this.Playing = false;
        this.PlayingOnce = false;
    }

    public String getXMLFileName() {
        return this.XMLFileName;
    }

    public void setXMLFileName(String string) {
        this.XMLFileName = string;
    }

    public boolean isLooping() {
        return this.Looping;
    }

    public void setLooping(boolean bl2) {
        this.Looping = bl2;
    }

    public boolean isPlaying() {
        return this.Playing;
    }

    public void setPlaying(boolean bl2) {
        this.Playing = bl2;
    }

    public boolean isPlayingOnce() {
        return this.PlayingOnce;
    }

    public void setPlayingOnce(boolean bl2) {
        this.PlayingOnce = bl2;
    }

    public final void notifyEffectStatusChanged() {
        this.sendAudioPlayRequest(1, this.Looping);
    }

    public void play() {
        this.sendAudioPlayRequest(1, this.Looping);
    }

    public void stop() {
        this.sendAudioPlayRequest(2, this.Looping);
    }

    public void stopAndReset() {
        this.sendAudioPlayRequest(2, this.Looping);
    }

    @Override
    public final void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        if (sFResourceResponseBase.aFn() == 6) {
            this.ResourceResponseRecieved = true;
            ll ll2 = (ll)sFResourceResponseBase;
            if (ll2.getResult() == 0) {
                if (this.DurationWaiter != null) {
                    this.DurationWaiter.receiveAudioDuration((float)ll2.hP() / 1000.0f);
                }
                if (this.AutoStartPlayWhenAssembled) {
                    this.sendAudioPlayRequest(1, this.Looping);
                }
                this.ResourceAssembledOK = true;
            }
        } else {
            super.receiveResourceResponse(sFResourceResponseBase);
        }
    }

    protected void copyValues(SFSpecialEffectAtom sFSpecialEffectAtom) {
        super.copyValues(sFSpecialEffectAtom);
        SFSpecialEffectAudioAtom sFSpecialEffectAudioAtom = (SFSpecialEffectAudioAtom)sFSpecialEffectAtom;
        sFSpecialEffectAudioAtom.setXMLFileName(this.XMLFileName);
        sFSpecialEffectAudioAtom.setLooping(this.Looping);
        sFSpecialEffectAudioAtom.setPlaying(this.Playing);
        sFSpecialEffectAudioAtom.setPlayingOnce(this.PlayingOnce);
    }

    protected final void sendAudioLifeRequest() {
        if (!this.ResourceAssembledOK) {
            return;
        }
        awh awh2 = (awh)this.MessageDelegator.ef(1287);
        awh2.i(this.GUID);
        awh2.gH(this.GUID);
        awh2.gj(1);
        this.MessageDelegator.a(awh2);
    }

    protected final void sendAudioPlayRequest(int n2, boolean bl2) {
        assert (n2 > 0);
        aec aec2 = (aec)this.MessageDelegator.ef(1281);
        aec2.i(this.GUID);
        aec2.gH(this.GUID);
        aec2.dn(n2);
        aec2.aJ(bl2);
        this.MessageDelegator.a(aec2);
    }

    protected void updateAtomProperties(SFSpecialEffectAtom sFSpecialEffectAtom) {
        SFSpecialEffectAudioAtom sFSpecialEffectAudioAtom = (SFSpecialEffectAudioAtom)sFSpecialEffectAtom;
        this.setXMLFileName(sFSpecialEffectAudioAtom.getXMLFileName());
        this.setLooping(sFSpecialEffectAudioAtom.isLooping());
        this.setPlaying(sFSpecialEffectAudioAtom.isPlaying());
        this.setPlayingOnce(sFSpecialEffectAudioAtom.isPlayingOnce());
    }

    public boolean isAutoStartPlayWhenAssembled() {
        return this.AutoStartPlayWhenAssembled;
    }

    public void setAutoStartPlayWhenAssembled(boolean bl2) {
        this.AutoStartPlayWhenAssembled = bl2;
    }

    public void setDurationWaiter(SFSpecialEffect sFSpecialEffect) {
        this.DurationWaiter = sFSpecialEffect;
    }
}

