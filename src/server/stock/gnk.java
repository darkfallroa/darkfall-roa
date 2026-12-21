// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.SFCameraControllerTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gnk
extends kze {
    public static final int huZ = 1;
    public static final int aan = 1;
    public static final int aao = 2;
    public static final int aap = 3;
    public static final int hva = 4;
    private int iE = 0;
    private int JK = 0;
    private int NF = 0;
    private boolean hvb = false;
    private int fw = 0;
    private SFGUID fv = null;
    private SFGUID hvc = null;
    private SFVector3 wq = null;
    private float hvd = 0.0f;
    private jei fEo = null;
    private SFCameraControllerTypes hve = SFCameraControllerTypes.NO_CAMERA_CONTROLLER;

    gnk() {
        super(2819);
    }

    public int dx() {
        return this.iE;
    }

    public void R(int n2) {
        this.iE = n2;
    }

    public int ll() {
        return this.JK;
    }

    public void bC(int n2) {
        this.JK = n2;
    }

    public int Vf() {
        return this.NF;
    }

    public void iP(int n2) {
        this.NF = n2;
    }

    public boolean bgP() {
        return this.hvb;
    }

    public void kC(boolean bl2) {
        this.hvb = bl2;
    }

    public int bgQ() {
        return this.fw;
    }

    public void wK(int n2) {
        this.fw = n2;
    }

    public SFGUID QC() {
        return this.fv;
    }

    public void hZ(SFGUID sFGUID) {
        this.fv = sFGUID;
    }

    public SFGUID bgR() {
        return this.hvc;
    }

    public void ia(SFGUID sFGUID) {
        this.hvc = sFGUID;
    }

    public SFVector3 anX() {
        return this.wq;
    }

    public void au(SFVector3 sFVector3) {
        this.wq = sFVector3;
    }

    public float bgS() {
        return this.hvd;
    }

    public void gE(float f2) {
        this.hvd = f2;
    }

    public jei bgT() {
        return this.fEo;
    }

    public void G(jei jei2) {
        this.fEo = jei2;
    }

    public SFCameraControllerTypes iF() {
        return this.hve;
    }

    public void a(SFCameraControllerTypes sFCameraControllerTypes) {
        this.hve = sFCameraControllerTypes;
    }
}

