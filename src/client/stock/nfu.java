// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class nfu
implements Comparable {
    private float cxp;

    public static float bqz(String string) {
        return Float.parseFloat(string);
    }

    public static nfu bra(String string) {
        try {
            float f = nfu.bqz(string);
            return new nfu(f);
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static boolean abs(float f, float f2) {
        return nfu.aav(f, f2, 5.0E-6f);
    }

    public static boolean aav(float f, float f2, float f3) {
        return f <= f2 + f3 && f >= f2 - f3;
    }

    public nfu() {
    }

    public nfu(float f) {
        this.cxp = f;
    }

    public float sbe() {
        return this.cxp;
    }

    public boolean aaa(nfu nfu2) {
        return nfu.abs(this.cxp, nfu2.cxp);
    }

    public boolean equals(Object object) {
        if (object instanceof nfu) {
            return this.aaa((nfu)object);
        }
        return false;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.cxp);
    }

    public final String toString() {
        return null;
    }

    public int aab(nfu nfu2) {
        double d = this.cxp - nfu2.cxp;
        if (d < (double)5.0E-6f) {
            return -1;
        }
        if (d > (double)5.0E-6f) {
            return 1;
        }
        return 0;
    }

    public void adq(float f) {
        this.cxp = f;
    }

    public static float lerp(float f, float f2, float f3) {
        return f * (1.0f - f3) + f2 * f3;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aab((nfu)object);
    }
}

