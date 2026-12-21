// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class jae
extends haa {
    private SFVector3 blw = null;
    private SFVector3 jsi = new SFVector3();
    private SFVector3 jsj = new SFVector3();

    public SFVector3 amJ() {
        return this.blw;
    }

    public void ap(SFVector3 sFVector3) {
        this.blw = sFVector3;
    }

    public SFVector3 bMZ() {
        return this.jsi;
    }

    public void cu(SFVector3 sFVector3) {
        this.jsi = sFVector3;
    }

    public SFVector3 bNa() {
        return this.jsj;
    }

    public void cv(SFVector3 sFVector3) {
        this.jsj = sFVector3;
    }

    @Override
    public haa axu() {
        jae jae2 = new jae();
        this.a(jae2);
        return jae2;
    }

    @Override
    protected void a(haa haa2) {
        super.a(haa2);
        jae jae2 = (jae)haa2;
        jae2.ap(new SFVector3(this.blw));
    }
}

