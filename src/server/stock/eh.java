// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class eh
extends egc {
    private final alc hc;
    private final jpd hd;
    private boolean Initialized;
    private final hcz he = new icw(this);
    private boolean hf = false;

    public eh(bcs bcs2, String string, SFPoint sFPoint) {
        this(bcs2, string, sFPoint, bcs2.byS);
    }

    private eh(bcs bcs2, String string, SFPoint sFPoint, fkr fkr2) {
        super(bcs2, string, sFPoint, SFSize.llm, fkr2, new pi(true), new ahq(true), new kwl(true));
        this.hc = new alc(bcs2, null, SFPoint.ZERO, SFSize.llm);
        this.y(this.hc);
        this.hd = new jpd(bcs2, (String)null, SFPoint.ZERO, this.he);
        this.hc.c(this.hd);
        this.e(this.cH());
    }

    private final SFSize cH() {
        if (this.hd == null) {
            return SFSize.llm;
        }
        return this.hd.getSize();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.k(true);
        this.refresh();
        this.aBU();
        this.gU(false);
        this.aF(6, 12);
        this.aE(7, 50);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.k(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cI() {
        super.cI();
    }

    @Override
    protected void G() {
        SFRectangle sFRectangle;
        assert (this.Initialized);
        if (!this.fvt.btn() && (sFRectangle = new SFRectangle(2, 2, 50, 50)).contains(this.aFW())) {
            this.aBZ();
        }
        super.G();
    }

    @Override
    protected void cJ() {
        this.hf = false;
        super.cJ();
    }

    @Override
    protected void cK() {
        assert (this.Initialized);
        super.cK();
    }

    @Override
    protected void cL() {
        super.cL();
        this.refresh();
    }

    private void refresh() {
        this.e(this.cH());
    }

    protected bcs cM() {
        return (bcs)this.fvt;
    }

    protected amh cN() {
        return this.cM().cN();
    }

    private void k(boolean bl2) {
    }

    static /* synthetic */ jpd a(eh eh2) {
        return eh2.hd;
    }

    static /* synthetic */ SFSize b(eh eh2) {
        return eh2.cH();
    }
}

