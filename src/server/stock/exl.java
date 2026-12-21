// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class exl
extends ads {
    public static final int NORTH = 0;
    public static final int WEST = 1;
    public static final int CENTER = 2;
    public static final int EAST = 3;
    public static final int SOUTH = 4;
    public static final int fGO = 5;
    private final kua[] fGP = new kua[5];
    private boolean Initialized;

    public final eqi rU(int n2) {
        assert (this.Initialized);
        if (this.fGP[n2] == null) {
            return null;
        }
        return this.fGP[n2].kKK;
    }

    public final void c(boolean bl2, eqi eqi2, int n2) {
        assert (this.Initialized);
        assert (this.g(eqi2));
        if (bl2) {
            assert (this.r(eqi2) == -1);
            assert (this.fGP[n2] == null);
            this.fGP[n2] = new kua(this, eqi2);
        } else {
            assert (this.r(eqi2) == n2);
            this.fGP[n2].destroy();
            assert (this.fGP[n2] == null);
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

    @Override
    protected void ui() {
        int n2;
        int n3;
        SFSize sFSize;
        int n4 = this.getWidth();
        int n5 = this.getHeight();
        SFPoint sFPoint = new SFPoint(0, 0);
        if (this.fGP[0] != null) {
            sFSize = this.fGP[0].kKK.aGo();
            n3 = sFSize.W;
            n2 = sFSize.H;
            if (n2 > n5) {
                n2 = n5;
            }
            sFPoint = new SFPoint(sFPoint.X, n2);
            n5 -= n2;
            n3 = n4;
            this.fGP[0].kKK.aJ(n3, n2);
            this.fGP[0].kKK.x(SFPoint.ZERO);
        }
        if (this.fGP[4] != null) {
            sFSize = this.fGP[4].kKK.aGo();
            n3 = sFSize.W;
            n2 = sFSize.H;
            if (n2 > n5) {
                n2 = n5;
            }
            n3 = n4;
            this.fGP[4].kKK.e(new SFSize(n3, n2));
            this.fGP[4].kKK.aI(0, sFPoint.Y + (n5 -= n2));
        }
        if (this.fGP[3] != null) {
            sFSize = this.fGP[3].kKK.aGo();
            n3 = sFSize.W;
            n2 = sFSize.H;
            if (n3 > n4) {
                n3 = n4;
            }
            sFPoint = new SFPoint(n3, sFPoint.Y);
            n4 -= n3;
            n2 = n5;
            this.fGP[3].kKK.aJ(n3, n2);
            this.fGP[3].kKK.aI(0, sFPoint.Y);
        }
        if (this.fGP[1] != null) {
            sFSize = this.fGP[1].kKK.aGo();
            n3 = sFSize.W;
            n2 = sFSize.H;
            if (n3 > n4) {
                n3 = n4;
            }
            n4 -= n3;
            n2 = n5;
            this.fGP[1].kKK.aJ(n3, n2);
            this.fGP[1].kKK.aI(sFPoint.Y + n5, sFPoint.Y);
        }
        if (this.fGP[2] != null) {
            this.fGP[2].kKK.aJ(n4, n5);
            this.fGP[2].kKK.aI(sFPoint.X, sFPoint.Y);
        }
    }

    protected exl(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(hnf2, string, sFPoint, sFSize);
    }

    protected final void q(eqi eqi2) {
        int n2 = this.r(eqi2);
        assert (n2 != -1);
        this.fGP[n2] = null;
    }

    private int r(eqi eqi2) {
        for (int i2 = 0; i2 < this.fGP.length; ++i2) {
            if (this.fGP[i2] == null || this.fGP[i2].kKK != eqi2) continue;
            return i2;
        }
        return -1;
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

