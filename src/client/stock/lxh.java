// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lxh {
    public static final nmk bike = new nmk(0, 1, 0);
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public void qpw() {
        String string = "xml-files/server/gamelogicinfo/movableobjectsresourceharvestinginfo.xml";
        if (!lqq.bey("xml-files/server/gamelogicinfo/movableobjectsresourceharvestinginfo.xml")) {
            return;
        }
        try {
            Document document = lrq.bfw("xml-files/server/gamelogicinfo/movableobjectsresourceharvestinginfo.xml");
            lrq.aaa(document, bike);
            Node node = lrq.aad("XML", document);
            List list = lrq.aac("SFMovableObjectResourceHarvestingInfo", node);
            for (Node node2 : list) {
                String string2 = lrq.aaa(node2, "ResourceName");
                int n = this.ResourceTree.arm(string2);
                if (n <= 0) {
                    throw new aci("Node 'ResourceName' has invalid value :" + string2);
                }
                ded ded2 = new ded();
                ded2.ResourceType = n;
                Node node3 = lrq.aaa("Common", node2);
                ded2.ubc.addAll(this.aib(node3));
                Node node4 = lrq.aaa("Outer", node2);
                ded2.ubd.addAll(this.aib(node4));
                Node node5 = lrq.aaa("Danger", node2);
                ded2.ube.addAll(this.aib(node5));
                dho.aaa(ded2);
            }
        }
        catch (acf acf2) {
            throw new acf("Parsing of file 'xml-files/server/gamelogicinfo/movableobjectsresourceharvestinginfo.xml' failed.", acf2);
        }
    }

    protected final List aib(Node node) {
        Object object;
        int n;
        int n2;
        ArrayList arrayList = ner.dwb(2);
        List list = lrq.aac("SFItem", node);
        if (!list.isEmpty()) {
            n2 = list.size();
            for (n = 0; n < n2; ++n) {
                try {
                    object = this.aad((Node)list.get(n), false);
                    arrayList.add(object);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of item " + n + " failed.", acf2);
                }
            }
        }
        if (!(list = lrq.aac("SFRandomItem", node)).isEmpty()) {
            n2 = list.size();
            for (n = 0; n < n2; ++n) {
                try {
                    object = this.agi((Node)list.get(n));
                    float f = 0.0f;
                    int n3 = object.size();
                    for (int i = 0; i < n3; ++i) {
                        dea dea2 = (dea)object.get(i);
                        f += dea2.Probability;
                    }
                    if ((double)f <= 0.0 || (double)f > 1.0000049999998737) {
                        throw new acf("ProbabilitySum is invalid: " + f);
                    }
                    arrayList.add(object);
                    continue;
                }
                catch (acf acf3) {
                    throw new acf("Parsing of randomitem " + n + " failed.", acf3);
                }
            }
        }
        return arrayList;
    }

    protected dea aad(Node node, boolean bl) {
        List list;
        String string = lrq.aaa(node, "ResourceName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'ResourceName' has invalid value.");
        }
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            throw new aci("ResourceName '" + string + "' is invalid.");
        }
        dea dea2 = new dea();
        dea2.ResourceType = n;
        if (lrq.aae(node, "Quantity")) {
            var6_6 = lrq.aab(node, "Quantity");
            if (var6_6 < 1) {
                throw new aci("Attribute 'Quantity' for resource '" + string + "' has invalid value.");
            }
            dea2.gjm = var6_6;
        } else if (lrq.aae(node, "MaxQuantity")) {
            var6_6 = lrq.aab(node, "MaxQuantity");
            if (var6_6 <= 0) {
                throw new aci("Attribute 'MaxQuantity' for resource '" + string + "' has invalid value.");
            }
            int n2 = lrq.aab(node, "MinQuantity");
            if (n2 < 0) {
                throw new aci("Attribute 'MinQuantity' for resource '" + string + "' has invalid value.");
            }
            if (n2 > var6_6) {
                throw new aci("MinQuantity > MaxQuantity.");
            }
            dea2.ngp = var6_6;
            dea2.ngo = n2;
        }
        if (!bl && lrq.aae(node, "Probability")) {
            float f = lrq.aac(node, "Probability");
            if (f <= 0.0f || f > 1.0f) {
                throw new aci("Attribute 'Probability' for resource '" + string + "' has invalid value.");
            }
            dea2.Probability = f;
        }
        if (!(list = lrq.aac("SFItem", node)).isEmpty()) {
            dea[] deaArray = new dea[list.size()];
            int n3 = list.size();
            for (int i = 0; i < n3; ++i) {
                try {
                    deaArray[i] = this.aad((Node)list.get(i), true);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of item " + i + " for resource '" + string + "' failed.", acf2);
                }
            }
            dea2.uaq = deaArray;
        }
        return dea2;
    }

    private List agi(Node node) {
        ArrayList arrayList = ner.dwb(2);
        List list = lrq.aac("SFItem", node);
        if (!list.isEmpty()) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                try {
                    dea dea2 = this.aad((Node)list.get(i), false);
                    arrayList.add(dea2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of randomitem " + i + " failed.", acf2);
                }
            }
        }
        return arrayList;
    }
}

