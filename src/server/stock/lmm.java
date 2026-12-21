// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lmm
extends am {
    private final SFColorRGBA anw;
    private final ge bbj;
    private final gzh bbk;
    private boolean Initialized;

    protected lmm(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, ge ge2, SFColorRGBA sFColorRGBA) {
        this(bcs2, string, sFPoint, sFSize, ge2, sFColorRGBA, new eve(ge2));
    }

    protected lmm(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, ge ge2, SFColorRGBA sFColorRGBA, gzh gzh2) {
        super(bcs2, string, sFPoint, sFSize, bcs2.kEP, true, new iap[]{new iap(250, bcs2.kDk)}, gzh2);
        this.anw = sFColorRGBA;
        this.bbj = ge2;
        this.bbk = gzh2;
    }

    public final void Dz() {
        this.bbk.notifyChanged();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        super.B();
        this.Initialized = false;
    }

    protected gqg cnA() {
        return new gqg(this);
    }
}

