// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public class blh {
    private boolean sI = false;
    private float sJ = 20.0f;
    private float sK = 2.0f;
    private float sL = 40.0f;
    private float sM = 150.0f;
    private float sN = 750.0f;
    private float sO = 125.0f;
    private float sP = 1.0f;
    private float sQ = 100.0f;
    private boolean sR = true;
    private float sS = 25.0f;
    private float sT = 300.0f;
    private float sU = 560.0f;
    private float sV = 140.0f;
    private float sW = 5.0f;
    private float sX = 1.0f;
    private float sY = 140.0f;
    private double cCV = Double.MAX_VALUE;
    private double cCW = Double.MAX_VALUE;
    private boolean cCX = true;
    private float cCY = this.sM;

    public float RD() {
        return this.cCY;
    }

    public void a(SFGameTime sFGameTime, int n2) {
        if (!this.sI) {
            this.cCY = this.sM;
            return;
        }
        double d2 = sFGameTime.TotalTime;
        if (this.cCV == Double.MAX_VALUE) {
            this.cCV = d2;
            this.cCW = d2;
            return;
        }
        if (this.cCY > this.sM || this.cCY > this.sL && (float)n2 < this.sJ - this.sK) {
            float f2;
            if (this.cCX) {
                this.cCW = d2;
                f2 = (float)(d2 - this.cCV);
            } else {
                f2 = (float)(d2 - this.cCW);
            }
            this.cCX = false;
            this.cCV = d2;
            assert (f2 > 0.0f);
            float f3 = Math.min(this.sQ, f2 * this.sN / 60.0f);
            if (f3 < this.sP) {
                return;
            }
            this.cCY -= f3;
            if (this.cCY < this.sL) {
                this.cCY = this.sL;
            }
            this.cCW = d2;
        } else if (this.cCY < this.sL || this.cCY < this.sM && (float)n2 > this.sJ + this.sK) {
            float f4;
            if (this.cCX) {
                f4 = (float)(d2 - this.cCW);
            } else {
                this.cCW = d2;
                f4 = (float)(d2 - this.cCV);
            }
            this.cCX = true;
            this.cCV = d2;
            assert (f4 >= 0.0f);
            float f5 = Math.min(this.sQ, f4 * this.sO / 60.0f);
            if (f5 < this.sP) {
                return;
            }
            this.cCY += f5;
            if (this.cCY > this.sM) {
                this.cCY = this.sM;
            }
            this.cCW = d2;
        } else {
            this.cCW = d2;
            this.cCV = d2;
            return;
        }
    }

    public boolean RE() {
        return this.sI;
    }

    public void dc(boolean bl2) {
        this.sI = bl2;
    }

    public float RF() {
        return this.sJ;
    }

    public void cP(float f2) {
        this.sJ = f2;
    }

    public float RG() {
        return this.sK;
    }

    public void cQ(float f2) {
        this.sK = f2;
    }

    public float RH() {
        return this.sL;
    }

    public void cR(float f2) {
        this.sL = f2;
    }

    public float RI() {
        return this.sM;
    }

    public void cS(float f2) {
        this.sM = f2;
    }

    public float RJ() {
        return this.sN;
    }

    public void cT(float f2) {
        this.sN = f2;
    }

    public float RK() {
        return this.sO;
    }

    public void cU(float f2) {
        this.sO = f2;
    }

    public float RL() {
        return this.sP;
    }

    public void cV(float f2) {
        this.sP = f2;
    }

    public float RM() {
        return this.sQ;
    }

    public void cW(float f2) {
        this.sQ = f2;
    }

    public boolean RN() {
        return this.sR;
    }

    public void dd(boolean bl2) {
        this.sR = bl2;
    }

    public float RO() {
        return this.sS;
    }

    public void cX(float f2) {
        this.sS = f2;
    }

    public float RP() {
        return this.sT;
    }

    public void cY(float f2) {
        this.sT = f2;
    }

    public float RQ() {
        return this.sU;
    }

    public void cZ(float f2) {
        this.sU = f2;
    }

    public float RR() {
        return this.sV;
    }

    public void da(float f2) {
        this.sV = f2;
    }

    public float RS() {
        return this.sW;
    }

    public void db(float f2) {
        this.sW = f2;
    }

    public float RT() {
        return this.sX;
    }

    public void dc(float f2) {
        this.sX = f2;
    }

    public float RU() {
        return this.sY;
    }

    public void dd(float f2) {
        this.sY = f2;
    }
}

