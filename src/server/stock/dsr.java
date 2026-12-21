// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dsr
extends bxz {
    private float eCU = 0.0f;
    private float eCV = 0.0f;
    private float eCW = 0.0f;

    public float aue() {
        return this.eCU;
    }

    public void fd(float f2) {
        this.eCU = f2;
    }

    public float auf() {
        return this.eCV;
    }

    public void fe(float f2) {
        this.eCV = f2;
    }

    public float aug() {
        return this.eCW;
    }

    public void ff(float f2) {
        this.eCW = f2;
    }

    public void xc() {
        if (this.bDJ()) {
            assert (this.bDB() > 0);
            this.eCU += this.eCV;
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" Attribute='");
        stringBuilder.append(this.getAttributeName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected void a(igd igd2) {
        super.a(igd2);
        dsr dsr2 = (dsr)igd2;
        dsr2.fd(this.eCU);
        dsr2.fe(this.eCV);
        dsr2.ff(this.eCW);
    }
}

