// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;

public class ixe
extends er {
    private final lfp jkR;
    private final lfp jkS;
    public final lof jkT;
    private boolean Initialized;
    private double jkU;
    private double jkV;
    private hdz jkW;
    private final hcz jkX = new lpz(this);
    private final hcz jkY = new lqa(this);
    private final hcz jkZ = new lqd(this);

    protected ixe(bcs bcs2, String string, SFPoint sFPoint, lof lof2) {
        this(bcs2, string, sFPoint, lof2, lof2.coJ());
    }

    private ixe(bcs bcs2, String string, SFPoint sFPoint, lof lof2, lzk lzk2) {
        super(bcs2, string, sFPoint, null, lzk2, new SFRectangle(SFPoint.ZERO, lzk2.ang), false);
        assert (lof2.coF() <= this.fvt.JP.auk());
        assert (lof2.coI() >= this.fvt.JP.auk());
        this.jkT = lof2;
        this.jkR = new lfp(this.fvt.JP);
        this.jkS = new lfp(this.fvt.JP);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        double d2 = this.fvt.JP.auk();
        this.jkU = this.jkT.coF() + this.cM().byg.kbn - d2;
        if (this.jkU >= 0.0) {
            this.jkR.aM(this.jkU);
        }
        this.jkW = new hdz(this.fvt.cvq, false);
        double d3 = this.jkT.coI() - (double)this.cM().byg.kcu - d2;
        this.jkW.aM(d3);
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        if (this.jkW.isStarted()) {
            this.jkW.stop();
        }
        this.jkW = null;
        if (this.jkR.isStarted()) {
            this.jkR.stop();
        }
        if (this.jkS.isStarted()) {
            this.jkS.stop();
        }
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void d(List list) {
        list.add(new az(this.cM().kEC, this.jkT.coK().h()));
        super.d(list);
    }

    private void d(boolean bl2) {
        this.jkR.adX().a(bl2, this.jkX);
        this.jkS.adX().a(bl2, this.jkY);
        this.jkW.bpa().a(bl2, this.jkZ);
    }

    static /* synthetic */ boolean a(ixe ixe2) {
        return ixe2.Initialized;
    }

    static /* synthetic */ lfp b(ixe ixe2) {
        return ixe2.jkR;
    }

    static /* synthetic */ double c(ixe ixe2) {
        return ixe2.jkU;
    }

    static /* synthetic */ lfp d(ixe ixe2) {
        return ixe2.jkS;
    }

    static /* synthetic */ double e(ixe ixe2) {
        return ixe2.jkV;
    }

    static /* synthetic */ double a(ixe ixe2, double d2) {
        ixe2.jkV = d2;
        return ixe2.jkV;
    }
}

