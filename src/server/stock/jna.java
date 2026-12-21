// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jna
extends fwe {
    private int bli;
    private boolean jKN;
    private int dI;

    public jna() {
        this.fdI = 524;
    }

    public boolean bSv() {
        return this.jKN;
    }

    public void ni(boolean bl2) {
        this.jKN = bl2;
    }

    public int bSw() {
        return this.bli;
    }

    public void FA(int n2) {
        this.bli = n2;
    }

    public int aoT() {
        return this.dI;
    }

    public void FB(int n2) {
        this.dI = n2;
    }

    @Override
    public String toString() {
        return "LoadCount = " + this.bli + ", TotalCount = " + this.dI + ", AllLoaded = " + this.jKN;
    }
}

