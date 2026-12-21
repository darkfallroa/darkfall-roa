// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hmy
implements aiw {
    private final gru hAf;
    private final boolean ipO;
    private final iya ipP;
    private final iya ipQ;
    private final iya ipR;
    private final iya ipS;
    private final hcz ipT = new lxo(this);
    private final hcz ipU = new lxq(this);
    private final hcz ipV = new lwe(this);

    public hmy(gru gru2, iya iya2, boolean bl2) {
        assert (iya2 != null);
        this.hAf = gru2;
        this.ipP = iya2;
        this.ipO = bl2;
        this.ipS = iya2.bLE().aeg();
        this.ipR = iya2.bLF();
        this.ipQ = iya2.bLF();
        this.d(true);
    }

    public iya bsD() {
        return this.ipQ;
    }

    @Override
    public boolean wT() {
        return this.ipQ.j(this.ipS);
    }

    @Override
    public boolean wU() {
        if (this.ipO) {
            return this.ipQ.j(this.ipR);
        }
        return this.ipQ.j(this.ipP);
    }

    @Override
    public boolean isValid() {
        return true;
    }

    @Override
    public void wV() {
        this.ipP.i(this.ipQ);
    }

    @Override
    public void wW() {
        this.ipQ.i(this.ipS);
    }

    @Override
    public void wX() {
        if (this.ipO) {
            this.ipQ.i(this.ipR);
        }
        this.ipQ.i(this.ipP);
    }

    private void cleanup() {
        this.d(false);
    }

    private void d(boolean bl2) {
        this.ipQ.gO().a(bl2, this.ipT);
        this.ipP.gO().a(bl2, this.ipU);
        this.hAf.aFO().a(bl2, this.ipV);
    }

    static /* synthetic */ boolean a(hmy hmy2) {
        return hmy2.ipO;
    }

    static /* synthetic */ iya b(hmy hmy2) {
        return hmy2.ipQ;
    }

    static /* synthetic */ iya c(hmy hmy2) {
        return hmy2.ipP;
    }

    static /* synthetic */ gru d(hmy hmy2) {
        return hmy2.hAf;
    }

    static /* synthetic */ void e(hmy hmy2) {
        hmy2.cleanup();
    }
}

