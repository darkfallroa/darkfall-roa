// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eni
extends kfp {
    private int bae = -1;
    private int ftm = -1;

    public eni(fxg fxg2) {
        super(fxg2);
        this.k(true);
    }

    public final int aEY() {
        return this.ftm;
    }

    public final boolean qR(int n2) {
        assert (n2 == -1 || n2 >= 0 && n2 <= this.XI()) : n2 + " " + this.XI();
        if (n2 == this.ftm) {
            return false;
        }
        this.bae = n2;
        this.ftm = n2;
        this.zO();
        return true;
    }

    public final boolean q(int n2, boolean bl2) {
        assert (n2 >= 0 && n2 < this.XI());
        return this.qR(bl2 ? n2 : -1);
    }

    @Override
    protected void ah() {
        this.k(false);
        super.ah();
    }

    @Override
    protected void Dm() {
        if (this.ftm >= this.XI()) {
            this.qR(this.XI() - 1);
        }
    }

    @Override
    protected boolean fJ(int n2) {
        return n2 == this.ftm;
    }

    @Override
    protected boolean e(int n2, boolean bl2) {
        assert (kax.nt(bl2));
        return this.qR(n2);
    }

    @Override
    protected boolean bB(boolean bl2) {
        if (this.ftm == -1) {
            return false;
        }
        if (!bl2) {
            boolean bl3 = this.qR(-1);
            assert (bl3);
        }
        return true;
    }

    @Override
    protected boolean bC(boolean bl2) {
        assert (kax.nt(bl2));
        return false;
    }

    @Override
    protected int Dn() {
        return this.ftm;
    }

    @Override
    protected int fK(int n2) {
        assert (kax.Gm(n2));
        return -1;
    }

    @Override
    protected int Do() {
        return this.bae;
    }

    private void k(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

