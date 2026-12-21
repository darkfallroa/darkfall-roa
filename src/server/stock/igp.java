// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class igp
extends zc {
    public static final int iQJ = 1;
    public static final int iQK = 2;
    public static final int iQL = 4;
    public static final int iQM = 8;
    public static final int iQN = 16;
    public static final int iQO = 32;
    public static final int iQP = 64;
    public static final int iQQ = 128;
    public int iQR = 0;
    public SFVector3 duQ = null;
    private boolean fWp = false;
    public float iQS = 0.0f;
    public boolean duT = true;
    public boolean duU = true;
    public boolean CapForceToXZPlane = false;
    public boolean duV = false;
    public boolean iQT = false;
    public SFVector3 iQU = null;
    public float iQV = 0.0f;
    public float iQW = 0.0f;
    public int brS;
    private SFGUID iQX;
    private boolean iQY = true;

    igp() {
        this.cd(3329);
    }

    public void jV(SFGUID sFGUID) {
        this.iQX = sFGUID;
    }

    public int bEq() {
        return this.iQR;
    }

    public void Cn(int n2) {
        this.iQR = n2;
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

    public float bEr() {
        return this.iQS;
    }

    public void hV(float f2) {
        this.iQS = f2;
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

    public boolean bEw() {
        return this.iQY;
    }

    public void mc(boolean bl2) {
        this.iQY = bl2;
    }
}

