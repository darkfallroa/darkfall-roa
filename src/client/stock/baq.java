// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Node;
import spenefett.util.SFGamelogicInfo;

public class baq {
    public static final String hmi = "SFResourceTypeMatcherParser";
    public static final String hmj = "ResourceTypeMatchers";
    public static final String hmk = "ResourceTypeMatcher";
    public static final String hml = "Type";
    public static final String hmm = "IsMonster";
    public static final String hmn = "IsPlayer";
    public static final String hmo = "IsDescendent";
    public static final String hmp = "ResourceName";
    public static final String hmq = "Value";

    public static List aad(Node node) {
        List list = lrq.aac(hmj, node);
        if (list.size() != 1) {
            nhv.acy(hmi, "Invalid resource type matchers container node count.");
            return null;
        }
        Node node2 = (Node)list.get(0);
        ArrayList arrayList = ner.rzj();
        List list2 = lrq.aac(hmk, node2);
        for (Node node3 : list2) {
            bam bam2 = baq.aae(node3);
            if (bam2 == null) continue;
            arrayList.add(bam2);
        }
        return arrayList;
    }

    private static bam aae(Node node) {
        String string = lrq.aaf(node, hml);
        if (hmm.equals(string)) {
            return new bao();
        }
        if (hmn.equals(string)) {
            return new bap();
        }
        if (hmo.equals(string)) {
            List list = baq.aaf(node);
            if (list == null || list.size() == 0) {
                return null;
            }
            return new ban(list);
        }
        nhv.acy(hmi, "Unknown resource type matcher tag " + string);
        return null;
    }

    private static List aaf(Node node) {
        List list = lrq.aac(hmp, node);
        if (list.size() == 0) {
            nhv.acy(hmi, "Resource type list is empty.");
            return null;
        }
        ArrayList arrayList = ner.rzj();
        for (Node node2 : list) {
            String string = lrq.aaa(node2, hmq);
            int n = SFGamelogicInfo.sby().arm(string);
            if (n == -1) {
                nhv.acy(hmi, "Invalid resource name:" + string);
                continue;
            }
            arrayList.add(n);
        }
        return arrayList;
    }
}

