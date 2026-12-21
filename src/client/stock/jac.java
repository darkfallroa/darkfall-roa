// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jac
extends kzs {
    private final SFColorRGBA asyv;
    private final nky asyw;
    private final lgj asyx;
    private boolean Initialized;

    public jac(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nky nky2, SFColorRGBA sFColorRGBA) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nky2, sFColorRGBA, new jad(nky2));
    }

    protected jac(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nky nky2, SFColorRGBA sFColorRGBA, lgj lgj2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axck, true, new kzt[]{new kzt(250, sFGuiDarkfall.awub)}, lgj2);
        this.asyv = sFColorRGBA;
        this.asyw = nky2;
        this.asyx = lgj2;
    }

    public final void nrf() {
        this.asyx.pwj();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        super.cne();
        this.Initialized = false;
    }

    protected jae nrg() {
        return new jae(this);
    }

    @Override
    protected /* synthetic */ kzu nqu() {
        return this.nrg();
    }

    @Override
    protected /* synthetic */ kpy nqv() {
        return this.nrg();
    }
}

