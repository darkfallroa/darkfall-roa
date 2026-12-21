// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class fax
extends egc {
    private final dck fwH;
    private final gh dax;
    private boolean Initialized;
    private final kii bjK = new hme(this);
    private final hcz fTZ = new hmf(this);

    public fax(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(bcs2, string, sFPoint, sFSize, bcs2.byE, new yh[0]);
        this.fwH = new dck(this.fvt, "TextField", SFPoint.ZERO, new SFSize(100, 16), this.cM().kDK, "Test");
        this.c(this.fwH);
        this.dax = new gtt(this.fvt, "Button", SFPoint.ZERO, new SFSize(100, 32), SFControlButton$Mode.Click, this.cM().kDY);
        this.c(this.dax);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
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
        if (this.aLN()) {
            return this.fvt.iqD;
        }
        return super.eF();
    }

    @Override
    protected void G() {
        assert (this.Initialized);
        if (this.aLN()) {
            this.cM().bAE.b(this, this.fvt.bsZ());
        }
        super.G();
    }

    private bcs cM() {
        return (bcs)this.fvt;
    }

    private boolean aLN() {
        assert (this.Initialized);
        return this.b(this.aFW(), gh.class) == null;
    }

    private void d(boolean bl2) {
        this.a(bl2, this.bjK, 27, SFKeyModifier.SetOfNone);
        this.dax.eB().a(bl2, this.fTZ);
    }

    static /* synthetic */ bcs a(fax fax2) {
        return fax2.cM();
    }
}

