// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class qzq {
    public static final int cklm = 25;
    public static final float ckln = 100.0f;
    public static final int cklo = 8;

    private qzq() {
    }

    public static List aab(Set set2, int n) {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        int n2 = Math.min(n, 8);
        for (int i = 2; i <= n2; ++i) {
            if (set2.contains(i)) continue;
            arrayList.add(i);
        }
        return arrayList;
    }

    public static int abl(Set set2) {
        if (set2 == null) {
            return 1;
        }
        int n = 1;
        while (set2.contains(n + 1)) {
            ++n;
        }
        return n;
    }

    public static int beo(float f) {
        if (f <= 25.0f) {
            return 1;
        }
        return (int)Math.ceil(f / 25.0f);
    }

    public static float eql(int n) {
        float f = n * 25;
        return f > 100.0f ? 100.0f : f;
    }

    public static float eqm(int n) {
        float f = (float)(n * 25) - 100.0f;
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f > 100.0f) {
            return 100.0f;
        }
        return f;
    }

    public static float aaj(boolean bl, int n) {
        return bl ? qzq.eqm(n) : qzq.eql(n);
    }
}

