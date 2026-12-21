// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hm {
    long mm;
    int ia;
    final /* synthetic */ awe mn;

    public hm(awe awe2, long l2, int n2) {
        this.mn = awe2;
        this.mm = l2;
        this.ia = n2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (!(object instanceof hm)) {
            return false;
        }
        hm hm2 = (hm)object;
        if (this.mm != hm2.mm) {
            return false;
        }
        return this.ia == hm2.ia;
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        n3 = 31 * n3 + (int)(this.mm ^ this.mm >>> 32);
        n3 = 31 * n3 + this.ia;
        return n3;
    }
}

