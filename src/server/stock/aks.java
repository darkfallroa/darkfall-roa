// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class aks
extends an
implements ajy,
lab {
    private final dsj aER;
    private final lzk[] aES;
    private static final double aET = 4.0;
    private final hcz aEU = new gei(this);
    private boolean Initialized;
    private int aEV = 0;
    private att aEW;
    private att aEX;

    public aks(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(bcs2, string, sFPoint, sFSize);
        assert (this.cM().bAE.acF());
        this.aER = new dsj(bcs2.JP);
        this.aES = new lzk[]{bcs2.byg.kcb, bcs2.byg.kcc, bcs2.byg.kcd, bcs2.byg.kce};
        this.aEW = this.yi();
        this.aEX = this.yi();
        this.aEX.b(SFColorRGBA.BRIGHT_WHITE_TRANSPARENT);
        this.aER.start();
    }

    public boolean a(fzj fzj2, boolean bl2) {
        return this.cM().bAm.a(fzj2, bl2);
    }

    @Override
    public final void a(clk clk2, int n2, int n3, SFPoint sFPoint) {
        assert (kax.bz(sFPoint));
        this.cM().bAm.b(clk2, n2, n3);
    }

    @Override
    public boolean a(eqi eqi2) {
        assert (this.Initialized);
        assert (eqi2 != null);
        if (eqi2 instanceof fzj) {
            return true;
        }
        return eqi2 instanceof lto;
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
        super.A();
        this.d(true);
        this.Initialized = true;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.aER.stop();
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private att yi() {
        int n2 = this.aEV++ % this.aES.length;
        att att2 = new att(this.fvt, (String)null, SFPoint.ZERO, this.getSize(), this.aES[n2]);
        this.c(att2);
        return att2;
    }

    private void yj() {
        if (this.aEW != null) {
            this.aEW.remove();
        }
        this.aEW = this.aEX;
        this.aEX = this.yi();
        this.aEX.b(SFColorRGBA.BRIGHT_WHITE_TRANSPARENT);
    }

    private void d(boolean bl2) {
        this.aER.adX().a(bl2, this.aEU);
    }

    static /* synthetic */ dsj a(aks aks2) {
        return aks2.aER;
    }

    static /* synthetic */ att b(aks aks2) {
        return aks2.aEX;
    }

    static /* synthetic */ void c(aks aks2) {
        aks2.yj();
    }
}

