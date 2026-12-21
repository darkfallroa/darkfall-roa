// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class nsv
extends nsr {
    private SFVector3[] bvod = new SFVector3[]{new SFVector3(), new SFVector3()};
    private float bvof;
    private float bvoi;
    private float bvoj;
    private float bvok;
    private float bvol;
    private float bvom;
    private boolean bvon;
    private float bvoo;
    private float bvop;
    private boolean bvoq;
    private boolean bvoc = false;
    private boolean bvor;
    private double bvoh;
    private SFVector3[] bvos = new SFVector3[]{new SFVector3(), new SFVector3(), new SFVector3()};
    final SFVector3 bvot = new SFVector3();
    final SFVector3 bvou = new SFVector3();
    final SFVector3 bvov = new SFVector3();
    final SFVector3 bvow = new SFVector3();

    public nsv() {
        this.setDefaultValues();
    }

    private SFVector3 swb() {
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.x = this.bvod[1].x - this.bvod[0].x;
        sFVector3.y = this.bvod[1].y - this.bvod[0].y;
        sFVector3.z = this.bvod[1].z - this.bvod[0].z;
        if (!this.bvor) {
            sFVector3.reverse();
        }
        return sFVector3;
    }

    private SFVector3 swc() {
        SFVector3 sFVector3 = this.swb();
        sFVector3.normalize();
        return sFVector3;
    }

    @Override
    public SFVector3 ajr(double d) {
        SFVector3 sFVector3 = new SFVector3();
        this.aab(d, sFVector3);
        return sFVector3;
    }

    public SFVector3 aab(double d, SFVector3 sFVector3) {
        float f;
        float f2;
        if (this.bvod[0].equals(this.bvod[1])) {
            sFVector3.copyFrom(this.bvod[0]);
            return sFVector3;
        }
        if (!this.bvoc) {
            this.bvoc = true;
            this.bvor = true;
            this.bvoh = d;
            this.bvos[0].copyFrom(this.bvod[0]);
            this.bvos[1].copyFrom(this.bvod[0]);
            this.bvos[2].copyFrom(this.bvod[0]);
            this.bvoo = 0.0f;
        }
        if (d >= this.bvoh) {
            float f3;
            float f4;
            f2 = (float)Math.random();
            if (this.bvoq) {
                f4 = this.bvop - this.bvom * 2.0f * f2;
                f3 = this.bvop - this.bvom * f2;
                f = nhd.abv(f4, f3);
            } else {
                f4 = this.bvop + this.bvom * f2;
                f3 = this.bvop + this.bvom * f2 * 2.0f;
                f = nhd.abv(f4, f3);
            }
            if (f > this.bvok) {
                f = this.bvok;
                this.bvoq = true;
            } else if (f < -this.bvok) {
                f = -this.bvok;
                this.bvoq = false;
            }
            this.bvop = f;
            f4 = nhd.abv(this.bvoi, this.bvoj);
            f3 = nhd.abv(-this.bvol, this.bvol);
            this.bvoo += f4;
            SFVector3 sFVector32 = this.bvor ? this.bvod[0] : this.bvod[1];
            SFVector3 sFVector33 = this.bvor ? this.bvod[1] : this.bvod[0];
            SFVector3 sFVector34 = this.swb();
            float f5 = sFVector34.length();
            if (Math.abs(f5) < 0.001f) {
                sFVector3.copyFrom(this.bvod[0]);
                return sFVector3;
            }
            sFVector34.normalize();
            if (this.bvoo > f5) {
                this.bvor = !this.bvor;
                this.bvos[0] = this.bvos[1];
                this.bvos[1] = this.bvos[2];
                this.bvos[2].copyFrom(sFVector33);
                this.bvoo = 0.0f;
            } else {
                SFVector3 sFVector35 = SFVector3.getPerpendicularVector(sFVector34);
                assert (nhd.abw(SFVector3.dot(sFVector35, sFVector34), 0.001f));
                sFVector35.normalize();
                SFVector3 sFVector36 = SFVector3.cross(sFVector35, sFVector34);
                assert (nhd.abw(SFVector3.dot(sFVector36, sFVector34), 0.001f));
                assert (nhd.abw(SFVector3.dot(sFVector36, sFVector35), 0.001f));
                float f6 = (float)(Math.cos(f3) * (double)sFVector35.x + Math.sin(f3) * (double)sFVector36.x);
                float f7 = (float)(Math.cos(f3) * (double)sFVector35.y + Math.sin(f3) * (double)sFVector36.y);
                float f8 = (float)(Math.cos(f3) * (double)sFVector35.z + Math.sin(f3) * (double)sFVector36.z);
                this.bvos[0] = this.bvos[1];
                this.bvos[1].copyFrom(this.bvos[2]);
                this.bvos[2].x = sFVector32.x + this.bvoo * sFVector34.x + f * f6;
                this.bvos[2].y = sFVector32.y + this.bvoo * sFVector34.y + f * f7;
                this.bvos[2].z = sFVector32.z + this.bvoo * sFVector34.z + f * f8;
            }
            this.bvoh = d + (double)this.bvof;
        }
        f = (float)this.bvoh - this.bvof;
        f2 = nhd.aax((float)(d - (double)f) / this.bvof, 0.0f, 1.0f);
        if (this.bvon) {
            SFVector3.lerpOut(this.bvos[1], this.bvos[2], f2, sFVector3);
            return sFVector3;
        }
        SFVector3.centerOut(this.bvos[0], this.bvos[1], this.bvot);
        SFVector3.centerOut(this.bvos[1], this.bvos[2], this.bvou);
        this.bvov.x = 0.5f * (this.bvos[1].x - this.bvos[0].x);
        this.bvov.y = 0.5f * (this.bvos[1].y - this.bvos[0].y);
        this.bvov.z = 0.5f * (this.bvos[1].z - this.bvos[0].z);
        this.bvow.x = 0.5f * (this.bvos[2].x - this.bvos[1].x);
        this.bvow.y = 0.5f * (this.bvos[2].y - this.bvos[1].y);
        this.bvow.z = 0.5f * (this.bvos[2].z - this.bvos[1].z);
        SFVector3.hermiteOut(this.bvot, this.bvou, this.bvov, this.bvow, f2, sFVector3);
        return sFVector3;
    }

    public void setDefaultValues() {
        this.bvod[0].x = -1.0f;
        this.bvod[1].x = 1.0f;
        this.bvod[1].y = 0.0f;
        this.bvod[0].y = 0.0f;
        this.bvof = 0.2f;
        this.bvoi = 0.1f;
        this.bvoj = 0.3f;
        this.bvok = 0.5f;
        this.bvol = 1.5707964f;
        this.bvom = 0.1f;
        this.bvoc = false;
        this.bvor = true;
        this.bvoh = -1.0;
        this.bvop = 0.0f;
        this.bvoq = true;
        this.bvon = false;
    }

    public void swd() {
        this.bvon = true;
    }

    public void swe() {
        this.bvon = false;
    }

    public void setLinearInterpolation(boolean bl) {
        this.bvon = bl;
    }

    public void aar(SFVector3 sFVector3, SFVector3 sFVector32) {
        this.bvod[0] = sFVector3;
        this.bvod[1] = sFVector32;
    }

    public void aks(SFVector3 sFVector3) {
        this.bvod[0] = sFVector3;
    }

    public void setPoint1(SFVector3 sFVector3) {
        this.bvod[1] = sFVector3;
    }

    public void setSpeed(float f) {
        this.bvof = f;
    }

    public void setStepLengthMin(float f) {
        this.bvoi = f;
    }

    public void setStepLengthMax(float f) {
        this.bvoj = f;
    }

    public void setRadius(float f) {
        this.bvok = f;
        this.bvop = 0.0f;
    }

    public void setMaxTurnAngle(float f) {
        this.bvol = f;
    }

    public void setMaxRadiusDelta(float f) {
        this.bvom = f;
    }

    public SFVector3 swf() {
        return this.bvod[0];
    }

    public SFVector3 getPoint1() {
        return this.bvod[1];
    }

    public SFVector3 swg() {
        return this.bvod[0];
    }

    public SFVector3 swh() {
        return this.bvod[1];
    }

    public boolean swi() {
        return this.bvor;
    }
}

