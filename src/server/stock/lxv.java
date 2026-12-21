// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lxv
extends ebf {
    private String QK;
    private int QL;

    public lxv(fdn fdn2, int n2, String string) {
        super(fdn2, 3);
        this.QK = string;
        this.QL = n2;
    }

    @Override
    public void start() {
        String string = "call RemoveFromClan(" + this.QL + ")";
        this.a(new ckc(this, string));
    }

    @Override
    protected void ni() {
        this.pO(0);
    }

    @Override
    protected void a(ebt ebt2, int n2) {
        this.pO(n2);
    }
}

