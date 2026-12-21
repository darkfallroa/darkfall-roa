// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class lth
implements Comparable {
    private int Value;

    public static int sg(String string) {
        return Integer.parseInt(string);
    }

    public static lth sh(String string) {
        return new lth(lth.sg(string));
    }

    public lth() {
    }

    public lth(int n2) {
        this.Value = n2;
    }

    public final int intValue() {
        return this.Value;
    }

    public final boolean equals(Object object) {
        if (object instanceof lth) {
            return ((lth)object).Value == this.Value;
        }
        assert (false);
        return false;
    }

    public final int hashCode() {
        return this.Value;
    }

    public final String toString() {
        return null;
    }

    public void lV(String string) {
        this.Value = lth.sg(string);
    }

    public final int c(lth lth2) {
        return this.Value - lth2.Value;
    }

    public static final int x(int n2, int n3, int n4) {
        assert (n3 <= n4);
        if (n2 < n3) {
            return n3;
        }
        if (n2 > n4) {
            return n4;
        }
        return n2;
    }

    public void setValue(int n2) {
        this.Value = n2;
    }
}

