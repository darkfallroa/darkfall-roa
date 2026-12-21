// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class niu {
    public static final int btnz = 1;
    private static niu btoa = new niu();
    private Random btob = new Random();

    private niu() {
    }

    public static niu six() {
        return btoa;
    }

    public boolean agu(float f) {
        float f2 = this.dxw(1);
        return f2 <= f;
    }

    public float siy() {
        return this.dxw(1);
    }

    public float dxw(int n) {
        float f = 0.0f;
        switch (n) {
            case 1: {
                f = this.btob.nextFloat();
                break;
            }
            default: {
                nhv.aav(5, "SFRandom", "nextFloat() Invalid RandomType provided: " + n);
                assert (false);
                break;
            }
        }
        return f;
    }

    public float abx(float f, float f2) {
        return f + this.btob.nextFloat() * (f2 - f);
    }

    public int ajx(int n, int n2) {
        int n3 = n + this.btob.nextInt(n2 - n + 1);
        return n3;
    }
}

