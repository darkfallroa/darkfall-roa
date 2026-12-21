// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hbn
extends hfa {
    public final bmw hRv;
    private final kii Wd;
    private final gh hRw;
    private boolean Initialized;

    public hbn(bcs bcs2, String string, hbe hbe2, hcz hcz2) {
        this(bcs2, string, SFPoint.ZERO, bcs2.byg.kfV, bcs2.end, hbe2, hcz2);
    }

    private hbn(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, tu tu2, hbe hbe2, hcz hcz2) {
        super((hnf)bcs2, string, sFPoint, sFSize, tu2);
        this.bpq();
        this.Wd = new ksk(hcz2);
        int n2 = bcs2.byg.kfW.X;
        int n3 = bcs2.byg.kfW.Y;
        this.hRv = new bmw(bcs2, null, new SFPoint(n2, n3), new SFSize(sFSize.W - bcs2.byg.kfW.X * 2, bcs2.byg.kdO.H), this.cM().bys, 0.0, 0.0, 0.0, hbe2);
        this.c(this.hRv);
        n3 += this.hRv.getHeight();
        bcs2.byg.getClass();
        this.hRw = new bua(this.fvt, null, new SFPoint((this.getWidth() - bcs2.byg.kfY.W) / 2, n3 += 10), bcs2.byg.kfY, SFControlButton$Mode.Click, this.cM().kDZ, eab.eRp.h());
        this.hRw.eB().a(true, hcz2);
        this.c(this.hRw);
        n3 += this.hRw.getHeight();
        this.rk(n3 += bcs2.byg.kfW.Y);
    }

    public final void c(double d2, double d3) {
        this.hRv.a(d2, d2, d3);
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

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    private void d(boolean bl2) {
        this.a(bl2, this.Wd, 27, SFKeyModifier.SetOfNone);
    }
}

