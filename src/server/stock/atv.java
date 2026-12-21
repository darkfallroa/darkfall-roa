// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class atv
extends ads {
    private boolean Initialized;
    private SFPoint bhq;
    private final kmi[] bhr = new kmi[2];

    public final eqi B(int n2, int n3) {
        assert (this.Initialized);
        assert (n2 >= 0 && n2 < this.bhr[SFDimension.VERTICAL.ordinal()].cRz.length) : n2;
        assert (n3 >= 0 && n3 < this.bhr[SFDimension.HORIZONTAL.ordinal()].cRz.length) : n3;
        return (eqi)this.yk().get(n2 * this.bhr[SFDimension.HORIZONTAL.ordinal()].cRz.length + n3);
    }

    public void a(int n2, int n3, eqi eqi2) {
        assert (this.Initialized);
        eqi eqi3 = this.B(n2, n3);
        SFPoint sFPoint = eqi3.aFX();
        SFSize sFSize = eqi3.getSize();
        eqi3.remove();
        this.c(eqi2);
        eqi2.x(sFPoint);
        eqi2.e(sFSize);
        this.a(eqi2, n2 * this.bhr[SFDimension.HORIZONTAL.ordinal()].cRz.length + n3);
        this.layout();
    }

    public int a(SFDimension sFDimension, int n2) {
        assert (this.Initialized);
        return this.bhr[sFDimension.ordinal()].cRz[n2];
    }

    public void h(int n2, int n3, int n4) {
        assert (this.Initialized);
        if (this.bhr[n2].cRz[n3] == n4) {
            return;
        }
        this.bhr[n2].cRz[n3] = n4;
        this.layout();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        for (SFDimension sFDimension : SFDimension.values()) {
            int[] nArray = new int[this.bhr[sFDimension.ordinal()].cRz.length];
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                nArray[i2] = this.bhr[sFDimension.ordinal()].cRz[i2];
            }
            this.bhr[sFDimension.ordinal()] = new kmi(nArray);
        }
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
        if (this.bhq != null) {
            SFDimension[] object = SFDimension.values();
            n3 = object.length;
            for (n2 = 0; n2 < n3; ++n2) {
                int n4;
                SFDimension sFDimension = object[n2];
                int n5 = 0;
                for (n4 = 0; n4 < this.bhr[sFDimension.ordinal()].cRz.length; ++n4) {
                    n5 += this.bhr[sFDimension.ordinal()].cRz[n4];
                }
                n4 = n5 - this.getExtent(sFDimension);
                if (n4 == 0) continue;
                int n6 = this.bhq.getCoordinate(sFDimension);
                int n7 = this.bhr[sFDimension.ordinal()].cRz[n6];
                if ((n7 -= n4) < 0) {
                    n7 = 0;
                }
                this.bhr[sFDimension.ordinal()].cRz[n6] = n7;
            }
        }
        SFRectangle sFRectangle = new SFRectangle();
        for (n3 = 0; n3 < this.bhr[SFDimension.VERTICAL.ordinal()].cRz.length; ++n3) {
            sFRectangle.H = this.bhr[SFDimension.VERTICAL.ordinal()].cRz[n3];
            sFRectangle.X = 0;
            for (n2 = 0; n2 < this.bhr[SFDimension.HORIZONTAL.ordinal()].cRz.length; ++n2) {
                sFRectangle.W = this.bhr[SFDimension.HORIZONTAL.ordinal()].cRz[n2];
                this.B(n3, n2).j(sFRectangle);
                sFRectangle.X += sFRectangle.W;
            }
            sFRectangle.Y += sFRectangle.H;
        }
    }

    protected atv(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(hnf2, string, sFPoint, sFSize);
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

