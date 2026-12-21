// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFListItemTree;

public final class rid {
    private rid() {
    }

    public static rif aaa(rih rih2, float f, float f2, pzm pzm2, SFListItemTree sFListItemTree) {
        if (rih2 == null || rih2.isEmpty() || pzm2 == null || sFListItemTree == null) {
            return null;
        }
        rif rif2 = new rif();
        for (Map.Entry entry : rid.aaa(rih2, f, f2, pzm2.wtb(), sFListItemTree).entrySet()) {
            int n;
            Integer n2 = (Integer)entry.getKey();
            rif2.cmyj.put(n2, (Float)entry.getValue());
            String string = rid.exh(n2);
            if (string != null) {
                rid.aaa(rif2.cmyk, string, n2);
            }
            if ((n = sFListItemTree.dxi(n2)) <= 0 || !rhz.aaa(n2, sFListItemTree.dww(n2), sFListItemTree, pzm2)) continue;
            rid.aaa(rif2.cmyl, n, n2);
        }
        return rif2;
    }

    public static rig aaa(List list, rif rif2, pzm pzm2) {
        LinkedHashMap<Integer, Float> linkedHashMap = new LinkedHashMap<Integer, Float>();
        if (list == null || list.isEmpty()) {
            return new rig(list, false, "empty tier pool", linkedHashMap);
        }
        if (pzm2 == null) {
            return new rig(list, false, "no clan task config or resource tree", linkedHashMap);
        }
        if (rif2 == null) {
            return new rig(list, false, "no spawn atlas", linkedHashMap);
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (Integer n : list) {
            float f;
            if (n == null || linkedHashMap.containsKey(n) || !((f = rif2.exi(n)) > 0.0f) || !(f >= pzm2.wtc())) continue;
            arrayList.add(n);
            linkedHashMap.put(n, Float.valueOf(f));
        }
        if (arrayList.size() < pzm2.wtd()) {
            return new rig(list, false, arrayList.size() + " local < MinCandidates " + pzm2.wtd(), linkedHashMap);
        }
        return new rig(arrayList, true, null, linkedHashMap);
    }

    public static rig aaa(List list, rih rih2, float f, float f2, pzm pzm2, SFListItemTree sFListItemTree) {
        if (list == null || list.isEmpty()) {
            return new rig(list, false, "empty tier pool", new LinkedHashMap());
        }
        if (pzm2 == null || sFListItemTree == null) {
            return new rig(list, false, "no clan task config or resource tree", new LinkedHashMap());
        }
        return rid.aaa(list, rid.aaa(rih2, f, f2, pzm2, sFListItemTree), pzm2);
    }

    public static List aaa(rih rih2, SFListItemTree sFListItemTree) {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (rih2 == null || sFListItemTree == null) {
            return arrayList;
        }
        Map map2 = rid.aaa(sFListItemTree);
        for (String string : rih2.wtq()) {
            if (map2.containsKey(string)) continue;
            arrayList.add(string);
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static boolean aaa(int n, int n2, SFListItemTree sFListItemTree, pzm pzm2) {
        if (n == n2) {
            return true;
        }
        String string = SFResourceConstants.brt(n);
        String string2 = SFResourceConstants.brt(n2);
        if (string != null && !string.isEmpty() && string.equalsIgnoreCase(string2)) {
            return true;
        }
        return rhz.aaa(n, n2, sFListItemTree) && rhz.aaa(n, sFListItemTree.dww(n), sFListItemTree, pzm2);
    }

    public static String aaa(rig rig2, int n) {
        if (!rig2.cmyn) {
            return "world-wide (" + rig2.cmyo + ")";
        }
        ArrayList arrayList = new ArrayList(rig2.cmyp.entrySet());
        Collections.sort(arrayList, new rie());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(rig2.cmym.size()).append(" local: ");
        for (int i = 0; i < arrayList.size() && i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(SFResourceConstants.brt((Integer)((Map.Entry)arrayList.get(i)).getKey())).append(' ').append(String.format(Locale.ROOT, "%.1f", ((Map.Entry)arrayList.get(i)).getValue()));
        }
        if (arrayList.size() > n) {
            stringBuilder.append(", ...");
        }
        return stringBuilder.toString();
    }

    private static Map aaa(rih rih2, float f, float f2, float f3, SFListItemTree sFListItemTree) {
        Map map2 = rid.aaa(sFListItemTree);
        HashMap<Integer, Float> hashMap = new HashMap<Integer, Float>();
        for (Map.Entry entry : rih2.abi(f, f2, f3).entrySet()) {
            Integer n = (Integer)map2.get(entry.getKey());
            if (n == null || SFResourceConstants.egh(n)) continue;
            Float f4 = (Float)hashMap.get(n);
            hashMap.put(n, Float.valueOf((f4 != null ? f4.floatValue() : 0.0f) + ((Float)entry.getValue()).floatValue()));
        }
        return hashMap;
    }

    private static Map aaa(SFListItemTree sFListItemTree) {
        List list;
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        ngx ngx2 = sFListItemTree.dxj(SFResourceConstants.ucn);
        List list2 = list = ngx2 != null ? sFListItemTree.aaa(ngx2, true) : null;
        if (list != null) {
            for (ngx ngx3 : list) {
                if (ngx3.getName() == null) continue;
                hashMap.put(ngx3.getName().toLowerCase(), ngx3.getType());
            }
        }
        return hashMap;
    }

    static String exh(int n) {
        String string = SFResourceConstants.brt(n);
        return string == null || string.isEmpty() ? null : string.toLowerCase(Locale.ROOT);
    }

    private static void aaa(Map map2, Object object, Integer n) {
        ArrayList<Integer> arrayList = (ArrayList<Integer>)map2.get(object);
        if (arrayList == null) {
            arrayList = new ArrayList<Integer>();
            map2.put(object, arrayList);
        }
        arrayList.add(n);
    }
}

