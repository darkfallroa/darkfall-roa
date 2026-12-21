// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fgp
extends ilc {
    private int bt = 0;

    public fgp() {
        this.Type = 5;
    }

    public int getFunctionType() {
        return this.bt;
    }

    public void pA(int n2) {
        this.bt = n2;
    }

    public String getFunctionName() {
        return hsj.bvH().getName(this.bt);
    }

    @Override
    public String toString() {
        return super.toString() + " '" + this.getFunctionName() + "'";
    }

    @Override
    protected void a(ilc ilc2) {
        assert (this.bt > 0);
        super.a(ilc2);
        fgp fgp2 = (fgp)ilc2;
        fgp2.pA(this.bt);
    }
}

