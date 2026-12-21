// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dqq
implements Comparable {
    public final String era;
    public final int erb;
    public final int erc;
    public final boolean erd;

    public dqq(String string, int n2, int n3, boolean bl2) {
        this.era = string;
        this.erb = n2;
        this.erc = n3;
        this.erd = bl2;
    }

    public int b(dqq dqq2) {
        if (this == dqq2) {
            return 0;
        }
        int n2 = this.era.compareTo(dqq2.era);
        if (n2 != 0) {
            return n2;
        }
        n2 = this.erb - dqq2.erb;
        if (n2 != 0) {
            return n2;
        }
        n2 = this.erc - dqq2.erc;
        if (n2 != 0) {
            return n2;
        }
        if (this.erd && !dqq2.erd) {
            return 1;
        }
        if (!this.erd && dqq2.erd) {
            return -1;
        }
        return 0;
    }
}

