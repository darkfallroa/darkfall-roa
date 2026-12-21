// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;

public class hah
extends kdi {
    public final int hQe;
    private int[] hQf;

    public hah(fxg fxg2, int n2) {
        super(fxg2);
        this.hQe = n2;
        this.hQf = new int[0];
        this.k(true);
    }

    public final void L(int[] nArray) {
        assert (nArray.length == this.kkJ.getSize());
        int[] nArray2 = hah.M(nArray);
        if (Arrays.equals(nArray2, this.hQf)) {
            return;
        }
        this.hQf = nArray2;
        this.nh();
    }

    public final int yw(int n2) {
        assert (n2 >= 0 && n2 < this.hQf.length) : n2;
        int n3 = this.hQf[n2];
        int n4 = n2 == 0 ? 0 : this.hQf[n2 - 1];
        int n5 = n3 - n4;
        assert (n5 >= 0);
        return n5;
    }

    public final void bt(int n2, int n3) {
        assert (n2 >= 0 && n2 < this.hQf.length) : n2;
        assert (n3 >= 0);
        int n4 = n3 - this.yw(n2);
        if (n4 == 0) {
            return;
        }
        int n5 = n2;
        while (n5 < this.hQf.length) {
            int n6 = n5++;
            this.hQf[n6] = this.hQf[n6] + n4;
        }
        this.nh();
    }

    @Override
    public int aEI() {
        return this.hQf.length;
    }

    @Override
    public int aEJ() {
        int n2 = this.hQf.length;
        if (n2 == 0) {
            return 0;
        }
        return this.hQf[n2 - 1];
    }

    @Override
    public int qL(int n2) {
        assert (n2 >= 0 && n2 < this.hQf.length) : n2;
        int n3 = n2 == 0 ? 0 : this.hQf[n2 - 1];
        return this.hQf[n2] - n3;
    }

    @Override
    public int qM(int n2) {
        int n3;
        assert (n2 >= 0 && n2 < this.aEI());
        int n4 = n3 = n2 == 0 ? 0 : this.hQf[n2 - 1];
        assert (n3 >= 0 && n3 <= this.aEJ());
        return n3;
    }

    @Override
    public int qN(int n2) {
        assert (n2 >= 0 && n2 < this.aEJ());
        int n3 = 0;
        int n4 = 0;
        int n5 = this.hQf.length;
        while (n4 < n5) {
            if (this.hQf[n3] > n2) {
                n5 = n3;
            } else {
                n4 = n3 + 1;
            }
            n3 = (n4 + n5) / 2;
        }
        assert (n3 >= 0 && n3 < this.aEI());
        return n3;
    }

    @Override
    protected void ah() {
        this.k(false);
        super.ah();
    }

    @Override
    protected void nh() {
        int n2 = this.kkJ.getSize();
        if (n2 == this.hQf.length) {
            return;
        }
        int[] nArray = new int[n2];
        System.arraycopy(this.hQf, 0, nArray, 0, Math.min(this.hQf.length, nArray.length));
        int n3 = this.hQf.length == 0 ? 0 : this.hQf[this.hQf.length - 1];
        for (int i2 = this.hQf.length; i2 < nArray.length; ++i2) {
            nArray[i2] = n3 += this.hQe;
        }
        this.hQf = nArray;
        super.nh();
    }

    private static int[] M(int[] nArray) {
        int[] nArray2 = new int[nArray.length];
        int n2 = 0;
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            nArray2[i2] = n2 += nArray[i2];
        }
        return nArray2;
    }

    private void k(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

