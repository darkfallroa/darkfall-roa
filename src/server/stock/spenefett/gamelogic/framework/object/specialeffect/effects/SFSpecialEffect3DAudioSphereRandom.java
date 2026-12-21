// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio3DAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFVector3;

public class SFSpecialEffect3DAudioSphereRandom
extends SFSpecialEffect {
    private float MoveAngle = 1.5707964f;
    private SFVector3 Radius = null;
    private float Speed = 0.07957747f;
    private SFVector3 TargetOffset = null;
    private float MaxDistance = 20.0f;
    private float MinDistance = 1.0f;
    private int InsideConeAngle = 360;
    private int OutsideConeAngle = 360;
    private SFVector3 ConeOrientation = null;
    private long ConeOutsideVolume = 0L;
    private boolean Looping = true;
    private boolean PlayingOnce = false;
    private String XMLFileName = null;
    private SFSpecialEffectAudio3DAtom Audio3D = null;
    private zl Trajectory = null;
    private kli TheRelation = null;

    SFSpecialEffect3DAudioSphereRandom() {
        this.EffectClassType = 71;
        this.AudioDuration = Float.valueOf(-1.0f);
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeObject();
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.setupTrajectory();
        this.createObject();
        if (this.isRelationEffect()) {
            this.TheRelation = this.setupPositionalRelation(this.getTargetObjectGUID(), this.Audio3D.getGUID(), this.getMainEffectObjectType());
        }
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.updateObject();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 3;
    }

    protected void removeObject() {
        if (this.Audio3D != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.Audio3D);
            this.Audio3D = null;
        }
        this.Trajectory = null;
    }

    private void setupTrajectory() {
        this.Trajectory = new zl();
        this.Trajectory.setRadius(this.Radius);
        this.Trajectory.setMoveAngle(this.MoveAngle);
        this.Trajectory.setSpeed(this.Speed);
    }

    protected void createObject() {
        this.Audio3D = (SFSpecialEffectAudio3DAtom)AtomFactory.createSpecialEffectAtom(4);
        this.Audio3D.setGUID(this.getMainAtomGuid());
        this.Audio3D.setActive(true);
        this.Audio3D.setConeOrientation(this.ConeOrientation);
        this.Audio3D.setConeOutsideVolume(this.ConeOutsideVolume);
        this.Audio3D.setInsideConeAngle(this.InsideConeAngle);
        this.Audio3D.setLooping(this.Looping);
        this.Audio3D.setPlaying(true);
        this.Audio3D.setMaxDistance(this.MaxDistance);
        this.Audio3D.setMinDistance(this.MinDistance);
        this.Audio3D.setMode(0);
        this.Audio3D.setOutsideConeAngle(this.OutsideConeAngle);
        this.Audio3D.setPlayingOnce(this.PlayingOnce);
        this.Audio3D.setVelocity(new SFVector3());
        this.Audio3D.setXMLFileName(this.XMLFileName);
        SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
        sFVector3.add(this.TargetOffset);
        this.Audio3D.setAudioPosition(sFVector3);
        this.Audio3D.setDurationWaiter(this);
        this.MessageDelegator.a(this.Audio3D);
    }

    protected void updateObject() {
        SFVector3 sFVector3 = this.Trajectory.u(this.CurrentTime.TotalTime);
        sFVector3.add(this.TargetOffset);
        if (this.TheRelation != null) {
            this.TheRelation.setDeltaPos(sFVector3);
        } else {
            sFVector3.add(this.getTargetPosition());
            this.Audio3D.setAudioPosition(sFVector3);
        }
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.MoveAngle = 1.5707964f;
        this.Speed = 0.07957747f;
        this.Radius = new SFVector3(1.0f, 1.0f, 1.0f);
        this.TargetOffset = new SFVector3(0.0f, 0.0f, 0.0f);
        this.MaxDistance = 20.0f;
        this.MinDistance = 1.0f;
        this.InsideConeAngle = 360;
        this.OutsideConeAngle = 360;
        this.ConeOrientation = new SFVector3(0.0f, 1.0f, 0.0f);
        this.ConeOutsideVolume = 0L;
        this.Looping = true;
        this.PlayingOnce = false;
        this.XMLFileName = "";
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffect3DAudioSphereRandom sFSpecialEffect3DAudioSphereRandom = (SFSpecialEffect3DAudioSphereRandom)sFSpecialEffect;
        sFSpecialEffect3DAudioSphereRandom.MoveAngle = this.MoveAngle;
        sFSpecialEffect3DAudioSphereRandom.Speed = this.Speed;
        sFSpecialEffect3DAudioSphereRandom.Radius = this.Radius;
        sFSpecialEffect3DAudioSphereRandom.TargetOffset = this.TargetOffset;
        sFSpecialEffect3DAudioSphereRandom.MaxDistance = this.MaxDistance;
        sFSpecialEffect3DAudioSphereRandom.MinDistance = this.MinDistance;
        sFSpecialEffect3DAudioSphereRandom.InsideConeAngle = this.InsideConeAngle;
        sFSpecialEffect3DAudioSphereRandom.OutsideConeAngle = this.OutsideConeAngle;
        sFSpecialEffect3DAudioSphereRandom.ConeOrientation = this.ConeOrientation;
        sFSpecialEffect3DAudioSphereRandom.ConeOutsideVolume = this.ConeOutsideVolume;
        sFSpecialEffect3DAudioSphereRandom.Looping = this.Looping;
        sFSpecialEffect3DAudioSphereRandom.PlayingOnce = this.PlayingOnce;
        sFSpecialEffect3DAudioSphereRandom.XMLFileName = this.XMLFileName;
    }

    public float getMoveAngle() {
        return this.MoveAngle;
    }

    public void setMoveAngle(float f2) {
        this.MoveAngle = f2;
    }

    public SFVector3 getRadius() {
        return this.Radius;
    }

    public void setRadius(SFVector3 sFVector3) {
        this.Radius = sFVector3;
    }

    public float getSpeed() {
        return this.Speed;
    }

    public void setSpeed(float f2) {
        this.Speed = f2;
    }

    public SFVector3 getTargetOffset() {
        return this.TargetOffset;
    }

    public void setTargetOffset(SFVector3 sFVector3) {
        this.TargetOffset = sFVector3;
    }

    public float getMaxDistance() {
        return this.MaxDistance;
    }

    public void setMaxDistance(float f2) {
        this.MaxDistance = f2;
    }

    public float getMinDistance() {
        return this.MinDistance;
    }

    public void setMinDistance(float f2) {
        this.MinDistance = f2;
    }

    public int getInsideConeAngle() {
        return this.InsideConeAngle;
    }

    public void setInsideConeAngle(int n2) {
        this.InsideConeAngle = n2;
    }

    public int getOutsideConeAngle() {
        return this.OutsideConeAngle;
    }

    public void setOutsideConeAngle(int n2) {
        this.OutsideConeAngle = n2;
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

    public void setConeOutsideVolume(long l2) {
        this.ConeOutsideVolume = l2;
    }

    public boolean isLooping() {
        return this.Looping;
    }

    public void setLooping(boolean bl2) {
        this.Looping = bl2;
    }

    public boolean isPlayingOnce() {
        return this.PlayingOnce;
    }

    public void setPlayingOnce(boolean bl2) {
        this.PlayingOnce = bl2;
    }

    public String getXMLFileName() {
        return this.XMLFileName;
    }

    public void setXMLFileName(String string) {
        this.XMLFileName = string;
    }
}

