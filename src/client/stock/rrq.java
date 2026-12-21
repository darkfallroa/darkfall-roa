// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rrq
implements Comparable {
    public static final int cqip = 1;
    public static final int cqiq = 2;
    private static final String cqir = "R:";
    private static final String cqis = "C:";
    private final int cqit;
    private final int cqiu;
    private final String cqiv;
    private final String cqiw;
    private final String cqix;

    private rrq(int n, int n2, String string, String string2) {
        this.cqit = n;
        this.cqiu = n2;
        this.cqiv = string;
        this.cqiw = string2 == null ? "" : string2;
        this.cqix = n == 1 ? cqir + n2 : cqis + string;
    }

    public static rrq adf(int n, String string) {
        if (n < 0) {
            throw new IllegalArgumentException("race alliance ordinal must be >= 0: " + n);
        }
        return new rrq(1, n, null, string);
    }

    public static rrq afs(String string, String string2) {
        if (!rrq.cnr(string)) {
            throw new IllegalArgumentException("invalid clan key: " + string);
        }
        return new rrq(2, -1, string, string2);
    }

    public static rrq aft(String string, String string2) {
        if (string == null) {
            return null;
        }
        if (string.startsWith(cqir)) {
            int n;
            String string3 = string.substring(cqir.length());
            try {
                n = Integer.parseInt(string3);
            }
            catch (NumberFormatException numberFormatException) {
                return null;
            }
            if (n < 0 || !string3.equals(Integer.toString(n))) {
                return null;
            }
            return new rrq(1, n, null, string2);
        }
        if (string.startsWith(cqis)) {
            String string4 = string.substring(cqis.length());
            if (!rrq.cnr(string4)) {
                return null;
            }
            return new rrq(2, -1, string4, string2);
        }
        return null;
    }

    private static boolean cnr(String string) {
        return string != null && !string.isEmpty() && string.indexOf(124) < 0 && string.indexOf(61) < 0;
    }

    public int xkf() {
        return this.cqit;
    }

    public int xqe() {
        return this.cqiu;
    }

    public String xqf() {
        return this.cqiv;
    }

    public String getDisplayName() {
        return this.cqiw;
    }

    public boolean isClan() {
        return this.cqit == 2;
    }

    public String xqg() {
        return this.cqix;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof rrq)) {
            return false;
        }
        return this.cqix.equals(((rrq)object).cqix);
    }

    public int hashCode() {
        return this.cqix.hashCode();
    }

    public int aam(rrq rrq2) {
        return this.cqix.compareTo(rrq2.cqix);
    }

    public String toString() {
        return this.cqix + " '" + this.cqiw + "'";
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aam((rrq)object);
    }
}

