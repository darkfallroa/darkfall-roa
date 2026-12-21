// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import spenefett.gui.framework.SFScrollMode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class esa
extends alc
implements koi {
    private final boolean fzD;
    private final List fzE = Collections.unmodifiableList(Arrays.asList(new jpr(this, SFDimension.VERTICAL, SFScrollMode.END, SFDirection1D.BACKWARD), new jpr(this, SFDimension.VERTICAL, SFScrollMode.LINE, SFDirection1D.BACKWARD), new jpr(this, SFDimension.VERTICAL, SFScrollMode.PAGE, SFDirection1D.BACKWARD), new jpr(this, SFDimension.VERTICAL, SFScrollMode.PAGE, SFDirection1D.FORWARD), new jpr(this, SFDimension.VERTICAL, SFScrollMode.LINE, SFDirection1D.FORWARD), new jpr(this, SFDimension.VERTICAL, SFScrollMode.END, SFDirection1D.FORWARD), new jpr(this, SFDimension.HORIZONTAL, SFScrollMode.END, SFDirection1D.BACKWARD), new jpr(this, SFDimension.HORIZONTAL, SFScrollMode.LINE, SFDirection1D.BACKWARD), new jpr(this, SFDimension.HORIZONTAL, SFScrollMode.PAGE, SFDirection1D.BACKWARD), new jpr(this, SFDimension.HORIZONTAL, SFScrollMode.PAGE, SFDirection1D.FORWARD), new jpr(this, SFDimension.HORIZONTAL, SFScrollMode.LINE, SFDirection1D.FORWARD), new jpr(this, SFDimension.HORIZONTAL, SFScrollMode.END, SFDirection1D.FORWARD)));
    private final kbt fvI = new kbt();
    private final hcz fzF = new fvo(this);
    private final hcz fzG = new fvm(this);
    private final hcz fzH = new fvr(this);
    private boolean Initialized;
    private ggb fzI;

    public esa(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, boolean bl2) {
        super(hnf2, string, sFPoint, sFSize);
        this.fzD = bl2;
    }

    public final ggb aHI() {
        return this.fzI;
    }

    @Override
    public final void a(ggb ggb2) {
        assert (!this.Initialized);
        assert (this.fzI == null);
        assert (ggb2 != null);
        this.fzI = ggb2;
        this.c(this.fzI);
        this.i(this.fzI);
    }

    public final int h(SFDimension sFDimension) {
        assert (this.Initialized);
        if (this.fzI == null) {
            return 0;
        }
        int n2 = this.fzI.g(sFDimension);
        return -n2;
    }

    public final SFPoint aHJ() {
        assert (this.Initialized);
        return new SFPoint(this.h(SFDimension.HORIZONTAL), this.h(SFDimension.VERTICAL));
    }

    public final int i(SFDimension sFDimension) {
        assert (this.Initialized);
        if (this.fzI == null) {
            return 0;
        }
        int n2 = this.fzI.aGb().getCoordinate(sFDimension);
        return -n2;
    }

    public final SFPoint aHK() {
        assert (this.Initialized);
        if (this.fzI == null) {
            return SFPoint.ZERO;
        }
        return this.fzI.aGb();
    }

    public final void a(SFPoint sFPoint, SFPoint sFPoint2) {
        int n2 = sFPoint.X - sFPoint2.X;
        int n3 = sFPoint.Y - sFPoint2.Y;
        this.aM(n2, n3);
    }

    public final void y(SFPoint sFPoint) {
        this.aM(sFPoint.X, sFPoint.Y);
    }

    public final void aM(int n2, int n3) {
        int n4 = this.j(SFDimension.HORIZONTAL, n2);
        int n5 = this.j(SFDimension.VERTICAL, n3);
        this.fzI.aI(-n4, -n5);
    }

    public final void g(SFDimension sFDimension, int n2) {
        int n3 = this.j(sFDimension, n2);
        int n4 = this.fzI.aGb().getCoordinate(sFDimension.other());
        SFPoint sFPoint = new SFPoint(sFDimension, -n3, n4);
        this.fzI.x(sFPoint);
    }

    public final void a(SFDimension sFDimension, int n2, boolean bl2) {
        assert (this.Initialized);
        n2 = this.j(sFDimension, n2);
        if (bl2) {
            this.fzI.a(sFDimension, -n2, (float)this.fvt.bta());
        } else {
            int n3 = this.aGb().getCoordinate(sFDimension.other());
            SFPoint sFPoint = new SFPoint(sFDimension, -n2, n3);
            this.fzI.x(sFPoint);
        }
    }

    public final int j(SFDimension sFDimension) {
        if (this.fzI == null) {
            return 0;
        }
        int n2 = this.fzI.getExtent(sFDimension);
        assert (n2 >= 0);
        return n2;
    }

    public final SFSize aHL() {
        assert (this.Initialized);
        return new SFSize(this.j(SFDimension.HORIZONTAL), this.j(SFDimension.VERTICAL));
    }

    @Override
    public final void a(SFDimension sFDimension, SFScrollMode sFScrollMode, SFDirection1D sFDirection1D, int n2) {
        assert (this.Initialized);
        assert (sFDirection1D != SFDirection1D.NONE);
        int n3 = this.i(sFDimension);
        for (int i2 = 0; i2 < n2; ++i2) {
            n3 = this.b(sFDimension, sFScrollMode, sFDirection1D, n3);
        }
        this.g(sFDimension, n3);
    }

    @Override
    public final SFSize aHM() {
        assert (this.Initialized);
        return this.getSize();
    }

    @Override
    public final gve aHN() {
        return this.aFQ();
    }

    public final void k(SFRectangle sFRectangle) {
        assert (this.Initialized);
        for (SFDimension sFDimension : SFDimension.values()) {
            int n2 = sFRectangle.getCoordinate(sFDimension);
            int n3 = sFRectangle.getExtent(sFDimension);
            int n4 = this.i(sFDimension);
            n4 = this.b(sFDimension, n4, n2 + n3);
            n4 = this.b(sFDimension, n4, n2);
            this.g(sFDimension, n4);
        }
    }

    public final int b(SFDimension sFDimension, SFScrollMode sFScrollMode, SFDirection1D sFDirection1D, int n2) {
        assert (this.Initialized);
        assert (sFDirection1D != SFDirection1D.NONE);
        block0 : switch (sFScrollMode) {
            case LINE: {
                n2 = this.fzI.b(sFDimension, sFDirection1D, n2);
                break;
            }
            case PAGE: {
                int n3;
                int n4 = n2;
                int n5 = this.getExtent(sFDimension);
                while ((n3 = this.fzI.b(sFDimension, sFDirection1D, n2)) != n2) {
                    n2 = n3;
                    int n6 = Math.abs(n2 - n4);
                    if (n6 < n5) continue;
                    n2 = this.fzI.b(sFDimension, sFDirection1D.opposite(), n2);
                    if (n6 <= n5) break block0;
                    n2 = this.fzI.b(sFDimension, sFDirection1D.opposite(), n2);
                    break block0;
                }
                break;
            }
            case END: {
                n2 = sFDirection1D == SFDirection1D.BACKWARD ? 0 : this.k(sFDimension);
                break;
            }
            default: {
                assert (false) : sFScrollMode;
                break;
            }
        }
        return n2;
    }

    public final int h(SFDimension sFDimension, int n2) {
        int n3 = this.fzI.g(sFDimension);
        int n4 = n2 + n3;
        return n4;
    }

    public final SFPoint z(SFPoint sFPoint) {
        return new SFPoint(this.h(SFDimension.HORIZONTAL, sFPoint.X), this.h(SFDimension.VERTICAL, sFPoint.Y));
    }

    public final int i(SFDimension sFDimension, int n2) {
        int n3 = this.fzI.g(sFDimension);
        int n4 = -n3 + n2;
        return n4;
    }

    public final SFPoint A(SFPoint sFPoint) {
        return new SFPoint(this.i(SFDimension.HORIZONTAL, sFPoint.X), this.i(SFDimension.VERTICAL, sFPoint.Y));
    }

    public final void akS() {
        this.e(this.fzI.getSize());
    }

    public final hcz a(SFDimension sFDimension, SFScrollMode sFScrollMode, SFDirection1D sFDirection1D) {
        return this.b(sFDimension, sFScrollMode, sFDirection1D);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        assert (this.fzI != null);
        super.A();
        this.Initialized = true;
        this.k(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.k(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.aHP();
        this.fzI.f(this.getSize());
    }

    @Override
    protected boolean ar(int n2) {
        assert (this.Initialized);
        if (super.ar(n2)) {
            return true;
        }
        if (this.fzI.rm(n2)) {
            return true;
        }
        SFDirection1D sFDirection1D = n2 > 0 ? SFDirection1D.BACKWARD : SFDirection1D.FORWARD;
        int n3 = Math.abs(n2) * this.fvt.Of();
        this.a(SFDimension.VERTICAL, SFScrollMode.LINE, sFDirection1D, n3);
        return true;
    }

    @Override
    protected boolean a(int n2, boolean bl2, Set set) {
        assert (this.Initialized);
        if (super.a(n2, bl2, set)) {
            return true;
        }
        if (this.fzI.b(n2, bl2, set)) {
            return true;
        }
        return this.fvI.a(n2, set);
    }

    @Override
    protected boolean bL(int n2) {
        assert (this.Initialized);
        if (super.bL(n2)) {
            return true;
        }
        return this.fzI.rl(n2);
    }

    protected void Ld() {
        assert (this.Initialized);
        this.aHP();
    }

    protected void aHO() {
        assert (this.Initialized);
        this.aHP();
    }

    protected int k(SFDimension sFDimension) {
        int n2 = this.j(sFDimension) - this.getExtent(sFDimension);
        n2 = Math.max(0, n2);
        return n2;
    }

    protected void hE(boolean bl2) {
        SFDirection1D sFDirection1D = SFDirection1D.FORWARD;
        if (this.fzD) {
            sFDirection1D = sFDirection1D.opposite();
        }
        SFDirection1D sFDirection1D2 = sFDirection1D.opposite();
        this.a(bl2, SFDimension.VERTICAL, SFScrollMode.LINE, sFDirection1D2, 38, SFKeyModifier.SetOfNone);
        this.a(bl2, SFDimension.VERTICAL, SFScrollMode.PAGE, sFDirection1D2, 33, SFKeyModifier.SetOfNone);
        this.a(bl2, SFDimension.VERTICAL, SFScrollMode.PAGE, sFDirection1D2, 38, SFKeyModifier.SetOfCtrl);
        this.a(bl2, SFDimension.VERTICAL, SFScrollMode.END, sFDirection1D2, 33, SFKeyModifier.SetOfCtrl);
        this.a(bl2, SFDimension.VERTICAL, SFScrollMode.END, sFDirection1D2, 36, SFKeyModifier.SetOfCtrl);
        this.a(bl2, SFDimension.VERTICAL, SFScrollMode.LINE, sFDirection1D, 40, SFKeyModifier.SetOfNone);
        this.a(bl2, SFDimension.VERTICAL, SFScrollMode.PAGE, sFDirection1D, 34, SFKeyModifier.SetOfNone);
        this.a(bl2, SFDimension.VERTICAL, SFScrollMode.PAGE, sFDirection1D, 40, SFKeyModifier.SetOfCtrl);
        this.a(bl2, SFDimension.VERTICAL, SFScrollMode.END, sFDirection1D, 34, SFKeyModifier.SetOfCtrl);
        this.a(bl2, SFDimension.VERTICAL, SFScrollMode.END, sFDirection1D, 35, SFKeyModifier.SetOfCtrl);
        this.a(bl2, SFDimension.HORIZONTAL, SFScrollMode.LINE, sFDirection1D2, 37, SFKeyModifier.SetOfNone);
        this.a(bl2, SFDimension.HORIZONTAL, SFScrollMode.PAGE, sFDirection1D2, 37, SFKeyModifier.SetOfCtrl);
        this.a(bl2, SFDimension.HORIZONTAL, SFScrollMode.END, sFDirection1D2, 36, SFKeyModifier.SetOfNone);
        this.a(bl2, SFDimension.HORIZONTAL, SFScrollMode.LINE, sFDirection1D, 39, SFKeyModifier.SetOfNone);
        this.a(bl2, SFDimension.HORIZONTAL, SFScrollMode.PAGE, sFDirection1D, 39, SFKeyModifier.SetOfCtrl);
        this.a(bl2, SFDimension.HORIZONTAL, SFScrollMode.END, sFDirection1D, 35, SFKeyModifier.SetOfNone);
    }

    private void a(boolean bl2, SFDimension sFDimension, SFScrollMode sFScrollMode, SFDirection1D sFDirection1D, int n2, Set set) {
        jpr jpr2 = this.b(sFDimension, sFScrollMode, sFDirection1D);
        this.fvI.a(bl2, jpr2, n2, set);
    }

    private int j(SFDimension sFDimension, int n2) {
        n2 = Math.max(0, n2);
        n2 = Math.min(n2, this.k(sFDimension));
        if (this.fzI.isInitialized()) {
            n2 = this.fzI.b(sFDimension, SFDirection1D.NONE, n2);
        }
        assert (n2 >= 0 && n2 <= this.j(sFDimension)) : n2;
        return n2;
    }

    private int b(SFDimension sFDimension, int n2, int n3) {
        int n4;
        assert (this.Initialized);
        if (n3 < n2) {
            return n3;
        }
        int n5 = this.getExtent(sFDimension);
        if (n3 > n2 + n5 && (n4 = this.fzI.b(sFDimension, SFDirection1D.NONE, n2 = n3 - n5)) < n2) {
            n2 = this.fzI.b(sFDimension, SFDirection1D.FORWARD, n2);
        }
        return n2;
    }

    private void aHP() {
        if (this.fzI.abG()) {
            this.fzI.bp();
        }
        SFPoint sFPoint = this.aHJ();
        this.y(sFPoint);
    }

    private jpr b(SFDimension sFDimension, SFScrollMode sFScrollMode, SFDirection1D sFDirection1D) {
        for (jpr jpr2 : this.fzE) {
            if (jpr.a(jpr2) != sFDimension || jpr.b(jpr2) != sFScrollMode || jpr.c(jpr2) != sFDirection1D) continue;
            return jpr2;
        }
        return null;
    }

    private void k(boolean bl2) {
        this.fzI.aFP().a(bl2, this.fzF);
        this.fzI.aFQ().a(bl2, this.fzG);
        this.fzI.bdI().a(bl2, this.fzH);
        this.hE(bl2);
    }

    static /* synthetic */ boolean a(esa esa2) {
        return esa2.Initialized;
    }

    static /* synthetic */ ggb b(esa esa2) {
        return esa2.fzI;
    }
}

