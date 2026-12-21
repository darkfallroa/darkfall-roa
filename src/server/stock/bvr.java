// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class bvr {
    public static final xr bK = xr.Xf;
    private final bum[] cZW = new bum[2];
    private final eqi[][] cZX;
    private final SFPoint bhq;
    private int alU;
    private boolean cZY;

    public bvr(SFSize sFSize, SFPoint sFPoint) {
        assert (sFSize != null);
        assert (sFSize.W > 0);
        assert (sFSize.H > 0);
        assert (sFPoint == null || sFPoint.X >= 0 && sFPoint.X < sFSize.W && sFPoint.Y >= 0 && sFPoint.Y < sFSize.H);
        this.bhq = sFPoint;
        for (SFDimension sFDimension : SFDimension.values()) {
            int n2 = sFSize.getExtent(sFDimension);
            this.cZW[sFDimension.ordinal()] = new bum(new int[n2]);
        }
        this.cZX = new eqi[sFSize.H][sFSize.W];
    }

    public final int getRowCount() {
        return this.c(SFDimension.VERTICAL);
    }

    public final int Od() {
        return this.c(SFDimension.HORIZONTAL);
    }

    public final int c(SFDimension sFDimension) {
        return this.cZW[sFDimension.ordinal()].cRz.length;
    }

    public final eqi B(int n2, int n3) {
        assert (n2 >= 0 && n2 < this.getRowCount()) : n2;
        assert (n3 >= 0 && n3 < this.Od()) : n3;
        return this.cZX[n2][n3];
    }

    public final void d(int n2, int n3, eqi eqi2) {
        assert (n2 >= 0 && n2 < this.getRowCount()) : n2;
        assert (n3 >= 0 && n3 < this.Od()) : n3;
        this.cZX[n2][n3] = eqi2;
        if (this.cZX[n2][n3] != null) {
            this.cZX[n2][n3].x(this.Q(n2, n3));
            this.cZX[n2][n3].e(this.P(n2, n3));
        }
    }

    public final eqi c(int n2, int n3, eqi eqi2) {
        assert (n2 >= 0 && n2 < this.getRowCount()) : n2;
        assert (n3 >= 0 && n3 < this.Od()) : n3;
        eqi eqi3 = this.cZX[n2][n3];
        if (eqi3 != null && eqi3.isInitialized()) {
            eqi3.remove();
        }
        this.d(n2, n3, eqi2);
        return eqi2;
    }

    public int a(SFDimension sFDimension, int n2) {
        assert (n2 < this.c(sFDimension));
        return this.cZW[sFDimension.ordinal()].cRz[n2];
    }

    public boolean a(SFDimension sFDimension, int n2, int n3) {
        assert (n2 < this.c(sFDimension));
        assert (n3 >= 0);
        if (this.cZW[sFDimension.ordinal()].cRz[n2] == n3) {
            return false;
        }
        this.cZW[sFDimension.ordinal()].cRz[n2] = n3;
        return true;
    }

    public final SFSize P(int n2, int n3) {
        return new SFSize(this.cZW[SFDimension.HORIZONTAL.ordinal()].cRz[n3], this.cZW[SFDimension.VERTICAL.ordinal()].cRz[n2]);
    }

    public final SFPoint Q(int n2, int n3) {
        int n4;
        int n5 = 0;
        for (n4 = 0; n4 < n2; ++n4) {
            n5 += this.cZW[SFDimension.VERTICAL.ordinal()].cRz[n4];
        }
        n4 = 0;
        for (int i2 = 0; i2 < n3; ++i2) {
            n4 += this.cZW[SFDimension.HORIZONTAL.ordinal()].cRz[i2];
        }
        return new SFPoint(n4, n5);
    }

    public boolean a(SFSize sFSize, int n2) {
        int n3 = 0;
        while (true) {
            if (n3 >= n2) {
                return false;
            }
            if (this.c(sFSize)) break;
            ++n3;
        }
        return true;
    }

    public boolean c(SFSize sFSize) {
        if (this.alU != 0) {
            this.cZY = true;
            return true;
        }
        ++this.alU;
        assert (!this.cZY);
        if (this.bhq != null) {
            for (SFDimension sFDimension : SFDimension.values()) {
                int n2;
                int n3 = 0;
                for (n2 = 0; n2 < this.cZW[sFDimension.ordinal()].cRz.length; ++n2) {
                    n3 += this.cZW[sFDimension.ordinal()].cRz[n2];
                }
                n2 = n3 - sFSize.getExtent(sFDimension);
                if (n2 == 0) continue;
                int n4 = this.bhq.getCoordinate(sFDimension);
                int n5 = this.cZW[sFDimension.ordinal()].cRz[n4];
                if ((n5 -= n2) < 0) {
                    n5 = 0;
                }
                this.cZW[sFDimension.ordinal()].cRz[n4] = n5;
            }
        }
        SFRectangle sFRectangle = new SFRectangle();
        for (int i2 = 0; i2 < this.cZW[SFDimension.VERTICAL.ordinal()].cRz.length; ++i2) {
            sFRectangle.H = this.cZW[SFDimension.VERTICAL.ordinal()].cRz[i2];
            sFRectangle.X = 0;
            for (int i3 = 0; i3 < this.cZW[SFDimension.HORIZONTAL.ordinal()].cRz.length; ++i3) {
                sFRectangle.W = this.cZW[SFDimension.HORIZONTAL.ordinal()].cRz[i3];
                assert (sFRectangle.getLocation().equals(this.Q(i2, i3)));
                if (this.cZX[i2][i3] != null) {
                    this.cZX[i2][i3].j(sFRectangle);
                }
                sFRectangle.X += sFRectangle.W;
                if (this.cZY) break;
            }
            sFRectangle.Y += sFRectangle.H;
            if (this.cZY) break;
        }
        --this.alU;
        if (this.alU == 0 && this.cZY) {
            this.cZY = false;
            return false;
        }
        return true;
    }
}

