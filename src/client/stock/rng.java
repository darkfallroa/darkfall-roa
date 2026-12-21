// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public class rng
extends ArrayList {
    private static final long conb = 1L;
    private static final float conc = 0.001f;
    public int cond = 0;

    public static rng aaa(float f, List list, int n) {
        if (!(f > 0.0f) || !(f <= 1.0f)) {
            return null;
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        float f2 = 0.0f;
        for (Object object : list) {
            if (object == null) {
                return null;
            }
            if (!(((dea)object).Probability >= 0.0f)) {
                return null;
            }
            f2 += ((dea)object).Probability;
        }
        if (!(f2 > 0.0f) || !(f2 <= 1.001f)) {
            return null;
        }
        rng rng2 = new rng();
        rng2.cond = n;
        for (dea dea2 : list) {
            dea dea3 = rng.aac(dea2);
            dea3.Probability = f * dea2.Probability;
            rng2.add(dea3);
        }
        return rng2;
    }

    private static dea aac(dea dea2) {
        dea dea3 = new dea();
        dea3.ResourceType = dea2.ResourceType;
        dea3.gjm = dea2.gjm;
        dea3.ngp = dea2.ngp;
        dea3.ngo = dea2.ngo;
        dea3.Probability = dea2.Probability;
        dea3.caq = dea2.caq;
        dea3.uap = dea2.uap;
        dea3.uaq = dea2.uaq;
        dea3.uar = dea2.uar;
        dea3.bqh(dea2.ifw());
        dea3.tvw = dea2.tvw;
        return dea3;
    }
}

