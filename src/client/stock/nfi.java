// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nfi
implements Comparable {
    private double glp;

    public static double bqv(String string) {
        return Double.parseDouble(string);
    }

    public static nfi bqw(String string) {
        return new nfi(nfi.bqv(string));
    }

    public static nfi bqx(String string) {
        try {
            double d = nfi.bqv(string);
            return new nfi(d);
        }
        catch (Exception exception) {
            return null;
        }
    }

    public nfi() {
    }

    public nfi(nfi nfi2) {
        this(nfi2.glp);
    }

    public nfi(double d) {
        this.glp = d;
    }

    public double sas() {
        return this.glp;
    }

    public boolean equals(Object object) {
        if (object instanceof nfi) {
            return nfi.aak(this.glp, ((nfi)object).glp);
        }
        return false;
    }

    public int hashCode() {
        long l = Double.doubleToLongBits(this.glp);
        return (int)(l ^ l >>> 32);
    }

    public String toString() {
        return null;
    }

    public void bql(String string) {
        this.glp = nfi.bqv(string);
    }

    public final int aaa(nfi nfi2) {
        double d = this.glp - nfi2.glp;
        if (d < 0.0) {
            return -1;
        }
        if (d > 0.0) {
            return 1;
        }
        return 0;
    }

    public static boolean aak(double d, double d2) {
        return nfi.aaf(d, d2, 5.0E-15f);
    }

    public static boolean aaf(double d, double d2, double d3) {
        return Math.abs(d - d2) <= d3;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aaa((nfi)object);
    }
}

