// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dzd {
    private int gpt = 0;
    private String qno = null;

    public int grl() {
        return this.gpt;
    }

    public void alc(int n) {
        this.gpt = n;
    }

    public String kfe() {
        return this.qno;
    }

    public void ata(String string) {
        this.qno = string;
    }

    public dzd kff() {
        dzd dzd2 = new dzd();
        dzd2.alc(this.gpt);
        dzd2.ata(this.qno);
        return dzd2;
    }

    public String toString() {
        return "SFSubsetMesh: SubsetID=" + this.gpt + " MeshFileName'" + this.qno + "'";
    }
}

