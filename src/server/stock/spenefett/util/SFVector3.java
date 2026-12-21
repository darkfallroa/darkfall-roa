// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.util.StringTokenizer;

public class SFVector3 {
    public static final String VectorRegExp = "^\\[[-]?[0-9]{1,5}\\.?[0-9]{1,5}\\,[-]?[0-9]{1,5}\\.?[0-9]{1,5}\\,[-]?[0-9]{1,5}\\.?[0-9]{1,5}\\]$";
    public float x = 0.0f;
    public float y = 0.0f;
    public float z = 0.0f;
    private static final float ModValue = (float)Math.PI * 2;
    public static final SFVector3 ZERO = new SFVector3(0.0f, 0.0f, 0.0f);

    public static boolean isValid(String string) {
        if (string == null) {
            return false;
        }
        return string.matches(VectorRegExp);
    }

    public static SFVector3 parseVector3(String string) {
        int n2;
        if (string.startsWith("[")) {
            string = string.substring(1, string.length());
        }
        if (string.endsWith("]")) {
            string = string.substring(0, string.length() - 1);
        }
        if ((n2 = string.indexOf(44)) == -1) {
            throw new NumberFormatException("expected comma");
        }
        int n3 = string.indexOf(44, n2 + 1);
        if (n3 == -1) {
            throw new NumberFormatException("expected comma");
        }
        String string2 = string.substring(0, n2);
        float f2 = Float.parseFloat(string2.trim());
        string2 = string.substring(n2 + 1, n3);
        float f3 = Float.parseFloat(string2.trim());
        string2 = string.substring(n3 + 1);
        float f4 = Float.parseFloat(string2.trim());
        return new SFVector3(f2, f3, f4);
    }

