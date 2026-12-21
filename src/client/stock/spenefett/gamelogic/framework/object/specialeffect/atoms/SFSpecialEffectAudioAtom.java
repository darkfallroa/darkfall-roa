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

    public void setLooping(boolean bl) {
        this.Looping = bl;
    }

    public boolean isPlaying() {
        return this.Playing;
    }

    public void setPlaying(boolean bl) {
        this.Playing = bl;
    }

    public boolean isPlayingOnce() {
        return this.PlayingOnce;
    }

    public void setPlayingOnce(boolean bl) {
        this.PlayingOnce = bl;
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
        if (sFResourceResponseBase.rnu() == 6) {
            this.ResourceResponseRecieved = true;
            mqf mqf2 = (mqf)sFResourceResponseBase;
            if (mqf2.kph() == 0) {
                if (this.DurationWaiter != null) {
                    this.DurationWaiter.receiveAudioDuration((float)mqf2.rno() / 1000.0f);
                }
                this.ResourceAssembledOK = true;
                this.onResourceAssembled();
                if (this.AutoStartPlayWhenAssembled) {
                    this.sendAudioPlayRequest(1, this.Looping);
                }
            } else {
                nhv.aav(4, "SFSpecialEffectAudioAtom", "receiveResourceResponse() audio assemble FAILED ('" + mqf2.ezv() + "') - releasing the duration wait so the effect can still expire");
                if (this.DurationWaiter != null) {
                    this.DurationWaiter.receiveAudioDuration(0.0f);
                }
            }
        } else {
            super.receiveResourceResponse(sFResourceResponseBase);
        }
    }

    protected void onResourceAssembled() {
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
        mgp mgp2 = (mgp)this.MessageDelegator.aae(1287);
        mgp2.blu(this.GUID);
        mgp2.bme(this.GUID);
        mgp2.dov(1);
        this.MessageDelegator.aaa(mgp2);
    }

    protected final void sendAudioPlayRequest(int n, boolean bl) {
        assert (n > 0);
        mgq mgq2 = (mgq)this.MessageDelegator.aae(1281);
        mgq2.blu(this.GUID);
        mgq2.bme(this.GUID);
        mgq2.dow(n);
        mgq2.axr(bl);
        this.MessageDelegator.aaa(mgq2);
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

    public void setAutoStartPlayWhenAssembled(boolean bl) {
        this.AutoStartPlayWhenAssembled = bl;
    }

    public void setDurationWaiter(SFSpecialEffect sFSpecialEffect) {
        this.DurationWaiter = sFSpecialEffect;
    }
}

