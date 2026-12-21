// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bqx {
    private int lh = -1;
    private boolean cLJ = false;
    private int dh = -1;
    private String Hj = null;
    private aca NK = null;
    private int axD = 0;

    public int wc() {
        return this.lh;
    }

    public void dK(int n2) {
        this.lh = n2;
    }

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
        this.Hj = string;
    }

    public aca nb() {
        return this.NK;
    }

    public void a(aca aca2) {
        this.NK = aca2;
    }

    public int wd() {
        return this.axD;
    }

    public void dL(int n2) {
        this.axD = n2;
    }

    public bqx Vk() {
        assert (this.lh >= 0);
        assert (this.Hj != null);
        bqx bqx2 = new bqx();
        bqx2.dK(this.lh);
        bqx2.dt(this.cLJ);
        bqx2.p(this.dh);
        bqx2.setShaderName(this.Hj);
        if (this.NK != null) {
            bqx2.a(this.NK.rZ());
        }
        bqx2.dL(this.axD);
        return bqx2;
    }

    public boolean equals(Object object) {
        bqx bqx2;
        if (object instanceof bqx && (bqx2 = (bqx)object).wc() == this.lh && bqx2.Vj() == this.cLJ && bqx2.kG().equalsIgnoreCase(this.Hj)) {
            if (this.cLJ) {
                return true;
            }
            if (bqx2.aQ() == this.dh) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFShader: SubsetID=");
        stringBuilder.append(this.lh);
        stringBuilder.append(" GlobalShader=");
        stringBuilder.append(this.cLJ);
        stringBuilder.append(" MaterialID=");
        stringBuilder.append(this.dh);
        stringBuilder.append(" Name='");
        stringBuilder.append(this.Hj);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

