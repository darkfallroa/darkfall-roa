// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class ixq
extends hrv {
    public static final int jlz = 1;
    public static final int jlA = 2;
    public static final int jlB = 4;
    public static final int ModifyRotation = 8;
    public static final int ModifyPosition = 16;
    public static final int eom = 32;
    public static final int jlC = 64;
    public static final int jlD = 128;
    public static final int jlE = 256;
    public static final int jlF = 512;
    public static final int jlG = 1024;
    private int jlH = 0;
    private boolean Active = false;
    private float fTi = 0.0f;
    private float fTj = 0.0f;
    private float fTk = 0.0f;
    private SFVector3 Rotation = null;
    private SFVector3 Position = null;
    private SFVector3 Vt = null;
    private float fTp = 1.0f;
    private float fTo = 200.0f;
    private int fTn = 128;
    private float jlI = 1.0f;

    ixq() {
        this.cd(1284);
    }

    public int bLw() {
        return this.jlH;
    }

    public void Eq(int n2) {
        this.jlH = n2;
    }

    public boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl2) {
        this.Active = bl2;
    }

    public float aLq() {
        return this.fTi;
    }

    public void fS(float f2) {
        this.fTi = f2;
    }

    public float aLr() {
        return this.fTj;
    }

    public void fT(float f2) {
        this.fTj = f2;
    }

    public float aLs() {
        return this.fTk;
    }

    public void fU(float f2) {
        this.fTk = f2;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 getVelocity() {
        return this.Vt;
    }

    public void setVelocity(SFVector3 sFVector3) {
        this.Vt = sFVector3;
    }

    public float bLx() {
        return this.fTp;
    }

    public void is(float f2) {
        this.fTp = f2;
    }

    public int bLy() {
        return this.fTn;
    }

    public void Er(int n2) {
        this.fTn = n2;
    }

    public float bLz() {
        return this.fTo;
    }

    public void it(float f2) {
        this.fTo = f2;
    }

    public final float bLA() {
        return this.jlI;
    }

    public final void iu(float f2) {
        this.jlI = f2;
    }
}

