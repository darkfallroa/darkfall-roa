// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class heo
extends er {
    public final inm hWb;
    private boolean Initialized;

    public heo(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, inm inm2, boolean bl2, boolean bl3) {
        super(bcs2, string, sFPoint, sFSize, inm2.kS(), bl2 ? inm2.kW() : inm2.kV(), bl3);
        this.hWb = inm2;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected boolean e(int n2, int n3) {
        assert (this.Initialized);
        if (!super.e(n2, n3)) {
            return false;
        }
        return !this.hWb.l(n2, n3);
    }

    @Override
    public String toString() {
        return null;
    }

    @Override
    protected void d(List list) {
        this.cM().a(null, this.hWb, list);
        super.d(list);
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

