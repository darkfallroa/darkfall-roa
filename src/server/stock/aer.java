// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class aer {
    public final int Type;
    public final long anv;

    private aer() {
        this.Type = 0;
        this.anv = 0L;
    }

    public aer(int n2, long l2) {
        assert (n2 > 0);
        assert (l2 > 0L);
        this.Type = n2;
        this.anv = l2;
    }

    public final String getName() {
        return awq.gk(this.Type);
    }

    public boolean equals(Object object) {
        if (object instanceof aer) {
            aer aer2 = (aer)object;
            if (aer2.Type == this.Type && aer2.anv == this.anv) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("['");
        stringBuilder.append(this.getName());
        stringBuilder.append("', ");
        stringBuilder.append(this.anv);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

