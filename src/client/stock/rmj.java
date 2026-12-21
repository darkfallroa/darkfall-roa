// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public final class rmj {
    public static final double coeg = 0.5;
    private final double coeh;
    private double coei = Double.NEGATIVE_INFINITY;
    private SFGUID coej = null;

    public rmj(double d) {
        this.coeh = 1.0 / d;
    }

    public boolean amr(double d) {
        double d2 = d - this.coei;
        if (this.coej != null && d2 < 0.499999999) {
            return false;
        }
        return d2 >= this.coeh - 1.0E-9;
    }

    public void aaj(SFGUID sFGUID, double d) {
        this.coej = sFGUID;
        this.coei = d;
    }

    public boolean bwi(SFGUID sFGUID) {
        if (this.coej == null || sFGUID == null || !this.coej.equals(sFGUID)) {
            return false;
        }
        this.coej = null;
        return true;
    }

    public void reset() {
        this.coej = null;
        this.coei = Double.NEGATIVE_INFINITY;
    }
}

