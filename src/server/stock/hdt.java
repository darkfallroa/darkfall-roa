// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hdt
extends ggb {
    private final att hUV;
    private final dck hUW;
    private final dck hUX;
    private final hcz hUY = new idq(this);
    private final hcz hUZ = new idz(this);
    private boolean Initialized;

    public hdt(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(bcs2, string, sFPoint, sFSize, ggb.hjy);
        this.hUV = new att(this.fvt, (String)null, SFPoint.ZERO, SFSize.llm, lzk.lEn);
        this.c(this.hUV);
        this.hUW = new dck(bcs2, null, SFPoint.ZERO, SFSize.llm, bcs2.kDP, "");
        this.c(this.hUW);
        this.hUX = new dck(bcs2, null, SFPoint.ZERO, SFSize.llm, bcs2.kDS, "");
        this.c(this.hUX);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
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
        super.G();
        if (!this.fvt.btn()) {
            this.cM().bAE.b(this.bok(), this.fvt.bsZ());
        }
    }

    @Override
    protected void nh() {
        aur aur2;
        super.nh();
        lzk lzk2 = lzk.lEn;
        hbe hbe2 = lns.loC;
        hbe hbe3 = lns.loC;
        if (this.cN().aHO.aWn() && (aur2 = this.cN().aHO.aWk()) != null) {
            lzk lzk3 = aur2.zw();
            if (lzk3 != null) {
                lzk2 = lzk3;
            }
            hbe2 = aur2.aDl();
            hbe3 = aur2.bHg();
        }
        this.hUV.b(lzk2);
        this.hUW.D(((hbe)hbe2).h());
        this.hUX.D(((hbe)hbe3).h());
        this.oZ();
    }

    private final void oZ() {
        int n2 = 4;
        int n3 = 4;
        lzk lzk2 = this.hUV.kS();
        if (lzk2 != lzk.lEn) {
            this.hUV.aI(n2, n3);
            this.hUV.e(lzk2.ang);
            n2 += lzk2.ang.W + 4;
        }
        this.hUW.aI(n2, n3);
        this.hUW.aJ(200, 16);
        int n4 = 20;
        if (lzk2 != lzk.lEn) {
            n4 = Math.max(n4, lzk2.ang.H);
        }
        n2 = 0;
        this.hUX.aI(n2, n3 += n4 + 4);
        int n5 = this.getWidth();
        n4 = this.fvt.c(this.hUX.aou().axJ, this.hUX.getText(), true, n5, true);
        this.hUX.aJ(n5, n4);
        this.aJ(n5, n3 + n4);
    }

    private final SFSize zc(int n2) {
        int n3 = 100;
        return new SFSize(n2, n3);
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private kca bok() {
        alc alc2 = this;
        while (!(alc2 instanceof kca)) {
            alc2 = alc2.aFV();
        }
        return (kca)alc2;
    }

    private void d(boolean bl2) {
        this.aFV().aFQ().a(bl2, this.hUY);
        this.cN().aHO.aWi().a(bl2, this.hUZ);
    }

    static /* synthetic */ boolean a(hdt hdt2) {
        return hdt2.Initialized;
    }

    static /* synthetic */ SFSize a(hdt hdt2, int n2) {
        return hdt2.zc(n2);
    }

    static /* synthetic */ void b(hdt hdt2) {
        hdt2.oZ();
    }
}

