// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rrg {
    public static final int cqhd = 0;
    public static final int cqhe = 1;
    public static final int cqhf = 2;
    public static final String cqhg = "runeconquest";
    public static final String cqhh = "abort";
    public static final String cqhi = "Usage: gm_runeconquest <glyph name or tile>  |  gm_runeconquest abort <glyph name or tile>";
    private static final rrg cqhj = new rrg(0, "");
    private final int cqhk;
    private final String cqhl;

    private rrg(int n, String string) {
        this.cqhk = n;
        this.cqhl = string;
    }

    public static rrg cno(String string) {
        String string2;
        String string3 = rrg.cnp(string);
        if (string3.isEmpty()) {
            return cqhj;
        }
        int n = string3.indexOf(32);
        String string4 = string2 = n < 0 ? string3 : string3.substring(0, n);
        if (string2.equalsIgnoreCase(cqhh)) {
            String string5 = n < 0 ? "" : rrg.cnq(string3.substring(n + 1));
            return string5.isEmpty() ? cqhj : new rrg(2, string5);
        }
        String string6 = rrg.cnq(string3);
        return string6.isEmpty() ? cqhj : new rrg(1, string6);
    }

    public static int fjz(int n) {
        return n == 1 || n == 2 ? n : 0;
    }

    public static String fka(int n) {
        switch (n) {
            case 1: {
                return "probe";
            }
            case 2: {
                return cqhh;
            }
        }
        return "invalid";
    }

    public int xpr() {
        return this.cqhk;
    }

    public String kvb() {
        return this.cqhl;
    }

    public boolean isValid() {
        return this.cqhk != 0;
    }

    public String xps() {
        if (this.cqhk == 2) {
            return "abort " + rrg.abn(this.cqhl, false);
        }
        return this.cqhk == 1 ? rrg.abn(this.cqhl, true) : "";
    }

    private static String abn(String string, boolean bl) {
        String string2;
        boolean bl2 = string.startsWith("\"") || string.startsWith("'");
        int n = string.indexOf(32);
        String string3 = string2 = n < 0 ? string : string.substring(0, n);
        if (bl2 || bl && string2.equalsIgnoreCase(cqhh)) {
            return "\"" + string + "\"";
        }
        return string;
    }

    public String toString() {
        return rrg.fka(this.cqhk) + (String)(this.isValid() ? " '" + this.cqhl + "'" : "");
    }

    private static String cnp(String string) {
        if (string == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder(string.length());
        boolean bl = false;
        for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            if (Character.isWhitespace(c) || Character.isISOControl(c)) {
                bl = stringBuilder.length() > 0;
                continue;
            }
            if (bl) {
                stringBuilder.append(' ');
            }
            bl = false;
            stringBuilder.append(c);
        }
        return stringBuilder.toString();
    }

    private static String cnq(String string) {
        String string2 = string.trim();
        if (string2.length() >= 2) {
            char c = string2.charAt(0);
            char c2 = string2.charAt(string2.length() - 1);
            if ((c == '\"' || c == '\'') && c2 == c) {
                string2 = string2.substring(1, string2.length() - 1).trim();
            }
        }
        return string2;
    }
}

