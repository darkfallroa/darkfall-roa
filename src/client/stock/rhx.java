// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class rhx {
    public static final String cmxp = "|";

    private rhx() {
    }

    public static String aaa(String string, List list) {
        StringBuilder stringBuilder = new StringBuilder(string != null ? string : "");
        if (list != null) {
            for (String string2 : list) {
                stringBuilder.append(cmxp).append(string2);
            }
        }
        return stringBuilder.toString();
    }

    public static String cjs(String string) {
        if (string == null) {
            return "";
        }
        int n = string.indexOf(cmxp);
        return n < 0 ? string : string.substring(0, n);
    }

    public static List cjt(String string) {
        if (string == null) {
            return Collections.emptyList();
        }
        int n = string.indexOf(cmxp);
        if (n < 0) {
            return Collections.emptyList();
        }
        return new ArrayList<String>(Arrays.asList(string.substring(n + 1).split("\\|")));
    }
}

