// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ffg
extends ffl {
    private final dxc aHM;
    private boolean Initialized;

    public ffg(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, dxc dxc2) {
        super(bcs2, string, sFPoint, sFSize, bcs2.kES, false, false);
        this.aHM = dxc2;
        if (this.aHM.axa() != null) {
            super.b(new ebc(this));
        }
        if (this.aHM.axb() != null) {
            super.b(new ebe(this));
        }
        if (this.aHM.axf() != null) {
            super.b(new ebd(this));
        }
        if (this.aHM.axg() != null) {
            super.b(new eaw(this));
        }
        if (this.aHM.axc() != null) {
            super.b(new eav(this));
        }
        if (this.aHM.axd() != null) {
            super.b(new eaz(this));
            super.b(new eay(this));
            super.b(new eat(this));
        }
        if (this.aHM.axe() != null) {
            super.b(new eas(this));
        }
        if (this.aHM.axk() != null) {
            super.b(new hly(this));
        }
        if (this.hPn.getTabCount() > 0) {
            this.hPn.g(0, false);
        }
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

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    private void d(boolean bl2) {
        kax.nt(bl2);
    }

    static /* synthetic */ dxc a(ffg ffg2) {
        return ffg2.aHM;
    }
}

