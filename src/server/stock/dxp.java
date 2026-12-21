// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dxp
extends haa {
    private jei ctt = null;
    private jei eJJ = new jei();
    private jei eJK = new jei();

    public jei axr() {
        return this.ctt;
    }

    public void u(jei jei2) {
        this.ctt = jei2;
    }

    public jei axs() {
        return this.eJJ;
    }

    public void v(jei jei2) {
        this.eJJ = jei2;
    }

    public jei axt() {
        return this.eJK;
    }

    public void w(jei jei2) {
        this.eJK = jei2;
    }

    @Override
    public haa axu() {
        dxp dxp2 = new dxp();
        this.a(dxp2);
        return dxp2;
    }

    @Override
    protected void a(haa haa2) {
        super.a(haa2);
        dxp dxp2 = (dxp)haa2;
        dxp2.u(new jei(this.ctt));
    }
}

