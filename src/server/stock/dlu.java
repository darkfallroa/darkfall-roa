// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXParseException;

public class dlu
extends jqv {
    private static final aej aP = new aej("MB");

    public List a(String string, List list, Map map2, hhc hhc2, String string2) {
        LinkedList<Object> linkedList = new LinkedList<Object>();
        Node node = this.a(string, list, hhc2);
        if (node == null) {
            return linkedList;
        }
        if (!node.getNodeName().equalsIgnoreCase(string2)) {
            String string3 = "expected '" + string2 + "' root node, found '" + node.getNodeName() + "'";
            aP.error(string3);
            list.add(string3);
            return linkedList;
        }
        for (Node node2 = node.getFirstChild(); node2 != null; node2 = node2.getNextSibling()) {
            Object object;
            if (node2.getNodeType() != 1) continue;
            Object object2 = node2.getNodeName();
            ahr ahr2 = (ahr)map2.get(object2);
            if (ahr2 == null) {
                object = "Unknown node: " + (String)object2;
                aP.error((String)object);
                list.add(object);
                continue;
            }
            object2 = ahr2.wf();
            object = node2.getAttributes();
            for (int i2 = 0; i2 < object.getLength(); ++i2) {
                String string4;
                Object object3;
                Node node3 = object.item(i2);
                String string5 = node3.getNodeName();
                int n2 = ahr2.bX(string5);
                if (n2 == -1) {
                    object3 = "Unknown Attribute: Filename='" + string + "', AttributeName='" + string5 + "', AttributeValue='" + node3.getNodeValue() + "'";
                    aP.error((String)object3);
                    list.add(object3);
                    continue;
                }
                ezp ezp2 = ((cz)object2).bz().dM(n2);
                String string6 = node3.getNodeValue();
                try {
                    object3 = ezp2.iI(string6);
                }
                catch (Exception exception) {
                    string4 = "Could not parse attribute: Filename='" + string + "', AttributeName='" + string5 + "', AttributeValue='" + node3.getNodeValue() + "': " + exception.toString();
                    aP.error(string4);
                    list.add(string4);
                    continue;
                }
                int n3 = ezp2.W(object3);
                if (n3 != 0) {
                    string4 = ezp2.se(n3) + ": Filename='" + string + "', AttributeName='" + string5 + "', AttributeValue='" + node3.getNodeValue() + "'";
                    aP.error(string4);
                    list.add(string4);
                    continue;
                }
                if (object3 == null) continue;
                ((cz)object2).a(n2, object3);
            }
            linkedList.add(object2);
        }
        return linkedList;
    }

    private Node a(String string, List list, hhc hhc2) {
        Object object;
        Object object2;
        Document document;
        try {
            document = this.gD(string);
        }
        catch (Exception exception) {
            String string2 = exception.toString();
            aP.error(string2);
            list.add(string2);
            return null;
        }
        Node node = null;
        Object object3 = document.getChildNodes();
        for (int i2 = 0; i2 < object3.getLength(); ++i2) {
            object2 = object3.item(i2);
            if (object2.getNodeType() != 1) continue;
            node = object2;
            break;
        }
        if (node == null) {
            object3 = "missing root node";
            aP.error((String)object3);
            list.add(object3);
            return null;
        }
        object3 = null;
        for (object = node.getFirstChild(); object != null; object = object.getNextSibling()) {
            if (object.getNodeType() != 1 || !object.getNodeName().equalsIgnoreCase("VersionInformation")) continue;
            object3 = object;
            break;
        }
        if (object3 == null) {
            object = "no <VersionInformation> node!";
            aP.error((String)object);
            list.add(object);
        } else {
            try {
                object = dlu.dY((Node)object3);
            }
            catch (iyg iyg2) {
                String string3 = "could not parse version node: " + iyg2.toString();
                aP.error(string3);
                list.add(string3);
                return null;
            }
            if (!hhc2.b((hhc)object)) {
                object2 = "version mismatch: expected " + hhc2 + ", found " + object;
                aP.error((String)object2);
                list.add(object2);
                return null;
            }
            node.removeChild((Node)object3);
        }
        return node;
    }

    private Document gD(String string) {
        Document document;
        try {
            document = jOk.parse(new File(kqo.qM(string)));
        }
        catch (FileNotFoundException fileNotFoundException) {
            throw new ipo(string, fileNotFoundException);
        }
        catch (SAXParseException sAXParseException) {
            throw new aco(string, sAXParseException.getLineNumber(), sAXParseException.getColumnNumber(), sAXParseException.getMessage(), sAXParseException);
        }
        catch (Exception exception) {
            throw new iyg(exception);
        }
        return document;
    }

    public List a(String string, String string2, String[] stringArray, List[] listArray, cz[] czArray, hhc hhc2) {
        Object object;
        Object object2;
        int n2;
        NodeList nodeList;
        assert (stringArray.length == listArray[0].size());
        assert (listArray.length == czArray.length);
        assert (!this.H(stringArray));
        assert (!this.H(listArray));
        assert (!this.H(czArray));
        LinkedList<String> linkedList = new LinkedList<String>();
        Class[] classArray = new Class[stringArray.length];
        for (int i2 = 0; i2 < classArray.length; ++i2) {
            classArray[i2] = listArray[0].get(i2).getClass();
        }
        try {
            nodeList = this.a(string, string2, hhc2);
        }
        catch (Exception exception) {
            linkedList.add(exception.toString() + ": " + exception.getMessage());
            return linkedList;
        }
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        for (n2 = 0; n2 < nodeList.getLength(); ++n2) {
            object2 = nodeList.item(n2);
            assert (object2.getNodeName().equals(string2));
            object = new ArrayList(stringArray.length);
            for (int i3 = 0; i3 < stringArray.length; ++i3) {
                Object object3 = null;
                try {
                    object3 = dlu.a((Node)object2, stringArray[i3], classArray[i3]);
                }
                catch (arb arb2) {
                    linkedList.add(arb2.toString() + ": " + arb2.getMessage());
                }
                object.add(object3);
            }
            hashMap.put(object, object2);
        }
        for (n2 = 0; n2 < listArray.length; ++n2) {
            Object object4;
            object2 = listArray[n2];
            object = (Node)hashMap.get(object2);
            if (object == null) {
                object4 = new StringBuilder(4096);
                for (int i4 = 0; i4 < stringArray.length; ++i4) {
                    if (((StringBuilder)object4).length() > 0) {
                        ((StringBuilder)object4).append(", ");
                    }
                    ((StringBuilder)object4).append(stringArray[i4]);
                    ((StringBuilder)object4).append("=");
                    ((StringBuilder)object4).append(object2.get(i4));
                }
                linkedList.add("Node Not Found: Filename='" + string + "', NodeType='" + string2 + "': Keyset={" + ((StringBuilder)object4).toString() + "}");
                continue;
            }
            object4 = czArray[n2];
            NamedNodeMap namedNodeMap = object.getAttributes();
            for (int i5 = 0; i5 < namedNodeMap.getLength(); ++i5) {
                String string3;
                Object object5;
                ezp ezp2;
                int n3;
                Node node = namedNodeMap.item(i5);
                String string4 = node.getNodeName();
                int n4 = ((cz)object4).bz().bX(string4);
                if (n4 == -1) {
                    int n5;
                    for (n5 = 0; n5 < stringArray.length && !stringArray[n5].equalsIgnoreCase(string4); ++n5) {
                    }
                    if (n5 < stringArray.length) continue;
                    linkedList.add("Unknown Attribute: Filename='" + string + "', NodeType='" + string2 + "': AttributeName='" + string4 + "', AttributeValue='" + node.getNodeValue() + "'");
                }
                if ((n3 = (ezp2 = ((cz)object4).bz().dM(n4)).W(object5 = ezp2.iI(string3 = node.getNodeValue()))) != 0) {
                    linkedList.add(ezp2.se(n3) + ": Filename='" + string + "', NodeType='" + string2 + "':  AttributeName='" + string4 + "', AttributeValue='" + node.getNodeValue() + "'");
                }
                ((cz)object4).a(n4, object5);
            }
        }
        return linkedList;
    }

    private NodeList a(String string, String string2, hhc hhc2) {
        Document document;
        try {
            document = jOk.parse(new File(kqo.qM(string)));
        }
        catch (FileNotFoundException fileNotFoundException) {
            throw new ipo(string);
        }
        catch (SAXParseException sAXParseException) {
            throw new aco(string, sAXParseException.getLineNumber(), sAXParseException.getColumnNumber(), sAXParseException.getMessage(), sAXParseException);
        }
        catch (Exception exception) {
            throw new iyg(exception);
        }
        Object object = dlu.t(document);
        if (object == null) {
            throw new ely("VersionInformation");
        }
        if (!hhc2.b((hhc)object)) {
            throw new iws(hhc2, (hhc)object);
        }
        object = document.getElementsByTagName(string2);
        return object;
    }

    private boolean H(Object[] objectArray) {
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            if (objectArray[i2] != null) continue;
            return true;
        }
        return false;
    }
}

