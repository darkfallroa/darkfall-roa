// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class gh
extends lvr {
    private final SFControlButton$Mode kG;
    private final eys kH = new eys();
    private final hcz kI = new kps(this);
    private final hcz hz = new kpv(this);
    private final kii kJ = new kpx(this);
    private boolean Initialized;
    private final bjl kK;
    private boolean kL;
    private boolean kM;
    private int kN;

    public gh(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, SFControlButton$Mode sFControlButton$Mode, bjl bjl2) {
        super(hnf2, string, sFPoint, sFSize, bjl2.cvK);
        this.kG = sFControlButton$Mode;
        this.kK = bjl2;
    }

    public final gve eB() {
        return this.kH;
    }

    public final SFControlButton$Mode eC() {
        assert (this.Initialized);
        return this.kG;
    }

    public final boolean eD() {
        assert (this.Initialized);
        assert (this.kG == SFControlButton$Mode.Toggle) : this.kG;
        return this.kL;
    }

    public final boolean p(boolean bl2) {
        assert (this.kG == SFControlButton$Mode.Toggle);
        if (bl2 == this.kL) {
            return false;
        }
        this.kL = bl2;
        if (this.Initialized) {
            this.cro();
        }
        return true;
    }

    public final boolean eE() {
        assert (this.Initialized);
        return this.kM;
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
        if (this.kN > 0) {
            this.q(false);
            this.kN = 0;
        }
        if (this.kM) {
            this.eO();
        }
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected gdn eF() {
        assert (this.Initialized);
        if (!this.crl()) {
            return this.fvt.iqs;
        }
        return super.eF();
    }

    @Override
    protected void eG() {
        if (this.kG == SFControlButton$Mode.Click && this.kM) {
            this.eO();
        }
        super.eG();
    }

    @Override
    protected void eH() {
        super.eH();
        this.eM();
    }

    @Override
    protected void eI() {
        this.eM();
        super.eI();
    }

    @Override
    protected SFColorRGBA J() {
        if (!this.crl() && this.kM) {
            return this.kK.cvL;
        }
        return super.J();
    }

    protected void eJ() {
        this.aKK();
        if (this.kG == SFControlButton$Mode.Keyboard) {
            this.fvt.iqJ.a(this.kM, this.kI);
        }
        if (this.kM) {
            this.fvt.a(this.kK.cvN);
        } else if (!this.aGh()) {
            this.fvt.a(this.kK.cvO);
        } else {
            this.fvt.a(this.kK.cvP);
        }
        switch (this.kG) {
            case Click: {
                if (this.kM || !this.crm()) break;
                this.eN();
                break;
            }
            case Keyboard: {
                if (!this.kM) break;
                this.eN();
                break;
            }
            case Toggle: {
                if (!this.kM) break;
                this.eN();
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    protected void eK() {
        this.kH.aKM();
    }

    protected final boolean eL() {
        if (this.kM) {
            return true;
        }
        return this.kG == SFControlButton$Mode.Toggle && this.kL;
    }

    private final void eM() {
        boolean bl2;
        boolean bl3 = bl2 = this.crn() && this.crm();
        if (bl2 != this.kM) {
            this.kM = bl2;
            this.eJ();
        }
    }

    private final void eN() {
        if (this.kN > 0) {
            return;
        }
        this.kN = 3;
        this.q(true);
    }

    protected final void eO() {
        assert (this.Initialized);
        assert (this.kM || this.kL);
        this.crt();
    }

    private final void q(boolean bl2) {
        this.fvt.JP.aun().a(bl2, this.hz);
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
        this.a(bl2, this.kJ, 32, SFKeyModifier.SetOfNone);
    }

    static /* synthetic */ bjl a(gh gh2) {
        return gh2.kK;
    }

    static /* synthetic */ int b(gh gh2) {
        return gh2.kN;
    }

    static /* synthetic */ int c(gh gh2) {
        return gh2.kN--;
    }

    static /* synthetic */ void a(gh gh2, boolean bl2) {
        gh2.q(bl2);
    }

    static /* synthetic */ boolean d(gh gh2) {
        return gh2.Initialized;
    }
}

