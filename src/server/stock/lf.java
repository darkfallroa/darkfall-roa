// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class lf
extends alc {
    private final hcz rG = new kmo(this);
    private boolean Initialized;

    public lf(bcs bcs2, String string) {
        this(bcs2, string, bcs2.byg.kbK);
    }

    private lf(bcs bcs2, String string, SFSize sFSize) {
        super(bcs2, string, lf.a(bcs2, sFSize), sFSize);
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

    @Override
    protected boolean e(int n2, int n3) {
        return false;
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private void hF() {
        SFSize sFSize = this.getSize();
        SFPoint sFPoint = lf.a(this.cM(), sFSize);
        this.x(sFPoint);
    }

    private static SFPoint a(bcs bcs2, SFSize sFSize) {
        SFRectangle sFRectangle = bcs2.cN().cvs.Se();
        sFRectangle.X = 0;
        sFRectangle.Y = 0;
        return sFRectangle.getPointToCenter(sFSize);
    }

    private void d(boolean bl2) {
        this.cN().cvs.Si().a(bl2, this.rG);
    }

    static /* synthetic */ void a(lf lf2) {
        lf2.hF();
    }
}

