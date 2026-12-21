// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.util.StringTokenizer;
import spenefett.util.SFDarkfallConfig;

public class SFVector3 {
    public static final String VectorRegExp = "^\\[[-]?[0-9]{1,5}\\.?[0-9]{1,5}\\,[-]?[0-9]{1,5}\\.?[0-9]{1,5}\\,[-]?[0-9]{1,5}\\.?[0-9]{1,5}\\]$";
    public float x = 0.0f;
    public float y = 0.0f;
    public float z = 0.0f;
    private static final float ModValue = (float)Math.PI * 2;
    public static final SFVector3 ZERO = new SFVector3(0.0f, 0.0f, 0.0f);
    static final SFVector3 bubu = new SFVector3();
    static final SFVector3 bubv = new SFVector3();
    static final SFVector3 bubw = new SFVector3();

    public static boolean isValid(String string) {
        if (string == null) {
            return false;
        }
        return string.matches(VectorRegExp);
    }

    public static SFVector3 parseVector3(String string) {
        int n;
        if (string.startsWith("[")) {
            string = string.substring(1, string.length());
        }
        if (string.endsWith("]")) {
            string = string.substring(0, string.length() - 1);
        }
        if ((n = string.indexOf(44)) == -1) {
            throw new NumberFormatException("expected comma");
        }
        int n2 = string.indexOf(44, n + 1);
        if (n2 == -1) {
            throw new NumberFormatException("expected comma");
        }
        String string2 = string.substring(0, n);
        float f = Float.parseFloat(string2.trim());
        string2 = string.substring(n + 1, n2);
        float f2 = Float.parseFloat(string2.trim());
        string2 = string.substring(n2 + 1);
        float f3 = Float.parseFloat(string2.trim());
        return new SFVector3(f, f2, f3);
    }

