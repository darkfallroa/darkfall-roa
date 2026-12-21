// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public final class res {
    public static final String cmer = "modelviewer_";
    public static final int cmes = 512;
    public static final String cmet = "r_Swift ";
    private static final String cmeu = "r_";
    private static final Map cmev = new ConcurrentHashMap();
    public static final String cmew = "xml/animations/";
    private static final Map cmex = new ConcurrentHashMap();
    public static final String cmey = "creature/horse_tail_01_";
    private static final String[] cmez = new String[]{"swift_horse", "horse"};

    private res() {
    }

    public static boolean cil(String string) {
        return string != null && string.matches("[a-z0-9_]{1,50}");
    }

    public static String evp(int n) {
        ngx ngx2;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ngx ngx3 = ngx2 = sFListItemTree == null ? null : sFListItemTree.dxj(n);
        if (!(ngx2 instanceof njb)) {
            return null;
        }
        String string = ((njb)ngx2).kfe();
        if (string == null) {
            return null;
        }
        if ((string = string.trim().toLowerCase()).endsWith(".xml")) {
            string = string.substring(0, string.length() - 4);
        }
        return res.cil(string) ? string : null;
    }

    public static boolean evq(int n) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        return n > 0 && sFListItemTree != null && sFListItemTree.dxj(n) != null && SFResourceConstants.uco > 0 && sFListItemTree.aak(n, SFResourceConstants.uco, false);
    }

    public static int evr(int n) {
        if (!res.evq(n)) {
            return n;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        String string = sFListItemTree.dww(n);
        if (string == null || !string.startsWith(cmet)) {
            return n;
        }
        int n2 = sFListItemTree.arm(cmeu + string.substring(cmet.length()));
        return res.evq(n2) ? n2 : n;
    }

    public static boolean evs(int n) {
        return res.evq(n) && res.evr(n) == n;
    }

    public static int[] evt(int n) {
        if (!res.evs(n)) {
            return new int[0];
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        arrayList.add(n);
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ngx ngx2 = sFListItemTree.dxj(SFResourceConstants.uco);
        if (ngx2 != null) {
            for (ngx ngx3 : sFListItemTree.aaa(ngx2, true, true)) {
                if (ngx3.getType() == n || res.evr(ngx3.getType()) != n) continue;
                arrayList.add(ngx3.getType());
            }
        }
        return res.aij(arrayList);
    }

    public static String afb(String string, String string2) {
        if (string == null || !res.cil(string2) || !string2.startsWith(string + "_") || string2.length() == string.length() + 1) {
            return null;
        }
        return string2.substring(string.length());
    }

    public static String aal(String string, String string2, String string3) {
        String string4 = res.afb(string, string3);
        if (string4 == null || string2 == null) {
            return null;
        }
        String string5 = string2 + string4;
        return res.cil(string5) ? string5 : null;
    }

    public static String acl(int n, String string) {
        return res.aal(res.evp(res.evr(n)), res.evp(n), string);
    }

    public static boolean cim(String string) {
        if (!res.cil(string)) {
            return false;
        }
        Boolean bl = (Boolean)cmev.get(string);
        if (bl == null) {
            bl = lqq.bey("xml-files/object/animation/" + string + ".xml");
            cmev.put(string, bl);
        }
        return bl;
    }

    public static int[] acr(int n, String string) {
        return res.aaa(n, string, res::cim);
    }

    public static int[] aaa(int n, String string, Predicate predicate) {
        int[] nArray = res.evt(n);
        String string2 = res.evp(n);
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (int n2 : nArray) {
            if (n2 == n || string == null) {
                arrayList.add(n2);
                continue;
            }
            String string3 = res.aal(string2, res.evp(n2), string);
            if (string3 == null || !predicate.test(string3)) continue;
            arrayList.add(n2);
        }
        return res.aij(arrayList);
    }

    private static int[] aij(List list) {
        int[] nArray = new int[list.size()];
        for (int i = 0; i < nArray.length; ++i) {
            nArray[i] = (Integer)list.get(i);
        }
        return nArray;
    }

    public static String cin(String string) {
        return cmer + string;
    }

    public static boolean cio(String string) {
        if (!res.cil(string)) {
            return false;
        }
        Boolean bl = (Boolean)cmex.get(string);
        if (bl == null) {
            bl = lqq.bey(cmew + string + ".xml");
            cmex.put(string, bl);
        }
        return bl;
    }

    public static String cip(String string) {
        if (string == null) {
            return null;
        }
        String string2 = string.trim().toLowerCase().replace('\\', '/');
        if (string2.startsWith("animations/")) {
            string2 = string2.substring("animations/".length());
        }
        if (string2.endsWith(".xml")) {
            string2 = string2.substring(0, string2.length() - 4);
        }
        return res.cil(string2) ? string2 : null;
    }

    public static String ciq(String string) {
        String string2 = res.cip(string);
        if (string2 == null) {
            return null;
        }
        for (String string3 : cmez) {
            if (!string2.startsWith(string3 + "_")) continue;
            String string4 = string2.substring(string3.length() + 1);
            return string4.isEmpty() ? null : cmey + string4 + ".xml";
        }
        return null;
    }

    public static int[] aab(rct[] rctArray) {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (rct rct2 : rctArray) {
            if (rct2 == null || rct2.ccrg != 3 || arrayList.contains(rct2.cljk)) continue;
            arrayList.add(rct2.cljk);
        }
        return res.aij(arrayList);
    }

    public static rct[] aaa(rct[] rctArray, int n) {
        int n2 = res.evr(n);
        ArrayList<rct> arrayList = new ArrayList<rct>();
        for (rct rct2 : rctArray) {
            if (rct2 == null || rct2.ccrg != 3 || rct2.cljk != n2) continue;
            arrayList.add(rct2);
        }
        return arrayList.toArray(new rct[arrayList.size()]);
    }

    public static rct aab(rct[] rctArray, int n) {
        int n2 = res.evr(n);
        for (rct rct2 : rctArray) {
            if (rct2 == null || rct2.ccrg != 3 || rct2.cljk != n2 || !rct2.cljo || !rct2.Active) continue;
            return rct2;
        }
        return null;
    }

    public static String bvy(boolean bl) {
        return bl ? "(c.Enabled=1 OR (c.Kind=3 AND COALESCE(c.Enabled,0)<>1))" : "c.Enabled=1";
    }

    public static String aaa(boolean bl, rct rct2, String string) {
        if (!bl) {
            return "the cosmetic catalog has not loaded for this session yet";
        }
        if (rct2 == null || rct2.ccrg != 3) {
            return "mount skin '" + string + "' is not released - its catalog row is Enabled=0 or missing (see README_mount_skins.md)";
        }
        return null;
    }

    public static rct[] aaa(rct[] rctArray, rct[] rctArray2, boolean bl) {
        ArrayList<rct> arrayList = new ArrayList<rct>(Arrays.asList(rctArray));
        if (bl) {
            HashSet<Integer> hashSet = new HashSet<Integer>();
            for (rct rct2 : rctArray) {
                hashSet.add(rct2.ID);
            }
            for (rct rct2 : rctArray2) {
                if (rct2 == null || hashSet.contains(rct2.ID)) continue;
                arrayList.add(res.aaa(rct2));
            }
        }
        return arrayList.toArray(new rct[arrayList.size()]);
    }

    public static rct aaa(rct rct2) {
        rct rct3 = new rct();
        rct3.ID = rct2.ID;
        rct3.ccrg = -3;
        rct3.cljk = rct2.cljk;
        rct3.Name = rct2.Name;
        rct3.cljl = rct2.cljl;
        rct3.cljm = rct2.cljm;
        rct3.cljo = false;
        rct3.Active = false;
        return rct3;
    }
}

