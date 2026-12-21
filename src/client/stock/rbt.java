// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class rbt {
    public static final float ckzb = 12.0f;
    public static final float ckzc = 0.6f;
    public static final float ckzd = 0.4f;
    public static final float ckze = 0.12f;
    public static final float ckzf = 30.0f;
    public static final float ckzg = 0.1f;
    public static final float ckzh = 4.0f;
    public static final float ckzi = 0.25f;
    public static final float ckzj = 0.1f;
    public static final float ckzk = 5.0f;
    public float Speed;
    public float ckzl;
    public float ckzm;
    public float ckzn;
    public float ckzo;
    public float ckzp;
    public float ckzq;
    public float ckzr;

    public rbt() {
        this.reset();
    }

    public void reset() {
        this.Speed = 12.0f;
        this.ckzl = 0.6f;
        this.ckzm = 0.4f;
        this.ckzn = 0.12f;
        this.ckzo = 30.0f;
        this.ckzp = 0.1f;
        this.ckzq = 4.0f;
        this.ckzr = 0.25f;
    }

    public void setSpeed(float f) {
        if (Float.isNaN(f) || f < 0.1f) {
            f = 0.1f;
        }
        if (f > lob.bead) {
            f = lob.bead;
        }
        this.Speed = f;
    }

    public void erw(int n) {
        if (n > 0) {
            this.setSpeed(this.Speed * (1.0f + this.ckzp));
        } else if (n < 0) {
            this.setSpeed(this.Speed * (1.0f - this.ckzp));
        }
    }

    public static float bey(float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            return 0.0f;
        }
        if (f > 5.0f) {
            return 5.0f;
        }
        return f;
    }
}

