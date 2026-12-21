// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Random;

public class rkg {
    private float Probability = 1.0f;
    private List ocb = ner.rzj();
    private static Random RandomGenerator = new Random();

    public nhz fbu() {
        if (this.ocb.isEmpty()) {
            return null;
        }
        if (RandomGenerator.nextFloat() >= this.Probability) {
            return null;
        }
        int n = 0;
        for (Object object : this.ocb) {
            n += ((bvs)object).jqq();
        }
        if (n <= 0) {
            return null;
        }
        int n2 = RandomGenerator.nextInt(n);
        for (bvs bvs2 : this.ocb) {
            if ((n2 -= bvs2.jqq()) >= 0) continue;
            return bvs2.fbu();
        }
        return null;
    }

    public void aaa(bvs bvs2) {
        this.ocb.add(bvs2);
    }

    public final List fcm() {
        return this.ocb;
    }

    public final float wuz() {
        return this.Probability;
    }

    public final void bfj(float f) {
        this.Probability = f;
    }
}

