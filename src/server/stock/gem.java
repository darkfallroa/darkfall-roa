// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class gem
extends bua {
    public final evu hgw;
    public final fll hgx;
    public final boolean hgy;
    public final boolean hgz;
    private final hcz hgA = new lri(this);
    private final hcz hgB = new lrg(this);
    private boolean Initialized;
    private boolean flF;
    private gh dBW;
    private gh fjn;

    public gem(hnf hnf2, String string, evu evu2, fll fll2, boolean bl2, boolean bl3) {
        super(hnf2, string, SFPoint.ZERO, SFSize.llm, SFControlButton$Mode.Toggle, fll2.aLH, evu2.zL());
        this.hgw = evu2;
        this.hgx = fll2;
        this.hgy = bl2;
        this.hgz = bl3;
    }

    public void dK(boolean bl2) {
        if (bl2 == this.flF) {
            return;
        }
        this.flF = bl2;
        if (this.Initialized) {
            this.bcr();
        }
    }

    public boolean Sd() {
        return this.flF;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        assert (this.aFV() instanceof aug);
        super.A();
        this.Initialized = true;
        this.d(true);
        this.oZ();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        this.Initialized = false;
        super.B();
    }

    @Override
    protected void eK() {
        alc alc2 = this.aFV();
        if (alc2 instanceof aug) {
            aug aug2 = (aug)alc2;
            aug2.a(this.hgw, true);
        }
    }

    @Override
    public String toString() {
        return null;
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.oZ();
    }

    @Override
    protected void G() {
        gh gh2 = this.bcs();
        if (gh2 != null) {
            gh2.aGk();
            return;
        }
        super.G();
    }

    @Override
    protected void cJ() {
        gh gh2 = this.bcs();
        if (gh2 != null) {
            gh2.aGl();
            return;
        }
        super.cJ();
    }

    protected void bcr() {
        assert (this.Initialized);
        if (this.Sd()) {
            if (this.hgy) {
                this.dBW = new jat(this.fvt, null, SFPoint.ZERO, null, SFControlButton$Mode.Click, this.hgx.esR, this.hgx.ggO);
                this.dBW.eB().a(true, this.hgA);
                this.c(this.dBW);
            }
            if (this.hgz) {
                this.fjn = new jat(this.fvt, null, SFPoint.ZERO, null, SFControlButton$Mode.Click, this.hgx.esR, this.hgx.ggP);
                this.fjn.eB().a(true, this.hgB);
                this.c(this.fjn);
            }
        } else {
            if (this.dBW != null) {
                this.dBW.remove();
                this.dBW = null;
            }
            if (this.fjn != null) {
                this.fjn.remove();
                this.fjn = null;
            }
        }
        this.oZ();
    }

    protected void asj() {
    }

    protected void ask() {
    }

    private void oZ() {
        int n2 = this.getWidth() - this.hgx.ggQ.X;
        int n3 = this.hgx.ggQ.Y;
        if (this.dBW != null) {
            this.dBW.aI(n2 -= this.dBW.getWidth(), n3);
            n2 -= this.hgx.ggR;
        }
        if (this.fjn != null) {
            this.fjn.aI(n2 -= this.fjn.getWidth(), n3);
            n2 -= this.hgx.ggR;
        }
    }

    protected final gh bcs() {
        if (this.dBW != null && this.dBW.aGp()) {
            return this.dBW;
        }
        if (this.fjn != null && this.fjn.aGp()) {
            return this.fjn;
        }
        return null;
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

