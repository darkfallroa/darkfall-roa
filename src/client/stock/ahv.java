// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ahv {
    public final int dmd;
    public final long dme;

    private ahv() {
        this.dmd = 0;
        this.dme = 0L;
    }

    public ahv(int n, long l) {
        assert (n > 0);
        assert (l > 0L);
        this.dmd = n;
        this.dme = l;
    }

    public final String atu() {
        return ahw.afr(this.dmd);
    }

    public boolean equals(Object object) {
        if (object instanceof ahv) {
            ahv ahv2 = (ahv)object;
            if (ahv2.dmd == this.dmd && ahv2.dme == this.dme) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("['");
        stringBuilder.append(this.atu());
        stringBuilder.append("', ");
        stringBuilder.append(this.dme);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

