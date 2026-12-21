// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class azz
extends aug
implements ajy {
    private boolean Initialized;

    public azz(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, eps eps2, boolean bl2, boolean bl3) {
        super(hnf2, string, sFPoint, sFSize, eps2, bl2, bl3);
    }

    public boolean a(had had2, boolean bl2) {
        alc alc2 = this.cM().bAE.acA();
        if (alc2 != this) {
            return false;
        }
        if (!bl2) {
            int n2 = this.e(this.aFW());
            if (n2 == -1 || n2 >= this.bhU.size()) {
                n2 = this.bhU.size();
            }
            int n3 = this.d(had2.hgw);
            this.bhU.remove(had2);
            if (n2 >= n3) {
                --n2;
            }
            had2.b(this);
            this.bhU.add(n2, had2);
            this.g(-1, false);
            this.g(n2, true);
        }
        return true;
    }

    @Override
    public boolean a(eqi eqi2) {
        return eqi2 instanceof had;
    }

    @Override
    public void qH() {
    }

    @Override
    public void qI() {
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        this.Initialized = false;
        super.B();
    }

    @Override
    protected gem a(evu evu2, String string) {
        return new had(this.cM(), string, evu2, this.bhT.fvk, this.bhW, this.bhX);
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

