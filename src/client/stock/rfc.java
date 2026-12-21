// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rfc {
    public static final double cmio = 10.0;
    public static final double cmip = 30.0;
    private double cmiq = 0.0;

    public boolean aaa(boolean bl, boolean bl2, float f, double d) {
        if (!bl || !bl2 || !(f > 0.0f) || d < this.cmiq) {
            return false;
        }
        this.cmiq = d + 10.0;
        return true;
    }

    public boolean aaa(boolean bl, boolean bl2, double d) {
        if (bl || !bl2 || d < this.cmiq) {
            return false;
        }
        this.cmiq = d + 30.0;
        return true;
    }
}

