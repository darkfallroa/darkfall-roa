// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import spenefett.util.SFVector3;

public class nir {
    private static final float cyjv = 0.999999f;
    public float x = 0.0f;
    public float y = 0.0f;
    public float z = 0.0f;
    public float btms = 1.0f;
    private static final DecimalFormat btmt = nfe.bqt("#0.00");
    static final SFVector3 btmu = new SFVector3();
    static final SFVector3 btmv = new SFVector3();
    static final SFVector3 btmw = new SFVector3();

    public static nir brw(String string) {
        SFVector3 sFVector3 = SFVector3.parseVector3(string);
        nir nir2 = new nir(sFVector3);
        nir2.normalize();
        return nir2;
    }

    public static nir brx(String string) {
        SFVector3 sFVector3 = SFVector3.fromString(string);
        nir nir2 = new nir(sFVector3);
        nir2.normalize();
        return nir2;
    }

    public nir() {
    }

    public nir(float f, float f2, float f3, float f4) {
        this.x = f;
        this.y = f2;
        this.z = f3;
        this.btms = f4;
    }

    public nir(SFVector3 sFVector3) {
        this.akb(sFVector3);
    }

    public nir(float f, float f2, float f3) {
        this.abb(f, f2, f3);
    }

    public nir(nir nir2) {
        this.acm(nir2);
    }

    public nir(SFVector3 sFVector3, float f) {
        this.aap(sFVector3, f);
    }

    public void acm(nir nir2) {
        if (nir2 == null) {
            assert (false);
            return;
        }
        this.x = nir2.x;
        this.y = nir2.y;
        this.z = nir2.z;
        this.btms = nir2.btms;
    }

    public float getX() {
        return this.x;
    }

    public void setX(float f) {
        this.x = f;
    }

    public float getY() {
        return this.y;
    }

    public void setY(float f) {
        this.y = f;
    }

    public float getZ() {
        return this.z;
    }

    public void setZ(float f) {
        this.z = f;
    }

    public float qan() {
        return this.btms;
    }

    public void ayb(float f) {
        this.btms = f;
    }

    public void acn(nir nir2) {
        this.x = nir2.x;
        this.y = nir2.y;
        this.z = nir2.z;
        this.btms = nir2.btms;
    }

    public void aco(nir nir2) {
        assert (nir2 != null);
        float f = nir2.btms * this.btms - nir2.x * this.x - nir2.y * this.y - nir2.z * this.z;
        float f2 = nir2.btms * this.x + nir2.x * this.btms + nir2.y * this.z - nir2.z * this.y;
        float f3 = nir2.btms * this.y + nir2.y * this.btms + nir2.z * this.x - nir2.x * this.z;
        float f4 = nir2.btms * this.z + nir2.z * this.btms + nir2.x * this.y - nir2.y * this.x;
        this.btms = f;
        this.x = f2;
        this.y = f3;
        this.z = f4;
    }

    public static nir aaa(float f, nir nir2) {
        assert (nir2 != null);
        return new nir(f * nir2.x, f * nir2.y, f * nir2.z, f * nir2.btms);
    }

    public void multiply(float f) {
        this.x = f * this.x;
        this.y = f * this.y;
        this.z = f * this.z;
        this.btms = f * this.btms;
    }

    public void akb(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        this.abb(sFVector3.x, sFVector3.y, sFVector3.z);
    }

    public void abb(float f, float f2, float f3) {
        float f4 = f2;
        float f5 = f;
        float f6 = f3;
        float f7 = (float)Math.cos(0.5f * f4);
        float f8 = (float)Math.cos(0.5f * f5);
        float f9 = (float)Math.cos(0.5f * f6);
        float f10 = (float)Math.sin(0.5f * f4);
        float f11 = (float)Math.sin(0.5f * f5);
        float f12 = (float)Math.sin(0.5f * f6);
        float f13 = f8 * f9 - f11 * 0.0f - 0.0f - 0.0f * f12;
        float f14 = f8 * 0.0f + f11 * f9 + 0.0f * f12 - 0.0f;
        float f15 = f8 * 0.0f + 0.0f * f9 + 0.0f - f11 * f12;
        float f16 = f8 * f12 + 0.0f * f9 + f11 * 0.0f - 0.0f;
        float f17 = f7 * f13 - 0.0f * f14 - f10 * f15 - 0.0f * f16;
        float f18 = f7 * f14 + 0.0f * f13 + f10 * f16 - 0.0f * f15;
        float f19 = f7 * f15 + f10 * f13 + 0.0f * f14 - 0.0f * f16;
        float f20 = f7 * f16 + 0.0f * f13 + 0.0f * f15 - f10 * f14;
        this.btms = f17;
        this.x = f18;
        this.y = f19;
        this.z = f20;
        this.normalize();
    }

