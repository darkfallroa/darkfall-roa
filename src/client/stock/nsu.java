// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class nsu
extends nsr {
    private boolean bvoc;
    private SFVector3[] bvod = new SFVector3[]{new SFVector3(), new SFVector3(), new SFVector3()};
    private SFVector3[] bvoe = new SFVector3[]{new SFVector3(), new SFVector3()};
    private SFVector3 bvnv = new SFVector3();
    private float bvof;
    private float bvog;
    private double bvoh;

    public nsu() {
        this.setDefaultValues();
        this.bvoc = false;
    }

    @Override
    public SFVector3 ajr(double d) {
        SFVector3 sFVector3 = new SFVector3();
        this.aaa(d, sFVector3);
        return sFVector3;
    }

    public SFVector3 aaa(double d, SFVector3 sFVector3) {
        if (!this.bvoc) {
            this.bvoc = true;
            this.bvoh = d + 1.0E-4;
            this.bvod[0].set(SFVector3.generatePointOnSphere());
            this.bvod[1].set(this.bvod[0]);
            this.bvod[2].set(this.bvod[0]);
        }
        if (d >= this.bvoh) {
            while (d >= this.bvoh) {
                this.bvoh += (double)this.bvof;
            }
            this.bvod[0].set(this.bvod[1]);
            this.bvod[1].set(this.bvod[2]);
            SFVector3.generatePointOnSphereConeIntersectionOut(this.bvod[2], this.bvog, this.bvod[2]);
            this.bvoe[0].set(this.bvoe[1]);
            SFVector3.lerpOut(this.bvod[1], this.bvod[2], 0.5f, this.bvoe[1]);
        }
        float f = nhd.aax(1.0f - (float)(this.bvoh - d) / this.bvof, 0.0f, 1.0f);
        sFVector3.cubicApproximationLocal(this.bvoe[0], this.bvod[1], this.bvoe[1], f);
        sFVector3.normalize();
        sFVector3.x *= this.bvnv.x;
        sFVector3.y *= this.bvnv.y;
        sFVector3.z *= this.bvnv.z;
        return sFVector3;
    }

    public void setDefaultValues() {
        this.bvod[2].x = 1.0f;
        this.bvod[1].x = 1.0f;
        this.bvod[0].x = 1.0f;
        this.bvod[2].y = 0.0f;
        this.bvod[1].y = 0.0f;
        this.bvod[0].y = 0.0f;
        this.bvod[2].z = 0.0f;
        this.bvod[1].z = 0.0f;
        this.bvod[0].z = 0.0f;
        this.bvnv.z = 1.0f;
        this.bvnv.y = 1.0f;
        this.bvnv.x = 1.0f;
        this.bvnv.y = 0.5f;
        this.bvnv.x = 0.5f;
        this.bvog = 1.5707964f;
        this.bvof = 0.07957747f;
    }

    public void setMoveAngle(float f) {
        this.bvog = f;
    }

    public void abf(float f, float f2, float f3) {
        this.bvnv.x = f;
        this.bvnv.y = f2;
        this.bvnv.z = f3;
    }

    public void setRadius(SFVector3 sFVector3) {
        this.bvnv = sFVector3;
    }

    public void setSpeed(float f) {
        this.bvof = f;
    }
}

