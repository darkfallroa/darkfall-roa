// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;

public class egy
extends kir {
    private final bfc flC;
    private boolean Initialized;

    public egy(bcs bcs2, String string, SFPoint sFPoint, int n2, gbl gbl2) {
        super(bcs2, string, sFPoint, n2, gbl2);
        int n3 = this.hWk.Rc.X;
        int n4 = this.hWk.Rc.Y;
        int n5 = this.getWidth() - (n3 * 2 + 140 + this.hWk.Rd.X);
        int n6 = n3;
        int n7 = this.getHeight() - n4 + 20 + 10;
        hkf hkf2 = this.cM().gkd;
        this.flC = null;
        this.aJ(n2, n7 + n4);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
        this.oY();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void nh() {
        super.nh();
        this.oY();
    }

    private bcs cM() {
        return (bcs)this.fvt;
    }

    private void oY() {
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

