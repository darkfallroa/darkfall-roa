// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class zl
extends eai {
    private boolean aag;
    private SFVector3[] aah = new SFVector3[]{new SFVector3(), new SFVector3(), new SFVector3()};
    private SFVector3[] aai = new SFVector3[]{new SFVector3(), new SFVector3()};
    private SFVector3 aaj = new SFVector3();
    private float aak;
    private float aal;
    private double aam;

    public zl() {
        this.setDefaultValues();
        this.aag = false;
    }

    @Override
    public SFVector3 u(double d2) {
        if (!this.aag) {
            this.aag = true;
            this.aam = d2 + 1.0E-4;
            this.aah[1] = this.aah[2] = SFVector3.generatePointOnSphere();
            this.aah[0] = this.aah[2];
        }
        if (d2 >= this.aam) {
            while (d2 >= this.aam) {
                this.aam += (double)this.aak;
            }
            this.aah[0] = this.aah[1];
            this.aah[1] = this.aah[2];
            this.aah[2] = SFVector3.generatePointOnSphereConeIntersection(this.aah[2], this.aal);
            this.aai[0] = this.aai[1];
            this.aai[1] = SFVector3.lerp(this.aah[1], this.aah[2], 0.5f);
        }
        float f2 = izc.r(1.0f - (float)(this.aam - d2) / this.aak, 0.0f, 1.0f);
        SFVector3 sFVector3 = SFVector3.cubicApproximation(this.aai[0], this.aah[1], this.aai[1], f2);
        sFVector3.normalize();
        sFVector3.x *= this.aaj.x;
        sFVector3.y *= this.aaj.y;
        sFVector3.z *= this.aaj.z;
        return sFVector3;
    }

    public void setDefaultValues() {
        this.aah[2].x = 1.0f;
        this.aah[1].x = 1.0f;
        this.aah[0].x = 1.0f;
        this.aah[2].y = 0.0f;
        this.aah[1].y = 0.0f;
        this.aah[0].y = 0.0f;
        this.aah[2].z = 0.0f;
        this.aah[1].z = 0.0f;
        this.aah[0].z = 0.0f;
        this.aaj.z = 1.0f;
        this.aaj.y = 1.0f;
        this.aaj.x = 1.0f;
        this.aaj.y = 0.5f;
        this.aaj.x = 0.5f;
        this.aal = 1.5707964f;
        this.aak = 0.07957747f;
    }

    public void setMoveAngle(float f2) {
        this.aal = f2;
    }

    public void c(float f2, float f3, float f4) {
        this.aaj.x = f2;
        this.aaj.y = f3;
        this.aaj.z = f4;
    }

    public void setRadius(SFVector3 sFVector3) {
        this.aaj = sFVector3;
    }

    public void setSpeed(float f2) {
        this.aak = f2;
    }
}

