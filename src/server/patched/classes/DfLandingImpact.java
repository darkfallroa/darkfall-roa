// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class DfLandingImpact {
    public static int band(float f, float f2) {
        if (!Float.isFinite(f) || !Float.isFinite(f2)) {
            return 0;
        }
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile")) && f < 1.0f) {
            return 0;
        }
        float f3 = Math.abs(f2);
        return f3 < 3.0f ? 0 : (f3 < 8.0f ? 1 : (f3 < 13.0f ? 2 : (f3 < 20.0f ? 3 : 4)));
    }

    private DfLandingImpact() {
    }
}

