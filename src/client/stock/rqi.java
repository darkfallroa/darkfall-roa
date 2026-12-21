// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rqi {
    public static final int cpvj = 0;
    public static final int cpvk = 1;
    public static final int cpvl = 2;
    public static final int cpvm = 3;
    private String cpvn;
    private double cpvo;
    private int ciyy;

    public void aaf(String string, double d) {
        this.cpvn = string;
        this.cpvo = d + 10.0;
        this.ciyy = 0;
    }

    public void jod() {
        this.cpvn = null;
        this.ciyy = 0;
    }

    public boolean isActive() {
        return this.cpvn != null;
    }

    public String xmk() {
        return this.cpvn;
    }

    public int xml() {
        return this.ciyy;
    }

    public int aab(double d, String string) {
        if (this.cpvn == null) {
            return 0;
        }
        if (this.cpvn.equals(string)) {
            this.cpvn = null;
            return 2;
        }
        if (d < this.cpvo) {
            return 0;
        }
        if (this.ciyy >= 3) {
            this.cpvn = null;
            return 3;
        }
        ++this.ciyy;
        this.cpvo = d + 10.0;
        return 1;
    }
}

