// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class foz
extends kzt {
    private int Nn = 0;

    public int mM() {
        return this.Nn;
    }

    public void tY(int n2) {
        this.Nn = n2;
    }

    public String mN() {
        return gsr.xq(this.Nn);
    }

    @Override
    public String aSr() {
        String string = this.mN();
        return super.aSr() + " " + string.substring(4, string.length());
    }

    @Override
    protected void b(kzt kzt2) {
        super.b(kzt2);
        foz foz2 = (foz)kzt2;
        foz2.tY(this.Nn);
    }

    @Override
    protected final irl aSs() {
        return new rv(this.br(), this.Nn);
    }
}

