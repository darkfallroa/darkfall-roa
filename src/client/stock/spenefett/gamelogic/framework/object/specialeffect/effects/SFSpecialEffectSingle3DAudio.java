// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio3DAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFVector3;

public class SFSpecialEffectSingle3DAudio
extends SFSpecialEffect {
    SFSpecialEffectAudio3DAtom Audio3D = null;
    private float MaxDistance = 0.0f;
    private float MinDistance = 0.0f;
    private int InsideConeAngle = 360;
    private int OutsideConeAngle = 360;
    private SFVector3 ConeOrientation = null;
    private long ConeOutsideVolume = 0L;
    private boolean Looping = true;
    private boolean PlayingOnce = false;
    private String XMLFileName = null;
    private int ouv = 0;

    SFSpecialEffectSingle3DAudio() {
        this.EffectClassType = 10;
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
        return 3;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createAudio();
        if (this.isRelationEffect()) {
            this.setupPositionalRelation(this.getTargetObjectGUID(), this.Audio3D.getGUID(), this.getMainEffectObjectType());
        }
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectSingle3DAudio sFSpecialEffectSingle3DAudio = (SFSpecialEffectSingle3DAudio)sFSpecialEffect;
        sFSpecialEffectSingle3DAudio.MaxDistance = this.MaxDistance;
        sFSpecialEffectSingle3DAudio.MinDistance = this.MinDistance;
        sFSpecialEffectSingle3DAudio.InsideConeAngle = this.InsideConeAngle;
        sFSpecialEffectSingle3DAudio.OutsideConeAngle = this.OutsideConeAngle;
        sFSpecialEffectSingle3DAudio.ConeOrientation = this.ConeOrientation;
        sFSpecialEffectSingle3DAudio.ConeOutsideVolume = this.ConeOutsideVolume;
        sFSpecialEffectSingle3DAudio.Looping = this.Looping;
        sFSpecialEffectSingle3DAudio.PlayingOnce = this.PlayingOnce;
        sFSpecialEffectSingle3DAudio.XMLFileName = this.XMLFileName;
        sFSpecialEffectSingle3DAudio.ouv = this.ouv;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.MaxDistance = 100.0f;
        this.MinDistance = 0.0f;
        this.InsideConeAngle = 360;
        this.OutsideConeAngle = 360;
        this.ConeOrientation = new SFVector3(0.0f, 1.0f, 0.0f);
        this.ConeOutsideVolume = 0L;
        this.Looping = true;
        this.PlayingOnce = false;
        this.XMLFileName = null;
        this.ouv = 0;
    }

    protected void createAudio() {
        this.Audio3D = (SFSpecialEffectAudio3DAtom)AtomFactory.createSpecialEffectAtom(4);
        this.Audio3D.setGUID(this.getMainAtomGuid());
        this.Audio3D.setActive(true);
        this.Audio3D.setConeOrientation(this.ConeOrientation);
        this.Audio3D.setConeOutsideVolume(this.ConeOutsideVolume);
        this.Audio3D.setInsideConeAngle(this.InsideConeAngle);
        this.Audio3D.setLooping(this.Looping);
        this.Audio3D.setPlaying(false);
        this.Audio3D.setMaxDistance(this.MaxDistance);
        this.Audio3D.setMinDistance(this.MinDistance);
        this.Audio3D.setMode(0);
        this.Audio3D.setOutsideConeAngle(this.OutsideConeAngle);
        this.Audio3D.setPlayingOnce(this.PlayingOnce);
        this.Audio3D.setVelocity(new SFVector3());
        this.Audio3D.setXMLFileName(this.XMLFileName);
        this.Audio3D.setRollOffType(this.ouv);
        if (this.getTargetPosition() != null) {
            this.Audio3D.setAudioPosition(this.getTargetPosition());
        } else {
            this.Audio3D.setAudioPosition(new SFVector3());
        }
        this.Audio3D.setDurationWaiter(this);
        this.MessageDelegator.aaa(this.Audio3D);
    }

    public void setEnabled(boolean bl) {
        if (this.Enabled == bl) {
            return;
        }
        this.Enabled = bl;
        if (!this.ServerObject && this.Enabled) {
            this.play();
        }
    }

    protected void removeAudio() {
        if (this.Audio3D == null) {
            return;
        }
        SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.Audio3D);
        this.Audio3D = null;
    }

    public void play() {
        if (this.Audio3D != null) {
            this.Audio3D.play();
        }
    }

    public SFVector3 getConeOrientation() {
        return this.ConeOrientation;
    }

    public void setConeOrientation(SFVector3 sFVector3) {
        this.ConeOrientation = sFVector3;
    }

    public long getConeOutsideVolume() {
        return this.ConeOutsideVolume;
    }

    public void setConeOutsideVolume(long l) {
        this.ConeOutsideVolume = l;
    }

    public int getInsideConeAngle() {
        return this.InsideConeAngle;
    }

    public void setInsideConeAngle(int n) {
        this.InsideConeAngle = n;
    }

    public boolean isLooping() {
        return this.Looping;
    }

    public void setLooping(boolean bl) {
        this.Looping = bl;
    }

    public float getMaxDistance() {
        return this.MaxDistance;
    }

    public void setMaxDistance(float f) {
        this.MaxDistance = f;
    }

    public float getMinDistance() {
        return this.MinDistance;
    }

    public void setMinDistance(float f) {
        this.MinDistance = f;
    }

    public int getOutsideConeAngle() {
        return this.OutsideConeAngle;
    }

    public void setOutsideConeAngle(int n) {
        this.OutsideConeAngle = n;
    }

    public boolean isPlayingOnce() {
        return this.PlayingOnce;
    }

    public void setPlayingOnce(boolean bl) {
        this.PlayingOnce = bl;
    }

    public String getXMLFileName() {
        return this.XMLFileName;
    }

    public void setXMLFileName(String string) {
        this.XMLFileName = string;
    }

    public int getRollOffType() {
        return this.ouv;
    }

    public void setRollOffType(int n) {
        this.ouv = n;
    }
}

