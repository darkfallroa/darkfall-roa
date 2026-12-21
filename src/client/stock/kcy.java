// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kcy
extends kco {
    private int axqd = -1;
    private int axqi = -1;

    public kcy(lgs lgs2) {
        super(lgs2);
        this.bat(true);
    }

    public final int pca() {
        return this.axqi;
    }

    public final boolean dem(int n) {
        assert (n == -1 || n >= 0 && n <= this.pbx()) : n + " " + this.pbx();
        this.axqd = n;
        this.axqi = n;
        this.pbu();
        return true;
    }

    public final boolean abl(int n, boolean bl) {
        assert (n >= 0 && n < this.pbx());
        return this.dem(bl ? n : -1);
    }

    @Override
    protected void lxh() {
        this.bat(false);
        super.lxh();
    }

    @Override
    protected void pbt() {
        if (this.axqi >= this.pbx()) {
            this.dem(this.pbx() - 1);
        }
    }

    @Override
    protected boolean dej(int n) {
        return n == this.axqi;
    }

    @Override
    protected boolean abj(int n, boolean bl) {
        assert (nfe.bpc(bl));
        return this.dem(n);
    }

    @Override
    protected boolean bfi(boolean bl) {
        if (this.axqi == -1) {
            return false;
        }
        if (!bl) {
            boolean bl2 = this.dem(-1);
            assert (bl2);
        }
        return true;
    }

    @Override
    protected boolean bfj(boolean bl) {
        assert (nfe.bpc(bl));
        return false;
    }

    @Override
    protected int pbv() {
        return this.axqi;
    }

    @Override
    protected int dek(int n) {
        assert (nfe.dwt(n));
        return -1;
    }

    @Override
    protected int pbw() {
        return this.axqd;
    }

    private void bat(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

