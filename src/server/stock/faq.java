// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;

public class faq
extends alc {
    private final hse fTO;
    private final att fTP;
    private boolean Initialized;

    public faq(hnf hnf2, String string, hse hse2) {
        super(hnf2, string, hse2.anf, hse2.iwY.ang);
        this.fTO = hse2;
        att att2 = new att(hnf2, (String)null, SFPoint.ZERO, null, hse2.iwZ);
        this.c(att2);
        this.fTP = new att(hnf2, (String)null, SFPoint.ZERO, null, hse2.iwY);
        this.c(this.fTP);
    }

    public final void ib(boolean bl2) {
        this.fTP.ht(bl2);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cK() {
        assert (this.Initialized);
        super.cK();
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

