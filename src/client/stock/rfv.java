// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import java.util.Map;

public final class rfv {
    private rfv() {
    }

    private static int aal(Map map2, String string) {
        Integer n = map2 == null ? null : (Integer)map2.get(string);
        return n == null ? 0 : n;
    }

    public static String aaa(Map map2, Map map3, Map map4, int[] nArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (String string : rfk.cmll) {
            String string2;
            int n;
            int n2 = rfv.aal(map4, string);
            int n3 = rfo.aak(n2, nArray);
            int n4 = n = n3 >= 2 ? -1 : nArray[n3];
            String string3 = n3 == 2 ? String.valueOf((float)Math.round(rfk.aab(string, map2, map3) * 10.0f) / 10.0f) : (string2 = n3 == 1 ? rfk.aac(string, map2, map3) : "");
            if (stringBuilder.length() > 0) {
                stringBuilder.append(';');
            }
            stringBuilder.append(string).append(':').append(n2).append(':').append(n).append(':').append(n3).append(':').append(string2);
        }
        return stringBuilder.toString();
    }

    public static Map cjc(String string) {
        LinkedHashMap<String, rfw> linkedHashMap = new LinkedHashMap<String, rfw>();
        if (string == null || string.isEmpty()) {
            return linkedHashMap;
        }
        for (String string2 : string.split(";")) {
            String[] stringArray = string2.split(":", -1);
            if (stringArray.length != 5 || stringArray[0].isEmpty()) continue;
            try {
                linkedHashMap.put(stringArray[0], new rfw(stringArray[0], Integer.parseInt(stringArray[1]), Integer.parseInt(stringArray[2]), Integer.parseInt(stringArray[3]), stringArray[4]));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        return linkedHashMap;
    }
}

