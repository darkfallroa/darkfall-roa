// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;

public class bqc {
    public final dlm cLd;
    protected eqi cLe;

    public bqc(dlm dlm2) {
        this.cLd = dlm2;
    }

    public void b(int n2, int n3, int n4, int n5) {
        int n6 = this.cLd.e(SFDimension.HORIZONTAL).qM(n3);
        int n7 = this.cLd.e(SFDimension.VERTICAL).qM(n2);
        int n8 = this.cLd.e(SFDimension.HORIZONTAL).aEJ();
        for (int i2 = n2; i2 <= n4; ++i2) {
            int n9 = this.cLd.e(SFDimension.VERTICAL).qL(i2);
            this.a(n2, n3, i2, n5, n6, n7, n8, n9);
            n7 += n9;
        }
    }

    public void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        for (int i2 = n3; i2 <= n5; ++i2) {
            int n10 = this.cLd.e(SFDimension.HORIZONTAL).qL(i2);
            this.b(n2, n3, n4, i2, n6, n7, n8, n9);
            n6 += n10;
        }
    }

    public void b(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        this.cLe = this.cLd.aq(n4 - n2, n5 - n3);
        if (this.cLe != null) {
            this.cLe.f(n6, n7, n8, n9);
        }
    }
}

