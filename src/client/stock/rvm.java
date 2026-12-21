// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

public final class rvm {
    static final String csdu = "display_name_";
    private static final String[] csdv = new String[]{"a", "an", "and", "at", "in", "of", "on", "the", "to"};

    private rvm() {
    }

    public static List aaa(List list, rvo rvo2) {
        ArrayList<String> arrayList = new ArrayList<String>();
        HashSet<String> hashSet = new HashSet<String>();
        for (int i = 0; list != null && i < list.size(); ++i) {
            String string;
            rvn rvn2 = (rvn)list.get(i);
            if (rvn2 == null || rvn2.csdw == null || rvm.cov(rvn2.csdw) || (string = rvm.aaa(rvn2.csdw, rvn2.csdx, rvo2)).length() <= 0 || !hashSet.add(string.toLowerCase(Locale.ROOT))) continue;
            arrayList.add(string);
        }
        return arrayList;
    }

    public static String aaa(String string, String string2, rvo rvo2) {
        String string3 = rvm.aaa(string2, rvo2);
        if (string3 == null && string != null) {
            string3 = rvm.aaa(csdu + string, rvo2);
        }
        return string3 != null ? string3 : rvm.cow(string);
    }

    public static boolean cov(String string) {
        String string2 = string.toLowerCase(Locale.ROOT);
        return string2.startsWith("r_mastery ") || string2.startsWith("r_testmob") || string2.startsWith("r_test ") || string2.startsWith("r_test_");
    }

    public static String cow(String string) {
        if (string == null) {
            return "";
        }
        String string2 = string.trim();
        if (string2.regionMatches(true, 0, "r_", 0, 2)) {
            string2 = string2.substring(2);
        }
        string2 = string2.replace('_', ' ').replaceAll("[\\s\\d]+$", "").trim();
        StringBuilder stringBuilder = new StringBuilder();
        String[] stringArray = string2.split("\\s+");
        for (int i = 0; i < stringArray.length; ++i) {
            boolean bl;
            String string3 = stringArray[i];
            if (string3.length() == 0) continue;
            boolean bl2 = bl = stringBuilder.length() == 0;
            if (!bl) {
                stringBuilder.append(' ');
            }
            if (!bl && rvm.cox(string3)) {
                stringBuilder.append(string3.toLowerCase(Locale.ROOT));
                continue;
            }
            stringBuilder.append(Character.toUpperCase(string3.charAt(0))).append(string3.substring(1));
        }
        return stringBuilder.toString();
    }

    private static boolean cox(String string) {
        for (int i = 0; i < csdv.length; ++i) {
            if (!csdv[i].equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    private static String aaa(String string, rvo rvo2) {
        if (string == null || rvo2 == null) {
            return null;
        }
        String string2 = rvo2.bur(string);
        if (string2 == null) {
            return null;
        }
        if ((string2 = string2.trim()).length() == 0 || string2.regionMatches(true, 0, "r_", 0, 2) || string2.regionMatches(true, 0, csdu, 0, csdu.length())) {
            return null;
        }
        return string2;
    }
}

