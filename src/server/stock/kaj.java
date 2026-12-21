// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class kaj
extends eai {
    private SFVector3[] aah = new SFVector3[]{new SFVector3(), new SFVector3()};
    private float aak;
    private float jXD;
    private float jXE;
    private float jXF;
    private float jXG;
    private float jXH;
    private boolean jXI;
    private float jXJ;
    private float jXK;
    private boolean jXL;
    private boolean aag = false;
    private boolean jXM;
    private double aam;
    private SFVector3[] jXN = new SFVector3[]{new SFVector3(), new SFVector3(), new SFVector3()};

    public kaj() {
        this.setDefaultValues();
    }

    private SFVector3 bWk() {
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.x = this.aah[1].x - this.aah[0].x;
        sFVector3.y = this.aah[1].y - this.aah[0].y;
        sFVector3.z = this.aah[1].z - this.aah[0].z;
        if (!this.jXM) {
            sFVector3.reverse();
        }
        return sFVector3;
    }

    private SFVector3 bWl() {
        SFVector3 sFVector3 = this.bWk();
        sFVector3.normalize();
        return sFVector3;
    }

    @Override
    public SFVector3 u(double d2) {
        SFVector3 sFVector3;
        SFVector3 sFVector32;
        float f2;
        float f3;
        SFVector3 sFVector33 = new SFVector3();
        if (this.aah[0].equals(this.aah[1])) {
            sFVector33.copyFrom(this.aah[0]);
            return sFVector33;
        }
        if (!this.aag) {
            this.aag = true;
            this.jXM = true;
            this.aam = d2;
            this.jXN[0].copyFrom(this.aah[0]);
            this.jXN[1].copyFrom(this.aah[0]);
            this.jXN[2].copyFrom(this.aah[0]);
            this.jXJ = 0.0f;
        }
        if (d2 >= this.aam) {
            float f4;
            float f5;
            f3 = (float)Math.random();
            if (this.jXL) {
                f5 = this.jXK - this.jXH * 2.0f * f3;
                f4 = this.jXK - this.jXH * f3;
                f2 = izc.A(f5, f4);
            } else {
                f5 = this.jXK + this.jXH * f3;
                f4 = this.jXK + this.jXH * f3 * 2.0f;
                f2 = izc.A(f5, f4);
            }
            if (f2 > this.jXF) {
                f2 = this.jXF;
                this.jXL = true;
            } else if (f2 < -this.jXF) {
                f2 = -this.jXF;
                this.jXL = false;
            }
            this.jXK = f2;
            f5 = izc.A(this.jXD, this.jXE);
            f4 = izc.A(-this.jXG, this.jXG);
            this.jXJ += f5;
            sFVector32 = this.jXM ? this.aah[0] : this.aah[1];
            sFVector3 = this.jXM ? this.aah[1] : this.aah[0];
            SFVector3 sFVector34 = this.bWk();
            float f6 = sFVector34.length();
            if (Math.abs(f6) < 0.001f) {
                sFVector33.copyFrom(this.aah[0]);
                return sFVector33;
            }
            sFVector34.normalize();
            if (this.jXJ > f6) {
                this.jXM = !this.jXM;
                this.jXN[0] = this.jXN[1];
                this.jXN[1] = this.jXN[2];
                this.jXN[2].copyFrom(sFVector3);
                this.jXJ = 0.0f;
            } else {
                SFVector3 sFVector35 = SFVector3.getPerpendicularVector(sFVector34);
                assert (izc.B(SFVector3.dot(sFVector35, sFVector34), 0.001f));
                sFVector35.normalize();
                SFVector3 sFVector36 = SFVector3.cross(sFVector35, sFVector34);
                assert (izc.B(SFVector3.dot(sFVector36, sFVector34), 0.001f));
                assert (izc.B(SFVector3.dot(sFVector36, sFVector35), 0.001f));
                float f7 = (float)(Math.cos(f4) * (double)sFVector35.x + Math.sin(f4) * (double)sFVector36.x);
                float f8 = (float)(Math.cos(f4) * (double)sFVector35.y + Math.sin(f4) * (double)sFVector36.y);
                float f9 = (float)(Math.cos(f4) * (double)sFVector35.z + Math.sin(f4) * (double)sFVector36.z);
                this.jXN[0] = this.jXN[1];
                this.jXN[1].copyFrom(this.jXN[2]);
                this.jXN[2].x = sFVector32.x + this.jXJ * sFVector34.x + f2 * f7;
                this.jXN[2].y = sFVector32.y + this.jXJ * sFVector34.y + f2 * f8;
                this.jXN[2].z = sFVector32.z + this.jXJ * sFVector34.z + f2 * f9;
            }
            this.aam = d2 + (double)this.aak;
        }
        f2 = (float)this.aam - this.aak;
        f3 = izc.r((float)(d2 - (double)f2) / this.aak, 0.0f, 1.0f);
        if (this.jXI) {
            SFVector3.lerpOut(this.jXN[1], this.jXN[2], f3, sFVector33);
            return sFVector33;
        }
        SFVector3 sFVector37 = SFVector3.center(this.jXN[0], this.jXN[1]);
        SFVector3 sFVector38 = SFVector3.center(this.jXN[1], this.jXN[2]);
        sFVector32 = new SFVector3();
        sFVector3 = new SFVector3();
        sFVector32.x = 0.5f * (this.jXN[1].x - this.jXN[0].x);
        sFVector32.y = 0.5f * (this.jXN[1].y - this.jXN[0].y);
        sFVector32.z = 0.5f * (this.jXN[1].z - this.jXN[0].z);
        sFVector3.x = 0.5f * (this.jXN[2].x - this.jXN[1].x);
        sFVector3.y = 0.5f * (this.jXN[2].y - this.jXN[1].y);
        sFVector3.z = 0.5f * (this.jXN[2].z - this.jXN[1].z);
        sFVector33.copyFrom(SFVector3.hermite(sFVector37, sFVector38, sFVector32, sFVector3, f3));
        return sFVector33;
    }

    public void setDefaultValues() {
        this.aah[0].x = -1.0f;
        this.aah[1].x = 1.0f;
        this.aah[1].y = 0.0f;
        this.aah[0].y = 0.0f;
        this.aak = 0.2f;
        this.jXD = 0.1f;
        this.jXE = 0.3f;
        this.jXF = 0.5f;
        this.jXG = 1.5707964f;
        this.jXH = 0.1f;
        this.aag = false;
        this.jXM = true;
        this.aam = -1.0;
        this.jXK = 0.0f;
        this.jXL = true;
        this.jXI = false;
    }

    public void bWm() {
        this.jXI = true;
    }

    public void bWn() {
        this.jXI = false;
    }

    public void setLinearInterpolation(boolean bl2) {
        this.jXI = bl2;
    }

    public void p(SFVector3 sFVector3, SFVector3 sFVector32) {
        this.aah[0] = sFVector3;
        this.aah[1] = sFVector32;
    }

    public void cM(SFVector3 sFVector3) {
        this.aah[0] = sFVector3;
    }

    public void setPoint1(SFVector3 sFVector3) {
        this.aah[1] = sFVector3;
    }

    public void setSpeed(float f2) {
        this.aak = f2;
    }

    public void setStepLengthMin(float f2) {
        this.jXD = f2;
    }

    public void setStepLengthMax(float f2) {
        this.jXE = f2;
    }

    public void setRadius(float f2) {
        this.jXF = f2;
        this.jXK = 0.0f;
    }

    public void setMaxTurnAngle(float f2) {
        this.jXG = f2;
    }

    public void setMaxRadiusDelta(float f2) {
        this.jXH = f2;
    }

    public SFVector3 bWo() {
        return new SFVector3(this.aah[0]);
    }

    public SFVector3 getPoint1() {
        return new SFVector3(this.aah[1]);
    }

    public SFVector3 bWp() {
        return this.aah[0];
    }

    public SFVector3 bWq() {
        return this.aah[1];
    }

    public boolean bWr() {
        return this.jXM;
    }
}

