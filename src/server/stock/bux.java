// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.util.SFDimension;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class bux
extends ggb {
    private final gqe cRQ;
    private final lxj cRR;
    private final hcz cRS = new uf(this);
    private boolean Initialized;
    private boolean cRT;

    @Override
    protected int b(SFDimension sFDimension, int n2) {
        return 0;
    }

    public bux(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, gar gar2, lxj lxj2, SFGUID sFGUID) {
        super(bcs2, string, sFPoint, sFSize, gar2.Vh);
        this.cRR = lxj2;
        this.cRQ = new gqe((grc)bcs2, (String)null, SFPoint.ZERO, sFSize, sFGUID);
        this.c(this.cRQ);
    }

    @Override
    protected int b(SFDimension sFDimension) {
        return 16;
    }

    public final void dJ(boolean bl2) {
        if (bl2 == this.cRT) {
            return;
        }
        this.cRT = bl2;
        if (!this.cRT) {
            this.hF();
        }
    }

    public final void dK(boolean bl2) {
        this.cRR.dK(bl2);
    }

    public final void Xn() {
        ami ami2 = new ami(768, 0, 0, 0, 0);
        this.cRR.b(ami2);
    }

    public final void Xo() {
        ami ami2 = new ami(769, 0, 0, 0, 0);
        this.cRR.b(ami2);
    }

    public final void Xp() {
        ami ami2 = new ami(770, 0, 0, 0, 0);
        this.cRR.b(ami2);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.aD(true);
        this.hF();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.aD(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void yo() {
        assert (this.Initialized);
        super.yo();
        if (!this.cRT) {
            this.hF();
        }
    }

    @Override
    protected boolean ar(int n2) {
        if (this.Xq()) {
            return true;
        }
        this.cRR.a(this.aFW(), n2);
        return true;
    }

    @Override
    protected void cI() {
        assert (this.Initialized);
        if (this.Xq()) {
            return;
        }
        this.cRR.k(this.aFW());
    }

    @Override
    protected void G() {
        assert (this.Initialized);
        if (this.Xq()) {
            return;
        }
        if (this.fvt.btn()) {
            this.cRR.i(this.aFW());
        } else {
            this.cRR.i(this.aFW());
        }
    }

    @Override
    protected void cJ() {
        assert (this.Initialized);
        if (this.Xq()) {
            return;
        }
        this.cRR.j(this.aFW());
    }

    @Override
    protected boolean a(int n2, boolean bl2, Set set) {
        assert (this.Initialized);
        assert (kax.bz(set));
        if (this.Xq()) {
            return true;
        }
        this.cRR.a(this.aFW(), n2, bl2);
        return true;
    }

    @Override
    protected boolean bL(int n2) {
        assert (this.Initialized);
        if (this.Xq()) {
            return true;
        }
        this.cRR.b(this.aFW(), n2);
        return true;
    }

    @Override
    protected void cL() {
        super.cL();
    }

    @Override
    protected gdn eF() {
        assert (this.Initialized);
        int n2 = this.cRR.getCursorType();
        switch (n2) {
            case 0: {
                return this.fvt.iqq;
            }
            case 1: {
                return this.fvt.iqs;
            }
            case 2: {
                return this.fvt.iqE;
            }
            case 3: {
                return this.fvt.iqF;
            }
        }
        return this.fvt.iqq;
    }

    private boolean Xq() {
        ami ami2 = this.cM().biz();
        if (ami2 == null) {
            return false;
        }
        if (ami2.aIJ >= 512 && ami2.aIJ <= 522) {
            SFPoint sFPoint = new SFPoint(ami2.LParam & 0xFFFF, ami2.LParam >> 16);
            sFPoint = this.v(sFPoint);
            ami2 = new ami(ami2.aIJ, ami2.WParam, sFPoint.X | sFPoint.Y << 16, sFPoint.X, sFPoint.Y);
        }
        this.cRR.b(ami2);
        return true;
    }

    private void hF() {
        SFRectangle sFRectangle = this.i(this.aoS());
        SFRectangle sFRectangle2 = new SFRectangle(SFPoint.ZERO, this.cRR.aib());
        SFRectangle sFRectangle3 = this.i(sFRectangle2);
        SFSize sFSize = this.fvt.iqK.getSize();
        if (sFRectangle.X == 0 && sFRectangle3.X < 0) {
            sFRectangle.X += sFRectangle3.X;
            sFRectangle.W -= sFRectangle3.X;
        }
        if (sFRectangle.Y == 0 && sFRectangle3.Y < 0) {
            sFRectangle.Y += sFRectangle3.Y;
            sFRectangle.H -= sFRectangle3.Y;
        }
        if (sFRectangle.X + sFRectangle.W == sFSize.W && sFRectangle3.X + sFRectangle3.W > sFSize.W) {
            sFRectangle.W = this.aFV().getSize().W;
        }
        if (sFRectangle.Y + sFRectangle.H == sFSize.H && sFRectangle3.Y + sFRectangle3.H > sFSize.H) {
            sFRectangle.H = this.aFV().getSize().H;
        }
        sFRectangle = this.h(sFRectangle);
        sFRectangle = sFRectangle.newIntersection(sFRectangle2);
        this.cRQ.j(sFRectangle);
        SFRectangle sFRectangle4 = this.aFV().aoS();
        sFRectangle4.X = sFRectangle.X;
        sFRectangle4.Y = sFRectangle.Y;
        this.cRR.g(sFRectangle4);
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    private void aD(boolean bl2) {
        this.cRR.aia().a(bl2, this.cRS);
    }

    static /* synthetic */ lxj a(bux bux2) {
        return bux2.cRR;
    }
}

