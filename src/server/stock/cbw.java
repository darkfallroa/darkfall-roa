// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class cbw
extends efr {
    private efr dwO = null;
    private efr dwP = null;
    protected boolean dwQ = true;

    public final efr abj() {
        return this.dwO;
    }

    public final void d(efr efr2) {
        this.dwO = efr2;
    }

    public final efr abk() {
        return this.dwP;
    }

    public final void e(efr efr2) {
        this.dwP = efr2;
    }

    public final boolean abl() {
        return this.dwQ;
    }

    public final void ef(boolean bl2) {
        if (this.dwQ == bl2) {
            return;
        }
        if (!bl2 || this.eDg == null) {
            this.dwQ = bl2;
            return;
        }
        assert (bl2);
        assert (this instanceof bka);
        ((bka)this).OZ();
        this.dwQ = true;
        this.eDg.d(this, this.OX());
    }

    public final boolean abm() {
        return this.OX() == this.abn();
    }

    public final float abn() {
        if (this.dwO != null) {
            return this.dwO.OX();
        }
        return 0.0f;
    }

    public final float abo() {
        if (this.dwP != null) {
            return this.dwP.OX();
        }
        return 0.0f;
    }

    @Override
    public final void reset() {
        this.cK(1.0f);
    }

    public void cK(float f2) {
        assert (this.dwO != null);
        super.reset();
        float f3 = this.abn() * f2;
        this.cL(f3);
    }

    @Override
    public void cL(float f2) {
        if (this.ake == f2) {
            return;
        }
        if (this.eDg == null) {
            this.ake = f2;
            return;
        }
        assert (this.dwO != null);
        assert (this.dwP != null);
        float f3 = this.ake;
        this.ake = f2;
        this.l(f3, this.ake);
        if (this.dwQ) {
            this.eDg.d(this, f3);
        }
    }

    public final void abp() {
        assert (this.dwP != null);
        float f2 = this.dwP.OX() - 4.0f;
        this.cL(f2);
    }

    public final void abq() {
        assert (this.dwO != null);
        float f2 = this.dwO.OX();
        this.cL(f2);
    }

    public final void abr() {
        assert (this.dwP != null);
        float f2 = this.dwP.OX();
        this.cL(f2);
    }

    protected final boolean abs() {
        return nc.bd(this.Type);
    }

    protected final boolean abt() {
        return nc.be(this.Type);
    }

    private void l(float f2, float f3) {
        assert (this.eDg != null);
        float f4 = this.abn();
        if (f3 > f4) {
            if (this.abs() && this.dwQ) {
                ((evm)this.eDg).g(this);
            }
            this.ake = f4;
            return;
        }
        float f5 = this.abo();
        if (f3 < f5) {
            if (this.abt() && this.dwQ) {
                ((evm)this.eDg).a(this);
            }
            this.ake = f5;
        }
    }
}

