// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class rfk {
    public static final String cmkp = "SLASHING";
    public static final String cmkq = "PIERCING";
    public static final String cmkr = "BLUDGEONING";
    public static final String cmks = "ARROW";
    public static final String cmkt = "IMPACT";
    public static final String cmku = "FIRE";
    public static final String cmkv = "LIGHTNING";
    public static final String cmkw = "COLD";
    public static final String cmkx = "ACID";
    public static final String cmky = "HOLY";
    public static final String cmkz = "UNHOLY";
    public static final String cmla = "ARCANE";
    public static final String cmlb = "POISON";
    public static final String cmlc = "BLEEDING";
    public static final String cmld = "MALEDICTION";
    public static final String cmle = "MENTAL";
    private static final String[][] cmlf = new String[][]{{"SLASHING", "Slashing Protection"}, {"PIERCING", "Piercing Protection"}, {"BLUDGEONING", "Bludgeoning Protection"}, {"ARROW", "Arrow Protection"}, {"IMPACT", "Impact Protection"}, {"FIRE", "Fire Protection"}, {"LIGHTNING", "Lightning Protection"}, {"COLD", "Cold Protection"}, {"ACID", "Acid Protection"}, {"HOLY", "Holy Protection"}, {"UNHOLY", "Unholy Protection"}, {"ARCANE", "Arcane Protection"}, {"POISON", "Poison Protection"}, {"BLEEDING", null}};
    private static final String cmlg = "Infliction Protection";
    private static final String cmlh = "Negative Effect Protection";
    public static final String[] cmli = new String[]{"Slashing Protection", "Piercing Protection", "Bludgeoning Protection", "Arrow Protection", "Impact Protection", "Fire Protection", "Lightning Protection", "Cold Protection", "Acid Protection", "Holy Protection", "Unholy Protection", "Arcane Protection", "Poison Protection", "Infliction Protection", "Negative Effect Protection", "Malediction Protection", "Mental Protection"};
    private static final String cmlj = "Malediction";
    private static final String cmlk = "Mental Status Attack";
    public static final List cmll;

    private rfk() {
    }

    private static float aak(Map map2, String string) {
        Float f = string == null ? null : (Float)map2.get(string);
        return f == null ? 0.0f : f.floatValue();
    }

    public static Map aca(Map map2) {
        LinkedHashMap<String, Float> linkedHashMap = new LinkedHashMap<String, Float>();
        float f = rfk.aak(map2, cmlh);
        for (String[] stringArray : cmlf) {
            float f2 = rfk.aak(map2, stringArray[1]) + f;
            if (stringArray[0].equals(cmlb) || stringArray[0].equals(cmlc)) {
                f2 += rfk.aak(map2, cmlg);
            }
            linkedHashMap.put(stringArray[0], Float.valueOf(f2));
        }
        return linkedHashMap;
    }

    public static Map acb(Map map2) {
        LinkedHashMap<String, Float> linkedHashMap = new LinkedHashMap<String, Float>();
        float f = rfk.aak(map2, cmlh);
        linkedHashMap.put(cmld, Float.valueOf(rfk.aak(map2, "Malediction Protection") + f));
        linkedHashMap.put(cmle, Float.valueOf(rfk.aak(map2, "Mental Protection") + f));
        return linkedHashMap;
    }

    private static List aaa(Map map2, boolean bl) {
        ArrayList arrayList = new ArrayList(map2.keySet());
        ArrayList arrayList2 = new ArrayList(map2.keySet());
        Collections.sort(arrayList, new rfl(map2, bl, arrayList2));
        return arrayList;
    }

    public static List aac(Map map2, int n) {
        List list = rfk.aaa(map2, true);
        return new ArrayList(list.subList(0, Math.min(n, list.size())));
    }

    public static List aad(Map map2, int n) {
        List list = rfk.aaa(map2, false);
        return new ArrayList(list.subList(0, Math.min(n, list.size())));
    }

    public static List acc(Map map2) {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string : rfk.aaa(map2, true)) {
            if (!(((Float)map2.get(string)).floatValue() < 0.0f)) continue;
            arrayList.add(string);
        }
        return arrayList;
    }

    public static String ciu(String string) {
        if (string == null || !string.endsWith(" Damage")) {
            return null;
        }
        String string2 = string.substring(0, string.length() - " Damage".length()).trim().toUpperCase(Locale.ROOT);
        for (String[] stringArray : cmlf) {
            if (!stringArray[0].equals(string2)) continue;
            return stringArray[0];
        }
        return null;
    }

    public static String aik(List list) {
        if (list == null) {
            return null;
        }
        for (String string : list) {
            String string2 = rfk.ciu(string);
            if (string2 != null) {
                return string2;
            }
            if (cmlj.equals(string)) {
                return cmld;
            }
            if (!cmlk.equals(string)) continue;
            return cmle;
        }
        return null;
    }

    public static float aab(String string, Map map2, Map map3) {
        Float f = (Float)map2.get(string);
        if (f == null) {
            f = (Float)map3.get(string);
        }
        return f == null ? 0.0f : f.floatValue();
    }

    public static String aac(String string, Map map2, Map map3) {
        float f = rfk.aab(string, map2, map3);
        if (f < 0.0f) {
            return "W";
        }
        List list = rfk.aad(map2, 3);
        float f2 = list.isEmpty() ? Float.MAX_VALUE : ((Float)map2.get(list.get(list.size() - 1))).floatValue();
        return f > 0.0f && f >= f2 ? "R" : "N";
    }

    static {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String[] stringArray : cmlf) {
            arrayList.add(stringArray[0]);
        }
        arrayList.add(cmld);
        arrayList.add(cmle);
        cmll = Collections.unmodifiableList(arrayList);
    }
}