    public void aap(SFVector3 sFVector3, float f) {
        assert (sFVector3 != null);
        float f2 = sFVector3.length();
        if (0.0 == (double)f2) {
            this.shn();
        } else {
            float f3 = 0.5f * f;
            float f4 = (float)Math.sin(f3) / f2;
            this.x = f4 * sFVector3.x;
            this.y = f4 * sFVector3.y;
            this.z = f4 * sFVector3.z;
            this.btms = (float)Math.cos(f3);
        }
    }

    public float length() {
        return (float)Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z + this.btms * this.btms);
    }

    public float shk() {
        return this.x * this.x + this.y * this.y + this.z * this.z + this.btms * this.btms;
    }

    public void normalize() {
        float f = this.length();
        if (0.0 == (double)f) {
            this.shn();
        } else {
            float f2 = 1.0f / f;
            this.x *= f2;
            this.y *= f2;
            this.z *= f2;
            this.btms *= f2;
        }
    }

    public boolean isNormalized() {
        float f = this.length();
        return f >= 0.9999f && f <= 1.0001f;
    }

    public float acp(nir nir2) {
        assert (nir2 != null);
        return this.x * nir2.x + this.y * nir2.y + this.z * nir2.z + this.btms * nir2.btms;
    }

    public boolean shl() {
        return Math.abs(this.length() - 1.0f) < 0.001f;
    }

    public boolean shm() {
        return 0.0 == (double)this.x && 0.0 == (double)this.y && 0.0 == (double)this.z && 1.0 == (double)this.btms;
    }

    public void shn() {
        this.z = 0.0f;
        this.y = 0.0f;
        this.x = 0.0f;
        this.btms = 1.0f;
    }

    public void sho() {
        float f = this.length();
        if (0.0 == (double)f) {
            this.shn();
        } else {
            float f2 = 1.0f / f;
            this.x = -this.x * f2;
            this.y = -this.y * f2;
            this.z = -this.z * f2;
            this.btms *= f2;
        }
    }

    public void shp() {
        this.x = -this.x;
        this.y = -this.y;
        this.z = -this.z;
    }

    public SFVector3 shq() {
        SFVector3 sFVector3 = new SFVector3();
        float f = -2.0f * (this.y * this.z - this.btms * this.x);
        if (f >= 0.999999f || f <= -0.999999f) {
            float f2 = 2.0f * (float)Math.atan2(this.y, this.btms);
            if (f2 > (float)Math.PI) {
                f2 -= (float)Math.PI * 2;
            } else if (f2 < (float)(-Math.PI)) {
                f2 += (float)Math.PI * 2;
            }
            sFVector3.x = f > 0.0f ? 1.5707964f : -1.5707964f;
            sFVector3.y = f2;
            sFVector3.z = 0.0f;
            return sFVector3;
        }
        float f3 = this.btms * this.btms;
        float f4 = this.x * this.x;
        float f5 = this.y * this.y;
        float f6 = this.z * this.z;
        sFVector3.z = (float)Math.atan2(2.0f * (this.btms * this.z + this.y * this.x), f3 - f4 + f5 - f6);
        sFVector3.y = (float)Math.atan2(2.0f * (this.z * this.x + this.btms * this.y), f3 - f4 - f5 + f6);
        sFVector3.x = (float)Math.asin(f);
        return sFVector3;
    }

    public float shr() {
        float f = this.btms * this.btms;
        float f2 = this.x * this.x;
        float f3 = this.y * this.y;
        float f4 = this.z * this.z;
        return (float)Math.atan2(2.0f * (this.z * this.x + this.btms * this.y), f - f2 - f3 + f4);
    }

    public static nir aab(nir nir2, nir nir3, float f) {
        nir nir4 = new nir();
        nir4.aac(nir2, nir3, f);
        return nir4;
    }

    public void aac(nir nir2, nir nir3, float f) {
        assert (nir2 != null);
        assert (nir3 != null);
        assert (nir2.isNormalized());
        assert (nir3.isNormalized());
        float f2 = nir2.x * nir3.x + nir2.y * nir3.y + nir2.z * nir3.z + nir2.btms * nir3.btms;
        if (1.0f + f2 > 1.0E-6f) {
            float f3;
            float f4;
            float f5;
            float f6;
            if (Math.abs(f2) > 1.0f) {
                f2 /= Math.abs(f2);
            }
            if ((f6 = (float)Math.sin(f5 = (float)Math.acos(f2))) >= 1.0E-6f || f6 <= -1.0E-6f) {
                f4 = (float)Math.sin((1.0f - f) * f5) / f6;
                f3 = (float)Math.sin(f * f5) / f6;
            } else {
                f4 = 1.0f - f;
                f3 = f;
            }
            this.x = f4 * nir2.x + f3 * nir3.x;
            this.y = f4 * nir2.y + f3 * nir3.y;
            this.z = f4 * nir2.z + f3 * nir3.z;
            this.btms = f4 * nir2.btms + f3 * nir3.btms;
            this.normalize();
        } else {
            nir nir4 = new nir();
            nir4.x = -nir2.y;
            nir4.y = nir2.x;
            nir4.z = -nir2.btms;
            nir4.btms = nir2.z;
            float f7 = (float)Math.sin((1.0 - (double)f) * 1.5707963267948966);
            float f8 = (float)Math.sin((double)f * 1.5707963267948966);
            this.x = f7 * nir2.x + f8 * nir4.x;
            this.y = f7 * nir2.y + f8 * nir4.y;
            this.z = f7 * nir2.z + f8 * nir4.z;
            this.btms = f7 * nir2.btms + f8 * nir4.btms;
            this.normalize();
        }
    }

    public String toString() {
        SFVector3 sFVector3 = this.shq();
        return sFVector3.toString();
    }

    public boolean equals(Object object) {
        if (object instanceof nir) {
            nir nir2 = (nir)object;
            return this.x == nir2.x && this.y == nir2.y && this.z == nir2.z && this.btms == nir2.btms;
        }
        return false;
    }

    public void acq(nir nir2) {
        assert (nir2 != null);
        this.x += nir2.x;
        this.y += nir2.y;
        this.z += nir2.z;
        this.btms += nir2.btms;
    }

    public void acr(nir nir2) {
        assert (nir2 != null);
        this.x -= nir2.x;
        this.y -= nir2.y;
        this.z -= nir2.z;
        this.btms -= nir2.btms;
    }

    public SFVector3 akc(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        return nir.aaa(this, sFVector3);
    }

    public static nir aaa(nir nir2, nir nir3) {
        assert (nir2 != null);
        assert (nir3 != null);
        float f = (float)Math.sqrt(nir3.x * nir3.x + nir3.y * nir3.y + nir3.z * nir3.z);
        float f2 = f == 0.0f ? 1.0f : (float)Math.sin(f) / f;
        nir2.x = nir3.x * f2;
        nir2.y = nir3.y * f2;
        nir2.z = nir3.z * f2;
        nir2.btms = (float)Math.cos(f);
        return nir2;
    }

    public static nir aab(nir nir2, nir nir3) {
        assert (nir2 != null);
        assert (nir3 != null);
        double d = Math.sqrt(nir3.x * nir3.x + nir3.y * nir3.y + nir3.z * nir3.z);
        double d2 = Math.atan2(d, nir3.btms);
        double d3 = d == 0.0 ? 0.0 : d2 / d;
        nir2.x = nir3.x * (float)d3;
        nir2.y = nir3.y * (float)d3;
        nir2.z = nir3.z * (float)d3;
        nir2.btms = 0.0f;
        return nir2;
    }

    public static nir aac(nir nir2, nir nir3) {
        assert (nir2 != null);
        assert (nir3 != null);
        nir nir4 = new nir();
        nir4.btms = nir3.btms * nir2.btms - nir3.x * nir2.x - nir3.y * nir2.y - nir3.z * nir2.z;
        nir4.x = nir3.btms * nir2.x + nir3.x * nir2.btms + nir3.y * nir2.z - nir3.z * nir2.y;
        nir4.y = nir3.btms * nir2.y + nir3.y * nir2.btms + nir3.z * nir2.x - nir3.x * nir2.z;
        nir4.z = nir3.btms * nir2.z + nir3.z * nir2.btms + nir3.x * nir2.y - nir3.y * nir2.x;
        return nir4;
    }

    public static SFVector3 aaa(nir nir2, SFVector3 sFVector3) {
        assert (nir2 != null);
        assert (sFVector3 != null);
        SFVector3 sFVector32 = new SFVector3();
        nir nir3 = new nir(sFVector3.x, sFVector3.y, sFVector3.z, 0.0f);
        nir nir4 = new nir(nir2);
        nir4.shp();
        nir nir5 = nir.aac(nir4, nir3);
        nir5 = nir.aac(nir5, nir2);
        sFVector32.x = nir5.x;
        sFVector32.y = nir5.y;
        sFVector32.z = nir5.z;
        return sFVector32;
    }

    public static nir akd(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            nhv.aav(4, "SFQuaternion#SFQuaternionGetRotationFromWorldAxis()", "null normal vector. Returning unit quaternion.");
            return new nir();
        }
        float f = (float)(-Math.asin(sFVector3.y));
        float f2 = (float)Math.atan2(sFVector3.x, sFVector3.z);
        float f3 = 0.0f;
        return new nir(f, f2, f3);
    }

    public static nir aaq(SFVector3 sFVector3, SFVector3 sFVector32) {
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        SFVector3 sFVector33 = new SFVector3(sFVector3);
        sFVector33.normalize();
        SFVector3 sFVector34 = new SFVector3(sFVector32);
        sFVector34.normalize();
        SFVector3 sFVector35 = SFVector3.cross(sFVector33, sFVector34);
        float f = SFVector3.dot(sFVector33, sFVector34);
        if (nfu.aav(f, 1.0f, 1.0E-6f)) {
            return new nir();
        }
        if (nfu.aav(f, -1.0f, 1.0E-6f)) {
            SFVector3 sFVector36 = SFVector3.getPerpendicularVector(sFVector33);
            nir nir2 = new nir();
            nir2.aap(sFVector36, (float)Math.PI);
            return nir2;
        }
        float f2 = (float)Math.sqrt(2.0f * (1.0f + f));
        assert (f2 != 0.0f);
        sFVector35.multiply(1.0f / f2);
        nir nir3 = new nir(sFVector35.x, sFVector35.y, sFVector35.z, 0.5f * f2);
        return nir3;
    }

    public static nir aaa(SFVector3 sFVector3, SFVector3 sFVector32, nir nir2) {
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        assert (nir2 != null);
        btmu.set(sFVector3);
        btmu.normalize();
        btmv.set(sFVector32);
        btmv.normalize();
        SFVector3.crossOut(btmu, btmv, btmw);
        float f = SFVector3.dot(btmu, btmv);
        if (nfu.aav(f, 1.0f, 1.0E-6f)) {
            nir2.shn();
            return nir2;
        }
        if (nfu.aav(f, -1.0f, 1.0E-6f)) {
            SFVector3 sFVector33 = btmv;
            SFVector3.getPerpendicularVectorOut(btmu, sFVector33);
            nir2.aap(sFVector33, (float)Math.PI);
            return nir2;
        }
        float f2 = (float)Math.sqrt(2.0f * (1.0f + f));
        assert (f2 != 0.0f);
        btmw.multiply(1.0f / f2);
        nir2.x = nir.btmw.x;
        nir2.y = nir.btmw.y;
        nir2.z = nir.btmw.z;
        nir2.btms = 0.5f * f2;
        return nir2;
    }

    public final nir aac(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        nir nir2 = new nir();
        nir2.btms = 0.5f * (float)Math.sqrt(1.0 + (double)sFVector3.x + (double)sFVector32.y + (double)sFVector33.z);
        float f = 4.0f * nir2.btms;
        nir2.x = (sFVector32.z - sFVector33.y) / f;
        nir2.y = (sFVector33.x - sFVector3.z) / f;
        nir2.z = (sFVector3.y - sFVector32.x) / f;
        return nir2;
    }

    public nir shs() {
        return new nir(this.x, this.y, this.z, this.btms);
    }
}

