// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rcr {
    private static final String cljh = "__skin_";

    private rcr() {
    }

    public static String cgs(String string) {
        if (string == null) {
            return null;
        }
        int n = string.indexOf(cljh);
        if (n <= 0) {
            return string;
        }
        String string2 = string.substring(n + cljh.length());
        String string3 = "";
        int n2 = string2.length();
        if (n2 > 2 && string2.charAt(n2 - 2) == '_' && string2.charAt(n2 - 1) >= '2' && string2.charAt(n2 - 1) <= '5') {
            string3 = string2.substring(n2 - 2);
            string2 = string2.substring(0, n2 - 2);
        }
        if (!string2.matches("[a-z][a-z_]*")) {
            return string;
        }
        return string.substring(0, n) + string3;
    }
}

