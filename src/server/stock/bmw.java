// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class bmw
extends alc {
    private final hzv cEX;
    private final iiv bd = new iiv(null);
    private final cmi cEY;
    private final hcz hz = new kct(this);
    private boolean Initialized;
    private boolean aAG;
    private double anS;
    private double btc;
    private double btd;

    public bmw(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, cmi cmi2, double d2, double d3, double d4, hbe hbe2) {
        super(bcs2, string, sFPoint, sFSize);
        this.cEY = cmi2;
        this.anS = d2;
        this.btc = d3;
        this.btd = d4;
        this.cEX = new hzv(bcs2, null, SFPoint.ZERO, sFSize, cmi2.dMI, (float)this.anS, (float)this.btd, 0.0f, hbe2);
        this.c(this.cEX);
    }

    public final double SL() {
        assert (this.Initialized);
        return this.anS;
    }

    public final boolean a(double d2, double d3, double d4) {
        assert (this.Initialized);
        if (d2 == this.anS && d4 == this.btd) {
            return false;
        }
        this.anS = d2;
        this.btc = d3;
        this.btd = d4;
        this.cEX.K((float)this.anS, (float)this.btd);
        this.update();
        return true;
    }

    public final double SM() {
        assert (this.Initialized);
        return this.btd;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.bO(true);
        this.update();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        if (this.aAG) {
            this.fvt.JP.aun().a(false, this.hz);
        }
        this.bO(false);
        super.B();
        this.Initialized = false;
    }

    private void update() {
        double d2 = this.fvt.JP.auk();
        this.cEX.aP(d2);
        boolean bl2 = this.btd != 0.0;
        this.cEX.ht(!bl2);
        this.bd.T(d2 < this.btc ? this.cEY.dMJ : this.cEY.dMK);
        if (bl2 != this.aAG) {
            this.fvt.JP.aun().a(bl2, this.hz);
            this.aAG = bl2;
        }
    }

    private void bO(boolean bl2) {
        this.cEX.b(bl2, this.bd);
    }

    static /* synthetic */ boolean a(bmw bmw2) {
        return bmw2.Initialized;
    }

    static /* synthetic */ void b(bmw bmw2) {
        bmw2.update();
    }
}

