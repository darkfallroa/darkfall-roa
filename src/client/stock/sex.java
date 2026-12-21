// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public final class sex {
    public final boolean cvcc;
    public final int cvcd;
    public final int cvce;
    public final SFSize cvcf;
    public final SFSize cvcg;

    public sex(boolean bl, int n, int n2, SFSize sFSize, SFSize sFSize2) {
        this.cvcc = bl;
        this.cvcd = n;
        this.cvce = n2;
        this.cvcf = sFSize;
        this.cvcg = sFSize2;
    }

    public static SFRectangle aaa(boolean bl, int n, int n2, int n3, int n4, int n5) {
        if (!bl) {
            return new SFRectangle(n2, n3, n4, n5);
        }
        return new SFRectangle(n3, n - n2 - n4, n5, n4);
    }

    public static SFSize aab(boolean bl, int n, int n2) {
        return bl ? new SFSize(n2, n) : new SFSize(n, n2);
    }

    public SFSize ykg() {
        return new SFSize(this.cvcf.W + this.cvcg.W * this.cvcd, this.cvcf.H + this.cvcg.H * this.cvce);
    }

    public SFSize ykh() {
        SFSize sFSize = this.ykg();
        return sex.aab(this.cvcc, sFSize.W, sFSize.H);
    }

    public SFRectangle abo(int n, int n2, int n3, int n4) {
        return sex.aaa(this.cvcc, this.ykg().W, n, n2, n3, n4);
    }

    public SFPoint abp(int n, int n2, int n3, int n4) {
        SFRectangle sFRectangle = this.abo(n, n2, n3, n4);
        return new SFPoint(sFRectangle.X, sFRectangle.Y);
    }

    public SFPoint arp(int n, int n2) {
        return this.abp(this.aat(SFDimension.HORIZONTAL, n), this.aat(SFDimension.VERTICAL, n2), this.cvcg.W, this.cvcg.H);
    }

    public SFPoint arq(int n, int n2) {
        int n3 = n;
        int n4 = n2;
        if (this.cvcc) {
            n3 = this.ykg().W - 1 - n2;
            n4 = n;
        }
        int n5 = this.aas(SFDimension.HORIZONTAL, n3);
        int n6 = this.aas(SFDimension.VERTICAL, n4);
        if (n5 == -1 || n6 == -1) {
            return null;
        }
        return new SFPoint(n5, n6);
    }

    public int aas(SFDimension sFDimension, int n) {
        int n2;
        int n3 = n - this.cvcf.aaf(sFDimension);
        int n4 = n2 = sFDimension == SFDimension.HORIZONTAL ? this.cvcd : this.cvce;
        if (n3 < 0 || n3 >= n2 * this.cvcg.aaf(sFDimension)) {
            return -1;
        }
        return n3 / this.cvcg.aaf(sFDimension);
    }

    public int aat(SFDimension sFDimension, int n) {
        return this.cvcf.aaf(sFDimension) + n * this.cvcg.aaf(sFDimension);
    }

    public SFSize yki() {
        return this.cvcc ? new SFSize(1 + this.cvce, 1 + this.cvcd) : new SFSize(1 + this.cvcd, 1 + this.cvce);
    }

    public int aau(SFDimension sFDimension, int n) {
        if (!this.cvcc) {
            if (sFDimension == SFDimension.VERTICAL) {
                return n == 0 ? this.cvcf.H : this.cvcg.H;
            }
            return n == 0 ? this.cvcf.W : this.cvcg.W;
        }
        if (sFDimension == SFDimension.HORIZONTAL) {
            return n == 0 ? this.cvcf.H : this.cvcg.H;
        }
        return n == this.cvcd ? this.cvcf.W : this.cvcg.W;
    }

    public int arr(int n, int n2) {
        if (!this.cvcc) {
            return n;
        }
        return this.cvcd - n2;
    }

    public int ars(int n, int n2) {
        if (!this.cvcc) {
            return n2;
        }
        return n;
    }

    public SFSize aab(int n, int n2, int n3, int n4, int n5) {
        int n6 = this.cvcc ? n5 : n2;
        int n7 = this.cvcc ? n2 : n3;
        int n8 = this.cvcc ? n3 : n4;
        int n9 = this.cvcc ? n4 : n5;
        return sex.aab(this.cvcc, n6 + this.cvcg.W * n + n8, n7 + this.cvcf.H + this.cvcg.H * this.cvce + n9);
    }

    public SFPoint art(int n, int n2) {
        SFSize sFSize = this.ykg();
        int n3 = Math.min(this.aat(SFDimension.HORIZONTAL, n), sFSize.W - n2);
        SFRectangle sFRectangle = sex.aaa(this.cvcc, n2, -n3, 0, sFSize.W, sFSize.H);
        return new SFPoint(sFRectangle.X, sFRectangle.Y);
    }
}

