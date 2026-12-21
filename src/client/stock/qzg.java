// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.List;
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class qzg {
    private qzg() {
    }

    public static String esz(int n) {
        if (n < 400 || n > 499) {
            return null;
        }
        return "us1_ai" + (n - 400 + 1);
    }

    public static boolean aaa(cgb cgb2, SFVector3 sFVector3) {
        if (cgb2 == null || sFVector3 == null) {
            return false;
        }
        List list = cgb2.fux();
        if (list == null) {
            return false;
        }
        for (cfp cfp2 : list) {
            cfo cfo2;
            if (cfp2 == null || (cfo2 = cfp2.fue()) == null || !(sFVector3.x >= cfo2.osx) || !(sFVector3.x < cfo2.ota) || !(sFVector3.y >= cfo2.osy) || !(sFVector3.y < cfo2.otb) || !(sFVector3.z >= cfo2.osz) || !(sFVector3.z < cfo2.otc)) continue;
            return true;
        }
        return false;
    }

    public static boolean aaa(SFVector3 sFVector3, Map map2) {
        if (sFVector3 == null || map2 == null) {
            return false;
        }
        for (Map.Entry entry : map2.entrySet()) {
            String string = (String)entry.getKey();
            if (string == null || !string.startsWith("us1_ai") || !qzg.aaa((cgb)entry.getValue(), sFVector3)) continue;
            return true;
        }
        return false;
    }

    public static int cgp(String string) {
        int n;
        if (string == null || !string.startsWith("us1_ai")) {
            return -1;
        }
        String string2 = string.substring("us1_ai".length());
        if (string2.isEmpty()) {
            return -1;
        }
        for (n = 0; n < string2.length(); ++n) {
            if (Character.isDigit(string2.charAt(n))) continue;
            return -1;
        }
        try {
            n = Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            return -1;
        }
        int n2 = 400 + n - 1;
        return n < 1 || n2 > 499 ? -1 : n2;
    }

    public static int aab(SFVector3 sFVector3, Map map2) {
        if (sFVector3 == null || map2 == null) {
            return -1;
        }
        int n = -1;
        for (Map.Entry entry : map2.entrySet()) {
            int n2 = qzg.cgp((String)entry.getKey());
            if (n2 < 0 || !qzg.aaa((cgb)entry.getValue(), sFVector3) || n >= 0 && n2 >= n) continue;
            n = n2;
        }
        return n;
    }

    public static SFGUID aaa(SFVector3 sFVector3, Collection collection, Map map2) {
        int n = qzg.aab(sFVector3, map2);
        if (n < 0 || collection == null) {
            return null;
        }
        for (SFGUID sFGUID : collection) {
            if (sFGUID == null || sFGUID.getNodeID() != n) continue;
            return sFGUID;
        }
        return null;
    }

    public static boolean aaa(String string, int n, SFVector3 sFVector3, Map map2) {
        if (string == null || sFVector3 == null || map2 == null) {
            return false;
        }
        if (!qzg.aaa((cgb)map2.get(string), sFVector3)) {
            return false;
        }
        if (qzg.cgp(string) < 0) {
            return true;
        }
        int n2 = qzg.aab(sFVector3, map2);
        return n2 < 0 || n2 == n;
    }

    public static SFGUID aab(SFVector3 sFVector3, Collection collection, Map map2) {
        if (sFVector3 == null || collection == null || map2 == null) {
            return null;
        }
        SFGUID sFGUID = null;
        for (SFGUID sFGUID2 : collection) {
            String string;
            if (sFGUID2 == null || (string = qzg.esz(sFGUID2.getNodeID())) == null || !qzg.aaa((cgb)map2.get(string), sFVector3) || sFGUID != null && sFGUID2.getNodeID() >= sFGUID.getNodeID()) continue;
            sFGUID = sFGUID2;
        }
        return sFGUID;
    }
}

