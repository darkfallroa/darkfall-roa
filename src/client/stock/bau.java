// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Node;
import spenefett.util.SFGamelogicInfo;

public class bau {
    public static final String hms = "SFSkillMatcherParser";
    public static final String hmt = "SkillMatchers";
    public static final String hmu = "SkillMatcher";
    public static final String hmv = "Type";
    public static final String hmw = "ExactOnly";
    public static final String hmx = "IncludingDescendents";
    public static final String hmy = "SkillName";
    public static final String hmz = "Value";

    public static List aag(Node node) {
        List list = lrq.aac(hmt, node);
        if (list.size() != 1) {
            nhv.acy(hms, "Invalid skill matchers container node count.");
            return null;
        }
        Node node2 = (Node)list.get(0);
        ArrayList arrayList = ner.rzj();
        List list2 = lrq.aac(hmu, node2);
        for (Node node3 : list2) {
            bar bar2 = bau.aah(node3);
            if (bar2 == null) continue;
            arrayList.add(bar2);
        }
        return arrayList;
    }

    private static bar aah(Node node) {
        String string = lrq.aaf(node, hmv);
        if (hmw.equals(string)) {
            List list = bau.aai(node);
            if (list == null || list.size() == 0) {
                return null;
            }
            return new bas(list);
        }
        if (hmx.equals(string)) {
            List list = bau.aai(node);
            if (list == null || list.size() == 0) {
                return null;
            }
            return new bat(list);
        }
        nhv.acy(hms, "Unknown skill matcher tag " + string);
        return null;
    }

    private static List aai(Node node) {
        List list = lrq.aac(hmy, node);
        if (list.size() == 0) {
            nhv.acy(hms, "Skill type list is empty.");
            return null;
        }
        ArrayList arrayList = ner.rzj();
        for (Node node2 : list) {
            String string = lrq.aaa(node2, hmz);
            int n = SFGamelogicInfo.sbz().arm(string);
            if (n == -1) {
                nhv.acy(hms, "Invalid skill name:" + string);
                continue;
            }
            arrayList.add(n);
        }
        return arrayList;
    }
}

