// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.List;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio3DAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFVector3;

public class SFSpecialEffectRandom3DAudio
extends SFSpecialEffect {
    private List AudioList = kvs.cgL();
    private float MaxDistance = 0.0f;
    private float MinDistance = 0.0f;
    private int InsideConeAngle = 360;
    private int OutsideConeAngle = 360;
    private SFVector3 ConeOrientation = new SFVector3(0.0f, 1.0f, 0.0f);
    private long ConeOutsideVolume = 0L;
    private String XMLFileName1 = null;
    private String XMLFileName2 = null;
    private String XMLFileName3 = null;
    private String XMLFileName4 = null;
    private String XMLFileName5 = null;
    private String XMLFileName6 = null;
    private String XMLFileName7 = null;
    private String XMLFileName8 = null;
    private float MinTimeDelay = 0.0f;
    private float MaxTimeDelay = 0.0f;
    private double NextTimeToPlay = 0.0;

    SFSpecialEffectRandom3DAudio() {
        this.EffectClassType = 32;
        this.AudioDuration = Float.valueOf(-1.0f);
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        if (this.AudioList == null) {
            return;
        }
        for (SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom : this.AudioList) {
            this.removeAudio(sFSpecialEffectAudio3DAtom);
        }
        this.AudioList = null;
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.checkAudio();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 3;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        if (this.XMLFileName1 != null && this.XMLFileName1 != "") {
            this.AudioList.add(this.createAudio(this.XMLFileName1));
        }
        if (this.XMLFileName2 != null && this.XMLFileName2 != "") {
            this.AudioList.add(this.createAudio(this.XMLFileName2));
        }
        if (this.XMLFileName3 != null && this.XMLFileName3 != "") {
            this.AudioList.add(this.createAudio(this.XMLFileName3));
        }
        if (this.XMLFileName4 != null && this.XMLFileName4 != "") {
            this.AudioList.add(this.createAudio(this.XMLFileName4));
        }
        if (this.XMLFileName5 != null && this.XMLFileName5 != "") {
            this.AudioList.add(this.createAudio(this.XMLFileName5));
        }
        if (this.XMLFileName6 != null && this.XMLFileName6 != "") {
            this.AudioList.add(this.createAudio(this.XMLFileName6));
        }
        if (this.XMLFileName7 != null && this.XMLFileName7 != "") {
            this.AudioList.add(this.createAudio(this.XMLFileName7));
        }
        if (this.XMLFileName8 != null && this.XMLFileName8 != "") {
            this.AudioList.add(this.createAudio(this.XMLFileName8));
        }
        if (this.isRelationEffect()) {
            for (SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom : this.AudioList) {
                this.setupPositionalRelation(this.getTargetObjectGUID(), sFSpecialEffectAudio3DAtom.getGUID(), this.getMainEffectObjectType());
            }
        }
        this.NextTimeToPlay = this.CurrentTime.TotalTime + ((double)this.MinTimeDelay + Math.random() * (double)(this.MaxTimeDelay - this.MinTimeDelay));
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectRandom3DAudio sFSpecialEffectRandom3DAudio = (SFSpecialEffectRandom3DAudio)sFSpecialEffect;
        sFSpecialEffectRandom3DAudio.MaxDistance = this.MaxDistance;
        sFSpecialEffectRandom3DAudio.MinDistance = this.MinDistance;
        sFSpecialEffectRandom3DAudio.InsideConeAngle = this.InsideConeAngle;
        sFSpecialEffectRandom3DAudio.OutsideConeAngle = this.OutsideConeAngle;
        sFSpecialEffectRandom3DAudio.ConeOrientation = this.ConeOrientation;
        sFSpecialEffectRandom3DAudio.ConeOutsideVolume = this.ConeOutsideVolume;
        sFSpecialEffectRandom3DAudio.XMLFileName1 = this.XMLFileName1;
        sFSpecialEffectRandom3DAudio.XMLFileName2 = this.XMLFileName2;
        sFSpecialEffectRandom3DAudio.XMLFileName3 = this.XMLFileName3;
        sFSpecialEffectRandom3DAudio.XMLFileName4 = this.XMLFileName4;
        sFSpecialEffectRandom3DAudio.XMLFileName5 = this.XMLFileName5;
        sFSpecialEffectRandom3DAudio.XMLFileName6 = this.XMLFileName6;
        sFSpecialEffectRandom3DAudio.XMLFileName7 = this.XMLFileName7;
        sFSpecialEffectRandom3DAudio.XMLFileName8 = this.XMLFileName8;
        sFSpecialEffectRandom3DAudio.MinTimeDelay = this.MinTimeDelay;
        sFSpecialEffectRandom3DAudio.MaxTimeDelay = this.MaxTimeDelay;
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
        this.XMLFileName5 = "";
        this.XMLFileName6 = "";
        this.XMLFileName7 = "";
        this.XMLFileName8 = "";
        this.MinTimeDelay = 1.0f;
        this.MaxTimeDelay = 10.0f;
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

    private void checkAudio() {
        if (this.NextTimeToPlay > this.CurrentTime.TotalTime) {
            return;
        }
        if (this.AudioList.isEmpty()) {
            return;
        }
        this.NextTimeToPlay = this.CurrentTime.TotalTime + ((double)this.MinTimeDelay + Math.random() * (double)(this.MaxTimeDelay - this.MinTimeDelay));
        int n2 = (int)(Math.random() * (double)this.AudioList.size());
        if (n2 == this.AudioList.size()) {
            --n2;
        }
        SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)this.AudioList.get(n2);
        sFSpecialEffectAudio3DAtom.play();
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

    public float getMaxTimeDelay() {
        return this.MaxTimeDelay;
    }

    public void setMaxTimeDelay(float f2) {
        this.MaxTimeDelay = f2;
    }

    public float getMinDistance() {
        return this.MinDistance;
    }

    public void setMinDistance(float f2) {
        this.MinDistance = f2;
    }

    public float getMinTimeDelay() {
        return this.MinTimeDelay;
    }

    public void setMinTimeDelay(float f2) {
        this.MinTimeDelay = f2;
    }

    public int getOutsideConeAngle() {
        return this.OutsideConeAngle;
    }

    public void setOutsideConeAngle(int n2) {
        this.OutsideConeAngle = n2;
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

    public String getXMLFileName5() {
        return this.XMLFileName5;
    }

    public void setXMLFileName5(String string) {
        this.XMLFileName5 = string;
    }

    public String getXMLFileName6() {
        return this.XMLFileName6;
    }

    public void setXMLFileName6(String string) {
        this.XMLFileName6 = string;
    }

    public String getXMLFileName7() {
        return this.XMLFileName7;
    }

    public void setXMLFileName7(String string) {
        this.XMLFileName7 = string;
    }

    public String getXMLFileName8() {
        return this.XMLFileName8;
    }

    public void setXMLFileName8(String string) {
        this.XMLFileName8 = string;
    }
}

