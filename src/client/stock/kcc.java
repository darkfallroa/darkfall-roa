// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kcc {
    public static final hhq axnd = hhq.akxy;
    private final kcd[] axne = new kcd[2];
    private final SFComponent[][] axnf;
    private final SFPoint axng;
    private int axnh;
    private boolean axni;

    public kcc(SFSize sFSize, SFPoint sFPoint) {
        assert (sFSize != null);
        assert (sFSize.W > 0);
        assert (sFSize.H > 0);
        assert (sFPoint == null || sFPoint.X >= 0 && sFPoint.X < sFSize.W && sFPoint.Y >= 0 && sFPoint.Y < sFSize.H);
        this.axng = sFPoint;
        for (SFDimension sFDimension : SFDimension.values()) {
            int n = sFSize.aaf(sFDimension);
            this.axne[sFDimension.ordinal()] = new kcd(new int[n]);
        }
        this.axnf = new SFComponent[sFSize.H][sFSize.W];
    }

    public final int getRowCount() {
        return this.aag(SFDimension.VERTICAL);
    }

    public final int pbg() {
        return this.aag(SFDimension.HORIZONTAL);
    }

    public final int aag(SFDimension sFDimension) {
        return this.axne[sFDimension.ordinal()].axnk.length;
    }

    public final SFComponent ahp(int n, int n2) {
        assert (n >= 0 && n < this.getRowCount()) : n;
        assert (n2 >= 0 && n2 < this.pbg()) : n2;
        return this.axnf[n][n2];
    }

    public final void aaa(int n, int n2, SFComponent sFComponent) {
        assert (n >= 0 && n < this.getRowCount()) : n;
        assert (n2 >= 0 && n2 < this.pbg()) : n2;
        this.axnf[n][n2] = sFComponent;
        if (this.axnf[n][n2] != null) {
            this.axnf[n][n2].abk(this.ahr(n, n2));
            this.axnf[n][n2].aak(this.ahq(n, n2));
        }
    }

    public final SFComponent aab(int n, int n2, SFComponent sFComponent) {
        assert (n >= 0 && n < this.getRowCount()) : n;
        assert (n2 >= 0 && n2 < this.pbg()) : n2;
        SFComponent sFComponent2 = this.axnf[n][n2];
        if (sFComponent2 != null && sFComponent2.ouu()) {
            sFComponent2.ous();
        }
        this.aaa(n, n2, sFComponent);
        return sFComponent;
    }

    public int aag(SFDimension sFDimension, int n) {
        assert (n < this.aag(sFDimension));
        return this.axne[sFDimension.ordinal()].axnk[n];
    }

    public boolean aaa(SFDimension sFDimension, int n, int n2) {
        assert (n < this.aag(sFDimension));
        assert (n2 >= 0);
        if (this.axne[sFDimension.ordinal()].axnk[n] == n2) {
            return false;
        }
        this.axne[sFDimension.ordinal()].axnk[n] = n2;
        return true;
    }

    public final SFSize ahq(int n, int n2) {
        return new SFSize(this.axne[SFDimension.HORIZONTAL.ordinal()].axnk[n2], this.axne[SFDimension.VERTICAL.ordinal()].axnk[n]);
    }

    public final SFPoint ahr(int n, int n2) {
        int n3;
        int n4 = 0;
        for (n3 = 0; n3 < n; ++n3) {
            n4 += this.axne[SFDimension.VERTICAL.ordinal()].axnk[n3];
        }
        n3 = 0;
        for (int i = 0; i < n2; ++i) {
            n3 += this.axne[SFDimension.HORIZONTAL.ordinal()].axnk[i];
        }
        return new SFPoint(n3, n4);
    }

    public boolean aaa(SFSize sFSize, int n) {
        int n2 = 0;
        while (true) {
            if (n2 >= n) {
                return false;
            }
            if (this.aam(sFSize)) break;
            ++n2;
        }
        return true;
    }

    public boolean aam(SFSize sFSize) {
        if (this.axnh != 0) {
            this.axni = true;
            return true;
        }
        ++this.axnh;
        assert (!this.axni);
        if (this.axng != null) {
            for (SFDimension sFDimension : SFDimension.values()) {
                int n;
                int n2 = 0;
                for (n = 0; n < this.axne[sFDimension.ordinal()].axnk.length; ++n) {
                    n2 += this.axne[sFDimension.ordinal()].axnk[n];
                }
                n = n2 - sFSize.aaf(sFDimension);
                if (n == 0) continue;
                int n3 = this.axng.getCoordinate(sFDimension);
                int n4 = this.axne[sFDimension.ordinal()].axnk[n3];
                if ((n4 -= n) < 0) {
                    n4 = 0;
                }
                this.axne[sFDimension.ordinal()].axnk[n3] = n4;
            }
        }
        SFRectangle sFRectangle = new SFRectangle();
        for (int i = 0; i < this.axne[SFDimension.VERTICAL.ordinal()].axnk.length; ++i) {
            sFRectangle.H = this.axne[SFDimension.VERTICAL.ordinal()].axnk[i];
            sFRectangle.X = 0;
            for (int j = 0; j < this.axne[SFDimension.HORIZONTAL.ordinal()].axnk.length; ++j) {
                sFRectangle.W = this.axne[SFDimension.HORIZONTAL.ordinal()].axnk[j];
                assert (sFRectangle.getLocation().equals(this.ahr(i, j)));
                if (this.axnf[i][j] != null) {
                    this.axnf[i][j].aai(sFRectangle);
                }
                sFRectangle.X += sFRectangle.W;
                if (this.axni) break;
            }
            sFRectangle.Y += sFRectangle.H;
            if (this.axni) break;
        }
        --this.axnh;
        if (this.axnh == 0 && this.axni) {
            this.axni = false;
            return false;
        }
        return true;
    }
}

