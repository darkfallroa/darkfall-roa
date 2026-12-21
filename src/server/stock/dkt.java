// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;

public class dkt
extends kir {
    private boolean Initialized;

    public dkt(bcs bcs2, String string, SFPoint sFPoint, int n2, idk idk2) {
        super(bcs2, string, sFPoint, n2, idk2);
        int n3 = this.hWk.Rc.X;
        int n4 = this.hWk.Rc.Y;
        int n5 = this.getWidth() - (n3 * 2 + 140 + this.hWk.Rd.X);
        int n6 = n3;
        int n7 = this.getHeight() - n4 + 20 + 10;
        assert (kax.Gm(n5));
        assert (kax.Gm(n6));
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

    private void oY() {
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

