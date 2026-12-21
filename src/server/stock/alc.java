// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class alc
extends eqi {
    private final ArrayList aFh = new ArrayList();
    private final List aFi = Collections.unmodifiableList(this.aFh);
    private final hcz aFj = new bbi(this);
    private boolean Initialized;
    private eqi aFk;

    public alc(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(hnf2, string, sFPoint, sFSize);
    }

    public final void c(eqi eqi2) {
        assert (eqi2 != null);
        assert (!eqi2.isInitialized());
        assert (!this.aFh.contains(eqi2));
        eqi2.a(this);
        this.k(eqi2);
        if (this.Initialized) {
            eqi2.initialize();
        }
    }

    public final List yk() {
        return this.aFi;
    }

    public final void a(eqi eqi2, eqi eqi3) {
        assert (this.Initialized);
        assert (this.g(eqi2));
        assert (!eqi3.isInitialized());
        int n2 = this.aFh.indexOf(eqi2);
        assert (n2 != -1);
        SFRectangle sFRectangle = eqi2.aGe();
        eqi2.remove();
        eqi3.aJ(sFRectangle.W, sFRectangle.H);
        this.c(eqi3);
        eqi3.aI(sFRectangle.X, sFRectangle.Y);
        this.a(eqi3, n2);
    }

    public final eqi a(SFPoint sFPoint, Class clazz) {
        assert (this.Initialized);
        assert (eqi.class.isAssignableFrom(clazz));
        return this.c(sFPoint, clazz);
    }

    public final boolean a(eqi eqi2, SFPoint sFPoint) {
        assert (this.Initialized);
        assert (this.g(eqi2));
        sFPoint = eqi2.b(this, sFPoint);
        return eqi2.contains(sFPoint);
    }

    public final eqi b(SFPoint sFPoint, Class clazz) {
        assert (this.Initialized);
        assert (eqi.class.isAssignableFrom(clazz));
        for (int i2 = this.aFh.size() - 1; i2 >= 0; --i2) {
            alc alc2;
            eqi eqi2;
            SFPoint sFPoint2;
            eqi eqi3 = (eqi)this.aFh.get(i2);
            if (!eqi3.contains(sFPoint2 = eqi3.b(this, sFPoint))) continue;
            if (eqi3 instanceof alc && (eqi2 = (alc2 = (alc)eqi3).b(sFPoint2, clazz)) != null) {
                return eqi2;
            }
            if (!clazz.isInstance(eqi3)) continue;
            return eqi3;
        }
        return null;
    }

    public final void d(eqi eqi2) {
        assert (this.g(eqi2));
        this.a(eqi2, this.aFh.size() - 1);
    }

    public final void e(eqi eqi2) {
        assert (this.g(eqi2));
        this.a(eqi2, 0);
    }

    public final int f(eqi eqi2) {
        assert (this.g(eqi2));
        return this.aFh.indexOf(eqi2);
    }

    public final void a(eqi eqi2, int n2) {
        assert (this.g(eqi2));
        int n3 = this.aFh.indexOf(eqi2);
        assert (n3 != -1);
        if (n3 == n2) {
            return;
        }
        eqi eqi3 = (eqi)this.aFh.remove(n3);
        assert (eqi3 == eqi2);
        if (n2 >= this.aFh.size()) {
            n2 = this.aFh.size();
        }
        this.aFh.add(n2, eqi2);
        for (int i2 = Math.min(n2, n3); i2 < this.aFh.size(); ++i2) {
            eqi eqi4 = (eqi)this.aFh.get(i2);
            if (!eqi4.isInitialized()) continue;
            eqi4.aGx();
        }
        if (this.Initialized) {
            this.yq();
        }
    }

    public final eqi yl() {
        if (this.aFh.size() == 0) {
            return null;
        }
        return (eqi)this.aFh.get(this.aFh.size() - 1);
    }

    public final boolean a(eqi eqi2, float f2) {
        return this.a(eqi2, this.Se(), f2);
    }

    public final boolean a(eqi eqi2, SFRectangle sFRectangle, float f2) {
        return this.a(eqi2, eqi2.aGe(), sFRectangle, f2);
    }

    public final boolean a(eqi eqi2, SFRectangle sFRectangle, SFRectangle sFRectangle2, float f2) {
        assert (this.g(eqi2));
        SFSize sFSize = sFRectangle2.calculateOffsetToFit(sFRectangle);
        if (sFSize.W == 0 && sFSize.H == 0) {
            return false;
        }
        eqi2.b(sFSize, f2);
        return true;
    }

    public final boolean g(eqi eqi2) {
        return eqi2.aFV() == this;
    }

    public final boolean h(eqi eqi2) {
        assert (this.Initialized);
        if (this.g(eqi2)) {
            return true;
        }
        alc alc2 = eqi2.aFV();
        if (alc2 == null) {
            return false;
        }
        return this.h(alc2);
    }

    public final eqi ym() {
        return this.aFk;
    }

    public final void i(eqi eqi2) {
        assert (eqi2 == null || this.g(eqi2));
        if (eqi2 == this.aFk) {
            return;
        }
        if (eqi2 == null) {
            kax.Gm(1);
        }
        eqi eqi3 = this.aFk;
        this.bi(false);
        this.aFk = eqi2;
        this.bi(true);
        if (eqi3 != null && eqi3.isInitialized()) {
            eqi3.aGr();
        }
        if (eqi2 != null && eqi2.isInitialized()) {
            eqi2.aGr();
        }
        if (this.isInitialized()) {
            this.yr();
        }
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        if (this.aFh.size() > 0) {
            for (int i2 = 0; i2 < this.aFh.size(); ++i2) {
                eqi eqi2 = (eqi)this.aFh.get(i2);
                eqi2.initialize();
                this.a(true, eqi2, 1);
            }
            this.yq();
        }
        this.d(true);
        this.aGr();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.i((eqi)null);
        this.d(false);
        ArrayList arrayList = new ArrayList(this.aFh);
        Collections.reverse(arrayList);
        for (eqi eqi2 : arrayList) {
            if (!eqi2.isInitialized()) continue;
            eqi2.cleanup();
            this.a(eqi2, false);
        }
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void yn() {
        assert (this.Initialized);
        super.yn();
        for (int i2 = 0; i2 < this.aFh.size(); ++i2) {
            eqi eqi2 = (eqi)this.aFh.get(i2);
            eqi2.aGC();
        }
    }

    @Override
    protected void yo() {
        super.yo();
        for (eqi eqi2 : this.aFh) {
            eqi2.hv(false);
        }
    }

    @Override
    protected void ve() {
        assert (this.Initialized);
        super.ve();
        for (eqi eqi2 : this.aFh) {
            eqi2.aGa();
        }
    }

    @Override
    protected void cI() {
        assert (this.Initialized);
        super.cI();
        eqi eqi2 = this.a(this.aFW(), eqi.class);
        if (eqi2 != null) {
            eqi2.aGi();
        }
    }

    @Override
    protected boolean ar(int n2) {
        assert (this.Initialized);
        if (super.ar(n2)) {
            return true;
        }
        if (this.aFk != null) {
            return this.aFk.rm(n2);
        }
        return false;
    }

    @Override
    protected boolean a(int n2, boolean bl2, Set set) {
        assert (this.Initialized);
        if (super.a(n2, bl2, set)) {
            return true;
        }
        eqi eqi2 = this.aFk;
        if (eqi2 == null) {
            eqi2 = this.yl();
        }
        if (eqi2 != null) {
            return eqi2.b(n2, bl2, set);
        }
        return false;
    }

    @Override
    protected boolean bL(int n2) {
        assert (this.Initialized);
        if (super.bL(n2)) {
            return true;
        }
        if (this.aFk != null) {
            return this.aFk.rl(n2);
        }
        return false;
    }

    @Override
    protected gdn eF() {
        assert (this.Initialized);
        eqi eqi2 = this.a(this.aFW(), eqi.class);
        if (eqi2 != null) {
            return eqi2.aGj();
        }
        return super.eF();
    }

    @Override
    protected void G() {
        assert (this.Initialized);
        super.G();
        if (!this.Initialized) {
            return;
        }
        eqi eqi2 = this.a(this.aFW(), eqi.class);
        if (eqi2 != null) {
            eqi2.aGk();
        }
    }

    @Override
    protected void cJ() {
        assert (this.Initialized);
        super.cJ();
        if (!this.Initialized) {
            return;
        }
        eqi eqi2 = this.a(this.aFW(), eqi.class);
        if (eqi2 != null) {
            eqi2.aGl();
        }
    }

    @Override
    protected void cK() {
        assert (this.Initialized);
        super.cK();
        eqi eqi2 = this.a(this.aFW(), eqi.class);
        if (eqi2 != null && eqi2.aGp()) {
            eqi2.aGm();
        }
    }

    @Override
    protected boolean j(eqi eqi2) {
        assert (this.Initialized);
        assert (eqi2 != null);
        for (int i2 = 0; i2 < this.aFh.size(); ++i2) {
            eqi eqi3 = (eqi)this.aFh.get(i2);
            if (eqi3 == eqi2) {
                return true;
            }
            if (!eqi3.j(eqi2)) continue;
            return true;
        }
        return false;
    }

    @Override
    protected void H() {
        assert (this.Initialized);
        super.H();
        if (this.aFk != null) {
            this.aFk.aGr();
        }
    }

    @Override
    protected void a(boolean bl2, iiv iiv2) {
        for (eqi eqi2 : this.aFh) {
            eqi2.b(bl2, iiv2);
        }
    }

    @Override
    protected void yp() {
        super.yp();
        for (eqi eqi2 : this.aFh) {
            eqi2.aGx();
        }
    }

    protected void a(boolean bl2, eqi eqi2, int n2) {
        assert (this.Initialized);
        assert (this.aFV() != this);
        alc alc2 = this.aFV();
        if (alc2 != null) {
            alc2.b(bl2, eqi2, n2 + 1);
        }
    }

    protected void yq() {
        assert (this.Initialized);
        this.fvt.btf();
    }

    protected void yr() {
    }

    protected void qJ() {
        this.i((eqi)null);
    }

    protected eqi c(SFPoint sFPoint, Class clazz) {
        int n2 = this.f(SFDimension.HORIZONTAL, sFPoint.X);
        int n3 = this.f(SFDimension.VERTICAL, sFPoint.Y);
        for (int i2 = this.aFh.size() - 1; i2 >= 0; --i2) {
            int n4;
            int n5;
            eqi eqi2 = (eqi)this.aFh.get(i2);
            if (!clazz.isInstance(eqi2) || !eqi2.contains(n5 = eqi2.e(SFDimension.HORIZONTAL, n2), n4 = eqi2.e(SFDimension.VERTICAL, n3))) continue;
            return eqi2;
        }
        return null;
    }

    protected final void b(boolean bl2, eqi eqi2, int n2) {
        if (this.Initialized) {
            this.a(bl2, eqi2, n2 + 1);
        }
    }

    public final void k(eqi eqi2) {
        assert (this.g(eqi2));
        assert (!this.aFh.contains(eqi2));
        this.aFh.add(eqi2);
        if (this.Initialized) {
            this.yq();
            this.a(true, eqi2, 1);
        }
    }

    public final void a(eqi eqi2, boolean bl2) {
        assert (this.g(eqi2));
        assert (this.aFh.contains(eqi2));
        if (bl2 && this.Initialized) {
            this.a(false, eqi2, 1);
        }
        int n2 = this.aFh.indexOf(eqi2);
        assert (n2 != -1);
        eqi eqi3 = (eqi)this.aFh.remove(n2);
        assert (eqi3 == eqi2);
        eqi2.a((alc)null);
        if (bl2 && this.Initialized) {
            this.yq();
        }
    }

    private void bi(boolean bl2) {
        if (this.aFk != null) {
            this.aFk.aFO().a(bl2, this.aFj);
        }
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

