// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class bkb
extends eai {
    private float cxp;
    private float cxq;
    private float cxr;
    private jei cxs = null;
    private SFVector3 cxt = new SFVector3(0.0f, 0.0f, -1.0f);

    public bkb() {
        this.setDefaultValues();
    }

    private SFVector3 L(double d2) {
        SFVector3 sFVector3 = new SFVector3(this.cxp, 0.0f, 0.0f);
        SFVector3 sFVector32 = new SFVector3(0.0f, 0.0f, this.cxq);
        SFVector3 sFVector33 = new SFVector3();
        sFVector33.x = (float)(Math.cos(d2 *= (double)((float)(Math.PI * 2 / (double)this.cxr))) * (double)sFVector3.x + Math.sin(d2) * (double)sFVector32.x);
        sFVector33.y = 0.0f;
        sFVector33.z = (float)(Math.cos(d2) * (double)sFVector3.z + Math.sin(d2) * (double)sFVector32.z);
        return sFVector33;
    }

    @Override
    public SFVector3 u(double d2) {
        SFVector3 sFVector3 = this.L(d2);
        SFVector3 sFVector32 = new SFVector3();
        sFVector32.x = sFVector3.z;
        sFVector32.y = 0.0f;
        sFVector32.z = -sFVector3.x;
        sFVector32.normalize();
        this.cxs = jei.o(this.cxt, sFVector32);
        this.cxs.normalize();
        return sFVector3;
    }

    public void setDefaultValues() {
        this.cxp = 1.0f;
        this.cxq = 2.0f;
        this.cxr = 2.0f;
    }

    public void cM(float f2) {
        this.cxp = f2;
    }

    public void bS(float f2) {
        this.cxq = f2;
    }

    public void setTimeOfOneRevolution(float f2) {
        this.cxr = f2;
    }

    public jei Pc() {
        return this.cxs;
    }

    public SFVector3 Pd() {
        return this.cxt;
    }

    public void W(SFVector3 sFVector3) {
        this.cxt = sFVector3;
    }
}

