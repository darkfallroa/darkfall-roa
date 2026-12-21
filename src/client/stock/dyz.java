// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dyz {
    private int gpt = -1;
    private boolean qrs = false;
    private int qnt = -1;
    private String oia = null;
    private dyy qnz = null;
    private int aaqr = 0;

    public int grl() {
        return this.gpt;
    }

    public void alc(int n) {
        this.gpt = n;
    }

    public boolean gty() {
        return this.qrs;
    }

    public void aob(boolean bl) {
        this.qrs = bl;
    }

    public int gra() {
        return this.qnt;
    }

    public void bgu(int n) {
        this.qnt = n;
    }

    public String gtz() {
        return this.oia;
    }

    public void setShaderName(String string) {
        this.oia = string;
    }

    public dyy grh() {
        return this.qnz;
    }

    public void aaa(dyy dyy2) {
        this.qnz = dyy2;
    }

    public int kfb() {
        return this.aaqr;
    }

    public void cgq(int n) {
        this.aaqr = n;
    }

    public dyz kfc() {
        assert (this.gpt >= 0);
        assert (this.oia != null);
        dyz dyz2 = new dyz();
        dyz2.alc(this.gpt);
        dyz2.aob(this.qrs);
        dyz2.bgu(this.qnt);
        dyz2.setShaderName(this.oia);
        if (this.qnz != null) {
            dyz2.aaa(this.qnz.kfa());
        }
        dyz2.cgq(this.aaqr);
        return dyz2;
    }

    public boolean equals(Object object) {
        dyz dyz2;
        if (object instanceof dyz && (dyz2 = (dyz)object).grl() == this.gpt && dyz2.gty() == this.qrs && dyz2.gtz().equalsIgnoreCase(this.oia)) {
            if (this.qrs) {
                return true;
            }
            if (dyz2.gra() == this.qnt) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFShader: SubsetID=");
        stringBuilder.append(this.gpt);
        stringBuilder.append(" GlobalShader=");
        stringBuilder.append(this.qrs);
        stringBuilder.append(" MaterialID=");
        stringBuilder.append(this.qnt);
        stringBuilder.append(" Name='");
        stringBuilder.append(this.oia);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

