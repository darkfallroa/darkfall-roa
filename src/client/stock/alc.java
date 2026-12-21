// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class alc
implements Comparator {
    alc(alb alb2) {
    }

    public int aaa(ale ale2, ale ale3) {
        if (ale2.erb == ale3.erb) {
            return 0;
        }
        return ale2.erb > ale3.erb ? -1 : 1;
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((ale)object, (ale)object2);
    }
}

