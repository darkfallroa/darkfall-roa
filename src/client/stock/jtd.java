// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jtd {
    public static final float cfmb = 900.0f;
    public static final float cfmc = 1500.0f;
    public static final int cfmd = 4096;
    private final int cfme;
    private final jul cfmf;

    public jtd(int n, jul jul2) {
        this.cfme = n;
        this.cfmf = jul2;
    }

    public static boolean asx(float f) {
        return f > 0.0f;
    }

    public static boolean mpy() {
        return false;
    }

    public static float abd(float f, float f2) {
        if (!jtd.asx(f)) {
            return 0.0f;
        }
        if (f < f2) {
            return f2;
        }
        if (f > 1500.0f) {
            return 1500.0f;
        }
        return f;
    }

    public boolean emm(int n) {
        if (this.cfme <= 0 || this.cfmf == null) {
            return false;
        }
        if (n == this.cfme) {
            return false;
        }
        return this.cfmf.adz(n, this.cfme);
    }
}

