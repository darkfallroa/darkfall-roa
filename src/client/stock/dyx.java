// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dyx {
    private int gpt = 0;
    private int qnt = 0;

    public dyx(int n) {
        this.gpt = 0;
        this.qnt = n;
    }

    public dyx(int n, int n2) {
        this.gpt = n;
        this.qnt = n2;
    }

    public int grl() {
        return this.gpt;
    }

    public int gra() {
        return this.qnt;
    }

    public boolean equals(Object object) {
        dyx dyx2;
        return object instanceof dyx && this.gpt == (dyx2 = (dyx)object).grl() && this.qnt == dyx2.gra();
    }

    public String toString() {
        return "SFMaterialKey: SubsetID = " + this.gpt + " MaterialID = " + this.qnt;
    }
}

