// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.SFCameraControllerTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fsl
extends fsn {
    public static final int aicn = 1;
    public static final int aico = 1;
    public static final int aicp = 2;
    public static final int aicq = 3;
    public static final int aicr = 4;
    private int aftq = 0;
    private int hdp = 0;
    private int hdt = 0;
    private boolean aics = false;
    private int dhz = 0;
    private SFGUID dhy = null;
    private SFGUID aict = null;
    private SFVector3 aicu = null;
    private float aicv = 0.0f;
    private nir apr = null;
    private SFCameraControllerTypes aicw = SFCameraControllerTypes.NO_CAMERA_CONTROLLER;

    fsl() {
        super(2819);
    }

    public int krk() {
        return this.aftq;
    }

    public void cjk(int n) {
        this.aftq = n;
    }

    public int cfp() {
        return this.hdp;
    }

    public void anu(int n) {
        this.hdp = n;
    }

    public int cfr() {
        return this.hdt;
    }

    public void any(int n) {
        this.hdt = n;
    }

    public boolean ldq() {
        return this.aics;
    }

    public void axe(boolean bl) {
        this.aics = bl;
    }

    public int hdv() {
        return this.dhz;
    }

    public void cfq(int n) {
        this.dhz = n;
    }

    public SFGUID hdp() {
        return this.dhy;
    }

    public void bed(SFGUID sFGUID) {
        this.dhy = sFGUID;
    }

    public SFGUID ldr() {
        return this.aict;
    }

    public void bhs(SFGUID sFGUID) {
        this.aict = sFGUID;
    }

    public SFVector3 lds() {
        return this.aicu;
    }

    public void ahc(SFVector3 sFVector3) {
        this.aicu = sFVector3;
    }

    public float ldt() {
        return this.aicv;
    }

    public void art(float f) {
        this.aicv = f;
    }

    public nir kan() {
        return this.apr;
    }

    public void abs(nir nir2) {
        this.apr = nir2;
    }

    public SFCameraControllerTypes hpo() {
        return this.aicw;
    }

    public void aaa(SFCameraControllerTypes sFCameraControllerTypes) {
        this.aicw = sFCameraControllerTypes;
    }
}

