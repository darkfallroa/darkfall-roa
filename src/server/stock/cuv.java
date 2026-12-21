// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class cuv
extends jwv {
    private boolean Initialized;

    public cuv(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, SFSize sFSize2, hcz hcz2, boolean bl2, hcz hcz3, hbe hbe2) {
        super(bcs2, string, sFPoint, sFSize, new et(bcs2.byg.ket, sFSize2), new kfn(hbe2), new coz(hcz2), new pi(true), new kwl(bl2), new itv(hcz3));
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
        this.refresh();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected kir a(juh juh2) {
        bcs bcs2 = this.cM();
        String string = null;
        this.cM().byg.getClass();
        return new dkt(bcs2, string, SFPoint.ZERO, 396, (idk)juh2);
    }

    @Override
    protected hbe ajH() {
        return eab.eUj;
    }

    @Override
    protected juh ajI() {
        return this.cM().bAJ.sw();
    }

    private void refresh() {
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

