// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import spenefett.util.SFVector3;

public class jei {
    public float x = 0.0f;
    public float y = 0.0f;
    public float z = 0.0f;
    public float jxk = 1.0f;
    private static final DecimalFormat ggi = kax.pY("#0.00");

    public static jei po(String string) {
        SFVector3 sFVector3 = SFVector3.parseVector3(string);
        jei jei2 = new jei(sFVector3);
        jei2.normalize();
        return jei2;
    }

    public static jei pp(String string) {
        SFVector3 sFVector3 = SFVector3.fromString(string);
        jei jei2 = new jei(sFVector3);
        jei2.normalize();
        return jei2;
    }

    public jei() {
    }

    public jei(float f2, float f3, float f4, float f5) {
        this.x = f2;
        this.y = f3;
        this.z = f4;
        this.jxk = f5;
    }

    public jei(SFVector3 sFVector3) {
        this.cw(sFVector3);
    }

    public jei(float f2, float f3, float f4) {
        this.v(f2, f3, f4);
    }

    public jei(jei jei2) {
        this.O(jei2);
    }

    public jei(SFVector3 sFVector3, float f2) {
        this.i(sFVector3, f2);
    }

    public void O(jei jei2) {
        if (jei2 == null) {
            assert (false);
            return;
        }
        this.x = jei2.x;
        this.y = jei2.y;
        this.z = jei2.z;
        this.jxk = jei2.jxk;
    }

    public float getX() {
        return this.x;
    }

    public void setX(float f2) {
        this.x = f2;
    }

    public float getY() {
        return this.y;
    }

    public void setY(float f2) {
        this.y = f2;
    }

    public float getZ() {
        return this.z;
    }

    public void setZ(float f2) {
        this.z = f2;
    }

    public float bCS() {
        return this.jxk;
    }

    public void iF(float f2) {
        this.jxk = f2;
    }

    public void P(jei jei2) {
        assert (jei2 != null);
        float f2 = jei2.jxk * this.jxk - jei2.x * this.x - jei2.y * this.y - jei2.z * this.z;
        float f3 = jei2.jxk * this.x + jei2.x * this.jxk + jei2.y * this.z - jei2.z * this.y;
        float f4 = jei2.jxk * this.y + jei2.y * this.jxk + jei2.z * this.x - jei2.x * this.z;
        float f5 = jei2.jxk * this.z + jei2.z * this.jxk + jei2.x * this.y - jei2.y * this.x;
        this.jxk = f2;
        this.x = f3;
        this.y = f4;
        this.z = f5;
    }

    public static jei a(float f2, jei jei2) {
        assert (jei2 != null);
        return new jei(f2 * jei2.x, f2 * jei2.y, f2 * jei2.z, f2 * jei2.jxk);
    }

    public void multiply(float f2) {
        this.x = f2 * this.x;
        this.y = f2 * this.y;
        this.z = f2 * this.z;
        this.jxk = f2 * this.jxk;
    }

    public void cw(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        this.v(sFVector3.x, sFVector3.y, sFVector3.z);
    }

    public void v(float f2, float f3, float f4) {
        float f5 = f3;
        float f6 = f2;
        float f7 = f4;
        float f8 = (float)Math.cos(0.5f * f5);
        float f9 = (float)Math.cos(0.5f * f6);
        float f10 = (float)Math.cos(0.5f * f7);
        float f11 = (float)Math.sin(0.5f * f5);
        float f12 = (float)Math.sin(0.5f * f6);
        float f13 = (float)Math.sin(0.5f * f7);
        float f14 = f9 * f10 - f12 * 0.0f - 0.0f - 0.0f * f13;
        float f15 = f9 * 0.0f + f12 * f10 + 0.0f * f13 - 0.0f;
        float f16 = f9 * 0.0f + 0.0f * f10 + 0.0f - f12 * f13;
        float f17 = f9 * f13 + 0.0f * f10 + f12 * 0.0f - 0.0f;
        float f18 = f8 * f14 - 0.0f * f15 - f11 * f16 - 0.0f * f17;
        float f19 = f8 * f15 + 0.0f * f14 + f11 * f17 - 0.0f * f16;
        float f20 = f8 * f16 + f11 * f14 + 0.0f * f15 - 0.0f * f17;
        float f21 = f8 * f17 + 0.0f * f14 + 0.0f * f16 - f11 * f15;
        this.jxk = f18;
        this.x = f19;
        this.y = f20;
        this.z = f21;
        this.normalize();
    }

    public void i(SFVector3 sFVector3, float f2) {
        assert (sFVector3 != null);
        float f3 = sFVector3.length();
        if (0.0 == (double)f3) {
            this.aDc();
        } else {
            float f4 = 0.5f * f2;
            float f5 = (float)Math.sin(f4) / f3;
            this.x = f5 * sFVector3.x;
            this.y = f5 * sFVector3.y;
            this.z = f5 * sFVector3.z;
            this.jxk = (float)Math.cos(f4);
        }
    }

