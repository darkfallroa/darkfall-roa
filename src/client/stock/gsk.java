// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gsk
extends gsf
implements ekp {
    public int nhn = -1;
    public int SpecialEffectType = 0;
    public SFGUID hjp = null;
    public SFGUID TargetObjectGUID = null;
    public SFVector3 TargetPosition = null;
    public int TargetResourceType = -1;
    public boolean CauseObjectLawful = false;
    public boolean CauseObjectAlignmentSuspicious = false;
    public int targetObjectPvpFlag = 0;
    public int CauseObjectRaceAlliance = SFRaceAlliance.UNKNOWN.ordinal();
    public azk CauseObjectDuelData = null;
    public double StartTime = 0.0;
    public boolean ajti = true;
    public boolean ajtj = false;
    public int ajtk = 0;
    public SFGUID SourceObjectGUID = null;
    public SFVector3 SourcePosition = null;
    public nir SourceRotation = null;
    public double Duration = 0.0;
    public float Power = 0.0f;
    public float PowerRadius = 0.0f;
    public SFGUID IgnoreSubscriberGUID = null;
    public int InstrumentId = 0;
    public int NoteIndex = 0;

    gsk() {
        super(13057);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public int getSpecialEffectType() {
        return this.SpecialEffectType;
    }

    public void setSpecialEffectType(int n) {
        this.SpecialEffectType = n;
    }

    public SFGUID ciw() {
        return this.hjp;
    }

    public void aix(SFGUID sFGUID) {
        this.hjp = sFGUID;
    }

    public SFGUID getTargetObjectGUID() {
        return this.TargetObjectGUID;
    }

    public void setTargetObjectGUID(SFGUID sFGUID) {
        this.TargetObjectGUID = sFGUID;
    }

    public SFVector3 fuw() {
        return this.TargetPosition;
    }

    public void adm(SFVector3 sFVector3) {
        this.TargetPosition = sFVector3;
    }

    public double getStartTime() {
        return this.StartTime;
    }

    public void setStartTime(double d) {
        this.StartTime = d;
    }

    public boolean lng() {
        return this.ajti;
    }

    public void ays(boolean bl) {
        this.ajti = bl;
    }

    public boolean lnh() {
        return this.ajtj;
    }

    public void ayt(boolean bl) {
        this.ajtj = bl;
    }

    public int lni() {
        return this.ajtk;
    }

    public void ctm(int n) {
        this.ajtk = n;
    }

    public SFGUID getSourceObjectGUID() {
        return this.SourceObjectGUID;
    }

    public void setSourceObjectGUID(SFGUID sFGUID) {
        this.SourceObjectGUID = sFGUID;
    }

    public SFVector3 fuv() {
        return this.SourcePosition;
    }

    public void adl(SFVector3 sFVector3) {
        this.SourcePosition = sFVector3;
    }

    public nir getSourceRotation() {
        return this.SourceRotation;
    }

    public void setSourceRotation(nir nir2) {
        this.SourceRotation = nir2;
    }

    public double getDuration() {
        return this.Duration;
    }

    public void setDuration(double d) {
        this.Duration = d;
    }

    public float ghz() {
        return this.Power;
    }

    public void abu(float f) {
        this.Power = f;
    }

    public float getPowerRadius() {
        return this.PowerRadius;
    }

    public void setPowerRadius(float f) {
        this.PowerRadius = f;
    }

    public SFGUID lnj() {
        return this.IgnoreSubscriberGUID;
    }

    public void bis(SFGUID sFGUID) {
        this.IgnoreSubscriberGUID = sFGUID;
    }

    public static gsk aaa(ndj ndj2, SFGUID sFGUID, int n, SFGUID sFGUID2, SFVector3 sFVector3) {
        gsk gsk2 = (gsk)ndj2.atl(13057);
        gsk2.bfa(sFGUID);
        gsk2.setSpecialEffectType(n);
        gsk2.setTargetObjectGUID(sFGUID2);
        gsk2.adm(sFVector3);
        return gsk2;
    }
}

