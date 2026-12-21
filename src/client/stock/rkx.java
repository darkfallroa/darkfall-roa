// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;

public final class rkx {
    public static final String cnob = "HidesShoulders";
    public static final String cnoc = "AttachPoint_Left Shoulderpad";
    public static final String cnod = "AttachPoint_Right Shoulderpad";

    private rkx() {
    }

    public static boolean cks(String string) {
        if (string == null) {
            return false;
        }
        String string2 = string.trim();
        return string2.length() > 0 && !string2.equalsIgnoreCase("NULL");
    }

    public static boolean ckt(String string) {
        if (string == null) {
            return false;
        }
        return string.equalsIgnoreCase(cnoc) || string.equalsIgnoreCase(cnod);
    }

    public static boolean aaa(cqc[] cqcArray) {
        if (cqcArray == null) {
            return false;
        }
        for (int i = 0; i < cqcArray.length; ++i) {
            List list;
            if (cqcArray[i] == null || (list = cqcArray[i].guh()) == null) continue;
            int n = list.size();
            for (int j = 0; j < n; ++j) {
                coy coy2 = (coy)list.get(j);
                if (coy2 == null || !coy2.wxq() || !rkx.cks(coy2.gqr())) continue;
                return true;
            }
        }
        return false;
    }

    public static int aab(cqc[] cqcArray) {
        if (!rkx.aaa(cqcArray)) {
            return 0;
        }
        int n = 0;
        for (int i = 0; i < cqcArray.length; ++i) {
            List list;
            if (cqcArray[i] == null || (list = cqcArray[i].guh()) == null) continue;
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                coy coy2 = (coy)iterator.next();
                if (coy2 == null || coy2.wxq() || !rkx.aad(coy2)) continue;
                iterator.remove();
                ++n;
            }
        }
        return n;
    }

    public static int aci(Map map2) {
        if (map2 == null) {
            return 0;
        }
        cqc[] cqcArray = new cqc[4];
        for (int i = 0; i < cqcArray.length; ++i) {
            cqcArray[i] = (cqc)map2.get(i + 8);
        }
        return rkx.aab(cqcArray);
    }

    public static boolean anl(int n, int n2) {
        return n2 < n;
    }

    public static boolean amz(Node node) {
        String string;
        Node node2;
        if (node == null) {
            return false;
        }
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node3 = node2 = namedNodeMap == null ? null : namedNodeMap.getNamedItem(cnob);
        if (node2 == null) {
            return false;
        }
        String string2 = string = node2.getNodeValue() == null ? "" : node2.getNodeValue().trim();
        if (string.equals("1") || string.equalsIgnoreCase("true")) {
            return true;
        }
        if (!string.equals("0") && !string.equalsIgnoreCase("false")) {
            nhv.aav(5, "SFCapeShoulderHiding", "parseHidesShoulders() Attribute 'HidesShoulders' has invalid value '" + string + "'; ignored.");
        }
        return false;
    }

    private static boolean aad(coy coy2) {
        return rkx.ckt(coy2.gqq()) || rkx.aae(coy2) == SFPaperdollConstants$LayerTypes.LAYER_SHOULDERS;
    }

    private static SFPaperdollConstants$LayerTypes aae(coy coy2) {
        cpj[] cpjArray = coy2.grv();
        if (cpjArray == null || cpjArray.length == 0 || cpjArray[0] == null) {
            return null;
        }
        cpb cpb2 = cpjArray[0].gri();
        if (cpb2 == null) {
            return null;
        }
        try {
            return cpb2.fnn();
        }
        catch (RuntimeException runtimeException) {
            return null;
        }
    }
}

