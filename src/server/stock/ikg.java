// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class ikg
extends eai {
    private int iUy;
    private jei iUz = new jei();
    private SFVector3 aaj = new SFVector3();
    private float iUA;
    private double iUB;

    public ikg() {
        this.setDefaultValues();
        this.iUB = Math.PI * 2 * Math.random();
    }

    @Override
    public SFVector3 u(double d2) {
        d2 += this.iUB;
        float f2 = (float)(d2 *= Math.PI * 2 / (double)this.iUA);
        float f3 = (float)((double)this.iUy * d2);
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.x = (float)((double)this.aaj.x * Math.cos(f2) * Math.sin(f3));
        sFVector3.y = (float)((double)this.aaj.y * Math.sin(f2) * Math.sin(f3));
        sFVector3.z = (float)((double)this.aaj.z * Math.cos(f3));
        sFVector3 = this.iUz.cx(sFVector3);
        return sFVector3;
    }

    public void setDefaultValues() {
        this.iUy = 9;
        this.iUz.aDc();
        this.aaj.x = 1.0f;
        this.aaj.y = 1.5f;
        this.aaj.z = 0.5f;
        this.iUA = 5.0f;
    }

    public void setNumLoops(int n2) {
        this.iUy = n2;
    }

    public void M(jei jei2) {
        this.iUz = jei2;
    }

    public void setRadius(SFVector3 sFVector3) {
        this.aaj = sFVector3;
    }

    public void setFullCycleTime(float f2) {
        this.iUA = f2;
    }
}

