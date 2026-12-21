// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mae
extends cuz {
    protected boolean lEG = true;
    protected String rX;
    protected int lEH = 0;
    protected String[] lEI = null;
    protected String[] di = null;
    protected int[] lEJ = null;

    public mae() {
        this.fdI = 5633;
    }

    public String[] cuG() {
        return this.lEI;
    }

    public void I(String[] stringArray) {
        this.lEI = stringArray;
    }

    public String[] aR() {
        return this.di;
    }

    public int[] cuH() {
        return this.lEJ;
    }

    public void ac(int[] nArray) {
        this.lEJ = nArray;
    }

    public int cuI() {
        return this.lEH;
    }

    public void Mp(int n2) {
        this.lEH = n2;
    }

    public boolean cuJ() {
        return this.lEG;
    }

    public void pP(boolean bl2) {
        this.lEG = bl2;
    }

    public String getErrorString() {
        return this.rX;
    }
}

