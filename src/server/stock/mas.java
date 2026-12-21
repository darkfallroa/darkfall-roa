// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;

public class mas {
    private static final float lFr = 0.0025f;
    protected static final hlf gJ = hlf.ioy;
    private boolean Initialized;
    private SFGUID GUID;
    private uo krK;
    private int aIK;
    private int aIL;
    private int lFs;
    private fno lFt;
    private final tb aFr = new tb();
    private final hcz lFu = new hjy(this);
    private final hcz lFv = new hjx(this);

    public final void a(uo uo2, fno fno2) {
        assert (!this.Initialized);
        this.krK = uo2;
        this.lFt = fno2;
        this.GUID = bvd.cUE;
        this.Initialized = true;
        this.pU(true);
    }

    public final void cleanup() {
        assert (this.Initialized);
        this.pU(false);
        this.Initialized = false;
    }

    public final void cvB() {
        SFRectangle sFRectangle = this.krK.oe();
        SFPoint sFPoint = sFRectangle.getCenterPoint();
        this.krK.a(sFPoint);
        this.aIK = sFPoint.X;
        this.aIL = sFPoint.Y;
    }

    public final SFPoint aFW() {
        return this.krK.oc();
    }

    private void V(int n2, boolean bl2) {
        fg fg2 = (fg)this.aFr.bV(2838);
        fg2.l(this.GUID);
        fg2.hD(bvd.cVT);
        fg2.y(0.0f);
        fg2.z(0.0f);
        fg2.A(0.0f);
        fg2.Q(bl2 ? 0 : n2);
        fg2.O(bl2 ? n2 : 0);
        fg2.P(bl2 ? 0 : n2);
        this.lFt.ac(fg2);
    }

    private void c(ffh ffh2) {
        cms cms2 = (cms)this.aFr.bV(2839);
        cms2.l(this.GUID);
        cms2.hD(bvd.cVT);
        cms2.a(new ffh[]{ffh2});
        this.lFt.ac(cms2);
    }

    private void cy(int n2, int n3) {
        if (n2 == 0 && n3 == 0) {
            return;
        }
        fg fg2 = (fg)this.aFr.bV(2838);
        fg2.l(this.GUID);
        fg2.hD(bvd.cVT);
        fg2.y((float)n2 * 0.0025f);
        fg2.z((float)n3 * 0.0025f);
        fg2.A(0.0f);
        fg2.Q(0);
        fg2.O(0);
        fg2.P(0);
        this.lFt.ac(fg2);
    }

    private void cvC() {
        if (this.lFs == 0) {
            return;
        }
        fg fg2 = (fg)this.aFr.bV(2838);
        fg2.l(this.GUID);
        fg2.hD(bvd.cVT);
        fg2.y(0.0f);
        fg2.z(0.0f);
        fg2.A(this.lFs);
        fg2.Q(0);
        fg2.O(0);
        fg2.P(0);
        this.lFt.ac(fg2);
    }

    private void pU(boolean bl2) {
        this.krK.of().a(bl2, this.lFu);
        this.krK.og().a(bl2, this.lFv);
    }

    static /* synthetic */ boolean a(mas mas2) {
        return mas2.Initialized;
    }

    static /* synthetic */ uo b(mas mas2) {
        return mas2.krK;
    }

    static /* synthetic */ int c(mas mas2) {
        return mas2.aIK;
    }

    static /* synthetic */ int d(mas mas2) {
        return mas2.aIL;
    }

    static /* synthetic */ int a(mas mas2, int n2) {
        mas2.aIK = n2;
        return mas2.aIK;
    }

    static /* synthetic */ int b(mas mas2, int n2) {
        mas2.aIL = n2;
        return mas2.aIL;
    }

    static /* synthetic */ void a(mas mas2, int n2, int n3) {
        mas2.cy(n2, n3);
    }

    static /* synthetic */ void a(mas mas2, int n2, boolean bl2) {
        mas2.V(n2, bl2);
    }

    static /* synthetic */ int c(mas mas2, int n2) {
        mas2.lFs = n2;
        return mas2.lFs;
    }

    static /* synthetic */ void e(mas mas2) {
        mas2.cvC();
    }

    static /* synthetic */ void a(mas mas2, ffh ffh2) {
        mas2.c(ffh2);
    }
}

