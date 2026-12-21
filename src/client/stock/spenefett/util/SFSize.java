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
    public static final SFSize btwg = new SFSize(0, 0);
    public static final IPersistor btwh = new njo();
    public final int W;
    public final int H;

    public static SFSize aaa(SFSize sFSize, SFSize sFSize2) {
        int n = Math.min(sFSize.W, sFSize2.W);
        int n2 = Math.min(sFSize.H, sFSize2.H);
        if (n == sFSize.W && n2 == sFSize.H) {
            return sFSize;
        }
        if (n == sFSize2.W && n2 == sFSize2.H) {
            return sFSize2;
        }
        return new SFSize(n, n2);
    }

    public static SFSize aab(SFSize sFSize, SFSize sFSize2) {
        int n = Math.max(sFSize.W, sFSize2.W);
        int n2 = Math.max(sFSize.H, sFSize2.H);
        if (n == sFSize.W && n2 == sFSize.H) {
            return sFSize;
        }
        if (n == sFSize2.W && n2 == sFSize2.H) {
            return sFSize2;
        }
        return new SFSize(n, n2);
    }

    public SFSize(int n, int n2) {
        this.W = n;
        this.H = n2;
    }

    public SFSize(SFSize sFSize) {
        this(sFSize.W, sFSize.H);
    }

    public SFSize(SFDimension sFDimension, int n, int n2) {
        switch (sFDimension) {
            case HORIZONTAL: {
                this.W = n;
                this.H = n2;
                break;
            }
            case VERTICAL: {
                this.W = n2;
                this.H = n;
                break;
            }
            default: {
                assert (false);
                this.W = 0;
                this.H = 0;
            }
        }
    }

    public final SFSize aau(SFSize sFSize) {
        return this.ajy(sFSize.W, sFSize.H);
    }

    public final SFSize ajy(int n, int n2) {
        return new SFSize(this.W + n, this.H + n2);
    }

    public final SFSize aio(double d) {
        return new SFSize((int)((double)this.W * d), (int)((double)this.H * d));
    }

    public final SFSize aaq(SFVector2 sFVector2) {
        return new SFSize((int)((float)this.W * sFVector2.x), (int)((float)this.H * sFVector2.y));
    }

    public final SFSize aav(SFSize sFSize) {
        return new SFSize(this.W - sFSize.W, this.H - sFSize.H);
    }

    public final SFSize sjr() {
        return new SFSize(this.W / 2, this.H);
    }

    public final SFSize sjs() {
        return new SFSize(this.W, this.H / 2);
    }

    public final SFSize dyd(int n) {
        return new SFSize(this.W - n, this.H);
    }

    public final SFSize dye(int n) {
        return new SFSize(this.W, this.H - n);
    }

    public int aaf(SFDimension sFDimension) {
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

    public SFSize aar(SFDimension sFDimension, int n) {
        int n2 = this.W;
        int n3 = this.H;
        switch (sFDimension) {
            case HORIZONTAL: {
                n2 = n;
                break;
            }
            case VERTICAL: {
                n3 = n;
                break;
            }
            default: {
                assert (false) : sFDimension;
                break;
            }
        }
        return new SFSize(n2, n3);
    }

    public boolean aaw(SFSize sFSize) {
        return this.W == sFSize.W && this.H == sFSize.H;
    }

    public boolean aju(int n, int n2) {
        return this.W == n && this.H == n2;
    }

    public static final SFSize aaa(SFSize sFSize, SFSize sFSize2, SFSize sFSize3) {
        return new SFSize(ngj.abi(sFSize.W, sFSize2.W, sFSize3.W), ngj.abi(sFSize.H, sFSize2.H, sFSize3.H));
    }

    public final int sjt() {
        double d = (double)this.W * (double)this.W + (double)this.H * (double)this.H;
        return (int)Math.sqrt(d);
    }

    public final int sju() {
        return this.W * this.W + this.H * this.H;
    }

    public final int aax(SFSize sFSize) {
        return this.sju() - sFSize.sju();
    }

    public boolean equals(Object object) {
        if (object instanceof SFSize) {
            return this.aaw((SFSize)object);
        }
        assert (false);
        return false;
    }

    public int hashCode() {
        int n = this.W + this.H;
        return n * (n + this.H) / 2 + this.W;
    }

    public String toString() {
        return null;
    }

    private SFSize() {
        this.H = 0;
        this.W = 0;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aax((SFSize)object);
    }
}

