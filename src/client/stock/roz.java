// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class roz {
    private roz() {
    }

    public static boolean aad(String string, String string2, int n) {
        if (string == null) {
            return false;
        }
        if (string.startsWith("C:")) {
            return string2 != null && !string2.isEmpty() && string.substring(2).equals(string2);
        }
        if (string.startsWith("R:")) {
            try {
                int n2 = Integer.parseInt(string.substring(2));
                return n2 > 0 && n2 == n;
            }
            catch (NumberFormatException numberFormatException) {
                return false;
            }
        }
        return false;
    }
}

