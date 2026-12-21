// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class lun {
    public static final hhc ly = new hhc(0, 1, 0);

    public void si(String string) {
        if (string == null) {
            throw new cml("FileName is null.");
        }
        try {
            int n2;
            Object object;
            Document document = jqv.pK(string);
            jqv.c(document, ly);
            Map map2 = hsj.bvZ();
            NodeList nodeList = document.getElementsByTagName("SFClass");
            if (nodeList.getLength() != 0) {
                object = null;
                for (n2 = 0; n2 < nodeList.getLength(); ++n2) {
                    try {
                        object = this.eS(nodeList.item(n2));
                        if (map2.containsKey(((bqk)object).getName())) {
                            throw new iyg("A class with name='" + ((bqk)object).getName() + "' already exist in the map.");
                        }
                        map2.put(((bqk)object).getName(), object);
                        map2.put(((bqk)object).Vg(), object);
                        continue;
                    }
                    catch (iyg iyg2) {
                        throw new iyg("Parsing of class " + n2 + " failed.", iyg2);
                    }
                }
            }
            nodeList = document.getElementsByTagName("SFEnumeration");
            if (nodeList.getLength() != 0) {
                object = null;
                for (n2 = 0; n2 < nodeList.getLength(); ++n2) {
                    try {
                        object = this.eU(nodeList.item(n2));
                        if (map2.containsKey(((agi)object).getName())) {
                            throw new iyg("An enumeration with name='" + ((agi)object).getName() + "' already exist in the map.");
                        }
                        map2.put(((agi)object).getName(), object);
                        continue;
                    }
                    catch (iyg iyg3) {
                        throw new iyg("Parsing of enumeration " + n2 + " failed.", iyg3);
                    }
                }
            }
        }
        catch (iyg iyg4) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg4);
        }
    }

    private bqk eS(Node node) {
        List list;
        Node node2 = jqv.i("SFName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFName' has invalid value.");
        }
        node2 = jqv.i("SFPackageName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFPackageName' has invalid value.");
        }
        node2 = jqv.i("SFConstantName", node);
        String string3 = jqv.dJ(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new fwd("Node 'SFPackageName' has invalid value.");
        }
        if (string3.equalsIgnoreCase("NULL")) {
            string3 = null;
        }
        if ((list = jqv.h("SFField", node)).isEmpty()) {
            throw new fwd("No 'SFField' nodes found for class '" + string + "'");
        }
        gor[] gorArray = new gor[list.size()];
        for (int i2 = 0; i2 < gorArray.length; ++i2) {
            gorArray[i2] = this.eT((Node)list.get(i2));
        }
        bqk bqk2 = new bqk();
        bqk2.setName(string);
        bqk2.setPackageName(string2);
        bqk2.el(string3);
        bqk2.a(gorArray);
        return bqk2;
    }

    private gor eT(Node node) {
        Node node2 = jqv.i("SFName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFName' has invalid value.");
        }
        node2 = jqv.i("SFValueName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFValueName' has invalid value.");
        }
        int n2 = lsq.se(string2);
        if (n2 <= 0) {
            throw new fwd("ValueName '" + string2 + "' is invalid.");
        }
        node2 = jqv.i("SFConstraintName", node);
        String string3 = jqv.dJ(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new fwd("Node 'SFConstraintName' has invalid value.");
        }
        int n3 = lsq.sf(string3);
        if (n3 <= 0) {
            throw new fwd("ConstraintName '" + string3 + "' is invalid.");
        }
        gor gor2 = new gor();
        gor2.setName(string);
        gor2.dG(n2);
        gor2.wR(n3);
        return gor2;
    }

    private agi eU(Node node) {
        Node node2 = jqv.i("SFName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFName' has invalid value.");
        }
        node2 = jqv.i("SFClassName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFClassName' has invalid value.");
        }
        node2 = jqv.i("SFValueName", node);
        String string3 = jqv.dJ(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new fwd("Node 'SFValueName' has invalid value.");
        }
        int n2 = lsq.se(string3);
        if (n2 <= 0) {
            throw new fwd("ValueName '" + string3 + "' is invalid.");
        }
        if (n2 != 1 && n2 != 4 && n2 != 6) {
            throw new fwd("ValueName '" + string3 + "' is invalid.");
        }
        List list = jqv.h("SFEnumerationItem", node);
        if (list.isEmpty()) {
            throw new fwd("No 'SFEnumerationItem' nodes found for enumeration '" + string + "'");
        }
        lgh[] lghArray = new lgh[list.size()];
        for (int i2 = 0; i2 < lghArray.length; ++i2) {
            lghArray[i2] = this.eV((Node)list.get(i2));
        }
        agi agi2 = new agi();
        agi2.setName(string);
        agi2.setClassName(string2);
        agi2.dG(n2);
        agi2.a(lghArray);
        return agi2;
    }

    private lgh eV(Node node) {
        Node node2 = jqv.i("SFName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFName' has invalid value.");
        }
        node2 = jqv.i("SFValue", node);
        int n2 = jqv.dO(node2);
        if (n2 < 0) {
            throw new fwd("Node 'SFValue' has invalid value.");
        }
        lgh lgh2 = new lgh();
        lgh2.setName(string);
        lgh2.setValue(n2);
        return lgh2;
    }
}

