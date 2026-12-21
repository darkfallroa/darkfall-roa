// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class ggb
extends alc {
    public static final bsp hjy = new bsp(lzk.lEn, SFColorRGBA.COLORSHIFT_NEUTRAL);
    private final eys hjz = new eys();
    private final att cIJ;
    private final SFRectangle hjA = new SFRectangle();
    private boolean Initialized;
    private SFSize hjB = SFSize.llm;
    private boolean hjC = true;
    private int hjD;
    private boolean hjE;

    public ggb(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, bsp bsp2) {
        super(hnf2, string, sFPoint, sFSize);
        if (bsp2.cOD == null) {
            this.cIJ = null;
        } else {
            this.cIJ = new att(this.fvt, (String)null, SFPoint.ZERO, sFSize, bsp2.cOD);
            this.c(this.cIJ);
            this.cIJ.b(bsp2.cOE);
        }
    }

    public final att bdH() {
        return this.cIJ;
    }

    public final gve bdI() {
        return this.hjz;
    }

    public final SFRectangle bdJ() {
        assert (this.Initialized);
        return new SFRectangle(this.hjA);
    }

    public final void l(SFRectangle sFRectangle) {
        assert (this.Initialized);
        assert (sFRectangle != null);
        if (sFRectangle.equals(this.hjA)) {
            return;
        }
        this.hjA.copyFrom(sFRectangle);
        this.bdM();
    }

    public final SFSize bdK() {
        assert (this.Initialized);
        return this.hjB;
    }

    public final void f(SFSize sFSize) {
        assert (this.Initialized);
        this.hjB = sFSize;
    }

    public final int l(SFDimension sFDimension) {
        assert (this.Initialized);
        return this.hjB.getExtent(sFDimension);
    }

    public final void k(SFDimension sFDimension, int n2) {
        assert (this.Initialized);
        this.hjB = this.hjB.m(sFDimension, n2);
    }

    public final void refresh() {
        assert (this.Initialized);
        if (this.hjD > 0) {
            this.hjE = true;
            return;
        }
        this.nh();
        this.hjE = false;
    }

    public final int b(SFDimension sFDimension, SFDirection1D sFDirection1D, int n2) {
        assert (this.Initialized);
        return this.a(sFDimension, sFDirection1D, n2);
    }

    public final boolean bdL() {
        return this.hjC;
    }

    public final void ke(boolean bl2) {
        this.hjC = bl2;
    }

    public final int l(SFDimension sFDimension, int n2) {
        assert (this.Initialized);
        return this.b(sFDimension, n2);
    }

    public final void kf(boolean bl2) {
        this.hjD += bl2 ? 1 : -1;
        assert (this.hjD >= 0);
        if (this.hjD == 0 && this.hjE) {
            this.refresh();
            assert (!this.hjE);
        }
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.cIJ.aJ(this.getWidth(), this.getHeight());
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        assert (this.hjz.isEmpty());
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.cIJ.aJ(this.getWidth(), this.getHeight());
        this.refresh();
    }

    protected int b(SFDimension sFDimension, int n2) {
        int n3 = this.getExtent(sFDimension) - n2;
        if (n3 < 0) {
            return 0;
        }
        return this.b(sFDimension, SFDirection1D.FORWARD, n3) - n3;
    }

    protected void nh() {
    }

    protected int a(SFDimension sFDimension, SFDirection1D sFDirection1D, int n2) {
        assert (this.Initialized);
        int n3 = this.b(sFDimension);
        if (n3 == 0) {
            return n2;
        }
        n2 /= n3;
        switch (sFDirection1D) {
            case FORWARD: {
                ++n2;
                break;
            }
            case BACKWARD: {
                --n2;
                break;
            }
            case NONE: {
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        return n2 *= n3;
    }

    protected int b(SFDimension sFDimension) {
        return 0;
    }

    protected void bdM() {
        assert (this.Initialized);
        this.hjz.aKM();
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

