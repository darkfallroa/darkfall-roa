// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jcz
extends ebf {
    private int QL;

    public jcz(fdn fdn2, int n2) {
        super(fdn2, 6);
        this.QL = n2;
    }

    @Override
    protected void ni() {
        this.pO(0);
    }

    @Override
    protected void a(ebt ebt2, int n2) {
        this.pO(n2);
    }

    @Override
    public void start() {
        this.a(new ckc(this, "UPDATE dfautologin set token='' WHERE charid=" + this.QL));
    }
}

