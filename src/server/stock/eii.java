// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class eii {
    public float[] fni = new float[16];

    public eii() {
    }

    public eii(eii eii2) {
        System.arraycopy(eii2.fni, 0, this.fni, 0, 16);
    }

    public eii(float[] fArray) {
        System.arraycopy(fArray, 0, this.fni, 0, 16);
    }

    public String toString() {
        int n2 = 0;
        String string = "";
        for (int i2 = 0; i2 < 4; ++i2) {
            string = string + "\t[ ";
            for (int i3 = 0; i3 < 4; ++i3) {
                string = string + String.valueOf(this.fni[n2++]) + " ";
            }
            string = string + "]\n";
        }
        string = string + "]";
        return string;
    }

    public eii(jei jei2) {
        this.y(jei2);
    }

    public void aDc() {
        for (int i2 = 0; i2 < 4; ++i2) {
            for (int i3 = 0; i3 < 4; ++i3) {
                this.fni[(i2 << 2) + i3] = i2 == i3 ? 1 : 0;
            }
        }
    }

    public float aH(int n2, int n3) {
        assert (n2 < 4 && n3 < 4) : "Index outside 4x4 Matrix";
        return this.fni[(n2 << 2) + n3];
    }

    public void a(eii eii2) {
        System.arraycopy(eii2.fni, 0, this.fni, 0, 16);
    }

    public void b(int n2, int n3, float f2) {
        assert (n2 < 4 && n3 < 4) : "Index outside 4x4 Matrix";
        this.fni[(n2 << 2) + n3] = f2;
    }

    public float[] aDd() {
        return this.fni;
    }

    public boolean isIdentity() {
        for (int i2 = 0; i2 < 4; ++i2) {
            for (int i3 = 0; i3 < 4; ++i3) {
                if (!(i2 == i3 ? this.fni[(i2 << 2) + i3] != 1.0f : this.fni[(i2 << 2) + i3] != 0.0f)) continue;
                return false;
            }
        }
        return true;
    }

    public void aDe() {
        for (int i2 = 0; i2 < 4; ++i2) {
            for (int i3 = i2 + 1; i3 < 4; ++i3) {
                float f2 = this.fni[(i3 << 2) + i2];
                this.fni[(i3 << 2) + i2] = this.fni[(i2 << 2) + i3];
                this.fni[(i2 << 2) + i3] = f2;
            }
        }
    }

    public void h(float f2, float f3, float f4) {
        this.aDc();
        this.fni[3] = f2;
        this.fni[7] = f3;
        this.fni[11] = f4;
    }

    public void aI(SFVector3 sFVector3) {
        this.h(sFVector3.x, sFVector3.y, sFVector3.z);
    }

    public void i(float f2, float f3, float f4) {
        this.aDc();
        this.fni[0] = f2;
        this.fni[5] = f3;
        this.fni[10] = f4;
    }

    public void fB(float f2) {
        this.c(1, 2, f2);
    }

    public void fC(float f2) {
        this.c(2, 0, f2);
    }

    public void fD(float f2) {
        this.c(0, 1, f2);
    }

    public void j(float f2, float f3, float f4) {
        jei jei2 = new jei(f2, f3, f4);
        this.y(jei2);
    }

    public void aJ(SFVector3 sFVector3) {
        jei jei2 = new jei(sFVector3);
        this.y(jei2);
    }

    public void y(jei jei2) {
        float f2 = jei2.x + jei2.x;
        float f3 = jei2.y + jei2.y;
        float f4 = jei2.z + jei2.z;
        float f5 = jei2.x * f2;
        float f6 = jei2.x * f3;
        float f7 = jei2.x * f4;
        float f8 = jei2.y * f3;
        float f9 = jei2.y * f4;
        float f10 = jei2.y * f4;
        float f11 = jei2.jxk * f2;
        float f12 = jei2.jxk * f3;
        float f13 = jei2.jxk * f4;
        this.fni[0] = 1.0f - (f8 + f10);
        this.fni[1] = f6 - f13;
        this.fni[2] = f7 + f12;
        this.fni[4] = f6 + f13;
        this.fni[5] = 1.0f - (f5 + f10);
        this.fni[6] = f9 - f11;
        this.fni[8] = f7 - f12;
        this.fni[9] = f9 + f11;
        this.fni[10] = 1.0f - (f5 + f8);
        this.fni[15] = 1.0f;
        this.fni[11] = 0.0f;
        this.fni[7] = 0.0f;
        this.fni[3] = 0.0f;
    }

    public void b(eii eii2) {
        eii eii3 = new eii();
        for (int i2 = 0; i2 < 4; ++i2) {
            for (int i3 = 0; i3 < 4; ++i3) {
                eii3.fni[(i2 << 2) + i3] = 0.0f;
                int n2 = (i2 << 2) + i3;
                eii3.fni[n2] = eii3.fni[n2] + this.fni[(i2 << 2) + 0] * eii2.fni[0 + i3];
                int n3 = (i2 << 2) + i3;
                eii3.fni[n3] = eii3.fni[n3] + this.fni[(i2 << 2) + 1] * eii2.fni[4 + i3];
                int n4 = (i2 << 2) + i3;
                eii3.fni[n4] = eii3.fni[n4] + this.fni[(i2 << 2) + 2] * eii2.fni[8 + i3];
                int n5 = (i2 << 2) + i3;
                eii3.fni[n5] = eii3.fni[n5] + this.fni[(i2 << 2) + 3] * eii2.fni[12 + i3];
            }
        }
        this.a(eii3);
    }

    public void c(eii eii2) {
        eii eii3 = new eii();
        for (int i2 = 0; i2 < 4; ++i2) {
            for (int i3 = 0; i3 < 4; ++i3) {
                eii3.fni[(i2 << 2) + i3] = 0.0f;
                int n2 = (i2 << 2) + i3;
                eii3.fni[n2] = eii3.fni[n2] + eii2.fni[(i2 << 2) + 0] * this.fni[0 + i3];
                int n3 = (i2 << 2) + i3;
                eii3.fni[n3] = eii3.fni[n3] + eii2.fni[(i2 << 2) + 1] * this.fni[4 + i3];
                int n4 = (i2 << 2) + i3;
                eii3.fni[n4] = eii3.fni[n4] + eii2.fni[(i2 << 2) + 2] * this.fni[8 + i3];
                int n5 = (i2 << 2) + i3;
                eii3.fni[n5] = eii3.fni[n5] + eii2.fni[(i2 << 2) + 3] * this.fni[12 + i3];
            }
        }
        this.a(eii3);
    }

    public void a(float f2, SFVector3 sFVector3, jei jei2, SFVector3 sFVector32) {
        eii eii2 = new eii();
        eii eii3 = new eii();
        eii eii4 = new eii();
        eii eii5 = new eii();
        eii eii6 = new eii();
        eii2.i(f2, f2, f2);
        eii5.y(jei2);
        eii6.aI(sFVector32);
        eii3.aI(sFVector3);
        eii4.h(-sFVector3.x, -sFVector3.y, -sFVector3.z);
        eii2 = eii.a(eii2, eii4);
        eii2 = eii.a(eii2, eii5);
        eii2 = eii.a(eii2, eii3);
        eii2 = eii.a(eii2, eii6);
        this.a(eii2);
    }

    public SFVector3 aK(SFVector3 sFVector3) {
        SFVector3 sFVector32 = new SFVector3();
        sFVector32.x = this.fni[0] * sFVector3.x + this.fni[4] * sFVector3.y + this.fni[8] * sFVector3.z;
        sFVector32.y = this.fni[1] * sFVector3.x + this.fni[5] * sFVector3.y + this.fni[9] * sFVector3.z;
        sFVector32.z = this.fni[2] * sFVector3.x + this.fni[6] * sFVector3.y + this.fni[10] * sFVector3.z;
        return sFVector32;
    }

    public SFVector3 aL(SFVector3 sFVector3) {
        SFVector3 sFVector32 = new SFVector3();
        sFVector32.x = this.fni[0] * sFVector3.x + this.fni[4] * sFVector3.y + this.fni[8] * sFVector3.z + this.fni[12];
        sFVector32.y = this.fni[1] * sFVector3.x + this.fni[5] * sFVector3.y + this.fni[9] * sFVector3.z + this.fni[13];
        sFVector32.z = this.fni[2] * sFVector3.x + this.fni[6] * sFVector3.y + this.fni[10] * sFVector3.z + this.fni[14];
        float f2 = this.fni[3] * sFVector3.x + this.fni[7] * sFVector3.y + this.fni[11] * sFVector3.z + this.fni[15];
        sFVector32.x /= f2;
        sFVector32.y /= f2;
        sFVector32.z /= f2;
        return sFVector32;
    }

    public SFVector3 aM(SFVector3 sFVector3) {
        return this.aK(sFVector3);
    }

    public lkp e(lkp lkp2) {
        lkp lkp3 = new lkp();
        lkp3.x = this.fni[0] * lkp2.x + this.fni[4] * lkp2.y + this.fni[8] * lkp2.z + this.fni[12] * lkp2.jxk;
        lkp3.y = this.fni[1] * lkp2.x + this.fni[5] * lkp2.y + this.fni[9] * lkp2.z + this.fni[13] * lkp2.jxk;
        lkp3.z = this.fni[2] * lkp2.x + this.fni[6] * lkp2.y + this.fni[10] * lkp2.z + this.fni[14] * lkp2.jxk;
        lkp3.jxk = this.fni[3] * lkp2.x + this.fni[7] * lkp2.y + this.fni[11] * lkp2.z + this.fni[15] * lkp2.jxk;
        return lkp3;
    }

    public static eii a(eii eii2, eii eii3) {
        eii eii4 = new eii();
        for (int i2 = 0; i2 < 4; ++i2) {
            for (int i3 = 0; i3 < 4; ++i3) {
                eii4.fni[(i2 << 2) + i3] = 0.0f;
                int n2 = (i2 << 2) + i3;
                eii4.fni[n2] = eii4.fni[n2] + eii2.fni[(i2 << 2) + 0] * eii3.fni[0 + i3];
                int n3 = (i2 << 2) + i3;
                eii4.fni[n3] = eii4.fni[n3] + eii2.fni[(i2 << 2) + 1] * eii3.fni[4 + i3];
                int n4 = (i2 << 2) + i3;
                eii4.fni[n4] = eii4.fni[n4] + eii2.fni[(i2 << 2) + 2] * eii3.fni[8 + i3];
                int n5 = (i2 << 2) + i3;
                eii4.fni[n5] = eii4.fni[n5] + eii2.fni[(i2 << 2) + 3] * eii3.fni[12 + i3];
            }
        }
        return eii4;
    }

    private void c(int n2, int n3, float f2) {
        this.aDc();
        float f3 = (float)Math.cos(f2);
        this.fni[(n3 << 2) + n3] = f3;
        this.fni[(n2 << 2) + n2] = f3;
        this.fni[(n2 << 2) + n3] = (float)(-Math.sin(f2));
        this.fni[(n3 << 2) + n2] = -this.fni[(n2 << 2) + n3];
    }

    public SFVector3 qx(int n2) {
        return new SFVector3(this.fni[n2 << 2], this.fni[(n2 << 2) + 1], this.fni[(n2 << 2) + 2]);
    }

    public SFVector3 qy(int n2) {
        return new SFVector3(this.fni[n2], this.fni[4 + n2], this.fni[8 + n2]);
    }

    public void n(SFVector3 sFVector3, jei jei2) {
        sFVector3.copyFrom(this.qy(3));
        jei2.O(jei2.c(this.qy(0), this.qy(1), this.qy(2)));
    }
}

