// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFScrollMode;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public abstract class dlm
extends ggb {
    private final hcz evd = new ilg(this);
    private final eys eve = new eys();
    private final kdi[] evf;
    private final lgp evg = new lgp();
    private boolean Initialized;
    private SFPoint evh;

    public dlm(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, lxi lxi2, kdi[] kdiArray) {
        super(hnf2, string, sFPoint, sFSize, lxi2.Vh);
        assert (kdiArray != null);
        assert (kdiArray.length == SFDimension.values().length);
        assert (kdiArray[SFDimension.HORIZONTAL.ordinal()] != null);
        assert (kdiArray[SFDimension.VERTICAL.ordinal()] != null);
        this.evf = kdiArray;
    }

    public final kdi e(SFDimension sFDimension) {
        return this.evf[sFDimension.ordinal()];
    }

    public final gve aqV() {
        return this.eve;
    }

    public final int c(SFDimension sFDimension, int n2) {
        if (n2 < 0 || n2 >= this.evf[sFDimension.ordinal()].aEJ()) {
            return -1;
        }
        int n3 = this.evf[sFDimension.ordinal()].qN(n2);
        assert (n3 >= 0 && n3 < this.evf[sFDimension.ordinal()].aEI());
        return n3;
    }

    public final int d(SFDimension sFDimension, int n2) {
        assert (n2 >= 0 && n2 < this.evf[sFDimension.ordinal()].aEI());
        return this.evf[sFDimension.ordinal()].qM(n2);
    }

    public final SFPoint p(SFPoint sFPoint) {
        int n2 = this.c(SFDimension.HORIZONTAL, sFPoint.X);
        int n3 = this.c(SFDimension.VERTICAL, sFPoint.Y);
        if (n2 == -1 || n3 == -1) {
            return null;
        }
        assert (n2 >= 0 && n2 < this.evf[SFDimension.HORIZONTAL.ordinal()].aEI());
        assert (n3 >= 0 && n3 < this.evf[SFDimension.VERTICAL.ordinal()].aEI());
        return new SFPoint(n2, n3);
    }

    public final SFPoint q(SFPoint sFPoint) {
        assert (sFPoint.X >= 0 && sFPoint.X < this.evf[SFDimension.HORIZONTAL.ordinal()].aEI());
        assert (sFPoint.Y >= 0 && sFPoint.Y < this.evf[SFDimension.VERTICAL.ordinal()].aEI());
        int n2 = this.evf[SFDimension.HORIZONTAL.ordinal()].qM(sFPoint.X);
        int n3 = this.evf[SFDimension.VERTICAL.ordinal()].qM(sFPoint.Y);
        return new SFPoint(n2, n3);
    }

    public final int f(SFDimension sFDimension) {
        if (this.evh == null) {
            return -1;
        }
        return this.evh.getCoordinate(sFDimension);
    }

    public final int a(SFDimension sFDimension, int n2) {
        return this.evf[sFDimension.ordinal()].qL(n2);
    }

    public final int a(SFDimension sFDimension, SFDirection1D sFDirection1D, SFScrollMode sFScrollMode, int n2) {
        assert (sFDirection1D == SFDirection1D.FORWARD || sFDirection1D == SFDirection1D.BACKWARD);
        assert (n2 >= 0 && n2 < this.e(SFDimension.VERTICAL).aEI());
        int n3 = this.e(SFDimension.VERTICAL).aEI();
        block0 : switch (sFScrollMode) {
            case LINE: {
                if (sFDirection1D == SFDirection1D.FORWARD) {
                    if (n2 >= n3 - 1) break;
                    ++n2;
                    break;
                }
                if (n2 <= 0) break;
                --n2;
                break;
            }
            case PAGE: {
                int n4;
                int n5;
                int n6 = this.l(sFDimension);
                int n7 = n5 = this.d(sFDimension, n2);
                while ((n4 = this.b(sFDimension, sFDirection1D, n7)) != n7) {
                    n7 = n4;
                    n4 = n7 - n5;
                    assert (Math.signum(n4) == Math.signum(sFDirection1D.SignValue));
                    assert (Math.signum(n4 *= sFDirection1D.SignValue) == 1.0f);
                    if (n4 >= n6) break block0;
                    if (sFDirection1D == SFDirection1D.FORWARD) {
                        if (n2 >= n3 - 1) break block0;
                        ++n2;
                        continue;
                    }
                    if (n2 <= 0) break block0;
                    --n2;
                }
                break;
            }
            case END: {
                n2 = sFDirection1D == SFDirection1D.BACKWARD ? 0 : n3 - 1;
                break;
            }
            default: {
                assert (false) : sFScrollMode;
                break;
            }
        }
        return n2;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.k(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.k(false);
        super.B();
        assert (this.eve.isEmpty());
        this.Initialized = false;
    }

    @Override
    protected int a(SFDimension sFDimension, SFDirection1D sFDirection1D, int n2) {
        int n3 = this.evf[sFDimension.ordinal()].aEI();
        if (n3 == 0) {
            return 0;
        }
        int n4 = this.evf[sFDimension.ordinal()].aEJ();
        if (n4 == 0) {
            return 0;
        }
        if (n2 >= n4) {
            n2 = n4 - 1;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        int n5 = this.evf[sFDimension.ordinal()].qN(n2);
        assert (n5 >= 0 && n5 < n3);
        switch (sFDirection1D) {
            case BACKWARD: {
                if (n5 <= 0) break;
                --n5;
                break;
            }
            case FORWARD: {
                if (n5 + 1 >= n3) break;
                ++n5;
                break;
            }
        }
        return this.evf[sFDimension.ordinal()].qM(n5);
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
    }

    @Override
    protected void yo() {
        assert (this.Initialized);
        super.yo();
        this.aqW();
        this.refresh();
    }

    @Override
    protected void cI() {
        assert (this.Initialized);
        super.cI();
        this.aqW();
    }

    @Override
    protected void G() {
        assert (this.Initialized);
        super.G();
        if (this.evh == null) {
            return;
        }
        if (this.fvt.btn()) {
            this.eve.aKM();
        }
    }

    @Override
    protected void cJ() {
        assert (this.Initialized);
        super.cJ();
    }

    @Override
    protected void dj() {
        assert (this.Initialized);
        super.dj();
        this.aqW();
    }

    @Override
    protected void nh() {
        int n2;
        int n3;
        assert (this.Initialized);
        super.nh();
        for (kdi kdi2 : this.evf) {
            kdi2.refresh();
        }
        this.aJ(this.e(SFDimension.HORIZONTAL).aEJ(), this.e(SFDimension.VERTICAL).aEJ());
        SFRectangle sFRectangle = this.aoS();
        SFDimension[] sFDimensionArray = SFDimension.values();
        int n4 = sFDimensionArray.length;
        for (n3 = 0; n3 < n4; ++n3) {
            int n5;
            SFDimension sFDimension = sFDimensionArray[n3];
            int n6 = sFRectangle.getCoordinate(sFDimension);
            int n7 = sFRectangle.getExtent(sFDimension);
            if (n6 < 0) {
                n7 += n6;
                n6 = 0;
            }
            if (n6 > (n5 = this.e(sFDimension).aEJ())) {
                return;
            }
            assert (n7 >= 0);
            if (n6 + n7 > n5) {
                n7 = n5 - n6;
            }
            sFRectangle.setCoordinate(sFDimension, n6);
            sFRectangle.setExtent(sFDimension, n7);
            assert (sFRectangle.W >= 0);
            assert (sFRectangle.H >= 0);
        }
        if (sFRectangle.W == 0 || sFRectangle.H == 0) {
            return;
        }
        int n8 = this.e(SFDimension.HORIZONTAL).aEI() == 0 ? 0 : this.e(SFDimension.HORIZONTAL).qN(sFRectangle.X);
        int n9 = n4 = sFRectangle.W == 0 ? n8 : this.e(SFDimension.HORIZONTAL).qN(sFRectangle.X + sFRectangle.W - 1);
        assert (n4 >= n8);
        n3 = this.e(SFDimension.VERTICAL).aEI() == 0 ? 0 : this.e(SFDimension.VERTICAL).qN(sFRectangle.Y);
        int n10 = n2 = sFRectangle.H == 0 ? n3 : this.e(SFDimension.VERTICAL).qN(sFRectangle.Y + sFRectangle.H - 1);
        assert (n2 >= n3);
        this.a(n3, n8, n2, n4);
        if (!sFRectangle.isEmpty()) {
            bqc bqc2 = this.D();
            bqc2.b(n3, n8, n2, n4);
        }
        this.aqW();
    }

    protected void a(int n2, int n3, int n4, int n5) {
        int n6;
        int n7;
        assert (this.Initialized);
        int n8 = this.evg.getRowCount();
        int n9 = n4 - n2 + 1;
        int n10 = n8 == 0 ? 0 : this.evg.Od();
        int n11 = n5 - n3 + 1;
        int n12 = Math.min(n9, n8);
        int n13 = Math.min(n11, n10);
        for (n7 = 0; n7 < n12; ++n7) {
            for (n6 = n11; n6 < n10; ++n6) {
                this.as(n7, n6);
            }
        }
        for (n7 = n9; n7 < n8; ++n7) {
            for (n6 = 0; n6 < n13; ++n6) {
                this.as(n7, n6);
            }
        }
        for (n7 = n9; n7 < n8; ++n7) {
            for (n6 = n11; n6 < n10; ++n6) {
                this.as(n7, n6);
            }
        }
        this.evg.resize(n9, n11);
        for (n7 = 0; n7 < n12; ++n7) {
            for (n6 = n10; n6 < n11; ++n6) {
                this.ar(n7, n6);
            }
        }
        for (n7 = n8; n7 < n9; ++n7) {
            for (n6 = 0; n6 < n13; ++n6) {
                this.ar(n7, n6);
            }
        }
        for (n7 = n8; n7 < n9; ++n7) {
            for (n6 = n10; n6 < n11; ++n6) {
                this.ar(n7, n6);
            }
        }
    }

    protected abstract eqi b(int var1, int var2);

    protected abstract bqc D();

    protected final eqi aq(int n2, int n3) {
        return (eqi)this.evg.bz(n2, n3);
    }

    private void aqW() {
        SFPoint sFPoint;
        if (!this.aGp()) {
            sFPoint = null;
        } else {
            SFPoint sFPoint2 = this.aFW();
            sFPoint = this.p(sFPoint2);
        }
        if (eoq.f(sFPoint, this.evh)) {
            return;
        }
        this.evh = sFPoint;
        this.refresh();
    }

    private void ar(int n2, int n3) {
        eqi eqi2 = this.b(n2, n3);
        this.evg.a(n2, n3, eqi2);
        if (eqi2 != null) {
            this.c(eqi2);
        }
    }

    private void as(int n2, int n3) {
        eqi eqi2 = (eqi)this.evg.bz(n2, n3);
        if (eqi2 != null) {
            eqi2.remove();
        }
    }

    private void k(boolean bl2) {
        for (kdi kdi2 : this.evf) {
            kdi2.bXk().a(bl2, this.evd);
        }
    }
}

