// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ffl
extends gzf {
    private boolean Initialized;

    public ffl(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, hay hay2, boolean bl2, boolean bl3) {
        this(bcs2, string, sFPoint, sFSize, hay2, ffl.a(bcs2, hay2.hRd, bl2, bl3));
    }

    public ffl(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, hay hay2, aug aug2) {
        super((hnf)bcs2, string, sFPoint, sFSize, hay2, aug2);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    private static aug a(bcs bcs2, eps eps2, boolean bl2, boolean bl3) {
        azz azz2 = new azz(bcs2, null, SFPoint.ZERO, new SFSize(0, eps2.fvi), eps2, bl2, bl3);
        return azz2;
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

