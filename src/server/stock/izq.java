// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class izq
extends ids {
    private static final float jqR = 10.0f;
    private static final float jqS = 0.1f;
    private final att jqT;
    private final att jqU;
    private final hcz ilv = new fvt(this);
    private final hcz iUI = new fvs(this);
    private boolean Initialized;
    private float jqV;
    private static final float jqW = (float)Math.PI;

    public izq(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(bcs2, string, sFPoint, sFSize, bcs2.bzi);
        this.jqU = new att((hnf)bcs2, (String)null, SFPoint.ZERO, new SFSize(bcs2.byg.kev.ang.W * 3, bcs2.byg.kev.ang.H), bcs2.byg.kev);
        this.c(this.jqU);
        this.jqT = new att(this.fvt, (String)null, SFPoint.ZERO, null, bcs2.byg.kew);
        this.c(this.jqT);
        this.bMP();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.k(true);
        this.Initialized = true;
        this.bMP();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.k(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected gdn eF() {
        assert (this.Initialized);
        return this.fvt.iqD;
    }

    @Override
    protected void G() {
        assert (this.Initialized);
        this.IR().aBZ();
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private static final float C(float f2, float f3) {
        assert (f2 >= 0.0f && f2 <= (float)Math.PI * 2);
        assert (f3 >= 0.0f && f3 <= (float)Math.PI * 2);
        if ((double)f3 < 1.5707963705062866 && (double)f2 > 4.71238911151886) {
            f3 += (float)Math.PI * 2;
        } else if ((double)f2 < 1.5707963705062866 && (double)f3 > 4.71238911151886) {
            f3 -= (float)Math.PI * 2;
        }
        return f2 - f3;
    }

    private static final float iC(float f2) {
        if ((f2 %= (float)Math.PI * 2) < 0.0f) {
            f2 += (float)Math.PI * 2;
        }
        assert (f2 >= 0.0f && f2 <= (float)Math.PI * 2);
        return f2;
    }

    protected final void bMP() {
        float f2 = this.cN().aHN.getRotation().getY();
        assert (f2 >= (float)(-Math.PI) && f2 < (float)Math.PI);
        assert ((f2 += (float)Math.PI) >= 0.0f && f2 <= (float)Math.PI * 2);
        float f3 = izq.C(this.jqV, f2) / 10.0f;
        if (f3 > 0.1f) {
            f3 = 0.1f;
        } else if (f3 < -0.1f) {
            f3 = -0.1f;
        }
        this.jqV -= f3;
        this.jqV = izq.iC(this.jqV);
        float f4 = this.jqV / ((float)Math.PI * 2);
        assert (f4 >= 0.0f && f4 <= 1.0f);
        int n2 = (int)((float)this.cM().byg.kev.ang.W * f4);
        this.jqU.aI(-(n2 += this.cM().byg.kev.ang.W - this.cM().byg.kev.ang.W / 8), 0);
    }

    private egc IR() {
        return (egc)this.aFV();
    }

    private void k(boolean bl2) {
        this.cN().aHN.chy().a(bl2, this.ilv);
        this.fvt.JP.aun().a(bl2, this.iUI);
    }

    static /* synthetic */ boolean a(izq izq2) {
        return izq2.Initialized;
    }
}

