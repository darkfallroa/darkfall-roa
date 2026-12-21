// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bqb
extends ezg {
    private int JK = 0;
    private int NF = 0;

    public int ll() {
        return this.JK;
    }

    public void bC(int n2) {
        this.JK = n2;
    }

    public int Vf() {
        return this.NF;
    }

    public void iP(int n2) {
        this.NF = n2;
    }

    public boolean equals(Object object) {
        if (object instanceof bqb) {
            bqb bqb2 = (bqb)object;
            if (this.dzL != bqb2.acb()) {
                return false;
            }
            if (this.JK != bqb2.ll()) {
                return false;
            }
            return this.NF == bqb2.Vf();
        }
        return false;
    }

    @Override
    public boolean a(bga bga2) {
        assert (this.JK > 0);
        assert (this.NF > 0);
        keb keb2 = bga2.LI();
        switch (this.JK) {
            case 1: {
                if (this.dzL) {
                    return this.NF != keb2.bXH();
                }
                return this.NF == keb2.bXH();
            }
            case 2: {
                if (this.dzL) {
                    return this.NF != keb2.bXI();
                }
                return this.NF == keb2.bXI();
            }
            case 3: {
                if (this.dzL) {
                    return this.NF != keb2.bBF();
                }
                return this.NF == keb2.bBF();
            }
            case 4: {
                if (this.dzL) {
                    return this.NF != keb2.aYG();
                }
                return this.NF == keb2.aYG();
            }
            case 5: {
                if (this.dzL) {
                    return this.NF != keb2.aYH();
                }
                return this.NF == keb2.aYH();
            }
            case 6: {
                if (this.dzL) {
                    return this.NF != keb2.bXJ();
                }
                return this.NF == keb2.bXJ();
            }
            case 7: {
                if (this.dzL) {
                    return this.NF != keb2.bXK();
                }
                return this.NF == keb2.bXK();
            }
        }
        return false;
    }

    @Override
    public String toString() {
        assert (this.JK > 0);
        assert (this.NF > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFObjectStateRequirement: ");
        stringBuilder.append(super.toString());
        stringBuilder.append(" Mode='");
        stringBuilder.append(bwm.jL(this.JK));
        stringBuilder.append("' ModeValue='");
        stringBuilder.append(bwm.N(this.JK, this.NF));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected void a(ezg ezg2) {
        super.a(ezg2);
        bqb bqb2 = (bqb)ezg2;
        bqb2.bC(this.JK);
        bqb2.iP(this.NF);
    }
}

