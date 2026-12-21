// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public abstract class lx
extends lvr {
    protected final kii tc = new dmh(this);
    private final kii td = new dmj(this);
    private final hcz te = new dml(this);
    private final hcz tf = new dmm(this);
    protected final kii tg = new dmp(this);
    private boolean Initialized;
    private eqi th;
    private boolean ti;

    public lx(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, aes aes2) {
        super(hnf2, string, sFPoint, sFSize, aes2);
    }

    public final void hV() {
        assert (!this.hX());
        this.th = this.ic();
        this.fvt.a("Dropbox", this.th);
        this.J(true);
    }

    public final void hW() {
        assert (this.hX());
        this.ia();
        this.ig();
    }

    public final void cancel() {
        assert (this.hX());
        this.ib();
        this.ig();
    }

    public final boolean hX() {
        return this.th != null;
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
        if (this.hX()) {
            this.ig();
        }
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void G() {
        super.G();
        this.ie();
    }

    @Override
    protected void cJ() {
        super.cJ();
        this.if();
    }

    @Override
    protected void eG() {
        super.eG();
    }

    protected void hY() {
        this.cancel();
    }

    protected void hZ() {
        this.hW();
    }

    protected abstract void ia();

    protected abstract void ib();

    protected abstract eqi ic();

    protected void J(boolean bl2) {
        this.K(bl2);
        if (bl2) {
            this.th.aGt();
        } else {
            this.th = null;
        }
    }

    protected boolean id() {
        return true;
    }

    private void ie() {
        if (this.aGh()) {
            if (!this.hX()) {
                this.hV();
                this.ti = true;
            }
        } else if (this.th == null || !this.th.contains(this.th.aFW())) {
            this.cancel();
        }
    }

    private void if() {
        if (this.aGh()) {
            if (this.ti) {
                this.ti = false;
            } else if (this.hX()) {
                this.hW();
            }
        } else if (this.th != null && this.th.contains(this.th.aFW())) {
            if (this.id()) {
                this.hW();
            }
        } else if (this.hX() && this.id()) {
            this.hW();
        }
    }

    private void ig() {
        assert (this.th != null);
        this.fvt.v(this.th);
        assert (this.th == null);
        if (this.fvt.btm() && this.ti) {
            this.aGy();
        }
    }

    private void K(boolean bl2) {
        this.th.aFO().a(bl2, this.te);
        this.th.a(bl2, this.tc, 27, SFKeyModifier.SetOfNone);
        this.th.a(bl2, this.td, 13, SFKeyModifier.SetOfNone);
        this.fvt.aFR().a(bl2, this.tf);
    }

    private void ih() {
        if (this.fvt.btm()) {
            this.ie();
        } else {
            this.if();
        }
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }

    static /* synthetic */ boolean a(lx lx2) {
        return lx2.Initialized;
    }

    static /* synthetic */ void b(lx lx2) {
        lx2.ih();
    }
}

