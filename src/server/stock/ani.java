// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class ani
extends aue {
    public final kvn aJH;
    public final crz aJI;
    public final eck aJJ;
    public final eni aJK;
    public final hah aJL;
    private final kii aJM = new fun(this);
    private final kii aJN = new ful(this);
    private final hcz aJO = new fus(this);
    private boolean Initialized;

    public ani(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, kvn kvn2, boolean bl2, eck eck2, int n2, int[] nArray) {
        this(hnf2, string, sFPoint, sFSize, kvn2, bl2, new crz(eck2), n2, nArray);
    }

    private ani(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, kvn kvn2, boolean bl2, crz crz2, int n2, int[] nArray) {
        this(hnf2, string, sFPoint, sFSize, kvn2, bl2, crz2, ani.a((gyr)crz2, nArray), ani.a((gyr)crz2, n2));
    }

    private ani(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, kvn kvn2, boolean bl2, crz crz2, hah hah2, kdi kdi2) {
        super(hnf2, string, sFPoint, sFSize, kvn2.gVa, crz2, new kdi[]{hah2, kdi2});
        this.aJH = kvn2;
        this.aJI = crz2;
        this.aJJ = crz2.aJJ;
        this.aJL = hah2;
        this.aJK = bl2 ? new eni(this.cHr.a(SFDimension.VERTICAL)) : null;
    }

    public final void a(Object object, boolean bl2, boolean bl3) {
        assert (this.Initialized);
        this.aJI.b(object, bl2);
        if (bl2 && bl3) {
            this.aJI.L(object);
            Object object2 = this.aJI.N(object);
            this.s(object2);
            this.s(object);
        }
    }

    public final void r(Object object) {
        assert (this.Initialized);
        boolean bl2 = this.aJI.K(object);
        this.a(object, !bl2, true);
    }

    public final void s(Object object) {
        int n2 = this.aJI.M(object);
        if (n2 == -1) {
            return;
        }
        this.fY(n2);
    }

    public final gve Ag() {
        return super.aqV();
    }

    public final Object getSelectedItem() {
        int n2 = this.aJK.aEY();
        if (n2 == -1) {
            return null;
        }
        if (n2 >= this.aJI.a(SFDimension.VERTICAL).getSize()) {
            return null;
        }
        return this.aJI.cb(n2);
    }

    public final void t(Object object) {
        assert (this.Initialized);
        if (object == null) {
            this.aJK.qR(-1);
        } else {
            this.aJI.L(object);
            int n2 = this.aJI.M(object);
            assert (n2 != -1);
            this.aJK.qR(n2);
        }
    }

    public final Object Ah() {
        assert (this.Initialized);
        int n2 = this.Es();
        if (n2 == -1) {
            return null;
        }
        return this.aJI.cb(n2);
    }

    public final void Ai() {
        this.aJI.Ai();
    }

    public Object et(int n2) {
        if (n2 < 0 || n2 >= this.aJI.a(SFDimension.VERTICAL).getSize()) {
            assert (false);
            return null;
        }
        return this.aJI.cb(n2);
    }

    public final int eu(int n2) {
        return this.aJH.kLs.Lo + this.aJH.kLs.eeK * this.aJI.mj(n2);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.k(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.k(false);
        super.B();
        this.Initialized = false;
    }

    protected int d(int n2, Object object) {
        assert (kax.Gm(n2));
        assert (kax.bz(object));
        assert (false);
        return 0;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void Aj() {
        this.kf(true);
        try {
            kdi kdi2 = this.e(SFDimension.VERTICAL);
            if (kdi2 instanceof hah) {
                hah hah2 = (hah)kdi2;
                int n2 = kdi2.aEI();
                for (int i2 = 0; i2 < n2; ++i2) {
                    Object object = this.aJI.cb(i2);
                    int n3 = this.d(i2, object);
                    hah2.bt(i2, n3);
                }
            }
            this.rk(kdi2.aEJ());
            this.refresh();
        }
        finally {
            this.kf(false);
        }
    }

    private void a(SFDirection1D sFDirection1D) {
        int n2;
        assert (sFDirection1D == SFDirection1D.FORWARD || sFDirection1D == SFDirection1D.BACKWARD);
        Object object = this.getSelectedItem();
        if (object == null) {
            return;
        }
        if (this.aJI.J(object) && (n2 = this.aJI.K(object)) == (sFDirection1D == SFDirection1D.BACKWARD ? 1 : 0)) {
            this.a(object, n2 == 0, true);
            return;
        }
        Object object2 = object = sFDirection1D == SFDirection1D.BACKWARD ? this.aJJ.Q(object) : this.aJJ.S(object);
        if (object != null) {
            n2 = this.aJI.M(object);
            this.aJK.qR(n2);
        }
    }

    private static hah a(gyr gyr2, int[] nArray) {
        fxg fxg2 = gyr2.a(SFDimension.HORIZONTAL);
        assert (nArray.length == fxg2.getSize());
        hah hah2 = new hah(fxg2, nArray[0]);
        hah2.L(nArray);
        return hah2;
    }

    private static kdi a(gyr gyr2, int n2) {
        fxg fxg2 = gyr2.a(SFDimension.VERTICAL);
        if (n2 == 0) {
            return new hah(fxg2, 16);
        }
        return new emo(fxg2, n2);
    }

    private void k(boolean bl2) {
        this.a(bl2, this.aJM, 37, SFKeyModifier.SetOfNone);
        this.a(bl2, this.aJN, 39, SFKeyModifier.SetOfNone);
        this.aJI.gO().a(bl2, this.aJO);
        if (this.aJK != null) {
            this.aJK.a(bl2, this);
        }
    }

    static /* synthetic */ void a(ani ani2, SFDirection1D sFDirection1D) {
        ani2.a(sFDirection1D);
    }

    static /* synthetic */ void a(ani ani2) {
        ani2.Aj();
    }
}

