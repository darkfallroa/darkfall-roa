// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gmp
extends ajk
implements hbm {
    public int bu = -1;
    public int SpecialEffectType = 0;
    public SFGUID kl = null;
    public SFGUID TargetObjectGUID = null;
    public SFVector3 TargetPosition = null;
    public double StartTime = 0.0;
    public boolean hsU = true;
    public boolean hsV = false;
    public int hsW = 0;
    public SFGUID SourceObjectGUID = null;
    public SFVector3 SourcePosition = null;
    public jei SourceRotation = null;
    public double Duration = 0.0;
    public float Power = 0.0f;
    public float PowerRadius = 0.0f;
    public SFGUID IgnoreSubscriberGUID = null;

    gmp() {
        super(13057);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public int getSpecialEffectType() {
        return this.SpecialEffectType;
    }

    public void setSpecialEffectType(int n2) {
        this.SpecialEffectType = n2;
    }

    public SFGUID ayd() {
        return this.kl;
    }

    public void fL(SFGUID sFGUID) {
        this.kl = sFGUID;
    }

    public SFGUID getTargetObjectGUID() {
        return this.TargetObjectGUID;
    }

    public void setTargetObjectGUID(SFGUID sFGUID) {
        this.TargetObjectGUID = sFGUID;
    }

    public SFVector3 getTargetPosition() {
        return this.TargetPosition;
    }

    public void setTargetPosition(SFVector3 sFVector3) {
        this.TargetPosition = sFVector3;
    }

    public double getStartTime() {
        return this.StartTime;
    }

    public void setStartTime(double d2) {
        this.StartTime = d2;
    }

    public boolean bfO() {
        return this.hsU;
    }

    public void kt(boolean bl2) {
        this.hsU = bl2;
    }

    public boolean bfP() {
        return this.hsV;
    }

    public void ku(boolean bl2) {
        this.hsV = bl2;
    }

    public int bfQ() {
        return this.hsW;
    }

    public void wC(int n2) {
        this.hsW = n2;
    }

    public SFGUID getSourceObjectGUID() {
        return this.SourceObjectGUID;
    }

    public void setSourceObjectGUID(SFGUID sFGUID) {
        this.SourceObjectGUID = sFGUID;
    }

    public SFVector3 getSourcePosition() {
        return this.SourcePosition;
    }

    public void setSourcePosition(SFVector3 sFVector3) {
        this.SourcePosition = sFVector3;
    }

    public jei getSourceRotation() {
        return this.SourceRotation;
    }

    public void setSourceRotation(jei jei2) {
        this.SourceRotation = jei2;
    }

    public double getDuration() {
        return this.Duration;
    }

    public void setDuration(double d2) {
        this.Duration = d2;
    }

    public float getPower() {
        return this.Power;
    }

    public void setPower(float f2) {
        this.Power = f2;
    }

    public float getPowerRadius() {
        return this.PowerRadius;
    }

    public void setPowerRadius(float f2) {
        this.PowerRadius = f2;
    }

    public SFGUID bfR() {
        return this.IgnoreSubscriberGUID;
    }

    public void hX(SFGUID sFGUID) {
        this.IgnoreSubscriberGUID = sFGUID;
    }
}

