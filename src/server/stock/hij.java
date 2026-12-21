// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hij {
    private int lh = 0;
    private String ev = null;

    public int wc() {
        return this.lh;
    }

    public void dK(int n2) {
        this.lh = n2;
    }

    public String bv() {
        return this.ev;
    }

    public void o(String string) {
        this.ev = string;
    }

    public hij bqv() {
        hij hij2 = new hij();
        hij2.dK(this.lh);
        hij2.o(this.ev);
        return hij2;
    }

    public String toString() {
        return "SFSubsetMesh: SubsetID=" + this.lh + " MeshFileName'" + this.ev + "'";
    }
}

