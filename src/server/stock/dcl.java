// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class dcl
extends hrv {
    public static final int eoh = 1;
    public static final int eoi = 2;
    public static final int ModifyPosition = 4;
    public static final int eoj = 8;
    public static final int eok = 16;
    public static final int eol = 32;
    public static final int eom = 64;
    public static final int eon = 128;
    public static final int eoo = 256;
    private int eop = 0;
    private float MaxDistance = 0.0f;
    private float MinDistance = 0.0f;
    private SFVector3 Position = null;
    private int InsideConeAngle = 0;
    private int OutsideConeAngle = 0;
    private SFVector3 ConeOrientation = null;
    private long ConeOutsideVolume = 0L;
    private SFVector3 Vt = null;
    private long eoq = 0L;
    private int ctA = 0;

    dcl() {
        this.cd(1283);
    }

    public int aox() {
        return this.eop;
    }

    public void nz(int n2) {
        this.eop = n2;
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

    public long aoy() {
        return this.eoq;
    }

    public void l(long l2) {
        this.eoq = l2;
    }

    public int getRollOffType() {
        return this.ctA;
    }

    public void setRollOffType(int n2) {
        this.ctA = n2;
    }
}

