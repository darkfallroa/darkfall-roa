// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hlw
extends alc
implements ajy {
    public static final SFSize ioS = new SFSize(16, 16);
    public static final SFSize ioT = new SFSize(32, 32);
    private final att ioU;
    private final att ioV;
    private final att ioW;
    private final bvr cvk;
    private final att ioX;
    private final hcz ioY;
    private final hcz ioZ;
    private boolean Initialized;

    public hlw(bcs bcs2, String string, SFPoint sFPoint) {
        super(bcs2, string, sFPoint, new SFSize(hlw.ioS.W + hlw.ioT.W * lxf.lAu.W, hlw.ioS.H + hlw.ioT.H * lxf.lAu.H));
        dck dck2;
        int n2;
        this.cvk = new bvr(new SFSize(1 + lxf.lAu.W, 1 + lxf.lAu.H), null);
        this.ioY = new ipy(this);
        this.ioZ = new ipv(this);
        assert (bcs2.byg.kby.ang.H == bcs2.byg.kbz.ang.H);
        this.ioV = new att(this.fvt, (String)null, SFPoint.ZERO, new SFSize(hlw.ioS.W + hlw.ioT.W * lxf.lAu.W, hlw.ioS.H), bcs2.byg.kbH);
        this.c(this.ioV);
        this.ioW = new att(this.fvt, (String)null, new SFPoint(0, hlw.ioS.H), new SFSize(hlw.ioS.W, hlw.ioS.H + hlw.ioT.H * lxf.lAu.H), bcs2.byg.kbH);
        this.c(this.ioW);
        this.ioU = new att(this.fvt, (String)null, new SFPoint(hlw.ioS.W, hlw.ioS.H), new SFSize(hlw.ioT.W * lxf.lAu.W, hlw.ioT.H * lxf.lAu.H), bcs2.byg.kbH);
        this.c(this.ioU);
        this.cvk.a(SFDimension.VERTICAL, 0, hlw.ioS.H);
        this.cvk.a(SFDimension.HORIZONTAL, 0, hlw.ioS.W);
        for (n2 = 0; n2 < lxf.lAu.H; ++n2) {
            this.cvk.a(SFDimension.VERTICAL, 1 + n2, hlw.ioT.H);
        }
        for (n2 = 0; n2 < lxf.lAu.W; ++n2) {
            this.cvk.a(SFDimension.HORIZONTAL, 1 + n2, hlw.ioT.W);
        }
        this.ioX = new att(this.fvt, (String)null, this.cvk.Q(0, 1), this.cvk.P(0, 1), bcs2.byg.aqm);
        this.c(this.ioX);
        this.ioX.b(new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.5f));
        for (n2 = 0; n2 < lxf.lAu.W; ++n2) {
            dck2 = new dck(this.fvt, null, new SFPoint(hlw.ioS.W + n2 * hlw.ioT.W, 0), new SFSize(hlw.ioT.W, hlw.ioS.H), bcs2.kDK, n2 == 9 ? "0" : String.valueOf(1 + n2));
            this.c(dck2);
        }
        for (n2 = 0; n2 < lxf.lAu.H; ++n2) {
            dck2 = new dck(this.fvt, null, new SFPoint(0, hlw.ioS.H + n2 * hlw.ioT.H), new SFSize(hlw.ioS.W, hlw.ioT.H), bcs2.kDK, String.valueOf(n2));
            this.c(dck2);
        }
    }

    public final int c(SFDimension sFDimension, int n2) {
        int n3 = n2 - ioS.getExtent(sFDimension);
        if (n3 < 0 || n3 >= lxf.lAu.getExtent(sFDimension) * ioT.getExtent(sFDimension)) {
            return -1;
        }
        return n3 /= ioT.getExtent(sFDimension);
    }

    public final int d(SFDimension sFDimension, int n2) {
        assert (n2 >= 0 && n2 < lxf.lAu.getExtent(sFDimension));
        return ioS.getExtent(sFDimension) + n2 * ioT.getExtent(sFDimension);
    }

    public final SFPoint p(SFPoint sFPoint) {
        int n2 = this.c(SFDimension.HORIZONTAL, sFPoint.X);
        int n3 = this.c(SFDimension.VERTICAL, sFPoint.Y);
        if (n2 == -1 || n3 == -1) {
            return null;
        }
        return new SFPoint(n2, n3);
    }

    public final SFPoint q(SFPoint sFPoint) {
        return new SFPoint(this.d(SFDimension.HORIZONTAL, sFPoint.X), this.d(SFDimension.VERTICAL, sFPoint.Y));
    }

    public final boolean a(lto lto2, boolean bl2) {
        assert (this.cM().bAE.acA() == this);
        SFPoint sFPoint = this.aFW();
        SFPoint sFPoint2 = this.p(sFPoint);
        if (sFPoint2 != null) {
            if (!bl2) {
                lto2.b(this);
                lto2.x(this.cM().bAE.acB());
                this.cN().aHP.p(sFPoint2.Y, sFPoint2.X, lto2.gcR, lto2.gcS);
            }
            return true;
        }
        return false;
    }

    public final boolean a(hgi hgi2, boolean bl2) {
        SFPoint sFPoint = this.aFW();
        SFPoint sFPoint2 = this.p(sFPoint);
        if (sFPoint2 != null) {
            if (hgi2.fgo == null) {
                return false;
            }
            if (!hgi2.hWb.kT()) {
                return false;
            }
            if (!this.cN().aHN.kNU.d(hgi2.fgo)) {
                return false;
            }
            if (!bl2) {
                this.cN().aHP.a(sFPoint2.Y, sFPoint2.X, hgi2.fgo);
                return false;
            }
            return true;
        }
        if (!bl2) {
            // empty if block
        }
        return false;
    }

    @Override
    public boolean a(eqi eqi2) {
        assert (this.Initialized);
        if (eqi2 instanceof lto) {
            return true;
        }
        return eqi2 instanceof hgi;
    }

    @Override
    public void qH() {
    }

    @Override
    public void qI() {
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
        this.bss();
        this.bst();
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
        SFPoint sFPoint = this.aFW();
        SFPoint sFPoint2 = this.p(sFPoint);
        if (sFPoint2 != null) {
            Object object;
            Object object2 = this.cN().aHP.cu(sFPoint2.Y, sFPoint2.X);
            if (object2 != null && object2 instanceof gft) {
                object = (bie)((lqj)object2).hWb;
                if (object == null) {
                    return;
                }
                if (hsj.bvK().isDescendant(((bie)object).Type, arc.aSL)) {
                    bus bus2 = new bus(this.fvt, "test tooltip", this.aFW(), new SFSize(256, 145), ((bcs)this.fvt).bzC, ((bie)object).kS(), (bie)object);
                    this.fvt.a(((bie)object).kS(), (eqi)bus2);
                    return;
                }
            }
            object2 = new LinkedList();
            object = null;
            inm inm2 = this.cN().aHP.ct(sFPoint2.Y, sFPoint2.X);
            if (inm2 == null) {
                object2.add(new az(this.cM().kEC, eab.eVg.h()));
                object2.add(new az(this.cM().dEE, eab.eVh.h()));
            } else {
                lqj lqj2 = this.cN().aHP.cu(sFPoint2.Y, sFPoint2.X);
                this.cM().a(lqj2, inm2, (List)object2);
                object = inm2.kS();
            }
            this.fvt.a((lzk)object, (List)object2);
            return;
        }
        LinkedList<az> linkedList = new LinkedList<az>();
        linkedList.add(new az(this.cM().dED, eab.eVf.h()));
        this.fvt.a(null, linkedList);
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private void bss() {
        for (int i2 = 0; i2 < lxf.lAu.H; ++i2) {
            for (int i3 = 0; i3 < lxf.lAu.W; ++i3) {
                lto lto2 = (lto)this.cvk.B(i2 + 1, i3 + 1);
                inm inm2 = this.cN().aHP.ct(i2, i3);
                if (inm2 == null != (lto2 == null)) {
                    lto lto3 = lto2 = inm2 == null ? null : new lto(this.cM(), null, SFPoint.ZERO, ioT, this.cM().Tm, i2, i3);
                    if (lto2 != null) {
                        this.c(lto2);
                    }
                    this.cvk.c(i2 + 1, i3 + 1, lto2);
                }
                if (lto2 == null) continue;
                lto2.refresh();
            }
        }
    }

    private void bst() {
        int n2 = this.cN().aHP.lAA.getValue();
        this.ioX.x(this.cvk.Q(0, 1 + n2));
    }

    private void d(boolean bl2) {
        this.cN().aHP.crO().a(bl2, this.ioY);
        this.cN().aHP.lAA.gO().a(bl2, this.ioZ);
    }

    static /* synthetic */ void a(hlw hlw2) {
        hlw2.bss();
    }

    static /* synthetic */ void b(hlw hlw2) {
        hlw2.bst();
    }
}

