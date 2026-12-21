// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class llo
extends egc {
    private boolean Initialized;

    public llo(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, fkr fkr2, hbe hbe2) {
        super(bcs2, string, sFPoint, sFSize, fkr2, new kfn(hbe2), new pi(true), new kwl(true));
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected gdn eF() {
        assert (this.Initialized);
        SFPoint sFPoint = this.aFW();
        eqi eqi2 = this.a(sFPoint, eqi.class);
        if (eqi2 != null) {
            if (this.m(eqi2)) {
                return eqi2.aGj();
            }
            return this.fvt.iqD;
        }
        return super.eF();
    }

    @Override
    protected void G() {
        assert (this.Initialized);
        SFPoint sFPoint = this.aFW();
        eqi eqi2 = this.a(sFPoint, eqi.class);
        if (eqi2 != null) {
            if (this.m(eqi2)) {
                super.G();
                return;
            }
            this.aBZ();
        }
    }

    protected bcs cM() {
        return (bcs)this.fvt;
    }

    protected amh cN() {
        return this.cM().cN();
    }
}

