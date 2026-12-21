// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class nss
extends nsr {
    private int bvnt;
    private nir bvnu = new nir();
    private SFVector3 bvnv = new SFVector3();
    private float bvnw;
    private double bvnx;

    public nss() {
        this.setDefaultValues();
        this.bvnx = Math.PI * 2 * Math.random();
    }

    @Override
    public SFVector3 ajr(double d) {
        double d2 = (d + this.bvnx) / (double)this.bvnw;
        d2 -= Math.floor(d2);
        double d3 = Math.PI * 2 * d2;
        double d4 = (double)this.bvnt * d3;
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.x = (float)((double)this.bvnv.x * Math.cos(d3) * Math.sin(d4));
        sFVector3.y = (float)((double)this.bvnv.y * Math.sin(d3) * Math.sin(d4));
        sFVector3.z = (float)((double)this.bvnv.z * Math.cos(d4));
        sFVector3 = this.bvnu.akc(sFVector3);
        return sFVector3;
    }

    public void setDefaultValues() {
        this.bvnt = 9;
        this.bvnu.shn();
        this.bvnv.x = 1.0f;
        this.bvnv.y = 1.5f;
        this.bvnv.z = 0.5f;
        this.bvnw = 5.0f;
    }

    public void setNumLoops(int n) {
        this.bvnt = n;
    }

    public void act(nir nir2) {
        this.bvnu = nir2;
    }

    public void setRadius(SFVector3 sFVector3) {
        this.bvnv = sFVector3;
    }

    public void setFullCycleTime(float f) {
        this.bvnw = f;
    }
}

