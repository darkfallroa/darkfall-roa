// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class cka
extends am {
    private final SFColorRGBA anw;
    private final gft bjD;
    private final ge bbj;
    private final gzh bbk;
    private boolean Initialized;

    protected cka(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, ge ge2, gft gft2, SFColorRGBA sFColorRGBA) {
        this(bcs2, string, sFPoint, sFSize, ge2, gft2, sFColorRGBA, new kpq(ge2));
    }

    protected cka(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, ge ge2, gft gft2, SFColorRGBA sFColorRGBA, gzh gzh2) {
        super(bcs2, string, sFPoint, sFSize, bcs2.kEP, true, new iap[]{new iap(250, bcs2.kDk)}, gzh2);
        this.bjD = gft2;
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

    protected des aeC() {
        return new des(this);
    }

    static /* synthetic */ ge a(cka cka2) {
        return cka2.bbj;
    }

    static /* synthetic */ gft b(cka cka2) {
        return cka2.bjD;
    }

    static /* synthetic */ SFColorRGBA c(cka cka2) {
        return cka2.anw;
    }
}

