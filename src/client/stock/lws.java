// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFGamelogicInfo;

public class lws {
    public static final nmk bijc = new nmk(0, 1, 0);

    public void bjl(String string) {
        if (string == null) {
            throw new ach("FileName is null.");
        }
        try {
            int n;
            Object object;
            Document document = lrq.bfw(string);
            lrq.aaa(document, bijc);
            Map map2 = SFGamelogicInfo.scn();
            NodeList nodeList = document.getElementsByTagName("SFClass");
            if (nodeList.getLength() != 0) {
                object = null;
                for (n = 0; n < nodeList.getLength(); ++n) {
                    try {
                        object = this.ahf(nodeList.item(n));
                        if (map2.containsKey(((dyl)object).getName())) {
                            throw new acf("A class with name='" + ((dyl)object).getName() + "' already exist in the map.");
                        }
                        map2.put(((dyl)object).getName(), object);
                        map2.put(((dyl)object).kek(), object);
                        continue;
                    }
                    catch (acf acf2) {
                        throw new acf("Parsing of class " + n + " failed.", acf2);
                    }
                }
            }
            nodeList = document.getElementsByTagName("SFEnumeration");
            if (nodeList.getLength() != 0) {
                object = null;
                for (n = 0; n < nodeList.getLength(); ++n) {
                    try {
                        object = this.ahh(nodeList.item(n));
                        if (map2.containsKey(((dym)object).getName())) {
                            throw new acf("An enumeration with name='" + ((dym)object).getName() + "' already exist in the map.");
                        }
                        map2.put(((dym)object).getName(), object);
                        continue;
                    }
                    catch (acf acf3) {
                        throw new acf("Parsing of enumeration " + n + " failed.", acf3);
                    }
                }
            }
        }
        catch (acf acf4) {
            throw new acf("Parsing of file '" + string + "' failed.", acf4);
        }
    }

    private dyl ahf(Node node) {
        List list;
        Node node2 = lrq.aad("SFName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFName' has invalid value.");
        }
        node2 = lrq.aad("SFPackageName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFPackageName' has invalid value.");
        }
        node2 = lrq.aad("SFConstantName", node);
        String string3 = lrq.aay(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new aci("Node 'SFPackageName' has invalid value.");
        }
        if (string3.equalsIgnoreCase("NULL")) {
            string3 = null;
        }
        if ((list = lrq.aac("SFField", node)).isEmpty()) {
            throw new aci("No 'SFField' nodes found for class '" + string + "'");
        }
        dyp[] dypArray = new dyp[list.size()];
        for (int i = 0; i < dypArray.length; ++i) {
            dypArray[i] = this.ahg((Node)list.get(i));
        }
        dyl dyl2 = new dyl();
        dyl2.setName(string);
        dyl2.asu(string2);
        dyl2.asv(string3);
        dyl2.aaa(dypArray);
        return dyl2;
    }

    private dyp ahg(Node node) {
        Node node2 = lrq.aad("SFName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFName' has invalid value.");
        }
        node2 = lrq.aad("SFValueName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFValueName' has invalid value.");
        }
        int n = dyq.asy(string2);
        if (n <= 0) {
            throw new aci("ValueName '" + string2 + "' is invalid.");
        }
        node2 = lrq.aad("SFConstraintName", node);
        String string3 = lrq.aay(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new aci("Node 'SFConstraintName' has invalid value.");
        }
        int n2 = dyq.asz(string3);
        if (n2 <= 0) {
            throw new aci("ConstraintName '" + string3 + "' is invalid.");
        }
        dyp dyp2 = new dyp();
        dyp2.setName(string);
        dyp2.cgk(n);
        dyp2.cgl(n2);
        return dyp2;
    }

    private dym ahh(Node node) {
        Node node2 = lrq.aad("SFName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFName' has invalid value.");
        }
        node2 = lrq.aad("SFClassName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFClassName' has invalid value.");
        }
        node2 = lrq.aad("SFValueName", node);
        String string3 = lrq.aay(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new aci("Node 'SFValueName' has invalid value.");
        }
        int n = dyq.asy(string3);
        if (n <= 0) {
            throw new aci("ValueName '" + string3 + "' is invalid.");
        }
        if (n != 1 && n != 4 && n != 6) {
            throw new aci("ValueName '" + string3 + "' is invalid.");
        }
        List list = lrq.aac("SFEnumerationItem", node);
        if (list.isEmpty()) {
            throw new aci("No 'SFEnumerationItem' nodes found for enumeration '" + string + "'");
        }
        dyo[] dyoArray = new dyo[list.size()];
        for (int i = 0; i < dyoArray.length; ++i) {
            dyoArray[i] = this.ahi((Node)list.get(i));
        }
        dym dym2 = new dym();
        dym2.setName(string);
        dym2.asw(string2);
        dym2.cgk(n);
        dym2.aaa(dyoArray);
        return dym2;
    }

    private dyo ahi(Node node) {
        Node node2 = lrq.aad("SFName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFName' has invalid value.");
        }
        node2 = lrq.aad("SFValue", node);
        int n = lrq.abd(node2);
        if (n < 0) {
            throw new aci("Node 'SFValue' has invalid value.");
        }
        dyo dyo2 = new dyo();
        dyo2.setName(string);
        dyo2.setValue(n);
        return dyo2;
    }
}

