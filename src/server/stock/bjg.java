// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class bjg
extends alc {
    private final bvr cvk;
    private boolean Initialized;

    public bjg(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, SFSize sFSize2, SFPoint sFPoint2) {
        super(hnf2, string, sFPoint, sFSize);
        this.cvk = new bvr(sFSize2, sFPoint2);
    }

    public final int getRowCount() {
        return this.cvk.getRowCount();
    }

    public final int Od() {
        return this.cvk.c(SFDimension.HORIZONTAL);
    }

    public final int c(SFDimension sFDimension) {
        return this.cvk.c(sFDimension);
    }

    public final eqi O(int n2, int n3) {
        assert (this.Initialized);
        return this.cvk.B(n2, n3);
    }

    public final void b(int n2, int n3, eqi eqi2) {
        assert (n2 >= 0 && n2 < this.getRowCount()) : n2;
        assert (n3 >= 0 && n3 < this.Od()) : n3;
        assert (this.cvk.B(n2, n3) == null);
        if (eqi2 != null) {
            this.c(eqi2);
        }
        this.cvk.d(n2, n3, eqi2);
    }

    public final eqi c(int n2, int n3, eqi eqi2) {
        assert (this.Initialized);
        assert (n2 >= 0 && n2 < this.getRowCount()) : n2;
        assert (n3 >= 0 && n3 < this.Od()) : n3;
        if (eqi2 != null) {
            this.c(eqi2);
        }
        this.cvk.c(n2, n3, eqi2);
        if (eqi2 != null) {
            this.oZ();
        }
        return eqi2;
    }

    public final int a(SFDimension sFDimension, int n2) {
        assert (this.Initialized);
        return this.cvk.a(sFDimension, n2);
    }

    public final boolean a(SFDimension sFDimension, int n2, int n3) {
        if (!this.cvk.a(sFDimension, n2, n3)) {
            return false;
        }
        if (this.Initialized) {
            this.oZ();
        }
        return true;
    }

    public final SFSize P(int n2, int n3) {
        return this.cvk.P(n2, n3);
    }

    public final SFPoint Q(int n2, int n3) {
        return this.cvk.Q(n2, n3);
    }

    public final void oZ() {
        int n2 = 3;
        if (!this.cvk.a(this.getSize(), n2)) {
            // empty if block
        }
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
        this.oZ();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.oZ();
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

