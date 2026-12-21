// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class gur
extends dnw {
    private final dqy hJc;
    private boolean Initialized;

    public gur(bcs bcs2, String string) {
        super(bcs2, string, false);
        this.hJc = new dqy(bcs2, null, SFPoint.ZERO);
        this.c(this.hJc);
        this.hF();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected boolean b(eqi eqi2) {
        assert (this.Initialized);
        assert (eqi2 != null);
        if (super.b(eqi2)) {
            return true;
        }
        if (this.a(this.aFW(), an.class) != null) {
            return false;
        }
        if (eqi2 instanceof lto) {
            return true;
        }
        if (eqi2 instanceof dpk) {
            return true;
        }
        return eqi2 instanceof gmj;
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.hF();
    }

    @Override
    protected void qJ() {
        assert (this.Initialized);
        if (this.cM().IY()) {
            super.qJ();
        } else {
            this.i((eqi)null);
        }
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private void hF() {
        this.hJc.aI(this.aGe().getPointToCenter((SFSize)this.hJc.getSize()).X, 0);
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

