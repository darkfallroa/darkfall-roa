// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class mck {
    public static final hhc ly = new hhc(0, 1, 0);
    private dux ResourceTree = hsj.bvJ();

    public void cwA() {
        String string = "xml-files/server/gamelogicinfo/movableobjectsresourceharvestinginfo.xml";
        if (!kqo.qG("xml-files/server/gamelogicinfo/movableobjectsresourceharvestinginfo.xml")) {
            return;
        }
        try {
            Document document = jqv.pK("xml-files/server/gamelogicinfo/movableobjectsresourceharvestinginfo.xml");
            jqv.c(document, ly);
            Node node = jqv.i("XML", document);
            List list = jqv.h("SFMovableObjectResourceHarvestingInfo", node);
            for (Node node2 : list) {
                String string2 = jqv.e(node2, "ResourceName");
                int n2 = this.ResourceTree.getType(string2);
                if (n2 <= 0) {
                    throw new fwd("Node 'ResourceName' has invalid value :" + string2);
                }
                mci mci2 = new mci();
                mci2.ResourceType = n2;
                Node node3 = jqv.f("Common", node2);
                mci2.lKr.addAll(this.eZ(node3));
                Node node4 = jqv.f("Outer", node2);
                mci2.lKs.addAll(this.eZ(node4));
                Node node5 = jqv.f("Danger", node2);
                mci2.lKt.addAll(this.eZ(node5));
                lji.a(mci2);
            }
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file 'xml-files/server/gamelogicinfo/movableobjectsresourceharvestinginfo.xml' failed.", iyg2);
        }
    }

    protected final List eZ(Node node) {
        Object object;
        int n2;
        int n3;
        ArrayList arrayList = kvs.Il(2);
        List list = jqv.h("SFItem", node);
        if (!list.isEmpty()) {
            n3 = list.size();
            for (n2 = 0; n2 < n3; ++n2) {
                try {
                    object = this.i((Node)list.get(n2), false);
                    arrayList.add(object);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of item " + n2 + " failed.", iyg2);
                }
            }
        }
        if (!(list = jqv.h("SFRandomItem", node)).isEmpty()) {
            n3 = list.size();
            for (n2 = 0; n2 < n3; ++n2) {
                try {
                    object = this.eR((Node)list.get(n2));
                    float f2 = 0.0f;
                    int n4 = object.size();
                    for (int i2 = 0; i2 < n4; ++i2) {
                        imr imr2 = (imr)object.get(i2);
                        f2 += imr2.Probability;
                    }
                    if ((double)f2 <= 0.0 || (double)f2 > 1.0000049999998737) {
                        throw new iyg("ProbabilitySum is invalid: " + f2);
                    }
                    arrayList.add(object);
                    continue;
                }
                catch (iyg iyg3) {
                    throw new iyg("Parsing of randomitem " + n2 + " failed.", iyg3);
                }
            }
        }
        return arrayList;
    }

    protected imr i(Node node, boolean bl2) {
        List list;
        int n2;
        String string = jqv.e(node, "ResourceName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'ResourceName' has invalid value.");
        }
        int n3 = this.ResourceTree.getType(string);
        if (n3 <= 0) {
            throw new fwd("ResourceName '" + string + "' is invalid.");
        }
        imr imr2 = new imr();
        imr2.ResourceType = n3;
        if (jqv.i(node, "Quantity")) {
            n2 = jqv.f(node, "Quantity");
            if (n2 < 1) {
                throw new fwd("Attribute 'Quantity' for resource '" + string + "' has invalid value.");
            }
            imr2.jW = n2;
        } else if (jqv.i(node, "MaxQuantity")) {
            n2 = jqv.f(node, "MaxQuantity");
            if (n2 <= 0) {
                throw new fwd("Attribute 'MaxQuantity' for resource '" + string + "' has invalid value.");
            }
            int n4 = jqv.f(node, "MinQuantity");
            if (n4 < 0) {
                throw new fwd("Attribute 'MinQuantity' for resource '" + string + "' has invalid value.");
            }
            if (n4 > n2) {
                throw new fwd("MinQuantity > MaxQuantity.");
            }
            imr2.eqC = n2;
            imr2.eqB = n4;
        }
        if (!bl2 && jqv.i(node, "Probability")) {
            float f2 = jqv.g(node, "Probability");
            if (f2 <= 0.0f || f2 > 1.0f) {
                throw new fwd("Attribute 'Probability' for resource '" + string + "' has invalid value.");
            }
            imr2.Probability = f2;
        }
        if (!(list = jqv.h("SFItem", node)).isEmpty()) {
            imr[] imrArray = new imr[list.size()];
            int n5 = list.size();
            for (int i2 = 0; i2 < n5; ++i2) {
                try {
                    imrArray[i2] = this.i((Node)list.get(i2), true);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of item " + i2 + " for resource '" + string + "' failed.", iyg2);
                }
            }
            imr2.iXA = imrArray;
        }
        return imr2;
    }

    private List eR(Node node) {
        ArrayList arrayList = kvs.Il(2);
        List list = jqv.h("SFItem", node);
        if (!list.isEmpty()) {
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    imr imr2 = this.i((Node)list.get(i2), false);
                    arrayList.add(imr2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of randomitem " + i2 + " failed.", iyg2);
                }
            }
        }
        return arrayList;
    }
}

