// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mpf
extends mpt {
    public static final int bmsi = 1;
    public static final int bmsj = 2;
    public static final int bmsk = 1;
    public static final int bmsl = 2;
    public static final int bmsm = 4;
    private int bmsn;
    private int bmso;
    private boolean bmry;
    private boolean bmsp;
    private boolean aits;
    private boolean EnableModifyFrequency;
    private boolean EnableModifyPan;
    private boolean EnableModifyVolume;
    private float MaxDistance;
    private float MinDistance;
    private SFVector3 Position;
    private int InsideConeAngle;
    private int OutsideConeAngle;
    private SFVector3 ConeOrientation;
    private long ConeOutsideVolume;
    private SFVector3 cyx;
    private int afnb;
    private int ouv = 0;

    public mpf() {
        this.bmvd = 14;
    }

    public int rmt() {
        return this.bmsn;
    }

    public void dud(int n) {
        this.bmsn = n;
    }

    public int rmu() {
        return this.bmso;
    }

    public void due(int n) {
        this.bmso = n;
    }

    public boolean rmm() {
        return this.bmry;
    }

    public void bnr(boolean bl) {
        this.bmry = bl;
    }

    public boolean rmv() {
        return this.bmsp;
    }

    public void bns(boolean bl) {
        this.bmsp = bl;
    }

    public boolean lhl() {
        return this.aits;
    }

    public void axr(boolean bl) {
        this.aits = bl;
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

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public int getInsideConeAngle() {
        return this.InsideConeAngle;
    }

    public void setInsideConeAngle(int n) {
        this.InsideConeAngle = n;
    }

    public int getOutsideConeAngle() {
        return this.OutsideConeAngle;
    }

    public void setOutsideConeAngle(int n) {
        this.OutsideConeAngle = n;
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

    public SFVector3 getVelocity() {
        return this.cyx;
    }

    public void setVelocity(SFVector3 sFVector3) {
        this.cyx = sFVector3;
    }

    public int getMode() {
        return this.afnb;
    }

    public void setMode(int n) {
        this.afnb = n;
    }

    public int getRollOffType() {
        return this.ouv;
    }

    public void setRollOffType(int n) {
        this.ouv = n;
    }
}

