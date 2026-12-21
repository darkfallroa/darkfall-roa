// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class dyi
extends kca {
    private final dsj eKH;
    private final SFColorRGBA ane;
    private final hcz biI = new dey(this);
    private boolean Initialized;
    static final /* synthetic */ boolean s;

    public dyi(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, lnm lnm2, SFColorRGBA sFColorRGBA) {
        super(hnf2, string, sFPoint, sFSize, lnm2, new yh[0]);
        this.ane = sFColorRGBA;
        this.eKH = new dsj(hnf2.JP);
        dck dck2 = new dck(hnf2, null, SFPoint.ZERO, SFSize.llm, ((kns)hnf2).kDk, "");
        this.y(dck2);
    }

    @Override
    protected void A() {
        if (!s && this.Initialized) {
            throw new AssertionError();
        }
        super.A();
        this.Initialized = true;
        this.eKH.start();
        this.d(true);
    }

    @Override
    protected void B() {
        if (!s && !this.Initialized) {
            throw new AssertionError();
        }
        this.d(false);
        this.eKH.stop();
        super.B();
        this.Initialized = false;
    }

    @Override
    protected boolean I() {
        return false;
    }

    private void d(boolean bl2) {
        this.eKH.adX().a(bl2, this.biI);
    }

    static /* synthetic */ dsj a(dyi dyi2) {
        return dyi2.eKH;
    }

    static /* synthetic */ SFColorRGBA b(dyi dyi2) {
        return dyi2.ane;
    }

    static {
        s = !gdf.class.desiredAssertionStatus();
    }
}

