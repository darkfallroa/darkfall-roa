// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.ArrayList;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio3DAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFVector3;

public class SFSpecialEffectRandomSingleChance3DAudio
extends SFSpecialEffect {
    SFSpecialEffectAudio3DAtom Audio3D = null;
    private float MaxDistance = 0.0f;
    private float MinDistance = 0.0f;
    private int InsideConeAngle = 360;
    private int OutsideConeAngle = 360;
    private SFVector3 ConeOrientation = null;
    private long ConeOutsideVolume = 0L;
    private boolean Looping = false;
    private boolean PlayingOnce = false;
    private float ChanceOfPlaying = 0.25f;
    private String XMLFileName1 = null;
    private String XMLFileName2 = null;
    private String XMLFileName3 = null;
    private String XMLFileName4 = null;
    private String XMLFileName5 = null;
    private String XMLFileName6 = null;
    private String XMLFileName7 = null;
    private String XMLFileName8 = null;

    SFSpecialEffectRandomSingleChance3DAudio() {
        this.EffectClassType = 65;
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
        if (Math.random() > (double)this.ChanceOfPlaying) {
            return;
        }
        if (!this.createAudio()) {
            return;
        }
        if (this.isRelationEffect()) {
            this.setupPositionalRelation(this.getTargetObjectGUID(), this.Audio3D.getGUID(), this.getMainEffectObjectType());
        }
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectRandomSingleChance3DAudio sFSpecialEffectRandomSingleChance3DAudio = (SFSpecialEffectRandomSingleChance3DAudio)sFSpecialEffect;
        sFSpecialEffectRandomSingleChance3DAudio.MaxDistance = this.MaxDistance;
        sFSpecialEffectRandomSingleChance3DAudio.MinDistance = this.MinDistance;
        sFSpecialEffectRandomSingleChance3DAudio.InsideConeAngle = this.InsideConeAngle;
        sFSpecialEffectRandomSingleChance3DAudio.OutsideConeAngle = this.OutsideConeAngle;
        sFSpecialEffectRandomSingleChance3DAudio.ConeOrientation = this.ConeOrientation;
        sFSpecialEffectRandomSingleChance3DAudio.ConeOutsideVolume = this.ConeOutsideVolume;
        sFSpecialEffectRandomSingleChance3DAudio.Looping = this.Looping;
        sFSpecialEffectRandomSingleChance3DAudio.PlayingOnce = this.PlayingOnce;
        sFSpecialEffectRandomSingleChance3DAudio.ChanceOfPlaying = this.ChanceOfPlaying;
        sFSpecialEffectRandomSingleChance3DAudio.XMLFileName1 = this.XMLFileName1;
        sFSpecialEffectRandomSingleChance3DAudio.XMLFileName2 = this.XMLFileName2;
        sFSpecialEffectRandomSingleChance3DAudio.XMLFileName3 = this.XMLFileName3;
        sFSpecialEffectRandomSingleChance3DAudio.XMLFileName4 = this.XMLFileName4;
        sFSpecialEffectRandomSingleChance3DAudio.XMLFileName5 = this.XMLFileName5;
        sFSpecialEffectRandomSingleChance3DAudio.XMLFileName6 = this.XMLFileName6;
        sFSpecialEffectRandomSingleChance3DAudio.XMLFileName7 = this.XMLFileName7;
        sFSpecialEffectRandomSingleChance3DAudio.XMLFileName8 = this.XMLFileName8;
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
        this.XMLFileName1 = "";
        this.XMLFileName2 = "";
        this.XMLFileName3 = "";
        this.XMLFileName4 = "";
        this.XMLFileName5 = "";
        this.XMLFileName6 = "";
        this.XMLFileName7 = "";
        this.XMLFileName8 = "";
        this.ChanceOfPlaying = 0.25f;
    }

    private String getAudio() {
        ArrayList arrayList = kvs.cgy();
        if (this.XMLFileName1 != null && !this.XMLFileName1.equalsIgnoreCase("")) {
            arrayList.add(this.XMLFileName1);
        }
        if (this.XMLFileName2 != null && !this.XMLFileName2.equalsIgnoreCase("")) {
            arrayList.add(this.XMLFileName2);
        }
        if (this.XMLFileName3 != null && !this.XMLFileName3.equalsIgnoreCase("")) {
            arrayList.add(this.XMLFileName3);
        }
        if (this.XMLFileName4 != null && !this.XMLFileName4.equalsIgnoreCase("")) {
            arrayList.add(this.XMLFileName4);
        }
        if (this.XMLFileName5 != null && !this.XMLFileName5.equalsIgnoreCase("")) {
            arrayList.add(this.XMLFileName5);
        }
        if (this.XMLFileName6 != null && !this.XMLFileName6.equalsIgnoreCase("")) {
            arrayList.add(this.XMLFileName6);
        }
        if (this.XMLFileName7 != null && !this.XMLFileName7.equalsIgnoreCase("")) {
            arrayList.add(this.XMLFileName7);
        }
        if (this.XMLFileName8 != null && !this.XMLFileName8.equalsIgnoreCase("")) {
            arrayList.add(this.XMLFileName8);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        int n2 = (int)((double)arrayList.size() * Math.random());
        if (n2 >= arrayList.size()) {
            n2 = arrayList.size() - 1;
        }
        return (String)arrayList.get(n2);
    }

    protected boolean createAudio() {
        String string = this.getAudio();
        if (string == null) {
            return false;
        }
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
        this.Audio3D.setXMLFileName(string);
        if (this.getTargetPosition() != null) {
            this.Audio3D.setAudioPosition(this.getTargetPosition());
        } else {
            this.Audio3D.setAudioPosition(new SFVector3());
        }
        this.Audio3D.setDurationWaiter(this);
        this.MessageDelegator.a(this.Audio3D);
        return true;
    }

    public void setEnabled(boolean bl2) {
        if (this.Enabled == bl2) {
            return;
        }
        this.Enabled = bl2;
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

    public void setConeOutsideVolume(long l2) {
        this.ConeOutsideVolume = l2;
    }

    public int getInsideConeAngle() {
        return this.InsideConeAngle;
    }

    public void setInsideConeAngle(int n2) {
        this.InsideConeAngle = n2;
    }

    public boolean isLooping() {
        return this.Looping;
    }

    public void setLooping(boolean bl2) {
        this.Looping = bl2;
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

    public boolean isPlayingOnce() {
        return this.PlayingOnce;
    }

    public void setPlayingOnce(boolean bl2) {
        this.PlayingOnce = bl2;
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

    public float getChanceOfPlaying() {
        return this.ChanceOfPlaying;
    }

    public void setChanceOfPlaying(float f2) {
        this.ChanceOfPlaying = f2;
    }
}