    public static SFVector3 fromDBString(String string) {
        if (string == null || string.trim().equals("")) {
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(string, ":");
        try {
            float f2 = Float.parseFloat(stringTokenizer.nextToken());
            float f3 = Float.parseFloat(stringTokenizer.nextToken());
            float f4 = Float.parseFloat(stringTokenizer.nextToken());
            return new SFVector3(f2, f3, f4);
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    public static SFVector3 fromString(String string) {
        if (string.charAt(0) != '[') {
            return null;
        }
        int n2 = string.indexOf(44);
        if (n2 == -1) {
            return null;
        }
        int n3 = string.indexOf(44, n2 + 1);
        if (n3 == -1) {
            return null;
        }
        int n4 = string.length() - 1;
        if (string.charAt(n4) != ']') {
            return null;
        }
        String string2 = string.substring(1, n2);
        float f2 = Float.parseFloat(string2.trim());
        string2 = string.substring(n2 + 1, n3);
        float f3 = Float.parseFloat(string2.trim());
        string2 = string.substring(n3 + 1, n4);
        float f4 = Float.parseFloat(string2.trim());
        return new SFVector3(f2, f3, f4);
    }

    public SFVector3() {
    }

    public SFVector3(float f2, float f3, float f4) {
        this.x = f2;
        this.y = f3;
        this.z = f4;
    }

    public SFVector3(double d2, double d3, double d4) {
        this.x = (float)d2;
        this.y = (float)d3;
        this.z = (float)d4;
    }

    public SFVector3(SFVector3 sFVector3) {
        if (sFVector3 != null) {
            this.x = sFVector3.x;
            this.y = sFVector3.y;
            this.z = sFVector3.z;
        }
    }

    public void setX(float f2) {
        this.x = f2;
    }

    public float getX() {
        return this.x;
    }

    public void setY(float f2) {
        this.y = f2;
    }

    public float getY() {
        return this.y;
    }

    public void setZ(float f2) {
        this.z = f2;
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

    public void set(float f2, float f3, float f4) {
        this.x = f2;
        this.y = f3;
        this.z = f4;
    }

    public void scale(float f2) {
        this.multiply(f2);
    }

    public void multiply(float f2) {
        this.x *= f2;
        this.y *= f2;
        this.z *= f2;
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
        boolean bl2 = false;
        boolean bl3 = false;
        float f2 = 0.0f;
        f2 = this.modValueToPI(this.x);
        if (f2 != this.x) {
            this.x = f2;
            bl3 = true;
        }
        if ((f2 = this.modValueToPI(this.y)) != this.y) {
            this.y = f2;
            bl3 = true;
        }
        if ((f2 = this.modValueToPI(this.z)) != this.z) {
            this.z = f2;
            bl3 = true;
        }
        return bl3;
    }

    private float modValueToPI(float f2) {
        boolean bl2 = false;
        if (f2 < (float)Math.PI * -2 || f2 > (float)Math.PI * 2) {
            if (f2 < 0.0f) {
                f2 = -f2;
                bl2 = true;
            }
            assert (f2 >= 0.0f) : "Cannot mod a negativ value!";
            f2 %= (float)Math.PI * 2;
            if (bl2) {
                f2 = -f2;
            }
        }
        return f2;
    }

    public void normalize() {
        float f2 = this.length();
        if (f2 != 0.0f) {
            this.x /= f2;
            this.y /= f2;
            this.z /= f2;
        }
    }

    public static SFVector3 normalize(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        sFVector3.normalize();
        return sFVector3;
    }

    public boolean isNormalized() {
        float f2 = this.length();
        return (double)f2 >= 0.9999000000025262 && (double)f2 <= 1.0000999999974738;
    }

    public static SFVector3 cubicApproximation(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33, float f2) {
        return new SFVector3(sFVector33.x * f2 * f2 + sFVector32.x * 2.0f * f2 * (1.0f - f2) + sFVector3.x * (1.0f - f2) * (1.0f - f2), sFVector33.y * f2 * f2 + sFVector32.y * 2.0f * f2 * (1.0f - f2) + sFVector3.y * (1.0f - f2) * (1.0f - f2), sFVector33.z * f2 * f2 + sFVector32.z * 2.0f * f2 * (1.0f - f2) + sFVector3.z * (1.0f - f2) * (1.0f - f2));
    }

    public static SFVector3 cubicApproximationTangent(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33, float f2) {
        return new SFVector3(sFVector33.x * 2.0f * f2 + sFVector32.x * 2.0f * (1.0f - 2.0f * f2) - sFVector3.x * 2.0f * (1.0f - f2), sFVector33.y * 2.0f * f2 + sFVector32.y * 2.0f * (1.0f - 2.0f * f2) - sFVector3.y * 2.0f * (1.0f - f2), sFVector33.z * 2.0f * f2 + sFVector32.z * 2.0f * (1.0f - 2.0f * f2) - sFVector3.z * 2.0f * (1.0f - f2));
    }

    public static SFVector3 lerp(SFVector3 sFVector3, SFVector3 sFVector32, float f2) {
        return new SFVector3(sFVector3.x * (1.0f - f2) + sFVector32.x * f2, sFVector3.y * (1.0f - f2) + sFVector32.y * f2, sFVector3.z * (1.0f - f2) + sFVector32.z * f2);
    }

    public static void lerpOut(SFVector3 sFVector3, SFVector3 sFVector32, float f2, SFVector3 sFVector33) {
        sFVector33.set(sFVector3.x * (1.0f - f2) + sFVector32.x * f2, sFVector3.y * (1.0f - f2) + sFVector32.y * f2, sFVector3.z * (1.0f - f2) + sFVector32.z * f2);
    }

    public static float det(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        return sFVector3.x * (sFVector32.y * sFVector33.z - sFVector32.z * sFVector33.y) - sFVector3.y * (sFVector32.x * sFVector33.z - sFVector32.z * sFVector33.x) + sFVector3.z * (sFVector32.x * sFVector33.y - sFVector32.y * sFVector33.x);
    }

    public static SFVector3 avg(SFVector3 sFVector3, SFVector3 sFVector32) {
        return new SFVector3(0.5f * (sFVector3.x + sFVector32.x), 0.5f * (sFVector3.y + sFVector32.y), 0.5f * (sFVector3.z + sFVector32.z));
    }

    public static SFVector3 random(SFVector3 sFVector3, float f2) {
        SFVector3 sFVector32 = new SFVector3(2.0f * f2 * ((float)Math.random() - 0.5f), 2.0f * f2 * ((float)Math.random() - 0.5f), 2.0f * f2 * ((float)Math.random() - 0.5f));
        sFVector32.x += sFVector3.x;
        sFVector32.y += sFVector3.y;
        sFVector32.z += sFVector3.z;
        return sFVector32;
    }

    public boolean equalsEpsilon(SFVector3 sFVector3) {
        return koz.E(this.x, sFVector3.x) && koz.E(this.y, sFVector3.y) && koz.E(this.z, sFVector3.z);
    }

    public boolean equalsEpsilon(SFVector3 sFVector3, float f2) {
        return koz.C(this.x, sFVector3.x, f2) && koz.C(this.y, sFVector3.y, f2) && koz.C(this.z, sFVector3.z, f2);
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        n3 = 31 * n3 + Float.floatToIntBits(this.x);
        n3 = 31 * n3 + Float.floatToIntBits(this.y);
        n3 = 31 * n3 + Float.floatToIntBits(this.z);
        return n3;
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

    public SFVector3 distance(SFVector3 sFVector3) {
        SFVector3 sFVector32 = new SFVector3(this);
        sFVector32.subtract(sFVector3);
        return sFVector32;
    }

    public float distanceLength(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        float f2 = this.x - sFVector3.x;
        float f3 = this.y - sFVector3.y;
        float f4 = this.z - sFVector3.z;
        return (float)Math.sqrt(f2 * f2 + f3 * f3 + f4 * f4);
    }

    public float distanceLengthSquared(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        float f2 = this.x - sFVector3.x;
        float f3 = this.y - sFVector3.y;
        float f4 = this.z - sFVector3.z;
        return f2 * f2 + f3 * f3 + f4 * f4;
    }

    public boolean isWithinBounds() {
        return this.x <= hip.idQ.x && this.y <= hip.idQ.y && this.z <= hip.idQ.z && this.x >= hip.idP.x && this.y >= hip.idP.y && this.z >= hip.idP.z;
    }

    public static boolean isWithinAreaOfInterest(SFVector3 sFVector3, float f2, SFVector3 sFVector32) {
        boolean bl2;
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        if (sFVector3 == null || sFVector32 == null) {
            dkh.c(5, "SFVector3", "isWithinAreaOfInterest() Position " + sFVector3 + " CheckingPosition " + sFVector32);
            return false;
        }
        boolean bl3 = bl2 = Math.sqrt(Math.pow(sFVector3.x - sFVector32.x, 2.0) + Math.pow(sFVector3.y - sFVector32.y, 2.0)) <= (double)f2;
        if (!bl2) {
            // empty if block
        }
        return bl2;
    }

    public boolean isWithinYBounds() {
        return this.y <= hip.idQ.y && this.y >= hip.idP.y;
    }

    public String toString() {
        return "[" + this.x + "," + this.y + "," + this.z + "]";
    }

    public static float degreesToRadians(float f2) {
        return f2 / 57.29578f;
    }

    public boolean isAbsoluteZero() {
        return this.x == 0.0f && this.y == 0.0f && this.z == 0.0f;
    }

    public boolean isZero() {
        return izc.B(this.x, 1.0E-6f) && izc.B(this.y, 1.0E-6f) && izc.B(this.z, 1.0E-6f);
    }

    public void setZero() {
        this.z = 0.0f;
        this.y = 0.0f;
        this.x = 0.0f;
    }

    public void setLength(float f2) {
        this.normalize();
        this.scale(f2);
    }

    public void reverse() {
        this.scale(-1.0f);
    }

    public static final SFVector3 vectorToRotation(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return new SFVector3();
        }
        float f2 = (float)Math.atan2(sFVector3.x, sFVector3.z);
        float f3 = (float)Math.asin(sFVector3.y);
        return new SFVector3(f3, f2, 0.0f);
    }

    public static float distance(SFVector3 sFVector3, SFVector3 sFVector32) {
        assert (sFVector3 != null && sFVector32 != null);
        float f2 = sFVector3.x - sFVector32.x;
        float f3 = sFVector3.y - sFVector32.y;
        float f4 = sFVector3.z - sFVector32.z;
        return (float)Math.sqrt(f2 * f2 + f3 * f3 + f4 * f4);
    }

    public static float distanceSquared(SFVector3 sFVector3, SFVector3 sFVector32) {
        assert (sFVector3 != null && sFVector32 != null);
        float f2 = sFVector3.x - sFVector32.x;
        float f3 = sFVector3.y - sFVector32.y;
        float f4 = sFVector3.z - sFVector32.z;
        return f2 * f2 + f3 * f3 + f4 * f4;
    }

    public static float dot(SFVector3 sFVector3, SFVector3 sFVector32) {
        return sFVector3.x * sFVector32.x + sFVector3.y * sFVector32.y + sFVector3.z * sFVector32.z;
    }

    public static SFVector3 reflect(SFVector3 sFVector3, SFVector3 sFVector32) {
        float f2 = SFVector3.dot(sFVector3, sFVector32);
        SFVector3 sFVector33 = new SFVector3(sFVector32);
        sFVector33.multiply(f2 * 2.0f);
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

    public static SFVector3 center(SFVector3 sFVector3, SFVector3 sFVector32) {
        SFVector3 sFVector33 = new SFVector3();
        sFVector33.x = 0.5f * (sFVector3.x + sFVector32.x);
        sFVector33.y = 0.5f * (sFVector3.y + sFVector32.y);
        sFVector33.z = 0.5f * (sFVector3.z + sFVector32.z);
        return sFVector33;
    }

    public static SFVector3 hermite(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33, SFVector3 sFVector34, float f2) {
        float f3 = 2.0f * f2 * f2 * f2 - 3.0f * f2 * f2 + 1.0f;
        float f4 = f2 * f2 * f2 - 2.0f * f2 * f2 + f2;
        float f5 = -2.0f * f2 * f2 * f2 + 3.0f * f2 * f2;
        float f6 = f2 * f2 * f2 - f2 * f2;
        SFVector3 sFVector35 = new SFVector3();
        sFVector35.x = sFVector3.x * f3 + sFVector33.x * f4 + sFVector32.x * f5 + sFVector34.x * f6;
        sFVector35.y = sFVector3.y * f3 + sFVector33.y * f4 + sFVector32.y * f5 + sFVector34.y * f6;
        sFVector35.z = sFVector3.z * f3 + sFVector33.z * f4 + sFVector32.z * f5 + sFVector34.z * f6;
        return sFVector35;
    }

    public static float angle(SFVector3 sFVector3, SFVector3 sFVector32) {
        assert (!sFVector3.isZero());
        assert (!sFVector32.isZero());
        return (float)Math.acos(SFVector3.dot(sFVector3, sFVector32) / (sFVector3.length() * sFVector32.length()));
    }

    public static SFVector3 getPerpendicularVector(SFVector3 sFVector3) {
        SFVector3 sFVector32 = new SFVector3(0.0f, 0.0f, 0.0f);
        if (izc.B(sFVector3.x, 0.0f)) {
            if (izc.B(sFVector3.y, 0.0f)) {
                if (izc.B(sFVector3.z, 0.0f)) {
                    assert (false) : "ERROR: Input is Zero vector!";
                } else {
                    sFVector32.x = 1.0f;
                }
            } else if (izc.B(sFVector3.z, 0.0f)) {
                sFVector32.x = 1.0f;
            } else {
                sFVector32.y = sFVector3.z;
                sFVector32.z = -sFVector3.y;
            }
        } else if (izc.B(sFVector3.y, 0.0f)) {
            if (izc.B(sFVector3.z, 0.0f)) {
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

    public static SFVector3 generatePointOnSphere() {
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.z = izc.A(-1.0f, 1.0f);
        float f2 = izc.A(0.0f, (float)Math.PI * 2);
        float f3 = (float)Math.sqrt(1.0f - sFVector3.z * sFVector3.z);
        sFVector3.x = f3 * (float)Math.cos(f2);
        sFVector3.y = f3 * (float)Math.sin(f2);
        return sFVector3;
    }

    public static SFVector3 generatePointOnXZDisc(float f2) {
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
        double d2 = Math.PI * Math.random();
        jei jei2 = new jei(new SFVector3(0.0, 1.0, 0.0), (float)d2);
        SFVector3 sFVector32 = jei2.cx(sFVector3);
        sFVector32.normalize();
        float f3 = (float)(Math.random() - 0.5) * 2.0f;
        sFVector32.multiply(f2 * f3);
        return sFVector32;
    }

    public static SFVector3 generatePointOnSphereConeIntersection(SFVector3 sFVector3, float f2) {
        float f3;
        assert (!sFVector3.isZero());
        assert (f2 >= 0.0f && (double)f2 <= 1.5707963705062866);
        SFVector3 sFVector32 = new SFVector3();
        SFVector3 sFVector33 = new SFVector3();
        SFVector3 sFVector34 = new SFVector3(sFVector3);
        sFVector34.normalize();
        if (izc.B(sFVector34.x + sFVector34.y, 0.001f)) {
            sFVector32.x = 0.0f;
            sFVector32.y = 1.0f;
            sFVector32.z = 0.0f;
            sFVector33.x = 1.0f;
            sFVector33.y = 0.0f;
            sFVector33.z = 0.0f;
        } else {
            f3 = (float)Math.sqrt(sFVector34.x * sFVector34.x + sFVector34.y * sFVector34.y);
            sFVector32.x = sFVector34.y / f3;
            sFVector32.y = -sFVector34.x / f3;
            sFVector32.z = 0.0f;
            sFVector32.normalize();
            sFVector33 = SFVector3.cross(sFVector34, sFVector32);
            sFVector33.normalize();
        }
        f3 = izc.A(0.0f, (float)Math.PI * 2);
        SFVector3 sFVector35 = new SFVector3();
        sFVector35.x = (float)((double)sFVector34.x * Math.cos(f2) + (double)sFVector32.x * Math.sin(f2) * Math.cos(f3) + (double)sFVector33.x * Math.sin(f2) * Math.sin(f3));
        sFVector35.y = (float)((double)sFVector34.y * Math.cos(f2) + (double)sFVector32.y * Math.sin(f2) * Math.cos(f3) + (double)sFVector33.y * Math.sin(f2) * Math.sin(f3));
        sFVector35.z = (float)((double)sFVector34.z * Math.cos(f2) + (double)sFVector32.z * Math.sin(f2) * Math.cos(f3) + (double)sFVector33.z * Math.sin(f2) * Math.sin(f3));
        return sFVector35;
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

    public static SFVector3 multiply(SFVector3 sFVector3, float f2) {
        assert (sFVector3 != null);
        return new SFVector3(sFVector3.x * f2, sFVector3.y * f2, sFVector3.z * f2);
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

    public static void multiply(SFVector3 sFVector3, float f2, SFVector3 sFVector32) {
        assert (sFVector3 != null);
        sFVector32.x = sFVector3.x * f2;
        sFVector32.y = sFVector3.y * f2;
        sFVector32.z = sFVector3.z * f2;
    }

    public static SFVector3 rotate2D(float f2, SFVector3 sFVector3) {
        assert (sFVector3 != null);
        double d2 = Math.cos(f2);
        double d3 = Math.sin(f2);
        float f3 = (float)((double)sFVector3.x * d2 + (double)sFVector3.z * d3);
        float f4 = (float)((double)(-sFVector3.x) * d3 + (double)sFVector3.z * d2);
        return SFVector3.normalize(new SFVector3(f3, 0.0f, f4));
    }

    public static SFVector3 getRandomVectorFromMinMax(SFVector3 sFVector3, SFVector3 sFVector32) {
        assert (sFVector3 != null && sFVector32 != null);
        float f2 = sFVector3.x + (sFVector32.x - sFVector3.x) * (float)Math.random();
        float f3 = sFVector3.y + (sFVector32.y - sFVector3.y) * (float)Math.random();
        float f4 = sFVector3.z + (sFVector32.z - sFVector3.z) * (float)Math.random();
        return new SFVector3(f2, f3, f4);
    }
}

