// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hhc
extends hge {
    public static final int akve = 0;
    public static final int akvf = 1;
    public static final int akvg = 2;
    public static final int akvh = 3;
    private String akvi = "No Status Message";
    private String akvj = "No title";
    private boolean akvk = false;
    private int ajwp = 0;
    public boolean akvl = true;
    public int akvm = 0;
    public int akvn = 0;

    hhc() {
        super(4098);
    }

    public String lvz() {
        return this.akvi;
    }

    public void ayd(String string) {
        this.akvi = string;
    }

    public String lwa() {
        return this.akvj;
    }

    public void aye(String string) {
        this.akvj = string;
    }

    public boolean lwb() {
        return this.akvk;
    }

    public void bak(boolean bl) {
        this.akvk = bl;
    }

    public int log() {
        return this.ajwp;
    }

    public void ctw(int n) {
        this.ajwp = n;
    }

    @Override
    public String toString() {
        return "<HTML><B>" + this.akvj + " :</B> " + this.akvi + "</HTML>";
    }
}

