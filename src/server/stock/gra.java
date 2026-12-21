// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class gra
extends an {
    private final att cIJ;
    private boolean Initialized;

    public gra(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, lty lty2) {
        super(hnf2, string, sFPoint, sFSize);
        assert (lty2 != null);
        this.cIJ = new att(this.fvt, (String)null, SFPoint.ZERO, sFSize, lty2.cOD);
        this.cIJ.b(lty2.cOE);
        this.c(this.cIJ);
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

    @Override
    protected void cL() {
        this.cIJ.e(this.getSize());
    }
}