    public float length() {
        return (float)Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z + this.jxk * this.jxk);
    }

    public float bOX() {
        return this.x * this.x + this.y * this.y + this.z * this.z + this.jxk * this.jxk;
    }

    public void normalize() {
        float f2 = this.length();
        if (0.0 == (double)f2) {
            this.aDc();
        } else {
            float f3 = 1.0f / f2;
            this.x *= f3;
            this.y *= f3;
            this.z *= f3;
            this.jxk *= f3;
        }
    }

    public boolean isNormalized() {
        float f2 = this.length();
        return f2 >= 0.9999f && f2 <= 1.0001f;
    }

    public float Q(jei jei2) {
        assert (jei2 != null);
        return this.x * jei2.x + this.y * jei2.y + this.z * jei2.z + this.jxk * jei2.jxk;
    }

    public boolean bOY() {
        return Math.abs(this.length() - 1.0f) < 0.001f;
    }

    public boolean isIdentity() {
        return 0.0 == (double)this.x && 0.0 == (double)this.y && 0.0 == (double)this.z && 1.0 == (double)this.jxk;
    }

    public void aDc() {
        this.z = 0.0f;
        this.y = 0.0f;
        this.x = 0.0f;
        this.jxk = 1.0f;
    }

    public void bOZ() {
        float f2 = this.length();
        if (0.0 == (double)f2) {
            this.aDc();
        } else {
            float f3 = 1.0f / f2;
            this.x = -this.x * f3;
            this.y = -this.y * f3;
            this.z = -this.z * f3;
            this.jxk *= f3;
        }
    }

    public void bPa() {
        this.x = -this.x;
        this.y = -this.y;
        this.z = -this.z;
    }

    public SFVector3 bPb() {
        float f2 = this.jxk * this.jxk;
        float f3 = this.x * this.x;
        float f4 = this.y * this.y;
        float f5 = this.z * this.z;
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.z = (float)Math.atan2(2.0f * (this.jxk * this.z + this.y * this.x), f2 - f3 + f4 - f5);
        sFVector3.y = (float)Math.atan2(2.0f * (this.z * this.x + this.jxk * this.y), f2 - f3 - f4 + f5);
        float f6 = -2.0f * (this.y * this.z - this.jxk * this.x);
        sFVector3.x = f6 < -1.0f ? -1.5707964f : (f6 > 1.0f ? 1.5707964f : (float)Math.asin(f6));
        return sFVector3;
    }

    public float bPc() {
        float f2 = this.jxk * this.jxk;
        float f3 = this.x * this.x;
        float f4 = this.y * this.y;
        float f5 = this.z * this.z;
        return (float)Math.atan2(2.0f * (this.z * this.x + this.jxk * this.y), f2 - f3 - f4 + f5);
    }

    public static jei b(jei jei2, jei jei3, float f2) {
        jei jei4 = new jei();
        jei4.c(jei2, jei3, f2);
        return jei4;
    }

    public void c(jei jei2, jei jei3, float f2) {
        assert (jei2 != null);
        assert (jei3 != null);
        assert (jei2.isNormalized());
        assert (jei3.isNormalized());
        float f3 = jei2.x * jei3.x + jei2.y * jei3.y + jei2.z * jei3.z + jei2.jxk * jei3.jxk;
        if (1.0f + f3 > 1.0E-6f) {
            float f4;
            float f5;
            float f6;
            float f7;
            if (Math.abs(f3) > 1.0f) {
                f3 /= Math.abs(f3);
            }
            if ((f7 = (float)Math.sin(f6 = (float)Math.acos(f3))) >= 1.0E-6f || f7 <= -1.0E-6f) {
                f5 = (float)Math.sin((1.0f - f2) * f6) / f7;
                f4 = (float)Math.sin(f2 * f6) / f7;
            } else {
                f5 = 1.0f - f2;
                f4 = f2;
            }
            this.x = f5 * jei2.x + f4 * jei3.x;
            this.y = f5 * jei2.y + f4 * jei3.y;
            this.z = f5 * jei2.z + f4 * jei3.z;
            this.jxk = f5 * jei2.jxk + f4 * jei3.jxk;
            this.normalize();
        } else {
            jei jei4 = new jei();
            jei4.x = -jei2.y;
            jei4.y = jei2.x;
            jei4.z = -jei2.jxk;
            jei4.jxk = jei2.z;
            float f8 = (float)Math.sin((1.0 - (double)f2) * 1.5707963267948966);
            float f9 = (float)Math.sin((double)f2 * 1.5707963267948966);
            this.x = f8 * jei2.x + f9 * jei4.x;
            this.y = f8 * jei2.y + f9 * jei4.y;
            this.z = f8 * jei2.z + f9 * jei4.z;
            this.jxk = f8 * jei2.jxk + f9 * jei4.jxk;
            this.normalize();
        }
    }

    public String toString() {
        SFVector3 sFVector3 = this.bPb();
        return sFVector3.toString();
    }

    public boolean equals(Object object) {
        if (object instanceof jei) {
            jei jei2 = (jei)object;
            return this.x == jei2.x && this.y == jei2.y && this.z == jei2.z && this.jxk == jei2.jxk;
        }
        return false;
    }

    public void R(jei jei2) {
        assert (jei2 != null);
        this.x += jei2.x;
        this.y += jei2.y;
        this.z += jei2.z;
        this.jxk += jei2.jxk;
    }

    public void S(jei jei2) {
        assert (jei2 != null);
        this.x -= jei2.x;
        this.y -= jei2.y;
        this.z -= jei2.z;
        this.jxk -= jei2.jxk;
    }

    public SFVector3 cx(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        return jei.a(this, sFVector3);
    }

    public static jei a(jei jei2, jei jei3) {
        assert (jei2 != null);
        assert (jei3 != null);
        float f2 = (float)Math.sqrt(jei3.x * jei3.x + jei3.y * jei3.y + jei3.z * jei3.z);
        float f3 = f2 == 0.0f ? 1.0f : (float)Math.sin(f2) / f2;
        jei2.x = jei3.x * f3;
        jei2.y = jei3.y * f3;
        jei2.z = jei3.z * f3;
        jei2.jxk = (float)Math.cos(f2);
        return jei2;
    }

    public static jei b(jei jei2, jei jei3) {
        assert (jei2 != null);
        assert (jei3 != null);
        double d2 = Math.sqrt(jei3.x * jei3.x + jei3.y * jei3.y + jei3.z * jei3.z);
        double d3 = Math.atan2(d2, jei3.jxk);
        double d4 = d2 == 0.0 ? 0.0 : d3 / d2;
        jei2.x = jei3.x * (float)d4;
        jei2.y = jei3.y * (float)d4;
        jei2.z = jei3.z * (float)d4;
        jei2.jxk = 0.0f;
        return jei2;
    }

    public static jei c(jei jei2, jei jei3) {
        assert (jei2 != null);
        assert (jei3 != null);
        jei jei4 = new jei();
        jei4.jxk = jei3.jxk * jei2.jxk - jei3.x * jei2.x - jei3.y * jei2.y - jei3.z * jei2.z;
        jei4.x = jei3.jxk * jei2.x + jei3.x * jei2.jxk + jei3.y * jei2.z - jei3.z * jei2.y;
        jei4.y = jei3.jxk * jei2.y + jei3.y * jei2.jxk + jei3.z * jei2.x - jei3.x * jei2.z;
        jei4.z = jei3.jxk * jei2.z + jei3.z * jei2.jxk + jei3.x * jei2.y - jei3.y * jei2.x;
        return jei4;
    }

    public static SFVector3 a(jei jei2, SFVector3 sFVector3) {
        assert (jei2 != null);
        assert (sFVector3 != null);
        SFVector3 sFVector32 = new SFVector3();
        jei jei3 = new jei(sFVector3.x, sFVector3.y, sFVector3.z, 0.0f);
        jei jei4 = new jei(jei2);
        jei4.bPa();
        jei jei5 = jei.c(jei4, jei3);
        jei5 = jei.c(jei5, jei2);
        sFVector32.x = jei5.x;
        sFVector32.y = jei5.y;
        sFVector32.z = jei5.z;
        return sFVector32;
    }

    public static jei cy(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            dkh.c(4, "SFQuaternion#SFQuaternionGetRotationFromWorldAxis()", "null normal vector. Returning unit quaternion.");
            return new jei();
        }
        float f2 = (float)(-Math.asin(sFVector3.y));
        float f3 = (float)Math.atan2(sFVector3.x, sFVector3.z);
        float f4 = 0.0f;
        return new jei(f2, f3, f4);
    }

    public static jei o(SFVector3 sFVector3, SFVector3 sFVector32) {
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        SFVector3 sFVector33 = new SFVector3(sFVector3);
        sFVector33.normalize();
        SFVector3 sFVector34 = new SFVector3(sFVector32);
        sFVector34.normalize();
        SFVector3 sFVector35 = SFVector3.cross(sFVector33, sFVector34);
        float f2 = SFVector3.dot(sFVector33, sFVector34);
        if (koz.C(f2, 1.0f, 1.0E-6f)) {
            return new jei();
        }
        if (koz.C(f2, -1.0f, 1.0E-6f)) {
            SFVector3 sFVector36 = SFVector3.getPerpendicularVector(sFVector33);
            jei jei2 = new jei();
            jei2.i(sFVector36, (float)Math.PI);
            return jei2;
        }
        float f3 = (float)Math.sqrt(2.0f * (1.0f + f2));
        assert (f3 != 0.0f);
        sFVector35.multiply(1.0f / f3);
        jei jei3 = new jei(sFVector35.x, sFVector35.y, sFVector35.z, 0.5f * f3);
        return jei3;
    }

    public final jei c(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        jei jei2 = new jei();
        jei2.jxk = 0.5f * (float)Math.sqrt(1.0 + (double)sFVector3.x + (double)sFVector32.y + (double)sFVector33.z);
        float f2 = 4.0f * jei2.jxk;
        jei2.x = (sFVector32.z - sFVector33.y) / f2;
        jei2.y = (sFVector33.x - sFVector3.z) / f2;
        jei2.z = (sFVector3.y - sFVector32.x) / f2;
        return jei2;
    }

    public jei bPd() {
        return new jei(this.x, this.y, this.z, this.jxk);
    }
}

