// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cxg
extends aeq {
    public static final int efJ = 1;
    public static final int efK = 2;
    public static final int efL = 4;
    public static final int efM = 8;
    public static final int efN = 16;
    public static final int efO = 32;
    public static final int efP = 64;
    public static final int efQ = 128;
    public static final int pF = 256;
    public static final int efR = 512;
    public static final int efS = 1024;
    public static final int efT = 2048;
    private int efU = 0;
    private float cvT = 0.0f;
    private float cvU = 0.0f;
    private int cvV = 0;
    private int cvW = 0;
    private float cvX = 0.0f;
    private float cvY = 0.0f;
    private float cvZ = 0.0f;
    private float cwa = 0.0f;
    private boolean Active = false;
    private SFGUID efV = SFGUID.DUMMY_GUID;
    private int efW = 1024;
    private int efX = 768;

    cxg() {
        this.cd(2054);
    }

    public boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl2) {
        this.Active = bl2;
    }

    public int alq() {
        return this.efU;
    }

    public void mL(int n2) {
        this.efU = n2;
    }

    public float Oo() {
        return this.cvU;
    }

    public void cs(float f2) {
        this.cvU = f2;
    }

    public float Or() {
        return this.cvX;
    }

    public void ct(float f2) {
        this.cvX = f2;
    }

    public float Os() {
        return this.cvY;
    }

    public void cu(float f2) {
        this.cvY = f2;
    }

    public float Ot() {
        return this.cvZ;
    }

    public void cv(float f2) {
        this.cvZ = f2;
    }

    public float On() {
        return this.cvT;
    }

    public void cr(float f2) {
        this.cvT = f2;
    }

    public float Ou() {
        return this.cwa;
    }

    public void cw(float f2) {
        this.cwa = f2;
    }

    public int Oq() {
        return this.cvW;
    }

    public void hZ(int n2) {
        this.cvW = n2;
    }

    public int Op() {
        return this.cvV;
    }

    public void hY(int n2) {
        this.cvV = n2;
    }

    public SFGUID alr() {
        return this.efV;
    }

    public void eT(SFGUID sFGUID) {
        this.efV = sFGUID;
    }

    public int als() {
        return this.efW;
    }

    public void mM(int n2) {
        this.efW = n2;
    }

    public int alt() {
        return this.efX;
    }

    public void mN(int n2) {
        this.efX = n2;
    }
}

