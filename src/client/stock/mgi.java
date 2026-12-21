// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mgi
extends mge {
    public static final int bkgl = 1;
    public static final int bkgm = 2;
    public static final int bkgn = 4;
    public static final int bkgo = 8;
    public static final int bkgp = 16;
    public static final int bkgq = 32;
    private int bkgr = 0;
    private String bkgs = null;
    private double bkgt = 0.0;

    mgi() {
        this.clt(3081);
    }

    public int rak() {
        return this.bkgr;
    }

    public void doj(int n) {
        this.bkgr = n;
    }

    public String ral() {
        return this.bkgs;
    }

    public void blt(String string) {
        this.bkgs = string;
    }

    public double ram() {
        return this.bkgt;
    }

    public void aig(double d) {
        this.bkgt = d;
    }
}

