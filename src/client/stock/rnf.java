// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public final class rnf {
    private static final float comz = 0.001f;

    private rnf() {
    }

    public static boolean aab(String string, SFColorRGBA sFColorRGBA, boolean bl) {
        float f;
        int n;
        if (string == null || sFColorRGBA == null || string.length() == 0) {
            return false;
        }
        String[] stringArray = string.split(";");
        int n2 = n = bl ? 2 : 0;
        if (stringArray.length <= n + 1) {
            return false;
        }
        try {
            f = Float.parseFloat(stringArray[n + 1]);
        }
        catch (Exception exception) {
            return false;
        }
        if (f < 0.999f) {
            return false;
        }
        SFColorRGBA sFColorRGBA2 = SFColorRGBA.parseColorRGBA_NoException(stringArray[n]);
        if (sFColorRGBA2 == null) {
            return false;
        }
        return rnf.act(sFColorRGBA2.r, sFColorRGBA.r) && rnf.act(sFColorRGBA2.g, sFColorRGBA.g) && rnf.act(sFColorRGBA2.b, sFColorRGBA.b) && rnf.act(sFColorRGBA2.a, sFColorRGBA.a);
    }

    private static boolean act(float f, float f2) {
        return Math.abs(f - f2) <= 0.001f;
    }
}

