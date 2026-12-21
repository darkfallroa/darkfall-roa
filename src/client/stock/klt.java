// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public final class klt {
    public static final long lfy = 0xFFFFFFFFFFFFL;
    private static final dep lfz = new dep(true);

    private klt() {
    }

    public static kmx aaa(cec cec2, cdi cdi2, List list, List list2, ekm ekm2) {
        Object object;
        Object object2;
        Object object32;
        if (list == null || list.isEmpty()) {
            return kmx.bdj("No destination bags selected.");
        }
        cem cem2 = cdi2.fqo();
        if (cem2 == null || cem2.frv() == null || cem2.frv().isEmpty()) {
            return kmx.bdj("Source bag is empty.");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object object32 : cem2.frv()) {
            if (!(((cem)object32).frw() instanceof cdi) || ((cdi)(object2 = (cdi)((cem)object32).frw())).fnx() && ((ceh)object2).fqo() != null && ((ceh)object2).fqo().frx()) continue;
            boolean bl = ((cdi)object2).wvv();
            long l = (long)((cdi)object2).getResourceType() << 32 | (long)((cdi)object2).fnm() << 1 | (bl ? 1L : 0L);
            object = (List)linkedHashMap.get(l);
            if (object == null) {
                object = new ArrayList();
                linkedHashMap.put(l, object);
            }
            object.add(object2);
        }
        if (linkedHashMap.isEmpty()) {
            return kmx.bdj("Source bag has nothing splittable.");
        }
        List list3 = klt.ael(list);
        object32 = new ArrayList();
        object2 = new ArrayList();
        for (List list4 : linkedHashMap.values()) {
            cdi cdi3 = (cdi)list4.get(0);
            object = cdi3.fnz() ? klt.aaa(cec2, cdi2, list4, list, list2, list3, (List)object32, (List)object2, ekm2) : klt.aaa(cec2, cdi2, list4, list, list2, list3, (List)object32, (List)object2);
            if (object == null) continue;
            klt.aaa((List)object32, cdi2);
            return kmx.bdj(object);
        }
        return kmx.aen((List)object2);
    }

    /*
     * WARNING - void declaration
     */
    public static kmx aaa(cec cec2, cdi cdi2, List list, List list2, String[] stringArray, int[] nArray, int[] nArray2, ekm ekm2) {
        Object object;
        Object object2;
        Object object3;
        int n;
        int n2 = n = list == null ? 0 : list.size();
        if (n == 0) {
            return kmx.bdj("No destination bags selected.");
        }
        if (stringArray == null || nArray == null || nArray2 == null || stringArray.length != nArray.length || stringArray.length != nArray2.length) {
            return kmx.bdj("The loot log split is incomplete - transfer the log again.");
        }
        LinkedHashMap<Object, Object> linkedHashMap = new LinkedHashMap<Object, Object>();
        for (int i = 0; i < stringArray.length; ++i) {
            object3 = stringArray[i];
            int n3 = nArray[i];
            if (object3 == null || n3 < 0 || n3 >= n || nArray2[i] <= 0) continue;
            object2 = (int[])linkedHashMap.get(object3);
            if (object2 == null) {
                object2 = new int[n];
                linkedHashMap.put(object3, object2);
            }
            int n4 = n3;
            object2[n4] = object2[n4] + nArray2[i];
        }
        if (linkedHashMap.isEmpty()) {
            return kmx.bdj("The loot log has nothing to split.");
        }
        cem cem2 = cdi2.fqo();
        if (cem2 == null || cem2.frv() == null || cem2.frv().isEmpty()) {
            return kmx.bdj("Source bag is empty.");
        }
        object3 = new LinkedHashMap();
        Object object4 = cem2.frv().iterator();
        while (object4.hasNext()) {
            void map2;
            Object object5;
            object2 = (cem)object4.next();
            if (!(object2.frw() instanceof cdi) || ((cdi)(object = (cdi)object2.frw())).fnx() && ((ceh)object).fqo() != null && ((ceh)object).fqo().frx() || !linkedHashMap.containsKey(object5 = klt.acv((cdi)object))) continue;
            Map map3 = (Map)object3.get(object5);
            if (map3 == null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                object3.put(object5, linkedHashMap2);
            }
            boolean bl = ((cdi)object).wvv();
            long l = (long)((cdi)object).getResourceType() << 32 | (long)((cdi)object).fnm() << 1 | (bl ? 1L : 0L);
            ArrayList<Object> arrayList = (ArrayList<Object>)map2.get(l);
            if (arrayList == null) {
                arrayList = new ArrayList<Object>();
                map2.put(l, arrayList);
            }
            arrayList.add(object);
        }
        object4 = klt.ael(list);
        object2 = new ArrayList();
        object = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            void var24_38;
            ArrayList<Integer> arrayList;
            Map map4 = (Map)object3.get(entry.getKey());
            int n5 = 0;
            if (map4 != null) {
                for (List list3 : map4.values()) {
                    n5 += klt.aig(list3);
                }
            }
            Object object5 = qyr.aag((int[])entry.getValue(), n5);
            int n6 = 0;
            for (Object object6 : object5) {
                n6 += object6;
            }
            if (n6 > 0) {
                arrayList = (ArrayList<Integer>)((int[])object5.clone());
                for (List list4 : map4.values()) {
                    int[] nArray3 = qyr.aah(arrayList, klt.aig(list4));
                    String string = ((cdi)list4.get(0)).fnz() ? klt.aaa(cec2, cdi2, list4, list, list2, (List)object4, nArray3, (List)object2, ekm2) : klt.aaa(cec2, cdi2, list4, list, list2, (List)object4, nArray3, (List)object2);
                    if (string == null) continue;
                    klt.aaa((List)object2, cdi2);
                    return kmx.bdj(string);
                }
            }
            arrayList = new ArrayList<Integer>(n);
            Object object7 = object5;
            int n7 = ((Object)object7).length;
            boolean bl = false;
            while (var24_38 < n7) {
                Object object8 = object7[var24_38];
                arrayList.add((int)object8);
                ++var24_38;
            }
            object.add(new kmr((String)entry.getKey(), (List)object4, arrayList, Math.max(0, n5 - n6)));
        }
        return kmx.aen((List)object);
    }

    public static Map acu(cdi cdi2) {
        LinkedHashMap<String, ArrayList<cdi>> linkedHashMap = new LinkedHashMap<String, ArrayList<cdi>>();
        cem cem2 = cdi2.fqo();
        if (cem2 != null && cem2.frv() != null) {
            for (Object object : cem2.frv()) {
                cdi object2;
                if (!(((cem)object).frw() instanceof cdi) || (object2 = (cdi)((cem)object).frw()).fnx()) continue;
                String string = klt.acv(object2);
                List<cdi> list = (List)linkedHashMap.get(string);
                if (list == null) {
                    list = new ArrayList<cdi>();
                    linkedHashMap.put(string, (ArrayList<cdi>)list);
                }
                list.add(object2);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int n = 0;
            for (cdi cdi3 : (List)entry.getValue()) {
                n += cdi3.fnz() ? Math.max(0, cdi3.byd()) : 1;
            }
            linkedHashMap2.put((String)entry.getKey(), n);
        }
        return linkedHashMap2;
    }

    private static String acv(cdi cdi2) {
        String string = SFResourceConstants.brt(cdi2.getResourceType());
        return string != null ? string : cdi2.getResourceName();
    }

    private static int aig(List list) {
        if (list.isEmpty()) {
            return 0;
        }
        if (!((cdi)list.get(0)).fnz()) {
            return list.size();
        }
        int n = 0;
        for (cdi cdi2 : list) {
            n += cdi2.byd();
        }
        return n;
    }

    private static String aaa(cec cec2, cdi cdi2, List list, List list2, List list3, List list4, int[] nArray, List list5) {
        int n = 0;
        for (int i = 0; i < list2.size(); ++i) {
            for (int j = 0; j < nArray[i] && n < list.size(); ++j) {
                cdi cdi3;
                if (!cec2.abi(cdi3 = (cdi)list.get(n++))) {
                    return "Could not remove '" + klt.dif(cdi3.getResourceType()) + "' from the source bag.";
                }
                cdi3.fod();
                ceo ceo2 = new ceo();
                ceo2.orf = cdi3;
                if (!((cec)list3.get(i)).aaa(ceo2, ((cdi)list2.get(i)).getGUID(), false)) {
                    ceo ceo3 = new ceo();
                    ceo3.orf = cdi3;
                    if (!cec2.aaa(ceo3, cdi2.getGUID(), false)) {
                        nhv.aav(5, "SFLootSplitHandler", "CRITICAL ITEM LOSS (restore after failed destination add) - itemGUID=" + String.valueOf(cdi3.getGUID()) + " RT=" + cdi3.getResourceType() + " qty=" + cdi3.byd() + " - GM RECOVERY NEEDED");
                    }
                    return "Bag '" + (String)list4.get(i) + "' doesn't have enough space for its share.";
                }
                list5.add(new klv(cdi3, (cec)list3.get(i), cec2, 0L));
            }
        }
        return null;
    }

    public static kmx aab(cec cec2, cdi cdi2, List list, List list2, ekm ekm2) {
        Object object;
        if (list == null || list.isEmpty()) {
            return kmx.bdj("No bags selected to combine.");
        }
        LinkedHashMap<Long, ArrayList<kmb>> linkedHashMap = new LinkedHashMap<Long, ArrayList<kmb>>();
        for (int i = 0; i < list.size(); ++i) {
            object = (cdi)list.get(i);
            cec cec3 = (cec)list2.get(i);
            Object object2 = ((ceh)object).fqo();
            if (object2 == null || ((cem)object2).frv() == null) continue;
            for (Object object3 : ((cem)object2).frv()) {
                cdi cdi3;
                if (!(((cem)object3).frw() instanceof cdi) || (cdi3 = (cdi)((cem)object3).frw()).fnx() && cdi3.fqo() != null && cdi3.fqo().frx()) continue;
                boolean bl = cdi3.wvv();
                long l = (long)cdi3.getResourceType() << 32 | (long)cdi3.fnm() << 1 | (bl ? 1L : 0L);
                ArrayList<kmb> arrayList = (ArrayList<kmb>)linkedHashMap.get(l);
                if (arrayList == null) {
                    arrayList = new ArrayList<kmb>();
                    linkedHashMap.put(l, arrayList);
                }
                arrayList.add(new kmb(cdi3, cec3, (cdi)object));
            }
        }
        if (linkedHashMap.isEmpty()) {
            return kmx.bdj("Selected bags have nothing to combine.");
        }
        ArrayList arrayList = new ArrayList();
        object = new ArrayList();
        for (Object object2 : linkedHashMap.values()) {
            Object object3;
            cdi cdi4 = ((kmb)object2.get((int)0)).ohr;
            object3 = cdi4.fnz() ? klt.aaa(cec2, cdi2, (List)object2, arrayList, (List)object, ekm2) : klt.aaa(cec2, cdi2, (List)object2, arrayList, (List)object);
            if (object3 == null) continue;
            for (int i = arrayList.size() - 1; i >= 0; --i) {
                ((klw)arrayList.get(i)).aad(ekm2);
            }
            return kmx.bdj((String)object3);
        }
        return kmx.aen((List)object);
    }

    private static List ael(List list) {
        ArrayList<String> arrayList = new ArrayList<String>(list.size());
        for (cdi cdi2 : list) {
            String string = cdi2.fnv();
            arrayList.add(string == null || string.trim().isEmpty() ? "[no_name]" : string);
        }
        return arrayList;
    }

    private static String aaa(cec cec2, cdi cdi2, List list, List list2, List list3, List list4, List list5, List list6, ekm ekm2) {
        int n = 0;
        for (cdi cdi3 : list) {
            n += cdi3.byd();
        }
        int n2 = list2.size();
        int n3 = n / n2;
        int n4 = n % n2;
        if (n3 <= 0) {
            return null;
        }
        int[] nArray = new int[n2];
        Arrays.fill(nArray, n3);
        String string = klt.aaa(cec2, cdi2, list, list2, list3, list4, nArray, list5, ekm2);
        if (string != null) {
            return string;
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>(n2);
        for (int i = 0; i < n2; ++i) {
            arrayList.add(n3);
        }
        list6.add(new kmr(klt.dif(((cdi)list.get(0)).getResourceType()), list4, arrayList, n4));
        return null;
    }

    private static String aaa(cec cec2, cdi cdi2, List list, List list2, List list3, List list4, int[] nArray, List list5, ekm ekm2) {
        int n;
        int n2;
        int n3 = list2.size();
        int n4 = 0;
        for (int i = 0; i < n3; ++i) {
            n4 += Math.max(0, nArray[i]);
        }
        if (n4 <= 0) {
            return null;
        }
        cdi cdi3 = (cdi)list.get(0);
        int n5 = cdi3.getResourceType();
        float f = SFResourceConstants.bcp(n5);
        Map map2 = klt.aaa(cdi3, ekm2);
        cdi[] cdiArray = new cdi[n3];
        SFPhysicalObject[] sFPhysicalObjectArray = new SFPhysicalObject[n3];
        for (int i = 0; i < n3; ++i) {
            if (nArray[i] <= 0) continue;
            cdi cdi4 = (cdi)cdi3.flo();
            klt.aaa(cdi3, cdi4);
            cdi4.ath(((cec)list3.get(i)).fqe());
            cdi4.ami(0);
            cdi4.fod();
            cdi4.akx(nArray[i]);
            cdi[] cdiArray2 = new afu();
            cdiArray2.setType(1104);
            cdiArray2.aak(f * (float)nArray[i]);
            cdi4.aag((afm)cdiArray2);
            cdiArray[i] = cdi4;
            sFPhysicalObjectArray[i] = klt.aaa(cdi4, map2);
        }
        ArrayList<klz> arrayList = new ArrayList<klz>(list.size());
        int n6 = n4;
        for (Object object : list) {
            if (n6 <= 0) break;
            n2 = Math.min(((cdi)object).byd(), n6);
            if (n2 <= 0) continue;
            n = ((cdi)object).byd();
            cec2.abk(((ceh)object).getGUID(), n2);
            int n7 = n - ((cdi)object).byd();
            if (n7 <= 0) continue;
            arrayList.add(new klz((cdi)object, n7));
            n6 -= n7;
        }
        if (n6 > 0) {
            klt.aaa(cec2, cdi2, arrayList, n4 - n6, n5, f, map2, ekm2);
            if (ekm2 != null) {
                for (cdi cdi5 : cdiArray) {
                    if (cdi5 == null) continue;
                    ekm2.bel(cdi5.getGUID());
                }
            }
            return "Could not reserve the source items for this split - try again.";
        }
        for (int i = 0; i < n3; ++i) {
            Object object;
            if (cdiArray[i] == null) continue;
            if (sFPhysicalObjectArray[i] != null && ekm2 != null) {
                ekm2.aaa(sFPhysicalObjectArray[i]);
            }
            object = new ceo();
            ((ceo)object).orf = cdiArray[i];
            if (!((cec)list3.get(i)).aaa((ceo)object, ((cdi)list2.get(i)).getGUID(), false)) {
                if (sFPhysicalObjectArray[i] != null && ekm2 != null) {
                    ekm2.aoi(cdiArray[i].getGUID());
                }
                n2 = 0;
                for (n = i; n < n3; ++n) {
                    n2 += Math.max(0, nArray[n]);
                }
                klt.aaa(cec2, cdi2, arrayList, n2, n5, f, map2, ekm2);
                if (ekm2 != null) {
                    for (n = i + 1; n < n3; ++n) {
                        if (cdiArray[n] == null) continue;
                        ekm2.bel(cdiArray[n].getGUID());
                    }
                }
                return "Bag '" + (String)list4.get(i) + "' doesn't have enough space for its share.";
            }
            list5.add(new klv(cdiArray[i], (cec)list3.get(i), cec2, 0L));
        }
        return null;
    }

    private static boolean aaa(cec cec2, cdi cdi2, List list, int n, int n2, float f, Map map2, ekm ekm2) {
        int n3 = n;
        for (int i = list.size() - 1; i >= 0 && n3 > 0; --i) {
            klz klz2 = (klz)list.get(i);
            int n4 = Math.min(n3, klz2.Amount);
            if (n4 <= 0 || !cec2.aaj(klz2.anxt, n4) && !klt.aaa(cec2, cdi2, klz2.anxt, n4, f, map2, ekm2)) continue;
            n3 -= n4;
        }
        if (n3 > 0) {
            nhv.aav(5, "SFLootSplitHandler", "CRITICAL ITEM LOSS (source restore failed) - could not return " + n3 + " of " + n + " reserved units of resourceType=" + n2 + " to source bag " + String.valueOf(cdi2 != null ? cdi2.getGUID() : null) + " - GM RECOVERY NEEDED");
            return false;
        }
        return true;
    }

    static boolean aaa(List list, int n, int n2, float f, Map map2, ekm ekm2) {
        int n3 = n;
        for (int i = list.size() - 1; i >= 0 && n3 > 0; --i) {
            kma kma2 = (kma)list.get(i);
            int n4 = Math.min(n3, kma2.aoqg);
            if (n4 <= 0 || !kma2.autb.aaj(kma2.aoqf, n4) && !klt.aaa(kma2.autb, kma2.autc, kma2.aoqf, n4, f, map2, ekm2)) continue;
            n3 -= n4;
        }
        if (n3 > 0) {
            nhv.aav(5, "SFLootSplitHandler", "CRITICAL ITEM LOSS (combine source restore failed) - could not return " + n3 + " of " + n + " reserved units of resourceType=" + n2 + " - GM RECOVERY NEEDED");
            return false;
        }
        return true;
    }

    private static String aaa(cec cec2, cdi cdi2, List list, List list2, List list3, ekm ekm2) {
        Serializable serializable;
        Object object2;
        int n = 0;
        for (kmb kmb2 : list) {
            n += kmb2.ohr.byd();
        }
        if (n <= 0) {
            return null;
        }
        cdi cdi3 = ((kmb)list.get((int)0)).ohr;
        int n2 = cdi3.getResourceType();
        float f = SFResourceConstants.bcp(n2);
        Map map2 = klt.aaa(cdi3, ekm2);
        ArrayList<kma> arrayList = new ArrayList<kma>(list.size());
        LinkedHashMap<cdi, Integer> linkedHashMap = new LinkedHashMap<cdi, Integer>();
        int n3 = n;
        for (Object object2 : list) {
            if (n3 <= 0) break;
            int n4 = Math.min(((kmb)object2).ohr.byd(), n3);
            if (n4 <= 0) continue;
            int n5 = ((kmb)object2).ohr.byd();
            ((kmb)object2).autd.abk(((kmb)object2).ohr.getGUID(), n4);
            int n6 = n5 - ((kmb)object2).ohr.byd();
            if (n6 <= 0) continue;
            arrayList.add(new kma(((kmb)object2).ohr, n6, ((kmb)object2).autd, ((kmb)object2).awfz));
            serializable = (Integer)linkedHashMap.get(((kmb)object2).awfz);
            linkedHashMap.put(((kmb)object2).awfz, (serializable == null ? 0 : (Integer)serializable) + n6);
            n3 -= n6;
        }
        if (n3 > 0) {
            klt.aaa(arrayList, n - n3, n2, f, map2, ekm2);
            return "Could not reserve the selected items for this combine - try again.";
        }
        cdi cdi4 = (cdi)cdi3.flo();
        klt.aaa(cdi3, cdi4);
        cdi4.ath(cec2.fqe());
        cdi4.ami(0);
        cdi4.fod();
        cdi4.akx(n);
        object2 = new afu();
        ((afm)object2).setType(1104);
        ((afu)object2).aak(f * (float)n);
        cdi4.aag((afm)object2);
        SFPhysicalObject sFPhysicalObject = klt.aaa(cdi4, map2);
        if (sFPhysicalObject != null && ekm2 != null) {
            ekm2.aaa(sFPhysicalObject);
        }
        ceo ceo2 = new ceo();
        ceo2.orf = cdi4;
        if (!cec2.aaa(ceo2, cdi2.getGUID(), false)) {
            if (sFPhysicalObject != null && ekm2 != null) {
                ekm2.aoi(cdi4.getGUID());
            }
            klt.aaa(arrayList, n, n2, f, map2, ekm2);
            return "Destination bag doesn't have enough space for this combine.";
        }
        list2.add(new kmz(cdi4, cec2, arrayList, f, map2));
        ArrayList<String> arrayList2 = new ArrayList<String>();
        serializable = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String string = ((cdi)entry.getKey()).fnv();
            arrayList2.add(string == null || string.trim().isEmpty() ? "[no_name]" : string);
            serializable.add((Integer)entry.getValue());
        }
        list3.add(new kmr(klt.dif(n2), arrayList2, (List)((Object)serializable), 0));
        return null;
    }

    private static String aaa(cec cec2, cdi cdi2, List list, List list2, List list3) {
        Object object;
        Object object222;
        if (list.isEmpty()) {
            return null;
        }
        LinkedHashMap<cdi, Integer> linkedHashMap = new LinkedHashMap<cdi, Integer>();
        for (Object object222 : list) {
            cdi cdi3 = ((kmb)object222).ohr;
            if (!((kmb)object222).autd.abi(cdi3)) {
                return "Could not remove '" + klt.dif(cdi3.getResourceType()) + "' from a source bag.";
            }
            cdi3.fod();
            ceo object3 = new ceo();
            object3.orf = cdi3;
            if (!cec2.aaa(object3, cdi2.getGUID(), false)) {
                object = new ceo();
                ((ceo)object).orf = cdi3;
                if (!((kmb)object222).autd.aaa((ceo)object, ((kmb)object222).awfz.getGUID(), false)) {
                    nhv.aav(5, "SFLootSplitHandler", "CRITICAL ITEM LOSS (restore after failed destination add) - itemGUID=" + String.valueOf(cdi3.getGUID()) + " RT=" + cdi3.getResourceType() + " qty=" + cdi3.byd() + " - GM RECOVERY NEEDED");
                }
                return "Destination bag doesn't have enough space for this combine.";
            }
            list2.add(new kmy(cdi3, cec2, ((kmb)object222).autd, ((kmb)object222).awfz));
            object = (Integer)linkedHashMap.get(((kmb)object222).awfz);
            linkedHashMap.put(((kmb)object222).awfz, (object == null ? 0 : (Integer)object) + 1);
        }
        ArrayList arrayList = new ArrayList();
        object222 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            object = ((cdi)entry.getKey()).fnv();
            arrayList.add(object == null || ((String)object).trim().isEmpty() ? "[no_name]" : object);
            object222.add((Integer)entry.getValue());
        }
        list3.add(new kmr(klt.dif(((kmb)list.get((int)0)).ohr.getResourceType()), arrayList, (List)object222, 0));
        return null;
    }

    private static boolean aaa(cec cec2, cdi cdi2, cdi cdi3, int n, float f, Map map2, ekm ekm2) {
        if (cdi3 == null || cdi2 == null || n <= 0) {
            return false;
        }
        cdi cdi4 = (cdi)cdi3.flo();
        if (cdi4 == null) {
            return false;
        }
        klt.aaa(cdi3, cdi4);
        cdi4.ath(cec2.fqe());
        cdi4.ami(0);
        cdi4.fod();
        cdi4.akx(n);
        afu afu2 = new afu();
        afu2.setType(1104);
        afu2.aak(f * (float)n);
        cdi4.aag(afu2);
        SFPhysicalObject sFPhysicalObject = klt.aaa(cdi4, map2);
        if (sFPhysicalObject != null && ekm2 != null) {
            ekm2.aaa(sFPhysicalObject);
        }
        ceo ceo2 = new ceo();
        ceo2.orf = cdi4;
        if (!cec2.aaa(ceo2, cdi2.getGUID(), false)) {
            if (sFPhysicalObject != null && ekm2 != null) {
                ekm2.aoi(cdi4.getGUID());
            }
            return false;
        }
        return true;
    }

    private static String aaa(cec cec2, cdi cdi2, List list, List list2, List list3, List list4, List list5, List list6) {
        int n;
        Object object2;
        int n2 = list2.size();
        if (list.isEmpty() || n2 == 0) {
            return null;
        }
        int[] nArray = new int[n2];
        int n3 = 0;
        for (Object object2 : list) {
            n = n3 % n2;
            if (!cec2.abi((cdi)object2)) {
                return "Could not remove '" + klt.dif(((cdi)object2).getResourceType()) + "' from the source bag.";
            }
            ((cdi)object2).fod();
            ceo ceo2 = new ceo();
            ceo2.orf = object2;
            if (!((cec)list3.get(n)).aaa(ceo2, ((cdi)list2.get(n)).getGUID(), false)) {
                ceo ceo3 = new ceo();
                ceo3.orf = object2;
                if (!cec2.aaa(ceo3, cdi2.getGUID(), false)) {
                    nhv.aav(5, "SFLootSplitHandler", "CRITICAL ITEM LOSS (restore after failed destination add) - itemGUID=" + String.valueOf(((ceh)object2).getGUID()) + " RT=" + ((cdi)object2).getResourceType() + " qty=" + ((cdi)object2).byd() + " - GM RECOVERY NEEDED");
                }
                return "Bag '" + (String)list4.get(n) + "' doesn't have enough space for its share.";
            }
            list5.add(new klv((cdi)object2, (cec)list3.get(n), cec2, 0L));
            int n4 = n;
            nArray[n4] = nArray[n4] + 1;
            ++n3;
        }
        ArrayList arrayList = new ArrayList();
        object2 = new ArrayList();
        for (n = 0; n < n2; ++n) {
            if (nArray[n] <= 0) continue;
            arrayList.add((String)list4.get(n));
            object2.add(nArray[n]);
        }
        n = list.size() - n3;
        list6.add(new kmr(klt.dif(((cdi)list.get(0)).getResourceType()), arrayList, (List)object2, n));
        return null;
    }

    private static void aaa(List list, cdi cdi2) {
        for (int i = list.size() - 1; i >= 0; --i) {
            klv klv2 = (klv)list.get(i);
            if (!klv2.lgb.abi(klv2.lga)) {
                nhv.aav(5, "SFLootSplitHandler", "CRITICAL ITEM LOSS during rollback - itemGUID=" + String.valueOf(klv2.lga.getGUID()) + " RT=" + klv2.lga.getResourceType() + " qty=" + klv2.lga.byd() + " - GM RECOVERY NEEDED");
                continue;
            }
            klv2.lga.fod();
            ceo ceo2 = new ceo();
            ceo2.orf = klv2.lga;
            if (klv2.lgc.aaa(ceo2, cdi2.getGUID(), false)) continue;
            nhv.aav(5, "SFLootSplitHandler", "CRITICAL ITEM LOSS during rollback (source re-add failed) - itemGUID=" + String.valueOf(klv2.lga.getGUID()) + " RT=" + klv2.lga.getResourceType() + " qty=" + klv2.lga.byd() + " - GM RECOVERY NEEDED");
        }
    }

    private static Map aaa(cdi cdi2, ekm ekm2) {
        HashMap<Integer, afm> hashMap = new HashMap<Integer, afm>();
        if (cdi2 == null || cdi2.getGUID() == null || ekm2 == null) {
            return hashMap;
        }
        SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)ekm2.aad(cdi2.getGUID());
        if (sFPhysicalObject == null) {
            return hashMap;
        }
        Map map2 = sFPhysicalObject.gvx().anq();
        if (map2 == null) {
            return hashMap;
        }
        for (Map.Entry entry : map2.entrySet()) {
            afm afm2;
            afm afm3 = (afm)entry.getValue();
            if (afm3 == null || afm3.getType() == 1104 || (afm2 = afm3.anj()) == null) continue;
            hashMap.put(afm3.getType(), afm2);
        }
        return hashMap;
    }

    private static SFPhysicalObject aaa(cdi cdi2, Map map2) {
        if (cdi2 == null || cdi2.getGUID() == null) {
            return null;
        }
        SFPhysicalObject sFPhysicalObject = lfz.aas(cdi2.getResourceType(), true);
        if (sFPhysicalObject == null) {
            return null;
        }
        sFPhysicalObject.setGUID(cdi2.getGUID());
        if (cdi2.byd() > 1) {
            sFPhysicalObject.bho(cdi2.byd());
            sFPhysicalObject.gwj();
        }
        if (map2 != null && !map2.isEmpty()) {
            Map map3 = sFPhysicalObject.gvx().anq();
            for (Map.Entry entry : map2.entrySet()) {
                afm afm2 = (afm)entry.getValue();
                if (afm2 == null) continue;
                afm afm3 = (afm)map3.get(afm2.getType());
                if (afm3 == null) {
                    afm afm4 = afm2.anj();
                    if (afm4 == null) continue;
                    sFPhysicalObject.gvx().aab(afm4);
                    continue;
                }
                afm3.aae(afm2.anl());
            }
        }
        return sFPhysicalObject;
    }

    private static void aaa(cdi cdi2, cdi cdi3) {
        if (cdi2 == null || cdi3 == null) {
            return;
        }
        List list = cdi2.fof();
        if (list == null) {
            return;
        }
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            afm afm2;
            afm afm3 = (afm)list.get(i);
            if (afm3 == null || (afm2 = afm3.anj()) == null) continue;
            cdi3.aag(afm2);
        }
    }

    private static String dif(int n) {
        String string;
        nlg nlg2;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree == null) {
            return SFResourceConstants.bsl(n);
        }
        ngx ngx2 = sFListItemTree.dxj(n);
        if (ngx2 != null && (nlg2 = ngx2.getNameUtterance()) != null && (string = nlg2.fjh()) != null && string.length() > 0) {
            return string;
        }
        return SFResourceConstants.aam(n, sFListItemTree.dww(n));
    }
}