    public static SFVector3 fromDBString(String string) {
        if (string == null || string.trim().equals("")) {
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(string, ":");
        try {
            float f = Float.parseFloat(stringTokenizer.nextToken());
            float f2 = Float.parseFloat(stringTokenizer.nextToken());
            float f3 = Float.parseFloat(stringTokenizer.nextToken());
            return new SFVector3(f, f2, f3);
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    public static SFVector3 fromString(String string) {
        if (string.charAt(0) != '[') {
            return null;
        }
        int n = string.indexOf(44);
        if (n == -1) {
            return null;
        }
        int n2 = string.indexOf(44, n + 1);
        if (n2 == -1) {
            return null;
        }
        int n3 = string.length() - 1;
        if (string.charAt(n3) != ']') {
            return null;
        }
        String string2 = string.substring(1, n);
        float f = Float.parseFloat(string2.trim());
        string2 = string.substring(n + 1, n2);
        float f2 = Float.parseFloat(string2.trim());
        string2 = string.substring(n2 + 1, n3);
        float f3 = Float.parseFloat(string2.trim());
        return new SFVector3(f, f2, f3);
    }

    public SFVector3() {
    }

    public SFVector3(float f, float f2, float f3) {
        this.x = f;
        this.y = f2;
        this.z = f3;
    }

    public SFVector3(double d, double d2, double d3) {
        this.x = (float)d;
        this.y = (float)d2;
        this.z = (float)d3;
    }

    public SFVector3(SFVector3 sFVector3) {
        if (sFVector3 != null) {
            this.x = sFVector3.x;
            this.y = sFVector3.y;
            this.z = sFVector3.z;
        }
    }

    public void setX(float f) {
        this.x = f;
    }

    public float getX() {
        return this.x;
    }

    public void setY(float f) {
        this.y = f;
    }

    public float getY() {
        return this.y;
    }

    public void setZ(float f) {
        this.z = f;
    }

    public float getZ() {
        return this.z;
    }

    public void nullify() {
        this.z = 0.0f;
        this.y = 0.0f;
        this.x = 0.0f;
    }

    public void add(SFVector3 sFVector3) {
        this.x += sFVector3.x;
        this.y += sFVector3.y;
        this.z += sFVector3.z;
    }

    public void subtract(SFVector3 sFVector3) {
        this.x -= sFVector3.x;
        this.y -= sFVector3.y;
        this.z -= sFVector3.z;
    }

    public String toStringAsDegrees() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append((double)this.x * 565.2);
        stringBuilder.append(",");
        stringBuilder.append((double)this.y * 565.2);
        stringBuilder.append(",");
        stringBuilder.append((double)this.z * 565.2);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public void set(SFVector3 sFVector3) {
        this.set(sFVector3.x, sFVector3.y, sFVector3.z);
    }

    public void set(float f, float f2, float f3) {
        this.x = f;
        this.y = f2;
        this.z = f3;
    }

    public void scale(float f) {
        this.multiply(f);
    }

    public void multiply(float f) {
        this.x *= f;
        this.y *= f;
        this.z *= f;
    }

    public void negate() {
        this.x = -this.x;
        this.y = -this.y;
        this.z = -this.z;
    }

    public float length() {
        return (float)Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
    }

    public float getMaxMember() {
        if (this.x >= this.y && this.x >= this.z) {
            return this.x;
        }
        if (this.y >= this.x && this.y >= this.z) {
            return this.y;
        }
        return this.z;
    }

    public float lengthSquared() {
        return this.x * this.x + this.y * this.y + this.z * this.z;
    }

    public void modToRange() {
        Object var1_1 = null;
    }

    public boolean modtoPI() {
        boolean bl = false;
        boolean bl2 = false;
        float f = 0.0f;
        f = this.modValueToPI(this.x);
        if (f != this.x) {
            this.x = f;
            bl2 = true;
        }
        if ((f = this.modValueToPI(this.y)) != this.y) {
            this.y = f;
            bl2 = true;
        }
        if ((f = this.modValueToPI(this.z)) != this.z) {
            this.z = f;
            bl2 = true;
        }
        return bl2;
    }

    private float modValueToPI(float f) {
        boolean bl = false;
        if (f < (float)Math.PI * -2 || f > (float)Math.PI * 2) {
            if (f < 0.0f) {
                f = -f;
                bl = true;
            }
            assert (f >= 0.0f) : "Cannot mod a negativ value!";
            f %= (float)Math.PI * 2;
            if (bl) {
                f = -f;
            }
        }
        return f;
    }

    public void normalize() {
        float f = this.length();
        if (f != 0.0f) {
            this.x /= f;
            this.y /= f;
            this.z /= f;
        }
    }

    public static SFVector3 normalize(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        sFVector3.normalize();
        return sFVector3;
    }

    public boolean isNormalized() {
        float f = this.length();
        return (double)f >= 0.9999000000025262 && (double)f <= 1.0000999999974738;
    }

    public static SFVector3 cubicApproximation(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33, float f) {
        return new SFVector3(sFVector33.x * f * f + sFVector32.x * 2.0f * f * (1.0f - f) + sFVector3.x * (1.0f - f) * (1.0f - f), sFVector33.y * f * f + sFVector32.y * 2.0f * f * (1.0f - f) + sFVector3.y * (1.0f - f) * (1.0f - f), sFVector33.z * f * f + sFVector32.z * 2.0f * f * (1.0f - f) + sFVector3.z * (1.0f - f) * (1.0f - f));
    }

    public SFVector3 cubicApproximationLocal(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33, float f) {
        this.set(sFVector33.x * f * f + sFVector32.x * 2.0f * f * (1.0f - f) + sFVector3.x * (1.0f - f) * (1.0f - f), sFVector33.y * f * f + sFVector32.y * 2.0f * f * (1.0f - f) + sFVector3.y * (1.0f - f) * (1.0f - f), sFVector33.z * f * f + sFVector32.z * 2.0f * f * (1.0f - f) + sFVector3.z * (1.0f - f) * (1.0f - f));
        return this;
    }

    public static SFVector3 cubicApproximationTangent(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33, float f) {
        return new SFVector3(sFVector33.x * 2.0f * f + sFVector32.x * 2.0f * (1.0f - 2.0f * f) - sFVector3.x * 2.0f * (1.0f - f), sFVector33.y * 2.0f * f + sFVector32.y * 2.0f * (1.0f - 2.0f * f) - sFVector3.y * 2.0f * (1.0f - f), sFVector33.z * 2.0f * f + sFVector32.z * 2.0f * (1.0f - 2.0f * f) - sFVector3.z * 2.0f * (1.0f - f));
    }

    public static SFVector3 lerp(SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        return new SFVector3(sFVector3.x * (1.0f - f) + sFVector32.x * f, sFVector3.y * (1.0f - f) + sFVector32.y * f, sFVector3.z * (1.0f - f) + sFVector32.z * f);
    }

    public static void lerpOut(SFVector3 sFVector3, SFVector3 sFVector32, float f, SFVector3 sFVector33) {
        sFVector33.set(sFVector3.x * (1.0f - f) + sFVector32.x * f, sFVector3.y * (1.0f - f) + sFVector32.y * f, sFVector3.z * (1.0f - f) + sFVector32.z * f);
    }

    public static void quadraticBezier(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33, float f, SFVector3 sFVector34) {
        sFVector34 = nsh.aab(sFVector3, sFVector32, sFVector33, f);
    }

    public static float det(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        return sFVector3.x * (sFVector32.y * sFVector33.z - sFVector32.z * sFVector33.y) - sFVector3.y * (sFVector32.x * sFVector33.z - sFVector32.z * sFVector33.x) + sFVector3.z * (sFVector32.x * sFVector33.y - sFVector32.y * sFVector33.x);
    }

    public static SFVector3 avg(SFVector3 sFVector3, SFVector3 sFVector32) {
        return new SFVector3(0.5f * (sFVector3.x + sFVector32.x), 0.5f * (sFVector3.y + sFVector32.y), 0.5f * (sFVector3.z + sFVector32.z));
    }

    public static SFVector3 randomWithinCircle(SFVector3 sFVector3, float f, float f2) {
        SFVector3 sFVector32 = ZERO;
        while (sFVector32 == ZERO) {
            sFVector32 = new SFVector3(niu.six().abx(-1.0f, 1.0f), 0.0f, niu.six().abx(-1.0f, 1.0f));
        }
        sFVector32.normalize();
        float f3 = niu.six().abx(f, f2);
        SFVector3 sFVector33 = SFVector3.multiply(sFVector32, f3);
        return new SFVector3(sFVector3.x + sFVector33.x, sFVector3.y, sFVector3.z + sFVector33.z);
    }

    public static SFVector3 random(SFVector3 sFVector3, float f) {
        SFVector3 sFVector32 = new SFVector3(2.0f * f * ((float)Math.random() - 0.5f), 2.0f * f * ((float)Math.random() - 0.5f), 2.0f * f * ((float)Math.random() - 0.5f));
        sFVector32.x += sFVector3.x;
        sFVector32.y += sFVector3.y;
        sFVector32.z += sFVector3.z;
        return sFVector32;
    }

    public boolean equalsEpsilon(SFVector3 sFVector3) {
        return nfu.abs(this.x, sFVector3.x) && nfu.abs(this.y, sFVector3.y) && nfu.abs(this.z, sFVector3.z);
    }

    public boolean equalsEpsilon(SFVector3 sFVector3, float f) {
        return nfu.aav(this.x, sFVector3.x, f) && nfu.aav(this.y, sFVector3.y, f) && nfu.aav(this.z, sFVector3.z, f);
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + Float.floatToIntBits(this.x);
        n2 = 31 * n2 + Float.floatToIntBits(this.y);
        n2 = 31 * n2 + Float.floatToIntBits(this.z);
        return n2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        SFVector3 sFVector3 = (SFVector3)object;
        if (Float.floatToIntBits(this.x) != Float.floatToIntBits(sFVector3.x)) {
            return false;
        }
        if (Float.floatToIntBits(this.y) != Float.floatToIntBits(sFVector3.y)) {
            return false;
        }
        return Float.floatToIntBits(this.z) == Float.floatToIntBits(sFVector3.z);
    }

    public SFVector3 createCopy() {
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.x = this.x;
        sFVector3.y = this.y;
        sFVector3.z = this.z;
        return sFVector3;
    }

    public void copyFrom(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return;
        }
        this.x = sFVector3.x;
        this.y = sFVector3.y;
        this.z = sFVector3.z;
    }

    public static SFVector3 midPoint(SFVector3 sFVector3, SFVector3 sFVector32) {
        SFVector3 sFVector33 = SFVector3.add(sFVector3, sFVector32);
        sFVector33.multiply(0.5f);
        return sFVector33;
    }

    public SFVector3 distance(SFVector3 sFVector3) {
        SFVector3 sFVector32 = new SFVector3(this);
        sFVector32.subtract(sFVector3);
        return sFVector32;
    }

    public float distanceLength(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        float f = this.x - sFVector3.x;
        float f2 = this.y - sFVector3.y;
        float f3 = this.z - sFVector3.z;
        return (float)Math.sqrt(f * f + f2 * f2 + f3 * f3);
    }

    public float distanceLengthSquared(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        float f = this.x - sFVector3.x;
        float f2 = this.y - sFVector3.y;
        float f3 = this.z - sFVector3.z;
        return f * f + f2 * f2 + f3 * f3;
    }

    public boolean isWithinBounds() {
        return this.x <= SFDarkfallConfig.bpkj.x && this.y <= SFDarkfallConfig.bpkj.y && this.z <= SFDarkfallConfig.bpkj.z && this.x >= SFDarkfallConfig.bpki.x && this.y >= SFDarkfallConfig.bpki.y && this.z >= SFDarkfallConfig.bpki.z;
    }

    public static boolean isWithinAreaOfInterest(SFVector3 sFVector3, float f, SFVector3 sFVector32) {
        boolean bl;
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        if (sFVector3 == null || sFVector32 == null) {
            nhv.aav(5, "SFVector3", "isWithinAreaOfInterest() Position " + String.valueOf(sFVector3) + " CheckingPosition " + String.valueOf(sFVector32));
            return false;
        }
        boolean bl2 = bl = Math.sqrt(Math.pow(sFVector3.x - sFVector32.x, 2.0) + Math.pow(sFVector3.y - sFVector32.y, 2.0)) <= (double)f;
        if (!bl) {
            // empty if block
        }
        return bl;
    }

    public boolean isWithinYBounds() {
        return this.y <= SFDarkfallConfig.bpkj.y && this.y >= SFDarkfallConfig.bpki.y;
    }

    public String toString() {
        return "[" + this.x + "," + this.y + "," + this.z + "]";
    }

    public static float degreesToRadians(float f) {
        return f / 57.29578f;
    }

    public boolean isAbsoluteZero() {
        return this.x == 0.0f && this.y == 0.0f && this.z == 0.0f;
    }

    public boolean isZero() {
        return nhd.abw(this.x, 1.0E-6f) && nhd.abw(this.y, 1.0E-6f) && nhd.abw(this.z, 1.0E-6f);
    }

    public void setZero() {
        this.z = 0.0f;
        this.y = 0.0f;
        this.x = 0.0f;
    }

    public void setLength(float f) {
        this.normalize();
        this.scale(f);
    }

    public void reverse() {
        this.scale(-1.0f);
    }

    public static final SFVector3 vectorToRotation(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return new SFVector3();
        }
        float f = (float)Math.atan2(sFVector3.x, sFVector3.z);
        float f2 = (float)Math.asin(sFVector3.y);
        return new SFVector3(f2, f, 0.0f);
    }

    public static float distance(SFVector3 sFVector3, SFVector3 sFVector32) {
        assert (sFVector3 != null && sFVector32 != null);
        float f = sFVector3.x - sFVector32.x;
        float f2 = sFVector3.y - sFVector32.y;
        float f3 = sFVector3.z - sFVector32.z;
        return (float)Math.sqrt(f * f + f2 * f2 + f3 * f3);
    }

    public static float distanceSquared(SFVector3 sFVector3, SFVector3 sFVector32) {
        assert (sFVector3 != null && sFVector32 != null);
        float f = sFVector3.x - sFVector32.x;
        float f2 = sFVector3.y - sFVector32.y;
        float f3 = sFVector3.z - sFVector32.z;
        return f * f + f2 * f2 + f3 * f3;
    }

    public static float dot(SFVector3 sFVector3, SFVector3 sFVector32) {
        return sFVector3.x * sFVector32.x + sFVector3.y * sFVector32.y + sFVector3.z * sFVector32.z;
    }

    public static SFVector3 reflect(SFVector3 sFVector3, SFVector3 sFVector32) {
        float f = SFVector3.dot(sFVector3, sFVector32);
        SFVector3 sFVector33 = new SFVector3(sFVector32);
        sFVector33.multiply(f * 2.0f);
        SFVector3 sFVector34 = new SFVector3(sFVector3);
        sFVector34.subtract(sFVector33);
        return sFVector34;
    }

    public static SFVector3 cross(SFVector3 sFVector3, SFVector3 sFVector32) {
        SFVector3 sFVector33 = new SFVector3();
        sFVector33.x = sFVector3.y * sFVector32.z - sFVector3.z * sFVector32.y;
        sFVector33.y = sFVector3.z * sFVector32.x - sFVector3.x * sFVector32.z;
        sFVector33.z = sFVector3.x * sFVector32.y - sFVector3.y * sFVector32.x;
        return sFVector33;
    }

    public static SFVector3 crossOut(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        sFVector33.x = sFVector3.y * sFVector32.z - sFVector3.z * sFVector32.y;
        sFVector33.y = sFVector3.z * sFVector32.x - sFVector3.x * sFVector32.z;
        sFVector33.z = sFVector3.x * sFVector32.y - sFVector3.y * sFVector32.x;
        return sFVector33;
    }

    public static SFVector3 center(SFVector3 sFVector3, SFVector3 sFVector32) {
        return SFVector3.centerOut(sFVector3, sFVector32, new SFVector3());
    }

    public static SFVector3 centerOut(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        sFVector33.x = 0.5f * (sFVector3.x + sFVector32.x);
        sFVector33.y = 0.5f * (sFVector3.y + sFVector32.y);
        sFVector33.z = 0.5f * (sFVector3.z + sFVector32.z);
        return sFVector33;
    }

    public static SFVector3 hermite(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33, SFVector3 sFVector34, float f) {
        return SFVector3.hermiteOut(sFVector3, sFVector32, sFVector33, sFVector34, f, new SFVector3());
    }

    public static SFVector3 hermiteOut(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33, SFVector3 sFVector34, float f, SFVector3 sFVector35) {
        float f2 = 2.0f * f * f * f - 3.0f * f * f + 1.0f;
        float f3 = f * f * f - 2.0f * f * f + f;
        float f4 = -2.0f * f * f * f + 3.0f * f * f;
        float f5 = f * f * f - f * f;
        sFVector35.x = sFVector3.x * f2 + sFVector33.x * f3 + sFVector32.x * f4 + sFVector34.x * f5;
        sFVector35.y = sFVector3.y * f2 + sFVector33.y * f3 + sFVector32.y * f4 + sFVector34.y * f5;
        sFVector35.z = sFVector3.z * f2 + sFVector33.z * f3 + sFVector32.z * f4 + sFVector34.z * f5;
        return sFVector35;
    }

    public static float angle(SFVector3 sFVector3, SFVector3 sFVector32) {
        assert (!sFVector3.isZero());
        assert (!sFVector32.isZero());
        return (float)Math.acos(SFVector3.dot(sFVector3, sFVector32) / (sFVector3.length() * sFVector32.length()));
    }

    public static SFVector3 getPerpendicularVectorOut(SFVector3 sFVector3, SFVector3 sFVector32) {
        sFVector32.set(0.0f, 0.0f, 0.0f);
        if (nhd.abw(sFVector3.x, 0.0f)) {
            if (nhd.abw(sFVector3.y, 0.0f)) {
                if (nhd.abw(sFVector3.z, 0.0f)) {
                    assert (false) : "ERROR: Input is Zero vector!";
                } else {
                    sFVector32.x = 1.0f;
                }
            } else if (nhd.abw(sFVector3.z, 0.0f)) {
                sFVector32.x = 1.0f;
            } else {
                sFVector32.y = sFVector3.z;
                sFVector32.z = -sFVector3.y;
            }
        } else if (nhd.abw(sFVector3.y, 0.0f)) {
            if (nhd.abw(sFVector3.z, 0.0f)) {
                sFVector32.y = 1.0f;
            } else {
                sFVector32.x = sFVector3.z;
                sFVector32.z = -sFVector3.x;
            }
        } else {
            sFVector32.x = sFVector3.y;
            sFVector32.y = -sFVector3.x;
        }
        return sFVector32;
    }

    public static SFVector3 getPerpendicularVector(SFVector3 sFVector3) {
        return SFVector3.getPerpendicularVectorOut(sFVector3, new SFVector3(0.0f, 0.0f, 0.0f));
    }

    public static SFVector3 generatePointOnSphere() {
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.z = nhd.abv(-1.0f, 1.0f);
        float f = nhd.abv(0.0f, (float)Math.PI * 2);
        float f2 = (float)Math.sqrt(1.0f - sFVector3.z * sFVector3.z);
        sFVector3.x = f2 * (float)Math.cos(f);
        sFVector3.y = f2 * (float)Math.sin(f);
        return sFVector3;
    }

    public static SFVector3 generatePointOnXZDisc(float f) {
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
        double d = Math.PI * Math.random();
        nir nir2 = new nir(new SFVector3(0.0, 1.0, 0.0), (float)d);
        SFVector3 sFVector32 = nir2.akc(sFVector3);
        sFVector32.normalize();
        float f2 = (float)(Math.random() - 0.5) * 2.0f;
        sFVector32.multiply(f * f2);
        return sFVector32;
    }

    public static SFVector3 generatePointOnSphereConeIntersectionOut(SFVector3 sFVector3, float f, SFVector3 sFVector32) {
        float f2;
        assert (!sFVector3.isZero());
        assert (f >= 0.0f && (double)f <= 1.5707963705062866);
        bubw.set(sFVector3);
        bubw.normalize();
        if (nhd.abw(SFVector3.bubw.x + SFVector3.bubw.y, 0.001f)) {
            SFVector3.bubu.x = 0.0f;
            SFVector3.bubu.y = 1.0f;
            SFVector3.bubu.z = 0.0f;
            SFVector3.bubv.x = 1.0f;
            SFVector3.bubv.y = 0.0f;
            SFVector3.bubv.z = 0.0f;
        } else {
            f2 = (float)Math.sqrt(SFVector3.bubw.x * SFVector3.bubw.x + SFVector3.bubw.y * SFVector3.bubw.y);
            SFVector3.bubu.x = SFVector3.bubw.y / f2;
            SFVector3.bubu.y = -SFVector3.bubw.x / f2;
            SFVector3.bubu.z = 0.0f;
            bubu.normalize();
            SFVector3.crossOut(bubw, bubu, bubv);
            bubv.normalize();
        }
        f2 = nhd.abv(0.0f, (float)Math.PI * 2);
        sFVector32.x = (float)((double)SFVector3.bubw.x * Math.cos(f) + (double)SFVector3.bubu.x * Math.sin(f) * Math.cos(f2) + (double)SFVector3.bubv.x * Math.sin(f) * Math.sin(f2));
        sFVector32.y = (float)((double)SFVector3.bubw.y * Math.cos(f) + (double)SFVector3.bubu.y * Math.sin(f) * Math.cos(f2) + (double)SFVector3.bubv.y * Math.sin(f) * Math.sin(f2));
        sFVector32.z = (float)((double)SFVector3.bubw.z * Math.cos(f) + (double)SFVector3.bubu.z * Math.sin(f) * Math.cos(f2) + (double)SFVector3.bubv.z * Math.sin(f) * Math.sin(f2));
        return sFVector32;
    }

    public static SFVector3 subtract(SFVector3 sFVector3, SFVector3 sFVector32) {
        assert (sFVector3 != null) : "u == null";
        assert (sFVector32 != null) : "v == null";
        return new SFVector3(sFVector3.x - sFVector32.x, sFVector3.y - sFVector32.y, sFVector3.z - sFVector32.z);
    }

    public static SFVector3 add(SFVector3 sFVector3, SFVector3 sFVector32) {
        assert (sFVector3 != null) : "u == null";
        assert (sFVector32 != null) : "v == null";
        return new SFVector3(sFVector3.x + sFVector32.x, sFVector3.y + sFVector32.y, sFVector3.z + sFVector32.z);
    }

    public static SFVector3 multiply(SFVector3 sFVector3, float f) {
        assert (sFVector3 != null);
        return new SFVector3(sFVector3.x * f, sFVector3.y * f, sFVector3.z * f);
    }

    public static void subtract(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        assert (sFVector3 != null) : "u == null";
        assert (sFVector32 != null) : "v == null";
        sFVector33.x = sFVector3.x - sFVector32.x;
        sFVector33.y = sFVector3.y - sFVector32.y;
        sFVector33.z = sFVector3.z - sFVector32.z;
    }

    public static void add(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        assert (sFVector3 != null) : "u == null";
        assert (sFVector32 != null) : "v == null";
        sFVector33.x = sFVector3.x + sFVector32.x;
        sFVector33.y = sFVector3.y + sFVector32.y;
        sFVector33.z = sFVector3.z + sFVector32.z;
    }

    public static void multiply(SFVector3 sFVector3, float f, SFVector3 sFVector32) {
        assert (sFVector3 != null);
        sFVector32.x = sFVector3.x * f;
        sFVector32.y = sFVector3.y * f;
        sFVector32.z = sFVector3.z * f;
    }

    public static SFVector3 rotate2D(float f, SFVector3 sFVector3) {
        assert (sFVector3 != null);
        double d = Math.cos(f);
        double d2 = Math.sin(f);
        float f2 = (float)((double)sFVector3.x * d + (double)sFVector3.z * d2);
        float f3 = (float)((double)(-sFVector3.x) * d2 + (double)sFVector3.z * d);
        return SFVector3.normalize(new SFVector3(f2, 0.0f, f3));
    }

    public static SFVector3 getRandomVectorFromMinMax(SFVector3 sFVector3, SFVector3 sFVector32) {
        assert (sFVector3 != null && sFVector32 != null);
        float f = sFVector3.x + (sFVector32.x - sFVector3.x) * (float)Math.random();
        float f2 = sFVector3.y + (sFVector32.y - sFVector3.y) * (float)Math.random();
        float f3 = sFVector3.z + (sFVector32.z - sFVector3.z) * (float)Math.random();
        return new SFVector3(f, f2, f3);
    }
}

