// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public final class jtc {
    public static final String cfls = "gm-";
    public static final String cflt = "gm-visit";
    public static final String cflu = "gm-follow:";
    public static final String cflv = "return";
    public static final String cflw = "live";
    public static final String cflx = "sat:";
    public static final int cfly = 1;

    private jtc() {
    }

    public static boolean chq(String string) {
        return string != null && string.startsWith(cfls);
    }

    public static String chr(String string) {
        if (string == null || string.trim().length() == 0) {
            return cflt;
        }
        return cflu + string.trim();
    }

    public static String chs(String string) {
        if (string == null || !string.startsWith(cflu)) {
            return null;
        }
        String string2 = string.substring(cflu.length()).trim();
        return string2.length() == 0 ? null : string2;
    }

    public static String aah(boolean bl, String string) {
        if (!bl) {
            return cflw;
        }
        return cflx + (string == null ? "" : string.trim());
    }

    public static String cht(String string) {
        if (string == null || !string.startsWith(cflx)) {
            return null;
        }
        String string2 = string.substring(cflx.length()).trim();
        return string2.length() == 0 ? null : string2;
    }

    public static int aab(String[] stringArray, String string) {
        int n;
        if (stringArray == null || string == null) {
            return -1;
        }
        String string2 = string.trim();
        if (string2.length() == 0) {
            return -1;
        }
        for (n = 0; n < stringArray.length; ++n) {
            if (stringArray[n] == null || !stringArray[n].trim().equalsIgnoreCase(string2)) continue;
            return n;
        }
        try {
            n = Integer.parseInt(string2);
            if (n >= 1 && n <= stringArray.length) {
                return n - 1;
            }
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        return -1;
    }

    public static String aah(List list, List list2) {
        StringBuilder stringBuilder = new StringBuilder();
        int n = Math.min(list.size(), list2.size());
        for (int i = 0; i < n; ++i) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(';');
            }
            stringBuilder.append(jtc.chv((String)list.get(i))).append('|').append(jtc.chv((String)list2.get(i)));
        }
        return stringBuilder.toString();
    }

    public static List chu(String string) {
        ArrayList<String[]> arrayList = new ArrayList<String[]>();
        if (string == null) {
            return arrayList;
        }
        String[] stringArray = string.split(";");
        for (int i = 0; i < stringArray.length; ++i) {
            int n = stringArray[i].indexOf(124);
            if (n <= 0) continue;
            String string2 = stringArray[i].substring(0, n).trim();
            String string3 = stringArray[i].substring(n + 1).trim();
            if (string2.length() == 0) continue;
            arrayList.add(new String[]{string2, string3.length() == 0 ? string2 : string3});
        }
        return arrayList;
    }

    private static String chv(String string) {
        if (string == null) {
            return "";
        }
        return string.replace(';', ' ').replace('|', ' ').trim();
    }
}

