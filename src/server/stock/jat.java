// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jat
extends gh {
    private final att aEX;
    private boolean Initialized;
    private eig ftk;

    public jat(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, SFControlButton$Mode sFControlButton$Mode, bjl bjl2, eig eig2) {
        super(hnf2, string, sFPoint, sFSize != null ? sFSize : eig2.ang, sFControlButton$Mode, bjl2);
        this.ftk = eig2;
        this.aEX = new att(this.fvt, (String)null, SFPoint.ZERO, this.getSize(), this.ftk.qw(0));
        this.c(this.aEX);
    }

    public final eig bNX() {
        return this.ftk;
    }

    public final void a(eig eig2) {
        this.ftk = eig2;
        this.aKK();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
        this.aKK();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.aEX.aJ(this.getWidth(), this.getHeight());
    }

    @Override
    protected void aKK() {
        super.aKK();
        int n2 = this.eL() ? 1 : 0;
        lzk lzk2 = this.ftk.qw(n2);
        this.aEX.b(lzk2);
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

