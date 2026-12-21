// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fzr {
    public int ResourceType;
    public int aiqc;
    public int aiqd;

    public fzr() {
    }

    public fzr(int n, int n2, int n3) {
        this.ResourceType = n;
        this.aiqc = n2;
        this.aiqd = n3;
    }

    public int lge() {
        return this.aiqc - this.aiqd;
    }

    public boolean lgf() {
        return this.aiqd >= this.aiqc;
    }
}

