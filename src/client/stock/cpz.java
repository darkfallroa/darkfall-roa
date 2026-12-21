// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cpz {
    private boolean qrs = false;
    private int qnt = 0;
    private String oia = null;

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
        assert (string != null);
        this.oia = string;
    }

    public cpz gua() {
        assert (this.oia != null);
        cpz cpz2 = new cpz();
        cpz2.aob(this.qrs);
        cpz2.bgu(this.qnt);
        cpz2.setShaderName(this.oia);
        return cpz2;
    }

    public boolean equals(Object object) {
        cpz cpz2;
        if (object instanceof cpz && (cpz2 = (cpz)object).gty() == this.qrs && cpz2.gtz().equalsIgnoreCase(this.oia)) {
            if (this.qrs) {
                return true;
            }
            if (cpz2.gra() == this.qnt) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFShaderItem:");
        stringBuilder.append(" MaterialID=");
        stringBuilder.append(this.qnt);
        stringBuilder.append(" Name='");
        stringBuilder.append(this.oia);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

