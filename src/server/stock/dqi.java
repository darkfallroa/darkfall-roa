// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

final class dqi
implements Comparator {
    dqi() {
    }

    public int a(kor kor2, kor kor3) {
        float f2;
        float f3 = kor2.NM();
        if (f3 > (f2 = kor3.NM())) {
            return -1;
        }
        if (f3 < f2) {
            return 1;
        }
        return kor2.bq(kor3);
    }
}

