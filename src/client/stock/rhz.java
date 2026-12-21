// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFListItemTree;

public final class rhz {
    private rhz() {
    }

    public static boolean aaa(int n, String string, SFListItemTree sFListItemTree, pzm pzm2) {
        if (sFListItemTree == null) {
            return false;
        }
        if (SFResourceConstants.bvf(n)) {
            return false;
        }
        if (sFListItemTree.adz(n, SFResourceConstants.ufd)) {
            return false;
        }
        if (SFResourceConstants.egh(n)) {
            return false;
        }
        return pzm2 == null || !pzm2.bzo(string);
    }

    public static int aaa(int n, SFListItemTree sFListItemTree, pzm pzm2) {
        if (sFListItemTree == null || pzm2 == null || !pzm2.wsw()) {
            return -1;
        }
        for (String string : pzm2.wsy()) {
            int n2 = sFListItemTree.arm(string);
            if (n2 <= 0 || !sFListItemTree.adz(n, n2)) continue;
            return -1;
        }
        int n3 = sFListItemTree.dxi(n);
        if (n3 <= 0) {
            return -1;
        }
        if (pzm2.cjw(sFListItemTree.dww(n3))) {
            return -1;
        }
        return n3;
    }

    public static int aim(List list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        return (Integer)arrayList.get((arrayList.size() - 1) / 2);
    }

    public static int[] aaa(List list, List list2, SFListItemTree sFListItemTree, pzm pzm2) {
        int[] nArray = new int[7];
        LinkedHashMap<Integer, Object> linkedHashMap = new LinkedHashMap<Integer, Object>();
        ArrayList<ria> arrayList = new ArrayList<ria>();
        for (ria iterator : list2) {
            int n;
            boolean bl = iterator.cmyf >= 0 && iterator.cmyf <= 2;
            int n2 = n = bl ? rhz.aaa(iterator.cmye, sFListItemTree, pzm2) : -1;
            if (n < 0) {
                arrayList.add(iterator);
                continue;
            }
            ArrayList<ria> arrayList2 = (ArrayList<ria>)linkedHashMap.get(n);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<ria>();
                linkedHashMap.put(n, arrayList2);
            }
            arrayList2.add(iterator);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            LinkedHashMap<String, Integer> linkedHashMap2 = new LinkedHashMap<String, Integer>();
            for (ArrayList<ria> arrayList2 : (List)entry.getValue()) {
                String string = rhz.exh(((ria)((Object)arrayList2)).cmye);
                if (linkedHashMap2.containsKey(string)) continue;
                linkedHashMap2.put(string, ((ria)((Object)arrayList2)).cmyf);
            }
            if (linkedHashMap2.size() < 2) {
                arrayList.addAll((Collection)entry.getValue());
                continue;
            }
            int n = rhz.aim(new ArrayList(linkedHashMap2.values()));
            ((List)list.get(n)).add((Integer)entry.getKey());
            int n3 = n;
            nArray[n3] = nArray[n3] + 1;
        }
        HashSet hashSet = new HashSet();
        for (ria ria2 : arrayList) {
            if (!hashSet.add(ria2.cmyf + "|" + rhz.exh(ria2.cmye))) continue;
            ((List)list.get(ria2.cmyf)).add(ria2.cmye);
        }
        return nArray;
    }

    public static boolean aaa(int n, int n2, SFListItemTree sFListItemTree) {
        return sFListItemTree != null && n2 > 0 && sFListItemTree.dxi(n) == n2;
    }

    public static List aab(int n, SFListItemTree sFListItemTree, pzm pzm2) {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (sFListItemTree == null || n <= 0) {
            return arrayList;
        }
        ngx ngx2 = sFListItemTree.dxj(n);
        if (ngx2 == null) {
            return arrayList;
        }
        HashSet<String> hashSet = new HashSet<String>();
        for (ngx ngx3 : sFListItemTree.aaa(ngx2, false)) {
            String string;
            if (!rhz.aaa(ngx3.getType(), ngx3.getName(), sFListItemTree, pzm2) || (string = SFResourceConstants.brt(ngx3.getType())) == null || string.isEmpty() || !hashSet.add(string.toLowerCase())) continue;
            arrayList.add(string);
        }
        return arrayList;
    }

    public static List aaa(SFListItemTree sFListItemTree, pzm pzm2) {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (sFListItemTree == null || pzm2 == null) {
            return arrayList;
        }
        for (String string : pzm2.wsy()) {
            if (sFListItemTree.arm(string) >= 0) continue;
            arrayList.add(string);
        }
        for (String string : pzm2.wsz()) {
            if (sFListItemTree.arm(string) >= 0) continue;
            arrayList.add(string);
        }
        return arrayList;
    }

    private static String exh(int n) {
        String string = SFResourceConstants.brt(n);
        return string != null ? string.toLowerCase() : "#" + n;
    }
}

