// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.List;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio3DAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFSpecialEffectAnimationAudio_todel
extends SFSpecialEffect {
    private List AudioList = kvs.cgL();
    private float MaxDistance = 0.0f;
    private float MinDistance = 0.0f;
    private int InsideConeAngle = 360;
    private int OutsideConeAngle = 360;
    private SFVector3 ConeOrientation = new SFVector3(0.0f, 1.0f, 0.0f);
    private long ConeOutsideVolume = 0L;
    private String SetName = null;
    private String XMLFileName1 = null;
    private String XMLFileName2 = null;
    private String XMLFileName3 = null;
    private String XMLFileName4 = null;
    private double Position1 = 0.0;
    private double Position2 = 0.0;
    private double Position3 = 0.0;
    private double Position4 = 0.0;
    private SFGUID AudioAnimationControllerGUID = null;

    SFSpecialEffectAnimationAudio_todel() {
        this.EffectClassType = 33;
        this.AudioDuration = Float.valueOf(-1.0f);
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        if (this.AudioAnimationControllerGUID != null) {
            btv btv2 = (btv)this.MessageDelegator.ef(1288);
            btv2.setActive(true);
            btv2.dK(this.getTargetObjectGUID());
            btv2.jk(2);
            btv2.gH(this.AudioAnimationControllerGUID);
            this.MessageDelegator.a(btv2);
        }
        for (SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom : this.AudioList) {
            this.removeAudio(sFSpecialEffectAudio3DAtom);
        }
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
        Object object3;
        Object object2;
        if (!this.isRelationEffect()) {
            return;
        }
        super.initializeSpecialEffect();
        List list = kvs.cgL();
        if (this.XMLFileName1 != null && this.XMLFileName1 != "") {
            object2 = this.createAudio(this.XMLFileName1);
            this.AudioList.add(object2);
            object3 = new fcg();
            ((fcg)object3).gH(((kof)object2).getGUID());
            ((fcg)object3).au(this.Position1);
            ((fcg)object3).setSetName(this.SetName);
            list.add(object3);
        }
        if (this.XMLFileName2 != null && this.XMLFileName2 != "") {
            object2 = this.createAudio(this.XMLFileName2);
            this.AudioList.add(object2);
            object3 = new fcg();
            ((fcg)object3).gH(((kof)object2).getGUID());
            ((fcg)object3).au(this.Position2);
            ((fcg)object3).setSetName(this.SetName);
            list.add(object3);
        }
        if (this.XMLFileName3 != null && this.XMLFileName3 != "") {
            object2 = this.createAudio(this.XMLFileName3);
            this.AudioList.add(object2);
            object3 = new fcg();
            ((fcg)object3).gH(((kof)object2).getGUID());
            ((fcg)object3).au(this.Position3);
            ((fcg)object3).setSetName(this.SetName);
            list.add(object3);
        }
        if (this.XMLFileName4 != null && this.XMLFileName4 != "") {
            object2 = this.createAudio(this.XMLFileName4);
            this.AudioList.add(object2);
            object3 = new fcg();
            ((fcg)object3).gH(((kof)object2).getGUID());
            ((fcg)object3).au(this.Position4);
            ((fcg)object3).setSetName(this.SetName);
            list.add(object3);
        }
        if (this.isRelationEffect()) {
            for (Object object3 : this.AudioList) {
                this.setupPositionalRelation(this.getTargetObjectGUID(), ((kof)object3).getGUID(), this.getMainEffectObjectType());
            }
        }
        object2 = (fcg[])list.toArray();
        object3 = (btv)this.MessageDelegator.ef(1288);
        ((btv)object3).setActive(true);
        ((btv)object3).dK(this.getTargetObjectGUID());
        ((btv)object3).a((fcg[])object2);
        ((btv)object3).jk(1);
        this.AudioAnimationControllerGUID = this.MessageDelegator.DT();
        ((hrv)object3).gH(this.AudioAnimationControllerGUID);
        this.MessageDelegator.a((jad)object3);
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectAnimationAudio_todel sFSpecialEffectAnimationAudio_todel = (SFSpecialEffectAnimationAudio_todel)sFSpecialEffect;
        sFSpecialEffectAnimationAudio_todel.MaxDistance = this.MaxDistance;
        sFSpecialEffectAnimationAudio_todel.MinDistance = this.MinDistance;
        sFSpecialEffectAnimationAudio_todel.InsideConeAngle = this.InsideConeAngle;
        sFSpecialEffectAnimationAudio_todel.OutsideConeAngle = this.OutsideConeAngle;
        sFSpecialEffectAnimationAudio_todel.ConeOrientation = this.ConeOrientation;
        sFSpecialEffectAnimationAudio_todel.ConeOutsideVolume = this.ConeOutsideVolume;
        sFSpecialEffectAnimationAudio_todel.XMLFileName1 = this.XMLFileName1;
        sFSpecialEffectAnimationAudio_todel.XMLFileName2 = this.XMLFileName2;
        sFSpecialEffectAnimationAudio_todel.XMLFileName3 = this.XMLFileName3;
        sFSpecialEffectAnimationAudio_todel.XMLFileName4 = this.XMLFileName4;
        sFSpecialEffectAnimationAudio_todel.Position1 = this.Position1;
        sFSpecialEffectAnimationAudio_todel.Position2 = this.Position2;
        sFSpecialEffectAnimationAudio_todel.Position3 = this.Position3;
        sFSpecialEffectAnimationAudio_todel.Position4 = this.Position4;
        sFSpecialEffectAnimationAudio_todel.SetName = this.SetName;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.MaxDistance = 20.0f;
        this.MinDistance = 5.0f;
        this.InsideConeAngle = 360;
        this.OutsideConeAngle = 360;
        this.ConeOrientation = new SFVector3(0.0f, 1.0f, 0.0f);
        this.ConeOutsideVolume = 0L;
        this.XMLFileName1 = "";
        this.XMLFileName2 = "";
        this.XMLFileName3 = "";
        this.XMLFileName4 = "";
        this.Position1 = 0.0;
        this.Position2 = 0.0;
        this.Position3 = 0.0;
        this.Position4 = 0.0;
        this.SetName = "";
    }

    protected SFSpecialEffectAudio3DAtom createAudio(String string) {
        SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)AtomFactory.createSpecialEffectAtom(4);
        sFSpecialEffectAudio3DAtom.setGUID(this.getNewEffectGuid());
        sFSpecialEffectAudio3DAtom.setActive(true);
        sFSpecialEffectAudio3DAtom.setConeOrientation(this.ConeOrientation);
        sFSpecialEffectAudio3DAtom.setConeOutsideVolume(this.ConeOutsideVolume);
        sFSpecialEffectAudio3DAtom.setInsideConeAngle(this.InsideConeAngle);
        sFSpecialEffectAudio3DAtom.setLooping(false);
        sFSpecialEffectAudio3DAtom.setPlaying(false);
        sFSpecialEffectAudio3DAtom.setMaxDistance(this.MaxDistance);
        sFSpecialEffectAudio3DAtom.setMinDistance(this.MinDistance);
        sFSpecialEffectAudio3DAtom.setMode(0);
        sFSpecialEffectAudio3DAtom.setOutsideConeAngle(this.OutsideConeAngle);
        sFSpecialEffectAudio3DAtom.setPlayingOnce(false);
        sFSpecialEffectAudio3DAtom.setVelocity(new SFVector3());
        sFSpecialEffectAudio3DAtom.setXMLFileName(string);
        if (this.getTargetPosition() != null) {
            sFSpecialEffectAudio3DAtom.setAudioPosition(this.getTargetPosition());
        } else {
            sFSpecialEffectAudio3DAtom.setAudioPosition(new SFVector3());
        }
        sFSpecialEffectAudio3DAtom.setDurationWaiter(this);
        this.MessageDelegator.a(sFSpecialEffectAudio3DAtom);
        return sFSpecialEffectAudio3DAtom;
    }

    protected void removeAudio(SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom) {
        if (sFSpecialEffectAudio3DAtom == null) {
            return;
        }
        SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectAudio3DAtom);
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

    public int getInsideConeAngle() {
        return this.InsideConeAngle;
    }

    public void setInsideConeAngle(int n2) {
        this.InsideConeAngle = n2;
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

    public int getOutsideConeAngle() {
        return this.OutsideConeAngle;
    }

    public void setOutsideConeAngle(int n2) {
        this.OutsideConeAngle = n2;
    }

    public double getPosition1() {
        return this.Position1;
    }

    public void setPosition1(double d2) {
        this.Position1 = d2;
    }

    public double getPosition2() {
        return this.Position2;
    }

    public void setPosition2(double d2) {
        this.Position2 = d2;
    }

    public double getPosition3() {
        return this.Position3;
    }

    public void setPosition3(double d2) {
        this.Position3 = d2;
    }

    public double getPosition4() {
        return this.Position4;
    }

    public void setPosition4(double d2) {
        this.Position4 = d2;
    }

    public String getSetName() {
        return this.SetName;
    }

    public void setSetName(String string) {
        this.SetName = string;
    }

    public String getXMLFileName1() {
        return this.XMLFileName1;
    }

    public void setXMLFileName1(String string) {
        this.XMLFileName1 = string;
    }

    public String getXMLFileName2() {
        return this.XMLFileName2;
    }

    public void setXMLFileName2(String string) {
        this.XMLFileName2 = string;
    }

    public String getXMLFileName3() {
        return this.XMLFileName3;
    }

    public void setXMLFileName3(String string) {
        this.XMLFileName3 = string;
    }

    public String getXMLFileName4() {
        return this.XMLFileName4;
    }

    public void setXMLFileName4(String string) {
        this.XMLFileName4 = string;
    }
}

