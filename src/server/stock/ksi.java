// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ksi
extends ixg {
    public static final int kJi = 50;
    private int kJj = 50;
    public static final int kJk = 50;
    public static final int kJl = 200;
    public static final int kJm = 30000;
    private int kJn = 30000;
    public static final int kJo = 10000;
    public static final int kJp = 100000;

    @Override
    public void a(itp itp2) {
        if (itp2.bJk().getValue() != this.cfN()) {
            this.HU(itp2.bJk().getValue());
            this.cfP();
        }
        if (itp2.bJl().getValue() != this.cfO()) {
            this.HV(itp2.bJl().getValue());
            this.cfP();
        }
    }

    @Override
    public void b(itp itp2) {
        itp2.bJk().l(this.cfN());
        itp2.bJl().l(this.cfO());
    }

    public int cfN() {
        return this.kJj;
    }

    public int HU(int n2) {
        if (n2 < 50) {
            n2 = 50;
        }
        if (n2 > 200) {
            n2 = 200;
        }
        this.kJj = n2;
        return this.kJj;
    }

    public int cfO() {
        return this.kJn;
    }

    public int HV(int n2) {
        if (n2 < 10000) {
            n2 = 10000;
        }
        if (n2 > 100000) {
            n2 = 100000;
        }
        this.kJn = n2;
        return this.kJn;
    }

    private void cfP() {
        hvj hvj2 = this.bLj();
        hvj2.Bb(3);
        hvj2.hD(this.cfN());
        hvj2.Ba(this.cfO());
        this.MessageDelegator.a(hvj2);
    }
}

