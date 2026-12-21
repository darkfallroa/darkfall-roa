// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class ngj
implements Comparable {
    private int Value;

    public static int brd(String string) {
        return Integer.parseInt(string);
    }

    public static ngj bre(String string) {
        return new ngj(ngj.brd(string));
    }

    public ngj() {
    }

    public ngj(int n) {
        this.Value = n;
    }

    public final int sfm() {
        return this.Value;
    }

    public final boolean equals(Object object) {
        if (object instanceof ngj) {
            return ((ngj)object).Value == this.Value;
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

    public void bql(String string) {
        this.Value = ngj.brd(string);
    }

    public final int aac(ngj ngj2) {
        return this.Value - ngj2.Value;
    }

    public static final int abi(int n, int n2, int n3) {
        assert (n2 <= n3);
        if (n < n2) {
            return n2;
        }
        if (n > n3) {
            return n3;
        }
        return n;
    }

    public void setValue(int n) {
        this.Value = n;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aac((ngj)object);
    }
}

