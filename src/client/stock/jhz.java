// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class jhz
implements Comparator {
    final /* synthetic */ int cvgw;
    final /* synthetic */ float cvgx;

    jhz(jhv jhv2, int n, float f) {
        this.cvgw = n;
        this.cvgx = f;
    }

    public int aaa(azu azu2, azu azu3) {
        float f;
        float f2 = Math.abs(jhv.aaa(azu2, this.cvgw) - this.cvgx);
        if (f2 < (f = Math.abs(jhv.aaa(azu3, this.cvgw) - this.cvgx))) {
            return -1;
        }
        if (f2 > f) {
            return 1;
        }
        return jhv.abj(azu2.hil, azu3.hil);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((azu)object, (azu)object2);
    }
}

