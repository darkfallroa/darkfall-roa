// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class nsk {
    public float[] bvmn = new float[16];

    public nsk() {
    }

    public nsk(nsk nsk2) {
        System.arraycopy(nsk2.bvmn, 0, this.bvmn, 0, 16);
    }

    public nsk(float[] fArray) {
        System.arraycopy(fArray, 0, this.bvmn, 0, 16);
    }

    public String toString() {
        int n = 0;
        Object object = "";
        for (int i = 0; i < 4; ++i) {
            object = (String)object + "\t[ ";
            for (int j = 0; j < 4; ++j) {
                object = (String)object + String.valueOf(this.bvmn[n++]) + " ";
            }
            object = (String)object + "]\n";
        }
        object = (String)object + "]";
        return object;
    }

    public nsk(nir nir2) {
        this.acs(nir2);
    }

    public void shn() {
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 4; ++j) {
                this.bvmn[(i << 2) + j] = i == j ? 1 : 0;
            }
        }
    }

    public float akd(int n, int n2) {
        assert (n < 4 && n2 < 4) : "Index outside 4x4 Matrix";
        return this.bvmn[(n << 2) + n2];
    }

    public void aaa(nsk nsk2) {
        System.arraycopy(nsk2.bvmn, 0, this.bvmn, 0, 16);
    }

    public void aae(int n, int n2, float f) {
        assert (n < 4 && n2 < 4) : "Index outside 4x4 Matrix";
        this.bvmn[(n << 2) + n2] = f;
    }

    public float[] suy() {
        return this.bvmn;
    }

    public boolean shm() {
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 4; ++j) {
                if (!(i == j ? this.bvmn[(i << 2) + j] != 1.0f : this.bvmn[(i << 2) + j] != 0.0f)) continue;
                return false;
            }
        }
        return true;
    }

    public void suz() {
        for (int i = 0; i < 4; ++i) {
            for (int j = i + 1; j < 4; ++j) {
                float f = this.bvmn[(j << 2) + i];
                this.bvmn[(j << 2) + i] = this.bvmn[(i << 2) + j];
                this.bvmn[(i << 2) + j] = f;
            }
        }
    }

    public void abc(float f, float f2, float f3) {
        this.shn();
        this.bvmn[3] = f;
        this.bvmn[7] = f2;
        this.bvmn[11] = f3;
    }

    public void akj(SFVector3 sFVector3) {
        this.abc(sFVector3.x, sFVector3.y, sFVector3.z);
    }

    public void abd(float f, float f2, float f3) {
        this.shn();
        this.bvmn[0] = f;
        this.bvmn[5] = f2;
        this.bvmn[10] = f3;
    }

    public void ayw(float f) {
        this.aaf(1, 2, f);
    }

    public void ayx(float f) {
        this.aaf(2, 0, f);
    }

    public void ayy(float f) {
        this.aaf(0, 1, f);
    }

    public void abe(float f, float f2, float f3) {
        nir nir2 = new nir(f, f2, f3);
        this.acs(nir2);
    }

    public void akk(SFVector3 sFVector3) {
        nir nir2 = new nir(sFVector3);
        this.acs(nir2);
    }

    public void acs(nir nir2) {
        float f = nir2.x + nir2.x;
        float f2 = nir2.y + nir2.y;
        float f3 = nir2.z + nir2.z;
        float f4 = nir2.x * f;
        float f5 = nir2.x * f2;
        float f6 = nir2.x * f3;
        float f7 = nir2.y * f2;
        float f8 = nir2.y * f3;
        float f9 = nir2.y * f3;
        float f10 = nir2.btms * f;
        float f11 = nir2.btms * f2;
        float f12 = nir2.btms * f3;
        this.bvmn[0] = 1.0f - (f7 + f9);
        this.bvmn[1] = f5 - f12;
        this.bvmn[2] = f6 + f11;
        this.bvmn[4] = f5 + f12;
        this.bvmn[5] = 1.0f - (f4 + f9);
        this.bvmn[6] = f8 - f10;
        this.bvmn[8] = f6 - f11;
        this.bvmn[9] = f8 + f10;
        this.bvmn[10] = 1.0f - (f4 + f7);
        this.bvmn[15] = 1.0f;
        this.bvmn[11] = 0.0f;
        this.bvmn[7] = 0.0f;
        this.bvmn[3] = 0.0f;
    }

    public void aab(nsk nsk2) {
        nsk nsk3 = new nsk();
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 4; ++j) {
                nsk3.bvmn[(i << 2) + j] = 0.0f;
                int n = (i << 2) + j;
                nsk3.bvmn[n] = nsk3.bvmn[n] + this.bvmn[(i << 2) + 0] * nsk2.bvmn[0 + j];
                int n2 = (i << 2) + j;
                nsk3.bvmn[n2] = nsk3.bvmn[n2] + this.bvmn[(i << 2) + 1] * nsk2.bvmn[4 + j];
                int n3 = (i << 2) + j;
                nsk3.bvmn[n3] = nsk3.bvmn[n3] + this.bvmn[(i << 2) + 2] * nsk2.bvmn[8 + j];
                int n4 = (i << 2) + j;
                nsk3.bvmn[n4] = nsk3.bvmn[n4] + this.bvmn[(i << 2) + 3] * nsk2.bvmn[12 + j];
            }
        }
        this.aaa(nsk3);
    }

    public void aac(nsk nsk2) {
        nsk nsk3 = new nsk();
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 4; ++j) {
                nsk3.bvmn[(i << 2) + j] = 0.0f;
                int n = (i << 2) + j;
                nsk3.bvmn[n] = nsk3.bvmn[n] + nsk2.bvmn[(i << 2) + 0] * this.bvmn[0 + j];
                int n2 = (i << 2) + j;
                nsk3.bvmn[n2] = nsk3.bvmn[n2] + nsk2.bvmn[(i << 2) + 1] * this.bvmn[4 + j];
                int n3 = (i << 2) + j;
                nsk3.bvmn[n3] = nsk3.bvmn[n3] + nsk2.bvmn[(i << 2) + 2] * this.bvmn[8 + j];
                int n4 = (i << 2) + j;
                nsk3.bvmn[n4] = nsk3.bvmn[n4] + nsk2.bvmn[(i << 2) + 3] * this.bvmn[12 + j];
            }
        }
        this.aaa(nsk3);
    }

    public void aaa(float f, SFVector3 sFVector3, nir nir2, SFVector3 sFVector32) {
        nsk nsk2 = new nsk();
        nsk nsk3 = new nsk();
        nsk nsk4 = new nsk();
        nsk nsk5 = new nsk();
        nsk nsk6 = new nsk();
        nsk2.abd(f, f, f);
        nsk5.acs(nir2);
        nsk6.akj(sFVector32);
        nsk3.akj(sFVector3);
        nsk4.abc(-sFVector3.x, -sFVector3.y, -sFVector3.z);
        nsk2 = nsk.aaa(nsk2, nsk4);
        nsk2 = nsk.aaa(nsk2, nsk5);
        nsk2 = nsk.aaa(nsk2, nsk3);
        nsk2 = nsk.aaa(nsk2, nsk6);
        this.aaa(nsk2);
    }

    public SFVector3 akl(SFVector3 sFVector3) {
        SFVector3 sFVector32 = new SFVector3();
        sFVector32.x = this.bvmn[0] * sFVector3.x + this.bvmn[4] * sFVector3.y + this.bvmn[8] * sFVector3.z;
        sFVector32.y = this.bvmn[1] * sFVector3.x + this.bvmn[5] * sFVector3.y + this.bvmn[9] * sFVector3.z;
        sFVector32.z = this.bvmn[2] * sFVector3.x + this.bvmn[6] * sFVector3.y + this.bvmn[10] * sFVector3.z;
        return sFVector32;
    }

    public SFVector3 akm(SFVector3 sFVector3) {
        SFVector3 sFVector32 = new SFVector3();
        sFVector32.x = this.bvmn[0] * sFVector3.x + this.bvmn[4] * sFVector3.y + this.bvmn[8] * sFVector3.z + this.bvmn[12];
        sFVector32.y = this.bvmn[1] * sFVector3.x + this.bvmn[5] * sFVector3.y + this.bvmn[9] * sFVector3.z + this.bvmn[13];
        sFVector32.z = this.bvmn[2] * sFVector3.x + this.bvmn[6] * sFVector3.y + this.bvmn[10] * sFVector3.z + this.bvmn[14];
        float f = this.bvmn[3] * sFVector3.x + this.bvmn[7] * sFVector3.y + this.bvmn[11] * sFVector3.z + this.bvmn[15];
        sFVector32.x /= f;
        sFVector32.y /= f;
        sFVector32.z /= f;
        return sFVector32;
    }

    public SFVector3 akn(SFVector3 sFVector3) {
        return this.akl(sFVector3);
    }

    public nmh aak(nmh nmh2) {
        nmh nmh3 = new nmh();
        nmh3.x = this.bvmn[0] * nmh2.x + this.bvmn[4] * nmh2.y + this.bvmn[8] * nmh2.z + this.bvmn[12] * nmh2.btms;
        nmh3.y = this.bvmn[1] * nmh2.x + this.bvmn[5] * nmh2.y + this.bvmn[9] * nmh2.z + this.bvmn[13] * nmh2.btms;
        nmh3.z = this.bvmn[2] * nmh2.x + this.bvmn[6] * nmh2.y + this.bvmn[10] * nmh2.z + this.bvmn[14] * nmh2.btms;
        nmh3.btms = this.bvmn[3] * nmh2.x + this.bvmn[7] * nmh2.y + this.bvmn[11] * nmh2.z + this.bvmn[15] * nmh2.btms;
        return nmh3;
    }

    public static nsk aaa(nsk nsk2, nsk nsk3) {
        nsk nsk4 = new nsk();
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 4; ++j) {
                nsk4.bvmn[(i << 2) + j] = 0.0f;
                int n = (i << 2) + j;
                nsk4.bvmn[n] = nsk4.bvmn[n] + nsk2.bvmn[(i << 2) + 0] * nsk3.bvmn[0 + j];
                int n2 = (i << 2) + j;
                nsk4.bvmn[n2] = nsk4.bvmn[n2] + nsk2.bvmn[(i << 2) + 1] * nsk3.bvmn[4 + j];
                int n3 = (i << 2) + j;
                nsk4.bvmn[n3] = nsk4.bvmn[n3] + nsk2.bvmn[(i << 2) + 2] * nsk3.bvmn[8 + j];
                int n4 = (i << 2) + j;
                nsk4.bvmn[n4] = nsk4.bvmn[n4] + nsk2.bvmn[(i << 2) + 3] * nsk3.bvmn[12 + j];
            }
        }
        return nsk4;
    }

    private void aaf(int n, int n2, float f) {
        this.shn();
        float f2 = (float)Math.cos(f);
        this.bvmn[(n2 << 2) + n2] = f2;
        this.bvmn[(n << 2) + n] = f2;
        this.bvmn[(n << 2) + n2] = (float)(-Math.sin(f));
        this.bvmn[(n2 << 2) + n] = -this.bvmn[(n << 2) + n2];
    }

    public SFVector3 ear(int n) {
        return new SFVector3(this.bvmn[n << 2], this.bvmn[(n << 2) + 1], this.bvmn[(n << 2) + 2]);
    }

    public SFVector3 eas(int n) {
        return new SFVector3(this.bvmn[n], this.bvmn[4 + n], this.bvmn[8 + n]);
    }

    public void aaz(SFVector3 sFVector3, nir nir2) {
        sFVector3.copyFrom(this.eas(3));
        nir2.acm(nir2.aac(this.eas(0), this.eas(1), this.eas(2)));
    }

    public static SFVector3 aaa(SFVector3 sFVector3, float[] fArray, float[] fArray2) {
        sFVector3 = new nsk(fArray).akm(sFVector3);
        sFVector3 = new nsk(fArray2).akm(sFVector3);
        float f = SFDarkfallConfig.bpjc;
        int n = (int)(((1.0f + sFVector3.x) / 2.0f * (float)SFDarkfallConfig.bpja + 0.5f) / f);
        int n2 = (int)(((1.0f - sFVector3.y) / 2.0f * (float)SFDarkfallConfig.bpjb + 0.5f) / f);
        return new SFVector3(n, n2, sFVector3.z);
    }
}

