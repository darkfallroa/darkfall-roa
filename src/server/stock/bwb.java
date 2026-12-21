// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class bwb
extends lx {
    private final kkb lg;
    private final dck cQT;
    public final uz daw;
    private final hcz Wg;
    private final gh dax;
    private final gyr day;
    private final dfv[] daz;
    private final int[] daA;
    public final eni aJK;
    private final hcz daB = new lwm(this);
    private boolean Initialized;
    private int daC;
    private cvv daD;
    private lei daE;
    private int daF;

    public bwb(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, uz uz2, dfv[] dfvArray, int[] nArray, gyr gyr2, hcz hcz2) {
        super(hnf2, string, sFPoint, sFSize, uz2.Tm.cvK);
        this.daw = uz2;
        this.Wg = hcz2;
        this.day = gyr2;
        this.daz = dfvArray;
        this.daA = nArray;
        this.dax = new gtt(hnf2, (String)null, SFPoint.ZERO, sFSize, SFControlButton$Mode.Toggle, bwb.a(uz2));
        this.c(this.dax);
        this.lg = new kkb(hnf2, null, SFPoint.ZERO, new SFSize(sFSize.W - uz2.To.ang.W, sFSize.H), uz2.Tl);
        this.dax.c(this.lg);
        SFRectangle sFRectangle = this.lg.getClientRect();
        this.cQT = new dck(hnf2, null, sFRectangle.getLocation(), sFRectangle.getSize(), uz2.Tn, "");
        this.dax.c(this.cQT);
        this.aJK = new eni(this.day.a(SFDimension.VERTICAL));
    }

    public bwb(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, uz uz2, dfv dfv2, int n2, gyr gyr2, hcz hcz2) {
        this(hnf2, string, sFPoint, sFSize, uz2, new dfv[]{dfv2}, new int[]{n2}, gyr2, hcz2);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.XJ();
        super.A();
        this.Initialized = true;
        this.d(true);
        this.XH();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    protected void zO() {
        if (this.Wg != null) {
            this.Wg.w();
        }
    }

    @Override
    protected void cL() {
        super.cL();
        assert (false);
        assert (false);
    }

    @Override
    protected void ib() {
        this.aJK.qR(this.daF);
    }

    @Override
    protected void ia() {
    }

    @Override
    protected eqi ic() {
        int n2 = this.XK();
        SFPoint sFPoint = new SFPoint(0, this.getHeight());
        sFPoint = this.fvt.iqK.b(this, sFPoint);
        this.daD = new cvv(this.fvt, null, sFPoint, new SFSize(n2, this.daC), this.daw.Tq, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.daE = new lei(this.fvt, null, SFPoint.ZERO, new SFSize(n2, 0), this.daw.Tp, this.daz, this.daA, this.day, this.aJK);
        this.daD.akR().bPe().a(this.daE);
        return this.daD;
    }

    @Override
    protected void J(boolean bl2) {
        if (bl2) {
            this.daF = this.aJK.aEY();
        }
        this.dax.p(bl2);
        this.dN(bl2);
        super.J(bl2);
        if (!bl2) {
            this.daE = null;
        }
    }

    @Override
    protected boolean id() {
        adk adk2 = this.daD.akR().n(SFDimension.VERTICAL);
        eqi eqi2 = this.fvt.bth();
        return adk2 == null || eqi2 == null || !adk2.h(eqi2);
    }

    private void XG() {
        this.XH();
        if (this.Initialized) {
            this.zO();
        }
    }

    private void XH() {
        int n2 = this.aJK.aEY();
        if (n2 == -1) {
            this.cQT.D("");
        } else {
            Object object = this.day.cb(n2);
            String string = (String)this.day.b(object, 0);
            this.cQT.D(string);
        }
    }

    private int XI() {
        return this.day.a(SFDimension.VERTICAL).getSize();
    }

    private void XJ() {
        int n2 = 0;
        for (dfv dfv2 : this.daz) {
            n2 = Math.max(n2, dfv2.eqb.axJ.erb);
        }
        this.daC = this.XI() * n2 * 2;
        if (this.daC > this.daw.Tr) {
            this.daC = this.daw.Tr;
        }
    }

    private static koc a(uz uz2) {
        return new koc(uz2.Tm, new fvv[]{new fvv(new int[]{0, uz2.To.ang.W}), new fvv(uz2.To.ang.H)}, new eig[][]{{new eig(uz2.Rb.cOD), uz2.To}}, new SFPoint(0, 0));
    }

    private int XK() {
        int n2 = 0;
        for (int n3 : this.daA) {
            n2 += n3;
        }
        return n2;
    }

    private void dN(boolean bl2) {
        assert (kax.nt(bl2));
    }

    private void d(boolean bl2) {
        this.a(bl2, this.tg, 40, SFKeyModifier.SetOfNone);
        this.aJK.bXk().a(bl2, this.daB);
    }

    static /* synthetic */ void a(bwb bwb2) {
        bwb2.XG();
    }
}

