// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jau
extends kzs {
    private final SFColorRGBA atbp;
    private final nky atbq;
    private final lgj atbr;
    private boolean Initialized;

    protected jau(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nky nky2, SFColorRGBA sFColorRGBA) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nky2, sFColorRGBA, new jav(nky2));
    }

    protected jau(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nky nky2, SFColorRGBA sFColorRGBA, lgj lgj2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axck, true, new kzt[]{new kzt(250, sFGuiDarkfall.awub)}, lgj2);
        this.atbp = sFColorRGBA;
        this.atbq = nky2;
        this.atbr = lgj2;
    }

    public final void nrn() {
        this.atbr.pwj();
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

    protected jaw nro() {
        return new jaw(this);
    }

    @Override
    protected /* synthetic */ kzu nqu() {
        return this.nro();
    }

    @Override
    protected /* synthetic */ kpy nqv() {
        return this.nro();
    }
}

