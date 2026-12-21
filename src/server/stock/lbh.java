// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class lbh {
    public static final int kUb = 1;
    private static lbh kUc = new lbh();
    private Random kUd = new Random();

    private lbh() {
    }

    public static lbh ckg() {
        return kUc;
    }

    public boolean bw(float f2) {
        float f3 = this.IL(1);
        return f3 <= f2;
    }

    public float nextFloat() {
        return this.IL(1);
    }

    public float IL(int n2) {
        float f2 = 0.0f;
        switch (n2) {
            case 1: {
                f2 = this.kUd.nextFloat();
                break;
            }
            default: {
                dkh.c(5, "SFRandom", "nextFloat() Invalid RandomType provided: " + n2);
                assert (false);
                break;
            }
        }
        return f2;
    }
}

