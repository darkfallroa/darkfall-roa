// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hkv
implements Comparable {
    private double iX;

    public static double lS(String string) {
        return Double.parseDouble(string);
    }

    public static hkv lT(String string) {
        return new hkv(hkv.lS(string));
    }

    public static hkv lU(String string) {
        try {
            double d2 = hkv.lS(string);
            return new hkv(d2);
        }
        catch (Exception exception) {
            return null;
        }
    }

    public hkv() {
    }

    public hkv(hkv hkv2) {
        this(hkv2.iX);
    }

    public hkv(double d2) {
        this.iX = d2;
    }

    public double doubleValue() {
        return this.iX;
    }

    public boolean equals(Object object) {
        if (object instanceof hkv) {
            return hkv.d(this.iX, ((hkv)object).iX);
        }
        return false;
    }

    public int hashCode() {
        long l2 = Double.doubleToLongBits(this.iX);
        return (int)(l2 ^ l2 >>> 32);
    }

    public String toString() {
        return null;
    }

    public void lV(String string) {
        this.iX = hkv.lS(string);
    }

    public final int a(hkv hkv2) {
        double d2 = this.iX - hkv2.iX;
        if (d2 < 0.0) {
            return -1;
        }
        if (d2 > 0.0) {
            return 1;
        }
        return 0;
    }

    public static boolean d(double d2, double d3) {
        return hkv.e(d2, d3, 5.0E-15f);
    }

    public static boolean e(double d2, double d3, double d4) {
        return Math.abs(d2 - d3) <= d4;
    }
}

