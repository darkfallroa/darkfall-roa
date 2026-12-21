// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class lcf
extends gtc {
    public static final int iQJ = 1;
    public static final int iQK = 2;
    public static final int iQL = 4;
    public static final int iQM = 8;
    public static final int iQN = 16;
    private int kUC = 0;
    private SFVector3 duQ = null;
    private boolean fWp = false;
    private boolean brR = false;
    private float WK = 0.0f;
    private float kUD = 0.0f;
    private boolean duT = true;
    private boolean duU = true;
    private boolean CapForceToXZPlane = false;
    private boolean duV = false;
    private boolean iQT = false;
    private SFVector3 iQU = null;
    private float iQV = 0.0f;
    private float iQW = 0.0f;

    lcf() {
        super(6401);
    }

    public int ckr() {
        return this.kUC;
    }

    public void IP(int n2) {
        this.kUC = n2;
    }

    public SFVector3 aau() {
        return this.duQ;
    }

    public void ae(SFVector3 sFVector3) {
        this.duQ = sFVector3;
    }

    public boolean isCollider() {
        return this.fWp;
    }

    public void setCollider(boolean bl2) {
        this.fWp = bl2;
    }

    public boolean cks() {
        return this.brR;
    }

    public void oA(boolean bl2) {
        this.brR = bl2;
    }

    public float LL() {
        return this.WK;
    }

    public void jQ(float f2) {
        this.WK = f2;
    }

    public float ckt() {
        return this.kUD;
    }

    public void jR(float f2) {
        this.kUD = f2;
    }

    public boolean aaw() {
        return this.duT;
    }

    public void dZ(boolean bl2) {
        this.duT = bl2;
    }

    public boolean aax() {
        return this.duU;
    }

    public void ea(boolean bl2) {
        this.duU = bl2;
    }

    public boolean isCapForceToXZPlane() {
        return this.CapForceToXZPlane;
    }

    public void setCapForceToXZPlane(boolean bl2) {
        this.CapForceToXZPlane = bl2;
    }

    public boolean aay() {
        return this.duV;
    }

    public void eb(boolean bl2) {
        this.duV = bl2;
    }

    public boolean bEs() {
        return this.iQT;
    }

    public void mb(boolean bl2) {
        this.iQT = bl2;
    }

    public SFVector3 bEt() {
        return this.iQU;
    }

    public void cq(SFVector3 sFVector3) {
        this.iQU = sFVector3;
    }

    public float bEu() {
        return this.iQV;
    }

    public void hW(float f2) {
        this.iQV = f2;
    }

    public float bEv() {
        return this.iQW;
    }

    public void hX(float f2) {
        this.iQW = f2;
    }
}

