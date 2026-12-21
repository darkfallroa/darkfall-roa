// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class efl
extends kfp {
    private int bae = -1;
    private int fiA = -1;

    public efl(fxg fxg2) {
        super(fxg2);
        this.d(true);
    }

    public final boolean p(int n2, boolean bl2) {
        int n3 = bl2 ? this.fiA : n2;
        return this.aD(n2, n3);
    }

    public final boolean aD(int n2, int n3) {
        assert (n2 == -1 || n2 >= 0 && n2 <= this.XI());
        assert (n3 == -1 || n3 >= 0 && n3 <= this.XI());
        if (n2 == this.bae && n3 == this.fiA) {
            return false;
        }
        this.bae = n2;
        this.fiA = n3;
        this.zO();
        return true;
    }

    @Override
    protected void ah() {
        this.d(false);
        super.ah();
    }

    @Override
    protected void Dm() {
        int n2;
        int n3 = this.bae;
        int n4 = this.XI();
        if (n3 >= n4) {
            n3 = n4 - 1;
        }
        if ((n2 = this.fiA) >= n4) {
            n2 = n4 - 1;
        }
        this.aD(n3, n2);
    }

    @Override
    protected boolean fJ(int n2) {
        int n3 = this.bae;
        int n4 = this.fiA;
        if (n3 > n4) {
            int n5 = n3;
            n3 = n4;
            n4 = n5;
        }
        return n2 >= n3 && n2 <= n4;
    }

    @Override
    protected boolean e(int n2, boolean bl2) {
        return this.p(n2, bl2);
    }

    @Override
    protected boolean bB(boolean bl2) {
        if (this.fiA == -1) {
            return false;
        }
        if (!bl2) {
            boolean bl3 = this.p(-1, false);
            assert (bl3);
        }
        return true;
    }

    @Override
    protected boolean bC(boolean bl2) {
        int n2;
        int n3 = this.bae;
        int n4 = this.fiA;
        if (n3 > n4) {
            n2 = n3;
            n3 = n4;
            n4 = n2;
        }
        if (n3 == 0 && n4 == this.XI() - 1) {
            return false;
        }
        if (!bl2) {
            n2 = this.aD(this.XI() - 1, 0) ? 1 : 0;
            assert (n2 != 0);
        }
        return true;
    }

    @Override
    protected int Dn() {
        return Math.min(this.fiA, this.bae);
    }

    @Override
    protected int fK(int n2) {
        assert (n2 >= 0 && n2 < this.XI());
        int n3 = this.fiA;
        int n4 = this.bae;
        if (n3 > n4) {
            int n5 = n3;
            n3 = n4;
            n4 = n5;
        }
        if (++n2 >= n3 && n2 <= n4) {
            return n2;
        }
        return -1;
    }

    @Override
    protected int Do() {
        return this.bae;
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

