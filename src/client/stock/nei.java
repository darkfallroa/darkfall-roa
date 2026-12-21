// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nei
implements ndd {
    private static final int bopd = 8;
    private static final int bope = 4;
    private static final int bopf = 32;
    private final int bopg;
    private final int boph;
    private final byte[] bopi;
    private final int bopj;

    private static int dwa(int n) {
        return (n + 32 - 1) / 32 * 4;
    }

    public nei(int n, int n2, byte[] byArray) {
        assert (n >= 0);
        assert (n2 >= 0);
        assert (byArray.length >= nei.dwa(n) * n2);
        this.bopg = n;
        this.boph = n2;
        this.bopi = byArray;
        this.bopj = nei.dwa(n);
    }

    public nei(int n, int n2, boolean bl) {
        this(n, n2, nei.aaj(n, n2, bl));
    }

    @Override
    public final int ovt() {
        return this.bopg;
    }

    @Override
    public final int ovu() {
        return this.boph;
    }

    @Override
    public boolean ajn(int n, int n2) {
        assert (n >= 0 && n < this.bopg);
        assert (n2 >= 0 && n2 < this.boph);
        int n3 = (this.boph - 1 - n2) * this.bopj + n / 8;
        int n4 = 7 - n % 8;
        return (this.bopi[n3] & 1 << n4) != 0;
    }

    public void aai(int n, int n2, boolean bl) {
        int n3 = (this.boph - 1 - n2) * this.bopj + n / 8;
        int n4 = 7 - n % 8;
        if (bl) {
            int n5 = n3;
            this.bopi[n5] = (byte)(this.bopi[n5] | 1 << n4);
        } else {
            int n6 = n3;
            this.bopi[n6] = (byte)(this.bopi[n6] & ~(1 << n4));
        }
    }

    public final int aby(int n, boolean bl) {
        int n2;
        for (n2 = 0; n2 < this.bopg && this.ajn(n2, n) != bl; ++n2) {
        }
        return n2;
    }

    public final int abz(int n, boolean bl) {
        int n2;
        for (n2 = 0; n2 < this.boph && this.ajn(n, n2) != bl; ++n2) {
        }
        return n2;
    }

    private static byte[] aaj(int n, int n2, boolean bl) {
        byte[] byArray = new byte[nei.dwa(n) * n2];
        byte by = (byte)(bl ? -1 : 0);
        for (int i = 0; i < byArray.length; ++i) {
            byArray[i] = by;
        }
        return byArray;
    }
}

