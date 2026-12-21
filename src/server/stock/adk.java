// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class adk
extends lvr {
    private final djo ajM;
    private final SFDimension ajN;
    private final hcz ajO;
    private final jat ajP;
    private final jat ajQ;
    private final ccm ajR;
    private final jat ajS;
    private final jat ajT;
    private boolean Initialized;
    private int ajU;
    private int ajV;
    private int ajW;

    public adk(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, djo djo2, SFDimension sFDimension, hcz hcz2, hcz hcz3, hcz hcz4, hcz hcz5, hcz hcz6) {
        super(hnf2, string, sFPoint, sFSize, djo2.cvK);
        assert (hcz2 != null);
        assert (hcz3 != null);
        assert (hcz4 != null);
        assert (hcz5 != null);
        assert (hcz6 != null);
        this.ajM = djo2;
        this.ajN = sFDimension;
        this.ajO = hcz4;
        this.ajP = this.a(hcz2, djo2.esS, (String)null);
        this.ajQ = this.a(hcz3, djo2.esU, (String)null);
        this.ajS = this.a(hcz5, djo2.esV, (String)null);
        this.ajT = this.a(hcz6, djo2.esT, (String)null);
        this.ajR = new ccm(this.fvt, (String)null, SFPoint.ZERO, SFSize.llm, djo2.esW, this);
        this.c(this.ajR);
    }

    public final int tT() {
        assert (this.Initialized);
        return this.ajU;
    }

    public void r(int n2, int n3) {
        if (this.ajV == n2 && this.ajW == n3) {
            return;
        }
        this.ajV = n2;
        this.ajW = n3;
        if (this.ajR.abE()) {
            return;
        }
        this.tW();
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

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.tW();
    }

    protected final void dj(int n2) {
        vb vb2 = this.tV();
        n2 -= vb2.Tx;
        n2 = Math.max(n2, 0);
        this.ajU = (n2 = Math.min(n2, vb2.TB)) >= vb2.TB ? this.ajV : vb2.cg(n2);
        this.ajR.x(new SFPoint(this.ajN, n2 += vb2.Tx, 0));
        this.ajO.w();
    }

    protected final void tU() {
        assert (this.Initialized);
        this.tW();
    }

    private jat a(hcz hcz2, eig eig2, String string) {
        jat jat2 = new jat(this.fvt, string, SFPoint.ZERO, SFSize.llm, SFControlButton$Mode.Keyboard, this.ajM.esR, eig2);
        jat2.eB().a(true, hcz2);
        this.c(jat2);
        return jat2;
    }

    private vb tV() {
        int n2 = 0;
        for (int i2 = 0; i2 < 3; ++i2) {
            SFPoint sFPoint = new SFPoint(this.ajN, i2, 0);
            n2 += this.ajR.bm((int)sFPoint.X, (int)sFPoint.Y).ang.getExtent(this.ajN);
        }
        return new vb(this, this.getExtent(this.ajN), this.ajP.bNX().ang.getExtent(this.ajN), this.ajT.bNX().ang.getExtent(this.ajN), n2);
    }

    private void tW() {
        vb vb2 = this.tV();
        int n2 = vb2.ch(this.ajW);
        assert (n2 >= 0);
        assert (n2 <= vb2.TB);
        boolean bl2 = this.ajW <= 0;
        boolean bl3 = this.ajW >= this.ajV - vb2.Tw;
        int n3 = 0;
        int n4 = vb2.Tx;
        this.a(this.ajP, n3, n4, bl2);
        n3 = n4;
        this.a(this.ajQ, n3, n4 += n2 + vb2.Tz / 2, bl2);
        n3 = n4;
        n4 = vb2.Tw - vb2.Ty;
        this.a(this.ajS, n3, n4, bl3);
        n3 = n4;
        n4 = vb2.Tw;
        this.a(this.ajT, n3, n4, bl3);
        n3 = vb2.Tx + n2;
        n4 = n3 + vb2.Tz;
        this.a(this.ajR, n3, n4, bl2 && bl3);
        this.ajR.ht(!vb2.TA);
    }

    private void a(gh gh2, int n2, int n3, boolean bl2) {
        SFRectangle sFRectangle = new SFRectangle(0, 0, this.getWidth(), this.getHeight());
        sFRectangle.setCoordinate(this.ajN, n2);
        int n4 = Math.max(0, n3 - n2);
        sFRectangle.setExtent(this.ajN, n4);
        gh2.j(sFRectangle);
        gh2.pv(bl2);
    }

    private void k(boolean bl2) {
        assert (kax.nt(bl2));
    }

    static /* synthetic */ int a(adk adk2) {
        return adk2.ajV;
    }

    static /* synthetic */ SFDimension b(adk adk2) {
        return adk2.ajN;
    }
}

