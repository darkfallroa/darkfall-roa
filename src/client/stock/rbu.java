// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class rbu {
    public static final float ckzs = 0.1f;
    public static final float ckzt = (float)Math.toRadians(89.0);
    private static final float ckzu = 0.001f;
    private final rbt ckzv;
    private final SFVector3 ckzw = new SFVector3();
    private float ckzx = 0.0f;
    private float ckzy = 0.0f;
    private float ckzz = 0.0f;
    private float claa = 0.0f;
    private float clab = 0.0f;
    private int clac = 0;

    public rbu(rbt rbt2) {
        this.ckzv = rbt2;
    }

    public void abn(float f, float f2, float f3) {
        this.claa = rbu.bez(f);
        this.ckzz = f2;
        this.clab = f3;
        this.ckzy = this.claa;
        this.ckzx = this.ckzz;
    }

    public void acg(float f, float f2) {
        this.ckzy = rbu.bez(this.ckzy + f);
        this.ckzx += f2;
    }

    public void erv(int n) {
        this.clac = n < 0 ? -1 : (n > 0 ? 1 : 0);
    }

    public void wdo() {
        this.clab = 0.0f;
    }

    public void wdy() {
        this.ckzw.set(0.0f, 0.0f, 0.0f);
        this.clac = 0;
    }

    public SFVector3 aaa(boolean[] blArray, boolean bl, boolean bl2, float f) {
        float f2;
        float f3;
        if (Float.isNaN(f) || f < 0.0f) {
            f = 0.0f;
        }
        if (f > 0.1f) {
            f = 0.1f;
        }
        SFVector3 sFVector3 = new SFVector3();
        if (blArray != null && blArray.length >= 6) {
            if (blArray[0]) {
                sFVector3.z += 1.0f;
            }
            if (blArray[1]) {
                sFVector3.z -= 1.0f;
            }
            if (blArray[3]) {
                sFVector3.x += 1.0f;
            }
            if (blArray[2]) {
                sFVector3.x -= 1.0f;
            }
            if (blArray[4]) {
                sFVector3.y += 1.0f;
            }
            if (blArray[5]) {
                sFVector3.y -= 1.0f;
            }
        }
        if ((f3 = sFVector3.length()) > 0.0f) {
            f2 = this.ckzv.Speed;
            if (bl) {
                f2 *= this.ckzv.ckzq;
            } else if (bl2) {
                f2 *= this.ckzv.ckzr;
            }
            sFVector3.scale(f2 / f3);
        }
        f2 = this.ckzw.length();
        float f4 = f3 > 0.0f && sFVector3.length() > f2 ? this.ckzv.ckzl : this.ckzv.ckzm;
        float f5 = rbu.ach(f, f4);
        this.ckzw.x += (sFVector3.x - this.ckzw.x) * f5;
        this.ckzw.y += (sFVector3.y - this.ckzw.y) * f5;
        this.ckzw.z += (sFVector3.z - this.ckzw.z) * f5;
        if (f3 == 0.0f && this.ckzw.length() < this.wec()) {
            this.ckzw.set(0.0f, 0.0f, 0.0f);
        }
        float f6 = rbu.ach(f, this.ckzv.ckzn);
        this.ckzz += (this.ckzx - this.ckzz) * f6;
        this.claa += (this.ckzy - this.claa) * f6;
        this.clab += (float)this.clac * (float)Math.toRadians(this.ckzv.ckzo) * f;
        return new SFVector3(this.ckzw.x * f, this.ckzw.y * f, this.ckzw.z * f);
    }

    public float wdz() {
        return this.claa;
    }

    public float wea() {
        return this.ckzz;
    }

    public float web() {
        return this.clab;
    }

    public boolean dca() {
        return this.ckzw.length() >= this.wec();
    }

    public static float ach(float f, float f2) {
        if (f2 <= 0.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        return 1.0f - (float)Math.exp(-f / f2);
    }

    private float wec() {
        return Math.max(0.001f, 0.01f * this.ckzv.Speed);
    }

    private static float bez(float f) {
        if (f > ckzt) {
            return ckzt;
        }
        if (f < -ckzt) {
            return -ckzt;
        }
        return f;
    }
}

