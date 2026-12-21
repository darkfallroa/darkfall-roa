// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;

public final class qch {
    public final String cdpn;
    public final String cdpo;
    public final String cdpp;
    public final String clms;
    public final boolean cdpq;
    public final boolean cdpr;

    public qch(String string, String string2, String string3, boolean bl, boolean bl2) {
        this(string, string2, string3, bl ? "city" : "hamlet", bl2);
    }

    public qch(String string, String string2, String string3, String string4, boolean bl) {
        this.cdpn = string;
        this.cdpo = string2;
        this.cdpp = string3;
        this.clms = qch.che(string4);
        this.cdpq = "city".equals(this.clms);
        this.cdpr = bl;
    }

    public boolean isCity() {
        return this.cdpq;
    }

    public boolean isLandTower() {
        return "landtower".equals(this.clms);
    }

    public int ury() {
        if (this.isLandTower()) {
            return 50;
        }
        return this.cdpq ? 10 : 5;
    }

    private static String che(String string) {
        if (string == null) {
            return "hamlet";
        }
        String string2 = string.trim().toLowerCase(Locale.ROOT);
        if ("city".equals(string2)) {
            return "city";
        }
        if ("landtower".equals(string2)) {
            return "landtower";
        }
        return "hamlet";
    }
}

