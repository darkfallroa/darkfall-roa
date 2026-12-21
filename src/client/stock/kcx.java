// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kcx
extends kco {
    private int axqd = -1;
    private int axqg = -1;

    public kcx(lgs lgs2) {
        super(lgs2);
        this.bal(true);
    }

    public final boolean abk(int n, boolean bl) {
        int n2 = bl ? this.axqg : n;
        return this.ahs(n, n2);
    }

    public final boolean ahs(int n, int n2) {
        assert (n == -1 || n >= 0 && n <= this.pbx());
        assert (n2 == -1 || n2 >= 0 && n2 <= this.pbx());
        if (n == this.axqd && n2 == this.axqg) {
            return false;
        }
        this.axqd = n;
        this.axqg = n2;
        this.pbu();
        return true;
    }

    @Override
    protected void lxh() {
        this.bal(false);
        super.lxh();
    }

    @Override
    protected void pbt() {
        int n;
        int n2 = this.axqd;
        int n3 = this.pbx();
        if (n2 >= n3) {
            n2 = n3 - 1;
        }
        if ((n = this.axqg) >= n3) {
            n = n3 - 1;
        }
        this.ahs(n2, n);
    }

    @Override
    protected boolean dej(int n) {
        int n2 = this.axqd;
        int n3 = this.axqg;
        if (n2 > n3) {
            int n4 = n2;
            n2 = n3;
            n3 = n4;
        }
        return n >= n2 && n <= n3;
    }

    @Override
    protected boolean abj(int n, boolean bl) {
        return this.abk(n, bl);
    }

    @Override
    protected boolean bfi(boolean bl) {
        if (this.axqg == -1) {
            return false;
        }
        if (!bl) {
            boolean bl2 = this.abk(-1, false);
            assert (bl2);
        }
        return true;
    }

    @Override
    protected boolean bfj(boolean bl) {
        int n;
        int n2 = this.axqd;
        int n3 = this.axqg;
        if (n2 > n3) {
            n = n2;
            n2 = n3;
            n3 = n;
        }
        if (n2 == 0 && n3 == this.pbx() - 1) {
            return false;
        }
        if (!bl) {
            n = this.ahs(this.pbx() - 1, 0) ? 1 : 0;
            assert (n != 0);
        }
        return true;
    }

    @Override
    protected int pbv() {
        return Math.min(this.axqg, this.axqd);
    }

    @Override
    protected int dek(int n) {
        assert (n >= 0 && n < this.pbx());
        int n2 = this.axqg;
        int n3 = this.axqd;
        if (n2 > n3) {
            int n4 = n2;
            n2 = n3;
            n3 = n4;
        }
        if (++n >= n2 && n <= n3) {
            return n;
        }
        return -1;
    }

    @Override
    protected int pbw() {
        return this.axqd;
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

