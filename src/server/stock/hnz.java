// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hnz {
    public static final Boolean TRUE = new Boolean(true);
    public static final Boolean FALSE = new Boolean(false);
    private boolean dYy;

    public static boolean mb(String string) {
        if (string.equalsIgnoreCase("true")) {
            return true;
        }
        if (string.equalsIgnoreCase("false")) {
            return false;
        }
        throw new NumberFormatException();
    }

    public static hnz mc(String string) {
        return new hnz(hnz.mb(string));
    }

    public hnz() {
    }

    public hnz(hnz hnz2) {
        this(hnz2.dYy);
    }

    public hnz(boolean bl2) {
        this.dYy = bl2;
    }

    public boolean booleanValue() {
        return this.dYy;
    }

    public String stringValue() {
        return String.valueOf(this.dYy);
    }

    public boolean equals(Object object) {
        if (object instanceof hnz) {
            return ((hnz)object).dYy == this.dYy;
        }
        return false;
    }

    public int hashCode() {
        return this.dYy ? 1231 : 1237;
    }

    public String toString() {
        return null;
    }

    public void lV(String string) {
        this.dYy = hnz.mb(string);
    }

    public static Boolean valueOf(boolean bl2) {
        return bl2 ? TRUE : FALSE;
    }
}

