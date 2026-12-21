// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public abstract class jwv
extends egc {
    private final hcz jTD = new kvl(this);
    private final hcz jTE = new kvk(this);
    private boolean Initialized;
    private egc jTF;

    public jwv(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, yh ... yhArray) {
        this(bcs2, string, sFPoint, sFSize, jwv.a(yhArray));
    }

    protected jwv(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, List list) {
        super(bcs2, string, sFPoint, sFSize, bcs2.byJ, jwv.a(list, new pi(true), new kwl(true)));
    }

    public final void bVD() {
        int n2;
        assert (this.Initialized);
        this.jTF = new egc(this.cM(), (String)null, SFPoint.ZERO, new SFSize(100, 100), this.cM().byG, new kfn(this.ajH()), new coz(this.jTE));
        kzw kzw2 = new kzw(this.fvt, (String)null, SFPoint.ZERO, this.jTF.bWC(), this.cM().kEA, true, true, false, true, this.jTE, null);
        this.jTF.y(kzw2);
        juh juh2 = this.ajI();
        hmy hmy2 = new hmy(kzw2, juh2, true);
        kzw2.a(hmy2);
        juh juh3 = (juh)hmy2.bsD();
        kir kir2 = this.a(juh3);
        kzw2.a(kir2);
        kzw2.cjl();
        this.jTF.bWE();
        SFPoint[] sFPointArray = new SFPoint[4];
        SFSize[] sFSizeArray = this.aFX();
        sFPointArray[0] = new SFPoint(sFSizeArray.X, sFSizeArray.Y + this.getHeight());
        sFPointArray[1] = new SFPoint(sFSizeArray.X + this.getWidth(), sFSizeArray.Y);
        sFPointArray[2] = new SFPoint(sFSizeArray.X - this.jTF.getWidth(), sFSizeArray.Y);
        sFPointArray[3] = new SFPoint(sFSizeArray.X, sFSizeArray.Y - this.jTF.getHeight());
        sFSizeArray = new SFSize[4];
        SFRectangle sFRectangle = this.fvt.iqK.Se();
        for (n2 = 0; n2 < sFPointArray.length; ++n2) {
            SFRectangle sFRectangle2 = new SFRectangle(sFPointArray[n2], this.jTF.getSize());
            SFRectangle sFRectangle3 = sFRectangle.newIntersection(sFRectangle2);
            sFSizeArray[n2] = sFRectangle3.getSize();
        }
        n2 = 0;
        for (int i2 = 1; i2 < sFSizeArray.length; ++i2) {
            if (sFSizeArray[i2].k(sFSizeArray[n2]) <= 0) continue;
            n2 = i2;
        }
        this.jTF.x(sFPointArray[n2]);
        this.nq(true);
        this.fvt.a((String)null, (eqi)this.jTF);
        this.jTF.aGt();
        this.jTF.aFV().a((eqi)this.jTF, (float)this.fvt.bta());
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    protected abstract kir a(juh var1);

    protected abstract hbe ajH();

    protected abstract juh ajI();

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    private void nq(boolean bl2) {
        this.jTF.aFO().a(bl2, this.jTD);
    }

    private void bVE() {
        assert (this.Initialized);
        assert (this.jTF != null);
        this.fvt.v(this.jTF);
        assert (this.jTF == null);
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }

    static /* synthetic */ boolean a(jwv jwv2) {
        return jwv2.Initialized;
    }

    static /* synthetic */ egc b(jwv jwv2) {
        return jwv2.jTF;
    }

    static /* synthetic */ void a(jwv jwv2, boolean bl2) {
        jwv2.nq(bl2);
    }

    static /* synthetic */ egc a(jwv jwv2, egc egc2) {
        jwv2.jTF = egc2;
        return jwv2.jTF;
    }

    static /* synthetic */ void c(jwv jwv2) {
        jwv2.bVE();
    }
}

