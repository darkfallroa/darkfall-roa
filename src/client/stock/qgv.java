// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class qgv
implements Comparator {
    qgv(krv krv2) {
    }

    public int aaa(azm azm2, azm azm3) {
        return azm2.Name.compareTo(azm3.Name);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((azm)object, (azm)object2);
    }
}

