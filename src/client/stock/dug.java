// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dug
implements Comparable {
    public final int zhi;
    public final int zhj;

    private dug() {
        this.zhi = -1;
        this.zhj = -1;
    }

    public dug(int n, int n2) {
        this.zhi = n;
        this.zhj = n2;
        assert (this.isValid());
    }

    public boolean isValid() {
        return this.zhi >= 0 && this.zhi < 10 && this.zhj >= 0 && this.zhj < 20;
    }

    public int aae(dug dug2) {
        if (this.zhi < dug2.zhi) {
            return -1;
        }
        if (this.zhi > dug2.zhi) {
            return 1;
        }
        if (this.zhj < dug2.zhj) {
            return -1;
        }
        if (this.zhj > dug2.zhj) {
            return 1;
        }
        return 0;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aae((dug)object);
    }
}

