// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kyi
implements ebl {
    private static final int kPt = 8;
    private static final int kPu = 4;
    private static final int kPv = 32;
    private final int hFm;
    private final int bE;
    private final byte[] kPw;
    private final int kPx;

    private static int Ix(int n2) {
        return (n2 + 32 - 1) / 32 * 4;
    }

    public kyi(int n2, int n3, byte[] byArray) {
        assert (n2 >= 0);
        assert (n3 >= 0);
        assert (byArray.length >= kyi.Ix(n2) * n3);
        this.hFm = n2;
        this.bE = n3;
        this.kPw = byArray;
        this.kPx = kyi.Ix(n2);
    }

    public kyi(int n2, int n3, boolean bl2) {
        this(n2, n3, kyi.e(n2, n3, bl2));
    }

    @Override
    public final int getWidth() {
        return this.hFm;
    }

    @Override
    public final int getHeight() {
        return this.bE;
    }

    @Override
    public boolean aA(int n2, int n3) {
        assert (n2 >= 0 && n2 < this.hFm);
        assert (n3 >= 0 && n3 < this.bE);
        int n4 = (this.bE - 1 - n3) * this.kPx + n2 / 8;
        int n5 = 7 - n2 % 8;
        return (this.kPw[n4] & 1 << n5) != 0;
    }

    public void d(int n2, int n3, boolean bl2) {
        int n4 = (this.bE - 1 - n3) * this.kPx + n2 / 8;
        int n5 = 7 - n2 % 8;
        if (bl2) {
            int n6 = n4;
            this.kPw[n6] = (byte)(this.kPw[n6] | 1 << n5);
        } else {
            int n7 = n4;
            this.kPw[n7] = (byte)(this.kPw[n7] & ~(1 << n5));
        }
    }

    public final int R(int n2, boolean bl2) {
        int n3;
        for (n3 = 0; n3 < this.hFm && this.aA(n3, n2) != bl2; ++n3) {
        }
        return n3;
    }

    public final int S(int n2, boolean bl2) {
        int n3;
        for (n3 = 0; n3 < this.bE && this.aA(n2, n3) != bl2; ++n3) {
        }
        return n3;
    }

    private static byte[] e(int n2, int n3, boolean bl2) {
        byte[] byArray = new byte[kyi.Ix(n2) * n3];
        byte by2 = (byte)(bl2 ? -1 : 0);
        for (int i2 = 0; i2 < byArray.length; ++i2) {
            byArray[i2] = by2;
        }
        return byArray;
    }
}

