// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hfa
extends ids {
    public final tu hWk;
    private final kii feK = new gwl(this);
    private final kii feL = new gwk(this);
    private boolean Initialized;
    private lvr hWl;
    private boolean hWm = false;

    public hfa(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, tu tu2) {
        super(hnf2, string, sFPoint, sFSize, tu2.Rb);
        this.hWk = tu2;
    }

    public final void bpq() {
        this.hWm = true;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
        if (!this.hWm) {
            this.hWl = this.bkZ();
            if (this.hWl != null) {
                this.hWl.aGt();
            }
        }
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void G() {
        lvr lvr2 = (lvr)this.b(this.aFW(), lvr.class);
        if (lvr2 != null && !lvr2.crl()) {
            this.b(lvr2);
        }
        super.G();
    }

    @Override
    protected int b(SFDimension sFDimension) {
        if (sFDimension == SFDimension.VERTICAL) {
            return 16;
        }
        return super.b(sFDimension);
    }

    @Override
    protected void yr() {
        eqi eqi2 = this.ym();
        if (eqi2 != null) {
            SFRectangle sFRectangle = eqi2.aGe();
            sFRectangle = sFRectangle.newExpanded(this.hWk.Re);
            this.l(sFRectangle);
        }
    }

    protected void c(SFDirection1D sFDirection1D) {
        assert (this.Initialized);
        assert (sFDirection1D == SFDirection1D.BACKWARD || sFDirection1D == SFDirection1D.FORWARD);
        lvr lvr2 = this.bpr();
        lvr2 = lvr2 == null ? this.bkZ() : this.a(lvr2, sFDirection1D);
        this.b(lvr2);
    }

    protected lvr bkZ() {
        return this.bps();
    }

    protected boolean a(lvr lvr2) {
        assert (this.h(lvr2));
        return lvr2.crl();
    }

    protected final lvr bpr() {
        return this.hWl;
    }

    protected final void b(lvr lvr2) {
        assert (lvr2 != null);
        assert (this.h(lvr2));
        if (lvr2.isFocusOwner() && lvr2 == this.hWl) {
            return;
        }
        this.hWl = lvr2;
        this.hWl.aGt();
    }

    protected final lvr bps() {
        int n2 = this.a(-1, SFDirection1D.FORWARD);
        return n2 == -1 ? null : (lvr)this.yk().get(n2);
    }

    protected final lvr bpt() {
        assert (this.Initialized);
        lvr lvr2 = this.bps();
        if (lvr2 == null) {
            return null;
        }
        return this.a(lvr2, SFDirection1D.BACKWARD);
    }

    protected final lvr a(lvr lvr2, SFDirection1D sFDirection1D) {
        assert (sFDirection1D == SFDirection1D.BACKWARD || sFDirection1D == SFDirection1D.FORWARD);
        assert (lvr2 != null && lvr2.isInitialized() && this.h(lvr2));
        if (!this.g(lvr2)) {
            alc alc2 = lvr2;
            do {
                if ((alc2 = alc2.aFV()) == this) {
                    alc2 = this.bps();
                    break;
                }
                if (alc2 != null) continue;
                return null;
            } while (!this.g(alc2) || !(alc2 instanceof lvr));
            lvr2 = alc2;
        }
        int n2 = this.yk().indexOf(lvr2);
        return (n2 = this.a(n2, sFDirection1D)) == -1 ? null : (lvr)this.yk().get(n2);
    }

    protected final int a(int n2, SFDirection1D sFDirection1D) {
        block6: {
            lvr lvr2;
            eqi eqi2;
            assert (n2 == -1 || n2 >= 0 && n2 < this.yk().size());
            assert (sFDirection1D == SFDirection1D.BACKWARD || sFDirection1D == SFDirection1D.FORWARD);
            int n3 = this.yk().size();
            if (n3 == 0) {
                return -1;
            }
            boolean bl2 = false;
            do {
                if (sFDirection1D == SFDirection1D.BACKWARD) {
                    if (--n2 >= 0) continue;
                    if (!bl2) {
                        n2 = n3 - 1;
                        bl2 = true;
                        continue;
                    }
                    break block6;
                }
                if (++n2 < n3) continue;
                if (bl2) break block6;
                n2 = 0;
                bl2 = true;
            } while (!((eqi2 = (eqi)this.yk().get(n2)) instanceof lvr) || this.a(lvr2 = (lvr)eqi2));
            return n2;
        }
        return -1;
    }

    private void d(boolean bl2) {
        this.a(bl2, this.feK, 9, SFKeyModifier.SetOfNone);
        this.a(bl2, this.feL, 9, SFKeyModifier.SetOfShift);
    }
}

