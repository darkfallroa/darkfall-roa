// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class nst
extends nsr {
    private float bvny;
    private float bvnz;
    private float bvoa;
    private nir ynv = new nir();
    private SFVector3 bvob = new SFVector3(0.0f, 0.0f, -1.0f);

    public nst() {
        this.setDefaultValues();
    }

    private SFVector3 ajs(double d) {
        SFVector3 sFVector3 = new SFVector3(this.bvny, 0.0f, 0.0f);
        SFVector3 sFVector32 = new SFVector3(0.0f, 0.0f, this.bvnz);
        SFVector3 sFVector33 = new SFVector3();
        sFVector33.x = (float)(Math.cos(d *= (double)((float)(Math.PI * 2 / (double)this.bvoa))) * (double)sFVector3.x + Math.sin(d) * (double)sFVector32.x);
        sFVector33.y = 0.0f;
        sFVector33.z = (float)(Math.cos(d) * (double)sFVector3.z + Math.sin(d) * (double)sFVector32.z);
        return sFVector33;
    }

    @Override
    public SFVector3 ajr(double d) {
        SFVector3 sFVector3 = this.ajs(d);
        SFVector3 sFVector32 = new SFVector3();
        sFVector32.x = sFVector3.z;
        sFVector32.y = 0.0f;
        sFVector32.z = -sFVector3.x;
        sFVector32.normalize();
        nir.aaa(this.bvob, sFVector32, this.ynv);
        this.ynv.normalize();
        return sFVector3;
    }

    public void setDefaultValues() {
        this.bvny = 1.0f;
        this.bvnz = 2.0f;
        this.bvoa = 2.0f;
    }

    public void azq(float f) {
        this.bvny = f;
    }

    public void apj(float f) {
        this.bvnz = f;
    }

    public void setTimeOfOneRevolution(float f) {
        this.bvoa = f;
    }

    public nir cbx() {
        return this.ynv;
    }

    public SFVector3 swa() {
        return this.bvob;
    }

    public void akr(SFVector3 sFVector3) {
        this.bvob = sFVector3;
    }
}

