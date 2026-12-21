// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;

public class kbi
extends kbf {
    public final int axij;
    private int[] axik;

    public kbi(lgs lgs2, int n) {
        super(lgs2);
        this.axij = n;
        this.axik = new int[0];
        this.bat(true);
    }

    public final void acm(int[] nArray) {
        assert (nArray.length == this.axid.getSize());
        int[] nArray2 = kbi.acn(nArray);
        if (Arrays.equals(nArray2, this.axik)) {
            return;
        }
        this.axik = nArray2;
        this.lzv();
    }

    public final int dee(int n) {
        assert (n >= 0 && n < this.axik.length) : n;
        int n2 = this.axik[n];
        int n3 = n == 0 ? 0 : this.axik[n - 1];
        int n4 = n2 - n3;
        assert (n4 >= 0);
        return n4;
    }

    public final void aho(int n, int n2) {
        assert (n >= 0 && n < this.axik.length) : n;
        assert (n2 >= 0);
        int n3 = n2 - this.dee(n);
        if (n3 == 0) {
            return;
        }
        int n4 = n;
        while (n4 < this.axik.length) {
            int n5 = n4++;
            this.axik[n5] = this.axik[n5] + n3;
        }
        this.lzv();
    }

    @Override
    public int oya() {
        return this.axik.length;
    }

    @Override
    public int oyc() {
        int n = this.axik.length;
        if (n == 0) {
            return 0;
        }
        return this.axik[n - 1];
    }

    @Override
    public int dea(int n) {
        assert (n >= 0 && n < this.axik.length) : n;
        int n2 = n == 0 ? 0 : this.axik[n - 1];
        return this.axik[n] - n2;
    }

    @Override
    public int deb(int n) {
        int n2;
        assert (n >= 0 && n < this.oya());
        int n3 = n2 = n == 0 ? 0 : this.axik[n - 1];
        assert (n2 >= 0 && n2 <= this.oyc());
        return n2;
    }

    @Override
    public int dec(int n) {
        assert (n >= 0 && n < this.oyc());
        int n2 = 0;
        int n3 = 0;
        int n4 = this.axik.length;
        while (n3 < n4) {
            if (this.axik[n2] > n) {
                n4 = n2;
            } else {
                n3 = n2 + 1;
            }
            n2 = (n3 + n4) / 2;
        }
        assert (n2 >= 0 && n2 < this.oya());
        return n2;
    }

    @Override
    protected void lxh() {
        this.bat(false);
        super.lxh();
    }

    @Override
    protected void lzv() {
        int n = this.axid.getSize();
        if (n == this.axik.length) {
            return;
        }
        int[] nArray = new int[n];
        System.arraycopy(this.axik, 0, nArray, 0, Math.min(this.axik.length, nArray.length));
        int n2 = this.axik.length == 0 ? 0 : this.axik[this.axik.length - 1];
        for (int i = this.axik.length; i < nArray.length; ++i) {
            nArray[i] = n2 += this.axij;
        }
        this.axik = nArray;
        super.lzv();
    }

    private static int[] acn(int[] nArray) {
        int[] nArray2 = new int[nArray.length];
        int n = 0;
        for (int i = 0; i < nArray.length; ++i) {
            nArray2[i] = n += nArray[i];
        }
        return nArray2;
    }

    private void bat(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

