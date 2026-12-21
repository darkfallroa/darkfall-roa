// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class koz
implements Comparable {
    private float ake;

    public static float parseFloat(String string) {
        return Float.parseFloat(string);
    }

    public static koz qA(String string) {
        try {
            float f2 = koz.parseFloat(string);
            return new koz(f2);
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static boolean E(float f2, float f3) {
        return koz.C(f2, f3, 5.0E-6f);
    }

    public static boolean C(float f2, float f3, float f4) {
        return f2 <= f3 + f4 && f2 >= f3 - f4;
    }

    public koz() {
    }

    public koz(float f2) {
        this.ake = f2;
    }

    public float floatValue() {
        return this.ake;
    }

    public boolean a(koz koz2) {
        return koz.E(this.ake, koz2.ake);
    }

    public boolean equals(Object object) {
        if (object instanceof koz) {
            return this.a((koz)object);
        }
        return false;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.ake);
    }

    public final String toString() {
        return null;
    }

    public int b(koz koz2) {
        double d2 = this.ake - koz2.ake;
        if (d2 < (double)5.0E-6f) {
            return -1;
        }
        if (d2 > (double)5.0E-6f) {
            return 1;
        }
        return 0;
    }

    public void setValue(float f2) {
        this.ake = f2;
    }

    public static float lerp(float f2, float f3, float f4) {
        return f2 * (1.0f - f4) + f3 * f4;
    }
}

