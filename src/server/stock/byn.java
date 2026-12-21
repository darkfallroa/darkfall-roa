// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class byn
extends aci {
    public static final int ajh = 1;
    public static final int aji = 2;
    public static final int ajj = 1;
    public static final int dpt = 2;
    public static final int dpu = 4;
    private int dpv;
    private int dpw;
    private boolean ajt;
    private boolean dpx;
    private boolean amM;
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
    private SFVector3 Vt;
    private int ND;
    private int ctA = 0;

    public byn() {
        this.flA = 14;
    }

    public int Zy() {
        return this.dpv;
    }

    public void kx(int n2) {
        this.dpv = n2;
    }

    public int Zz() {
        return this.dpw;
    }

    public void ky(int n2) {
        this.dpw = n2;
    }

    public boolean tP() {
        return this.ajt;
    }

    public void aH(boolean bl2) {
        this.ajt = bl2;
    }

    public boolean ZA() {
        return this.dpx;
    }

    public void dU(boolean bl2) {
        this.dpx = bl2;
    }

    public boolean uo() {
        return this.amM;
    }

    public void aJ(boolean bl2) {
        this.amM = bl2;
    }

    public boolean isEnableModifyFrequency() {
        return this.EnableModifyFrequency;
    }

    public void setEnableModifyFrequency(boolean bl2) {
        this.EnableModifyFrequency = bl2;
    }

    public boolean isEnableModifyPan() {
        return this.EnableModifyPan;
    }

    public void setEnableModifyPan(boolean bl2) {
        this.EnableModifyPan = bl2;
    }

    public boolean isEnableModifyVolume() {
        return this.EnableModifyVolume;
    }

    public void setEnableModifyVolume(boolean bl2) {
        this.EnableModifyVolume = bl2;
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

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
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

    public SFVector3 getVelocity() {
        return this.Vt;
    }

    public void setVelocity(SFVector3 sFVector3) {
        this.Vt = sFVector3;
    }

    public int getMode() {
        return this.ND;
    }

    public void setMode(int n2) {
        this.ND = n2;
    }

    public int getRollOffType() {
        return this.ctA;
    }

    public void setRollOffType(int n2) {
        this.ctA = n2;
    }
}

