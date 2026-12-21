// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rox {
    public static final float cpif = 2.0f;
    public static final String cpig = "damage";
    public static final String cpih = "death";
    public static final String cpii = "moved";
    public static final String cpij = "left-area";
    public static final String cpik = "state-change";
    private String aidc;
    private double gcg;
    private float cpil;
    private float cmoy;
    private float cpim;
    private String cpin;

    public boolean aaa(String string, double d, double d2, float f, float f2, float f3) {
        if (string == null) {
            return false;
        }
        if (this.aidc != null) {
            return this.aidc.equals(string);
        }
        this.aidc = string;
        this.gcg = d + Math.max(0.0, d2);
        this.cpil = f;
        this.cmoy = f2;
        this.cpim = f3;
        this.cpin = null;
        return true;
    }

    public boolean isActive() {
        return this.aidc != null;
    }

    public String xjr() {
        return this.aidc;
    }

    public double anc(double d) {
        return this.aidc == null ? 0.0 : Math.max(0.0, this.gcg - d);
    }

    public boolean abs(float f, float f2, float f3) {
        if (this.aidc == null) {
            return false;
        }
        float f4 = f - this.cpil;
        float f5 = f2 - this.cmoy;
        float f6 = f3 - this.cpim;
        if (f4 * f4 + f5 * f5 + f6 * f6 <= 4.0f) {
            return false;
        }
        return this.cmt(cpii);
    }

    public boolean cmt(String string) {
        if (this.aidc == null) {
            return false;
        }
        this.aidc = null;
        this.gcg = 0.0;
        this.cpin = string;
        return true;
    }

    public boolean afm(String string, String string2) {
        if (this.aidc == null || string == null || !this.aidc.equals(string)) {
            return false;
        }
        return this.cmt(string2);
    }

    public boolean and(double d) {
        if (this.aidc == null || d < this.gcg) {
            return false;
        }
        this.aidc = null;
        this.gcg = 0.0;
        return true;
    }

    public String upa() {
        return this.cpin;
    }
}

