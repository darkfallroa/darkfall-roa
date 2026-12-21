// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class dcz
implements Comparator {
    dcz() {
    }

    public int aaa(dcv dcv2, dcv dcv3) {
        int n = this.adr(dcv2.tog, dcv3.tog);
        if (n == 0) {
            int n2 = this.adr(dcv2.toh, dcv3.toh);
            if (n2 == 0) {
                return this.adr(dcv2.toi, dcv3.toi);
            }
            return n2;
        }
        return n;
    }

    private int adr(int n, int n2) {
        return n < n2 ? -1 : (n == n2 ? 0 : 1);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((dcv)object, (dcv)object2);
    }
}

