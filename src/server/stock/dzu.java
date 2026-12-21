// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dzu {
    private int lh = 0;
    private int dh = 0;

    public dzu(int n2) {
        this.lh = 0;
        this.dh = n2;
    }

    public dzu(int n2, int n3) {
        this.lh = n2;
        this.dh = n3;
    }

    public int wc() {
        return this.lh;
    }

    public int aQ() {
        return this.dh;
    }

    public boolean equals(Object object) {
        dzu dzu2;
        return object instanceof dzu && this.lh == (dzu2 = (dzu)object).wc() && this.dh == dzu2.aQ();
    }

    public String toString() {
        return "SFMaterialKey: SubsetID = " + this.lh + " MaterialID = " + this.dh;
    }
}

