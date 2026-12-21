// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lbe {
    private String eyg = "";
    private final int bbdx;
    private final boolean bbdy;
    private int bbdz = -1;

    public lbe(String string) {
        this(string, -1, true);
    }

    public lbe(String string, int n) {
        this(string, n, true);
    }

    public lbe(String string, int n, boolean bl) {
        this.eyg = string;
        this.bbdx = n;
        this.bbdy = bl;
    }

    public String getText() {
        return this.eyg;
    }

    public void setText(String string) {
        this.eyg = string;
    }

    public int psq() {
        return this.bbdx;
    }

    public boolean psr() {
        return this.bbdy;
    }

    public int mor() {
        return this.bbdz;
    }

    public void cxw(int n) {
        this.bbdz = n;
    }
}

