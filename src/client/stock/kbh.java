// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kbh
extends kbf {
    private int axig;
    private int axih;

    public kbh(lgs lgs2, int n) {
        super(lgs2);
        this.axig = n;
        this.bat(true);
    }

    public final int oyd() {
        return this.axig;
    }

    public final boolean ded(int n) {
        if (n == this.axig) {
            return false;
        }
        this.axig = n;
        return true;
    }

    @Override
    public int oya() {
        return this.axih;
    }

    @Override
    public int oyc() {
        return this.axig * this.axih;
    }

    @Override
    public int dea(int n) {
        assert (n >= 0 && n < this.axih) : n;
        return this.axig;
    }

    @Override
    public int deb(int n) {
        assert (n >= 0 && n < this.axih) : n;
        int n2 = this.axig * n;
        assert (n2 >= 0 && n2 < this.oyc());
        return n2;
    }

    @Override
    public int dec(int n) {
        assert (n >= 0 && n < this.oyc()) : n;
        int n2 = n / this.axig;
        assert (n2 >= 0 && n2 < this.axih);
        return n2;
    }

    @Override
    protected void lzv() {
        int n = this.axid.getSize();
        if (this.axih == n) {
            return;
        }
        this.axih = n;
        super.lzv();
    }

    @Override
    protected void lxh() {
        this.bat(false);
        super.lxh();
    }

    private void bat(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

