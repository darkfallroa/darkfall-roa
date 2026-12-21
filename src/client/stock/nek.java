// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nek {
    public static final Boolean bopr = new Boolean(true);
    public static final Boolean bops = new Boolean(false);
    private boolean cxf;

    public static boolean bqj(String string) {
        if (string.equalsIgnoreCase("true")) {
            return true;
        }
        if (string.equalsIgnoreCase("false")) {
            return false;
        }
        throw new NumberFormatException();
    }

    public static nek bqk(String string) {
        return new nek(nek.bqj(string));
    }

    public nek() {
    }

    public nek(nek nek2) {
        this(nek2.cxf);
    }

    public nek(boolean bl) {
        this.cxf = bl;
    }

    public boolean rzh() {
        return this.cxf;
    }

    public String rzi() {
        return String.valueOf(this.cxf);
    }

    public boolean equals(Object object) {
        if (object instanceof nek) {
            return ((nek)object).cxf == this.cxf;
        }
        return false;
    }

    public int hashCode() {
        return this.cxf ? 1231 : 1237;
    }

    public String toString() {
        return null;
    }

    public void bql(String string) {
        this.cxf = nek.bqj(string);
    }

    public static Boolean boz(boolean bl) {
        return bl ? bopr : bops;
    }
}

