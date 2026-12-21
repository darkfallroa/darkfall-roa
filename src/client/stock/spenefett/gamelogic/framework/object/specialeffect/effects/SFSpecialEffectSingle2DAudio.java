// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio2DAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

public class SFSpecialEffectSingle2DAudio
extends SFSpecialEffect {
    private SFSpecialEffectAudio2DAtom Audio2D = null;
    private boolean EnableModifyFrequency = false;
    private boolean EnableModifyPan = false;
    private boolean EnableModifyVolume = false;
    private int Frequency = 0;
    private long Pan = 0L;
    private long Volume = 0L;
    private String XMLFileName = null;
    private boolean Looping = false;
    private boolean AutoStartPlayeWhenAssembled = true;

    SFSpecialEffectSingle2DAudio() {
        this.EffectClassType = 64;
        this.AudioDuration = Float.valueOf(-1.0f);
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeAudio();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 6;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createAudio();
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectSingle2DAudio sFSpecialEffectSingle2DAudio = (SFSpecialEffectSingle2DAudio)sFSpecialEffect;
        sFSpecialEffectSingle2DAudio.EnableModifyFrequency = this.EnableModifyFrequency;
        sFSpecialEffectSingle2DAudio.EnableModifyPan = this.EnableModifyPan;
        sFSpecialEffectSingle2DAudio.EnableModifyVolume = this.EnableModifyVolume;
        sFSpecialEffectSingle2DAudio.Frequency = this.Frequency;
        sFSpecialEffectSingle2DAudio.Pan = this.Pan;
        sFSpecialEffectSingle2DAudio.Volume = this.Volume;
        sFSpecialEffectSingle2DAudio.XMLFileName = this.XMLFileName;
        sFSpecialEffectSingle2DAudio.Looping = this.Looping;
        sFSpecialEffectSingle2DAudio.AutoStartPlayeWhenAssembled = this.AutoStartPlayeWhenAssembled;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.EnableModifyFrequency = false;
        this.EnableModifyPan = false;
        this.EnableModifyVolume = false;
        this.Frequency = 0;
        this.Pan = 0L;
        this.Volume = 0L;
        this.XMLFileName = "";
        this.Looping = false;
        this.AutoStartPlayeWhenAssembled = true;
    }

    protected void createAudio() {
        this.Audio2D = (SFSpecialEffectAudio2DAtom)AtomFactory.createSpecialEffectAtom(3);
        this.Audio2D.setGUID(this.getMainAtomGuid());
        this.Audio2D.setActive(true);
        this.Audio2D.setLooping(this.Looping);
        this.Audio2D.setPlaying(true);
        this.Audio2D.setEnableModifyFrequency(this.EnableModifyFrequency);
        this.Audio2D.setFrequency(this.Frequency);
        this.Audio2D.setEnableModifyPan(this.EnableModifyPan);
        this.Audio2D.setPan(this.Pan);
        this.Audio2D.setEnableModifyVolume(this.EnableModifyVolume);
        this.Audio2D.setVolume(this.Volume);
        this.Audio2D.setXMLFileName(this.XMLFileName);
        this.Audio2D.setPlaying(true);
        this.Audio2D.setAutoStartPlayWhenAssembled(this.AutoStartPlayeWhenAssembled);
        this.Audio2D.setPlayingOnce(true);
        this.Audio2D.setDurationWaiter(this);
        this.MessageDelegator.aaa(this.Audio2D);
    }

    protected void removeAudio() {
        if (this.Audio2D != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.Audio2D);
        }
        this.Audio2D = null;
    }

    public boolean isAutoStartPlayeWhenAssembled() {
        return this.AutoStartPlayeWhenAssembled;
    }

    public void setAutoStartPlayeWhenAssembled(boolean bl) {
        this.AutoStartPlayeWhenAssembled = bl;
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

    public boolean isLooping() {
        return this.Looping;
    }

    public void setLooping(boolean bl) {
        this.Looping = bl;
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

    public String getXMLFileName() {
        return this.XMLFileName;
    }

    public void setXMLFileName(String string) {
        this.XMLFileName = string;
    }
}

