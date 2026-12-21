// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mgn
extends mgr {
    public static final int bkiy = 1;
    public static final int bkiz = 2;
    public static final int bkja = 4;
    public static final int bkjb = 8;
    public static final int bkjc = 16;
    public static final int bkjd = 32;
    public static final int bkje = 64;
    public static final int bkjf = 128;
    public static final int bkjg = 256;
    private int bkjh = 0;
    private float MaxDistance = 0.0f;
    private float MinDistance = 0.0f;
    private SFVector3 Position = null;
    private int InsideConeAngle = 0;
    private int OutsideConeAngle = 0;
    private SFVector3 ConeOrientation = null;
    private long ConeOutsideVolume = 0L;
    private SFVector3 cyx = null;
    private long bkji = 0L;
    private int ouv = 0;

    mgn() {
        this.clt(1283);
    }

    public int rbc() {
        return this.bkjh;
    }

    public void dos(int n) {
        this.bkjh = n;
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

    public long rbd() {
        return this.bkji;
    }

    public void acb(long l) {
        this.bkji = l;
    }

    public int getRollOffType() {
        return this.ouv;
    }

    public void setRollOffType(int n) {
        this.ouv = n;
    }
}

