// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ksa {
    private boolean cLJ = false;
    private int dh = 0;
    private String Hj = null;

    public boolean Vj() {
        return this.cLJ;
    }

    public void dt(boolean bl2) {
        this.cLJ = bl2;
    }

    public int aQ() {
        return this.dh;
    }

    public void p(int n2) {
        this.dh = n2;
    }

    public String kG() {
        return this.Hj;
    }

    public void setShaderName(String string) {
        assert (string != null);
        this.Hj = string;
    }

    public ksa cfM() {
        assert (this.Hj != null);
        ksa ksa2 = new ksa();
        ksa2.dt(this.cLJ);
        ksa2.p(this.dh);
        ksa2.setShaderName(this.Hj);
        return ksa2;
    }

    public boolean equals(Object object) {
        ksa ksa2;
        if (object instanceof ksa && (ksa2 = (ksa)object).Vj() == this.cLJ && ksa2.kG().equalsIgnoreCase(this.Hj)) {
            if (this.cLJ) {
                return true;
            }
            if (ksa2.aQ() == this.dh) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFShaderItem:");
        stringBuilder.append(" MaterialID=");
        stringBuilder.append(this.dh);
        stringBuilder.append(" Name='");
        stringBuilder.append(this.Hj);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

