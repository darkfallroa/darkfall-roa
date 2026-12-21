// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFDimension;
import spenefett.util.SFVector2;

public final class SFSize
implements Comparable,
IPersistable {
    public static final SFSize llm = new SFSize(0, 0);
    public static final IPersistor Persistor = new cfp();
    public final int W;
    public final int H;

    public static SFSize a(SFSize sFSize, SFSize sFSize2) {
        int n2 = Math.min(sFSize.W, sFSize2.W);
        int n3 = Math.min(sFSize.H, sFSize2.H);
        if (n2 == sFSize.W && n3 == sFSize.H) {
            return sFSize;
        }
        if (n2 == sFSize2.W && n3 == sFSize2.H) {
            return sFSize2;
        }
        return new SFSize(n2, n3);
    }

    public static SFSize b(SFSize sFSize, SFSize sFSize2) {
        int n2 = Math.max(sFSize.W, sFSize2.W);
        int n3 = Math.max(sFSize.H, sFSize2.H);
        if (n2 == sFSize.W && n3 == sFSize.H) {
            return sFSize;
        }
        if (n2 == sFSize2.W && n3 == sFSize2.H) {
            return sFSize2;
        }
        return new SFSize(n2, n3);
    }

    public SFSize(int n2, int n3) {
        this.W = n2;
        this.H = n3;
    }

    public SFSize(SFSize sFSize) {
        this(sFSize.W, sFSize.H);
    }

    public SFSize(SFDimension sFDimension, int n2, int n3) {
        switch (sFDimension) {
            case HORIZONTAL: {
                this.W = n2;
                this.H = n3;
                break;
            }
            case VERTICAL: {
                this.W = n3;
                this.H = n2;
                break;
            }
            default: {
                assert (false);
                this.W = 0;
                this.H = 0;
            }
        }
    }

    public final SFSize h(SFSize sFSize) {
        return this.cj(sFSize.W, sFSize.H);
    }

    public final SFSize cj(int n2, int n3) {
        return new SFSize(this.W + n2, this.H + n3);
    }

    public final SFSize ce(double d2) {
        return new SFSize((int)((double)this.W * d2), (int)((double)this.H * d2));
    }

    public final SFSize i(SFVector2 sFVector2) {
        return new SFSize((int)((float)this.W * sFVector2.x), (int)((float)this.H * sFVector2.y));
    }

    public final SFSize i(SFSize sFSize) {
        return new SFSize(this.W - sFSize.W, this.H - sFSize.H);
    }

    public int getExtent(SFDimension sFDimension) {
        switch (sFDimension) {
            case HORIZONTAL: {
                return this.W;
            }
            case VERTICAL: {
                return this.H;
            }
        }
        assert (false) : sFDimension;
        return 0;
    }

    public SFSize m(SFDimension sFDimension, int n2) {
        int n3 = this.W;
        int n4 = this.H;
        switch (sFDimension) {
            case HORIZONTAL: {
                n3 = n2;
                break;
            }
            case VERTICAL: {
                n4 = n2;
                break;
            }
            default: {
                assert (false) : sFDimension;
                break;
            }
        }
        return new SFSize(n3, n4);
    }

    public boolean j(SFSize sFSize) {
        return this.W == sFSize.W && this.H == sFSize.H;
    }

    public boolean equals(int n2, int n3) {
        return this.W == n2 && this.H == n3;
    }

    public static final SFSize a(SFSize sFSize, SFSize sFSize2, SFSize sFSize3) {
        return new SFSize(lth.x(sFSize.W, sFSize2.W, sFSize3.W), lth.x(sFSize.H, sFSize2.H, sFSize3.H));
    }

    public final int length() {
        double d2 = (double)this.W * (double)this.W + (double)this.H * (double)this.H;
        return (int)Math.sqrt(d2);
    }

    public final int cmu() {
        return this.W * this.W + this.H * this.H;
    }

    public final int k(SFSize sFSize) {
        return this.cmu() - sFSize.cmu();
    }

    public boolean equals(Object object) {
        if (object instanceof SFSize) {
            return this.j((SFSize)object);
        }
        assert (false);
        return false;
    }

    public int hashCode() {
        int n2 = this.W + this.H;
        return n2 * (n2 + this.H) / 2 + this.W;
    }

    public String toString() {
        return null;
    }

    private SFSize() {
        this.H = 0;
        this.W = 0;
    }
}

