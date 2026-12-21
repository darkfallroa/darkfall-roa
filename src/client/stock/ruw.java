// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class ruw {
    public static final int crux = 0;
    public static final int cruy = 1;
    public static final int cruz = 2;
    public static final int crva = 3;
    public static final int crvb = 0;
    public static final int crvc = 1;
    public static final int crvd = 2;
    public static final int crve = 3;
    public static final int crvf = 4;
    public static final int crvg = 0;
    public static final int crvh = 1;
    public static final int crvi = 2;
    public static final int crvj = 110;
    public static final String crvk = "gui/icons/quest_icon_task.dds";
    public static final String crvl = "gui/icons/quest_icon_quests.dds";

    private ruw() {
    }

    public static String aqf(int n, int n2) {
        return n + ":" + n2;
    }

    public static int aaa(int n, int n2, int n3, int n4, boolean bl, int n5, boolean bl2) {
        if (n != 1 && n != 2 && n != 3) {
            return 0;
        }
        if (n == 1 && n2 > 0 && n2 == n5) {
            return bl2 ? 4 : 3;
        }
        if (bl && n == n3 && n2 == n4) {
            return 2;
        }
        return 1;
    }

    public static boolean aci(int n, int n2, int n3) {
        if (n != 1 && n != 2 && n != 3) {
            return false;
        }
        return n != 1 || n2 <= 0 || n2 != n3;
    }

    public static String adg(String string, int n) {
        int n2;
        if (string == null) {
            return "";
        }
        String string2 = string.trim();
        if (string2.length() <= n) {
            return string2;
        }
        int n3 = -1;
        for (n2 = 0; n2 < n; ++n2) {
            char c = string2.charAt(n2);
            if (c != '.' && c != '!' && c != '?' || n2 + 1 < string2.length() && string2.charAt(n2 + 1) != ' ') continue;
            n3 = n2 + 1;
        }
        if (n3 > 0) {
            return string2.substring(0, n3);
        }
        n2 = string2.lastIndexOf(32, n);
        return (n2 > 0 ? string2.substring(0, n2) : string2.substring(0, n)) + "...";
    }

    public static String aan(int n, int n2, boolean bl) {
        if (bl) {
            return n + "%";
        }
        return n2 > 0 ? ruw.flv(n) + "/" + ruw.flv(n2) : "";
    }

    public static String flv(int n) {
        String string = String.valueOf(Math.abs((long)n));
        StringBuilder stringBuilder = new StringBuilder(n < 0 ? "-" : "");
        for (int i = 0; i < string.length(); ++i) {
            if (i > 0 && (string.length() - i) % 3 == 0) {
                stringBuilder.append(',');
            }
            stringBuilder.append(string.charAt(i));
        }
        return stringBuilder.toString();
    }

    public static String aqg(int n, int n2) {
        return n2 > n && n >= 0 ? n2 - n + " left" : "";
    }

    public static int aag(int[] nArray, int[] nArray2) {
        int n = ruw.aai(nArray, nArray2);
        int n2 = 0;
        for (int i = 0; i < n; ++i) {
            n2 += Math.max(0, Math.min(nArray[i], nArray2[i]));
        }
        return n2;
    }

    public static int aah(int[] nArray, int[] nArray2) {
        int n = ruw.aai(nArray, nArray2);
        int n2 = 0;
        for (int i = 0; i < n; ++i) {
            n2 += Math.max(0, nArray2[i]);
        }
        return n2;
    }

    public static int aaa(int[] nArray, int[] nArray2, boolean[] blArray) {
        int n = Math.min(ruw.aai(nArray, nArray2), blArray == null ? 0 : blArray.length);
        for (int i = 0; i < n; ++i) {
            if (!blArray[i] || nArray[i] >= nArray2[i]) continue;
            return i;
        }
        return -1;
    }

    private static int aai(int[] nArray, int[] nArray2) {
        return nArray == null || nArray2 == null ? 0 : Math.min(nArray.length, nArray2.length);
    }
}

