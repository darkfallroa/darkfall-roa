// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class rea
implements Comparator {
    rea(agc agc2) {
    }

    public int aaa(agd agd2, agd agd3) {
        if (agd2.StartTime != agd3.StartTime) {
            return agd2.StartTime > agd3.StartTime ? -1 : 1;
        }
        return agd3.cyr - agd2.cyr;
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((agd)object, (agd)object2);
    }
}

