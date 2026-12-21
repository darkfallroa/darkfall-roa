// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class iaz {
    public static final xr bK = xr.Xf;
    private final dsu JP;
    protected final iiv bd;
    private final float iIr;
    private final float iIs;
    private final hcz hz = new fz(this);
    private boolean bO;
    private float iIt = 1.0f;
    private float iIu = 1.0f;
    private boolean aAG;

    public iaz(dsu dsu2, iiv iiv2, float f2, float f3) {
        this.JP = dsu2;
        this.bd = iiv2;
        this.iIr = f2;
        this.iIs = f3;
        this.d(true);
        this.bO = true;
    }

    public final void dispose() {
        assert (this.bO);
        this.hJ(this.iIt);
        this.bAL();
        this.d(false);
        this.bO = false;
    }

    public final void lL(boolean bl2) {
        assert (this.bO);
        this.hH(bl2 ? 1.0f : 0.0f);
    }

    public final boolean isVisible() {
        assert (this.bO);
        return this.iIt == 1.0f;
    }

    private void hH(float f2) {
        if (koz.E(f2, this.iIt)) {
            return;
        }
        this.iIt = f2;
        this.bAJ();
    }

    private void bAJ() {
        this.bAL();
    }

    private void hI(float f2) {
        float f3 = f2 >= Math.abs(this.iIt - this.iIu) ? this.iIt : (this.iIt < this.iIu ? this.iIu - f2 : this.iIu + f2);
        this.hJ(f3);
    }

    private void hJ(float f2) {
        if (koz.E(f2, this.iIu)) {
            return;
        }
        this.iIu = f2;
        this.bAK();
    }

    private void bAK() {
        this.bd.T(new SFColorRGBA(1.0f, 1.0f, 1.0f, this.iIu));
        this.bAL();
    }

    private void bAL() {
        if (!koz.E(this.iIu, this.iIt)) {
            if (!this.aAG) {
                this.JP.aun().a(true, this.hz);
                this.aAG = true;
            }
        } else if (this.aAG) {
            this.JP.aun().a(false, this.hz);
            this.aAG = false;
        }
        assert (this.JP.aun().a(this.hz) == !koz.E(this.iIu, this.iIt));
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }

    static /* synthetic */ boolean a(iaz iaz2) {
        return iaz2.bO;
    }

    static /* synthetic */ dsu b(iaz iaz2) {
        return iaz2.JP;
    }

    static /* synthetic */ float c(iaz iaz2) {
        return iaz2.iIt;
    }

    static /* synthetic */ float d(iaz iaz2) {
        return iaz2.iIu;
    }

    static /* synthetic */ float e(iaz iaz2) {
        return iaz2.iIr;
    }

    static /* synthetic */ float f(iaz iaz2) {
        return iaz2.iIs;
    }

    static /* synthetic */ void a(iaz iaz2, float f2) {
        iaz2.hI(f2);
    }
}

