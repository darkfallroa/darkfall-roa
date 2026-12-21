// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.Serializable;

public class niy
implements Serializable {
    mfr[] btov;
    private int ezm = 0;
    private float btow = 0.5f;

    public niy() {
        this.btov = new mfr[this.ezm];
    }

    public niy(int n) {
        this.btov = new mfr[n];
    }

    public void ayc(float f) {
        this.btow = f;
    }

    public void dxx(int n) {
        int n2 = this.btov.length;
        if (n > n2) {
            mfr[] mfrArray = this.btov;
            int n3 = n2 * 3 / 2 + 1;
            if (n3 < n) {
                n3 = n;
            }
            this.btov = new mfr[n3];
            System.arraycopy(mfrArray, 0, this.btov, 0, this.ezm);
        }
    }

    public int size() {
        return this.ezm;
    }

    public void siz() {
        int n = this.btov.length;
        if (this.ezm < n) {
            mfr[] mfrArray = this.btov;
            this.btov = new mfr[this.ezm];
            System.arraycopy(mfrArray, 0, this.btov, 0, this.ezm);
        }
    }

    public boolean aaf(mfr mfr2) {
        this.dxx(this.ezm + 1);
        this.btov[this.ezm++] = mfr2;
        return true;
    }

    public mfr dxy(int n) {
        this.dxz(n);
        return this.btov[n];
    }

    public Object remove(int n) {
        this.dxz(n);
        mfr mfr2 = this.btov[n];
        int n2 = this.ezm - n - 1;
        if (n2 > 0) {
            System.arraycopy(this.btov, n + 1, this.btov, n, n2);
        }
        this.btov[--this.ezm] = null;
        return mfr2;
    }

    public void clear() {
        for (int i = 0; i < this.ezm; ++i) {
            this.btov[i] = null;
        }
        this.ezm = 0;
    }

    public mfr[] sja() {
        mfr[] mfrArray = new mfr[this.ezm];
        System.arraycopy(this.btov, 0, mfrArray, 0, this.ezm);
        return mfrArray;
    }

    private void dxz(int n) {
        if (n >= this.ezm || n < 0) {
            throw new IndexOutOfBoundsException("Index: " + n + ", Size: " + this.ezm);
        }
    }

    public boolean isEmpty() {
        return this.ezm == 0;
    }
}

