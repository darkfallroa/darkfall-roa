// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class cdz
extends lx {
    private final ask dzW;
    private final hcz dzX;
    private final gh dax;
    private final double dzY;
    private final double dzZ;
    private final boolean dAa;
    private final double KW;
    private final hcz dAb = new iwo(this);
    private boolean Initialized;
    private jfq dAc;
    private double dAd;
    private double dAe;

    public cdz(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, ask ask2, eig eig2, double d2, double d3, boolean bl2, double d4, double d5, hcz hcz2) {
        super(hnf2, string, sFPoint, sFSize != null ? sFSize : eig2.ang, ask2.Tm.cvK);
        assert (d2 <= d4);
        assert (d4 <= d3);
        this.dzW = ask2;
        this.dzY = d2;
        this.dzZ = d3;
        this.dAa = bl2;
        this.KW = d5;
        this.dzX = hcz2;
        this.dAd = d4;
        this.dax = new jat(hnf2, null, SFPoint.ZERO, sFSize, SFControlButton$Mode.Toggle, ask2.Tm, eig2);
        this.c(this.dax);
    }

    public final double aci() {
        return this.dAd;
    }

    public final void U(double d2) {
        if (this.dAd == d2) {
            return;
        }
        this.dAd = d2;
        if (this.Initialized) {
            this.acj();
        }
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.k(true);
        this.Initialized = true;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.k(false);
        super.B();
        this.Initialized = false;
    }

    protected void acj() {
        this.dzX.w();
    }

    @Override
    protected void ia() {
        this.U(this.dAc.aci());
    }

    @Override
    protected void ib() {
        this.U(this.dAe);
    }

    @Override
    protected eqi ic() {
        SFSize sFSize = new SFSize(16, 64);
        SFPoint sFPoint = new SFPoint((this.getWidth() - sFSize.W) / 2, this.getHeight());
        sFPoint = this.fvt.iqK.b(this, sFPoint);
        this.dAc = new jfq(this.fvt, null, sFPoint, sFSize, this.dzW.baf, this.dzY, this.dzZ, this.dAa, this.dAd, this.KW, this.dAb);
        return this.dAc;
    }

    @Override
    protected void J(boolean bl2) {
        if (bl2) {
            this.dAe = this.dAd;
        }
        this.dax.p(bl2);
        super.J(bl2);
    }

    private void k(boolean bl2) {
        assert (kax.nt(bl2));
    }

    static /* synthetic */ jfq a(cdz cdz2) {
        return cdz2.dAc;
    }
}

