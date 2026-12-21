// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import spenefett.util.SFGamelogicInfo;

public class cba {
    private static final String nzt = "#";
    private static final Pattern nzu = Pattern.compile("\\#([a-zA-z]++)\\#");
    private static Matcher nzv = null;
    private static final Map nzw = SFGamelogicInfo.sej();

    public static String aaa(cbk cbk2) {
        String string = new nmc(cbk2.fjk().fjh()).fjh();
        if (cbk2.fji()) {
            string = cba.aaa(cbk2, string);
        }
        string = cba.ali(string);
        return string;
    }

    private static String aaa(cbk cbk2, String string) {
        Map map2 = cbk2.fjg();
        List list = cba.alj(string);
        for (String string2 : list) {
            nlg nlg2 = (nlg)map2.get(string2);
            String string3 = nlg2 == null ? string2 : nlg2.fjh();
            string = string.replaceAll(string2, string3);
        }
        return string.replaceAll(nzt, "");
    }

    public static String ali(String string) {
        String string2 = null;
        String string3 = null;
        Object object = "";
        int n = -1;
        int n2 = -1;
        if (string == null) {
            return string;
        }
        if (!string.contains("{$") || !string.contains("}")) {
            return string;
        }
        while (string.contains("{$")) {
            n = string.indexOf("{$");
            n2 = string.indexOf("}");
            try {
                string2 = string.substring(n, n2 + 1);
                string3 = string2.substring(2, string2.length() - 1);
                if (string3 != null) {
                    for (int i = 0; i < string3.toCharArray().length; ++i) {
                        if (!Character.isDigit(string3.toCharArray()[i])) continue;
                        object = (String)object + string3.toCharArray()[i];
                    }
                }
            }
            catch (NullPointerException nullPointerException) {
                return string;
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                return string;
            }
            if (string3 == null || string3.trim().length() == 0) continue;
            String string4 = (String)SFGamelogicInfo.sdw().get(string3.toLowerCase());
            if (string4 != null) {
                string = string.replace(string2, string4);
                continue;
            }
            string = string.replace(string2, "Unknown Area");
        }
        return string;
    }

    public static List alj(String string) {
        ArrayList arrayList = ner.rzj();
        nzv = nzu.matcher(string);
        while (nzv.find()) {
            int n = nzv.groupCount();
            for (int i = 1; i <= n; ++i) {
                arrayList.add(nzv.group(i));
            }
        }
        return arrayList;
    }
}

