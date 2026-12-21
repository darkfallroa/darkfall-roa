// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lto
extends gh
implements fzu {
    private final iiv bd = new iiv(null);
    public final int gcR;
    public final int gcS;
    public final hcz cDn = new hjm(this);
    private boolean Initialized;
    private hgi ltX;

    public lto(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, bjl bjl2, int n2, int n3) {
        super(bcs2, string, sFPoint, sFSize, SFControlButton$Mode.Click, bjl2);
        this.gcR = n2;
        this.gcS = n3;
    }

    public final void refresh() {
        inm inm2 = this.cN().aHP.ct(this.gcR, this.gcS);
        assert (inm2 != null);
        lqj lqj2 = this.cN().aHP.cu(this.gcR, this.gcS);
        if (this.ltX != null && (inm2 != this.ltX.hWb || lqj2 != this.ltX.fgo)) {
            this.cqM();
        }
        if (this.ltX == null) {
            this.a(inm2, lqj2);
        }
        this.cqL();
    }

    @Override
    public void df() {
        assert (this.Initialized);
        assert (this.cM().bAE.acF());
        if (this.eE()) {
            this.eO();
        }
    }

    @Override
    public void dg() {
        this.cqK();
    }

    @Override
    public boolean a(alc alc2, boolean bl2) {
        if (alc2 instanceof gur) {
            if (!bl2) {
                this.b(this.cM().bAE.acA());
                this.cN().aHP.cs(this.gcR, this.gcS);
                return false;
            }
        } else {
            if (alc2 instanceof hlw) {
                hlw hlw2 = (hlw)alc2;
                return hlw2.a(this, bl2);
            }
            return false;
        }
        return true;
    }

    @Override
    public void dh() {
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
        if (this.ltX != null) {
            this.pp(false);
        }
        this.k(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void G() {
        assert (this.Initialized);
        super.G();
        this.cM().bAE.b(this, this.fvt.bsZ());
    }

    @Override
    protected void eK() {
        super.eK();
        this.cN().aHP.cw(this.gcR, this.gcS);
        this.cN().aHP.crP();
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private void cqK() {
        assert (this.Initialized);
        SFColorRGBA sFColorRGBA = SFColorRGBA.COLORSHIFT_NEUTRAL;
        if (this.ltX.fgo == null) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.cM().byg.kbk);
        } else if (this.ltX.fgo.isConstructed() && !this.ltX.fgo.isEnabled()) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.cM().kCZ.arp);
        }
        if (this.cM().bAE.acF() && this.cM().bAE.acy() == this) {
            if (!this.cM().bAE.acz()) {
                sFColorRGBA = sFColorRGBA.newShiftedBy(this.cM().byg.kbh);
            }
        } else if (this.aGp()) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.cM().kCZ.arq);
        }
        this.bd.T(sFColorRGBA);
    }

    private void cqL() {
        lqj lqj2 = this.cN().aHP.cu(this.gcR, this.gcS);
        this.pv(lqj2 == null || !lqj2.isConstructed() || !lqj2.isEnabled());
        this.cqK();
    }

    private void a(inm inm2, lqj lqj2) {
        assert (this.ltX == null);
        if (inm2 instanceof aur) {
            this.ltX = new fzj(this.cM(), null, SFPoint.ZERO, this.getSize(), (clk)lqj2, (aur)inm2, true, false, false, true);
        } else if (inm2 instanceof bie) {
            this.ltX = new cew(this.cM(), (String)null, SFPoint.ZERO, (bie)inm2, (gft)lqj2, false, false);
        } else assert (false) : lqj2;
        this.c(this.ltX);
        this.pp(true);
    }

    private void cqM() {
        assert (this.ltX != null);
        this.pp(false);
        if (this.ltX.isInitialized()) {
            this.ltX.remove();
        }
        this.ltX = null;
    }

    private void pp(boolean bl2) {
        this.bd.a(bl2, this.ltX.hM);
        if (this.ltX.fgo != null) {
            this.ltX.fgo.gO().a(bl2, this.cDn);
        }
    }

    private void k(boolean bl2) {
        assert (kax.nt(bl2));
    }

    static /* synthetic */ void a(lto lto2) {
        lto2.cqL();
    }
}

