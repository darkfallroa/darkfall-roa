// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class brv
extends brs {
    private float cxp;

    @Override
    public Object anl() {
        return new Float(this.cxp);
    }

    public void adq(float f) {
        this.cxp = f;
    }

    public brv exj() {
        brv brv2 = new brv();
        brv2.cxp = this.cxp;
        brv2.dhv = this.dhv;
        brv2.mlu = this.mlu;
        brv2.mou = this.mou;
        brv2.mlv = this.mlv;
        brv2.mov = this.mov;
        brv2.mlx = this.mlx;
        return brv2;
    }
}

