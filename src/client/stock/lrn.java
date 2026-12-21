// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.invoke.CallSite;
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

public class lrn
extends lrq {
    private static final nhw benm = new nhw("MB");

    public List aaa(String string, List list, Map map2, nmk nmk2, String string2) {
        LinkedList<Object> linkedList = new LinkedList<Object>();
        Node node = this.aaa(string, list, nmk2);
        if (node == null) {
            return linkedList;
        }
        if (!node.getNodeName().equalsIgnoreCase(string2)) {
            String string3 = "expected '" + string2 + "' root node, found '" + node.getNodeName() + "'";
            benm.bro(string3);
            list.add(string3);
            return linkedList;
        }
        for (Node node2 = node.getFirstChild(); node2 != null; node2 = node2.getNextSibling()) {
            Object object;
            if (node2.getNodeType() != 1) continue;
            Object object2 = node2.getNodeName();
            bbf bbf2 = (bbf)map2.get(object2);
            if (bbf2 == null) {
                object = "Unknown node: " + (String)object2;
                benm.bro((String)object);
                list.add(object);
                continue;
            }
            object2 = bbf2.cnh();
            object = node2.getAttributes();
            for (int i = 0; i < object.getLength(); ++i) {
                String string4;
                Object object3;
                Node node3 = object.item(i);
                String string5 = node3.getNodeName();
                int n = bbf2.agi(string5);
                if (n == -1) {
                    object3 = "Unknown Attribute: Filename='" + string + "', AttributeName='" + string5 + "', AttributeValue='" + node3.getNodeValue() + "'";
                    benm.bro((String)object3);
                    list.add(object3);
                    continue;
                }
                dao dao2 = ((bbe)object2).cna().aql(n);
                String string6 = node3.getNodeValue();
                try {
                    object3 = dao2.apo(string6);
                }
                catch (Exception exception) {
                    string4 = "Could not parse attribute: Filename='" + string + "', AttributeName='" + string5 + "', AttributeValue='" + node3.getNodeValue() + "': " + exception.toString();
                    benm.bro(string4);
                    list.add(string4);
                    continue;
                }
                int n2 = dao2.aao(object3);
                if (n2 != 0) {
                    string4 = dao2.bmr(n2) + ": Filename='" + string + "', AttributeName='" + string5 + "', AttributeValue='" + node3.getNodeValue() + "'";
                    benm.bro(string4);
                    list.add(string4);
                    continue;
                }
                if (object3 == null) continue;
                ((bbe)object2).aaa(n, object3);
            }
            linkedList.add(object2);
        }
        return linkedList;
    }

    private Node aaa(String string, List list, nmk nmk2) {
        Object object;
        Object object2;
        Document document;
        try {
            document = this.bfu(string);
        }
        catch (Exception exception) {
            String string2 = exception.toString();
            benm.bro(string2);
            list.add(string2);
            return null;
        }
        Node node = null;
        Object object3 = document.getChildNodes();
        for (int i = 0; i < object3.getLength(); ++i) {
            object2 = object3.item(i);
            if (object2.getNodeType() != 1) continue;
            node = object2;
            break;
        }
        if (node == null) {
            object3 = "missing root node";
            benm.bro((String)object3);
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
            benm.bro((String)object);
            list.add(object);
        } else {
            try {
                object = lrn.abn((Node)object3);
            }
            catch (acf acf2) {
                String string3 = "could not parse version node: " + acf2.toString();
                benm.bro(string3);
                list.add(string3);
                return null;
            }
            if (!nmk2.aab((nmk)object)) {
                object2 = "version mismatch: expected " + String.valueOf(nmk2) + ", found " + String.valueOf(object);
                benm.bro((String)object2);
                list.add(object2);
                return null;
            }
            node.removeChild((Node)object3);
        }
        return node;
    }

    private Document bfu(String string) {
        Document document;
        try {
            document = bens.parse(new File(lqq.bfe(string)));
        }
        catch (FileNotFoundException fileNotFoundException) {
            throw new acg(string, fileNotFoundException);
        }
        catch (SAXParseException sAXParseException) {
            throw new acu(string, sAXParseException.getLineNumber(), sAXParseException.getColumnNumber(), sAXParseException.getMessage(), sAXParseException);
        }
        catch (Exception exception) {
            throw new acf(exception);
        }
        return document;
    }

    public List aaa(String string, String string2, String[] stringArray, List[] listArray, bbe[] bbeArray, nmk nmk2) {
        Object object;
        Object object2;
        int n;
        NodeList nodeList;
        assert (stringArray.length == listArray[0].size());
        assert (listArray.length == bbeArray.length);
        assert (!this.ahj(stringArray));
        assert (!this.ahj(listArray));
        assert (!this.ahj(bbeArray));
        LinkedList<CallSite> linkedList = new LinkedList<CallSite>();
        Class[] classArray = new Class[stringArray.length];
        for (int i = 0; i < classArray.length; ++i) {
            classArray[i] = listArray[0].get(i).getClass();
        }
        try {
            nodeList = this.aaa(string, string2, nmk2);
        }
        catch (Exception exception) {
            linkedList.add((CallSite)((Object)(exception.toString() + ": " + exception.getMessage())));
            return linkedList;
        }
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        for (n = 0; n < nodeList.getLength(); ++n) {
            object2 = nodeList.item(n);
            assert (object2.getNodeName().equals(string2));
            object = new ArrayList(stringArray.length);
            for (int i = 0; i < stringArray.length; ++i) {
                Object object3 = null;
                try {
                    object3 = lrn.aaa((Node)object2, stringArray[i], classArray[i]);
                }
                catch (aco aco2) {
                    linkedList.add((CallSite)((Object)(aco2.toString() + ": " + aco2.getMessage())));
                }
                object.add(object3);
            }
            hashMap.put(object, object2);
        }
        for (n = 0; n < listArray.length; ++n) {
            Object object4;
            object2 = listArray[n];
            object = (Node)hashMap.get(object2);
            if (object == null) {
                object4 = new StringBuilder(4096);
                for (int i = 0; i < stringArray.length; ++i) {
                    if (((StringBuilder)object4).length() > 0) {
                        ((StringBuilder)object4).append(", ");
                    }
                    ((StringBuilder)object4).append(stringArray[i]);
                    ((StringBuilder)object4).append("=");
                    ((StringBuilder)object4).append(object2.get(i));
                }
                linkedList.add((CallSite)((Object)("Node Not Found: Filename='" + string + "', NodeType='" + string2 + "': Keyset={" + ((StringBuilder)object4).toString() + "}")));
                continue;
            }
            object4 = bbeArray[n];
            NamedNodeMap namedNodeMap = object.getAttributes();
            for (int i = 0; i < namedNodeMap.getLength(); ++i) {
                String string3;
                Object object5;
                dao dao2;
                int n2;
                Node node = namedNodeMap.item(i);
                String string4 = node.getNodeName();
                int n3 = ((bbe)object4).cna().agi(string4);
                if (n3 == -1) {
                    int n4;
                    for (n4 = 0; n4 < stringArray.length && !stringArray[n4].equalsIgnoreCase(string4); ++n4) {
                    }
                    if (n4 < stringArray.length) continue;
                    linkedList.add((CallSite)((Object)("Unknown Attribute: Filename='" + string + "', NodeType='" + string2 + "': AttributeName='" + string4 + "', AttributeValue='" + node.getNodeValue() + "'")));
                }
                if ((n2 = (dao2 = ((bbe)object4).cna().aql(n3)).aao(object5 = dao2.apo(string3 = node.getNodeValue()))) != 0) {
                    linkedList.add((CallSite)((Object)(dao2.bmr(n2) + ": Filename='" + string + "', NodeType='" + string2 + "':  AttributeName='" + string4 + "', AttributeValue='" + node.getNodeValue() + "'")));
                }
                ((bbe)object4).aaa(n3, object5);
            }
        }
        return linkedList;
    }

    private NodeList aaa(String string, String string2, nmk nmk2) {
        Document document;
        try {
            document = bens.parse(new File(lqq.bfe(string)));
        }
        catch (FileNotFoundException fileNotFoundException) {
            throw new acg(string);
        }
        catch (SAXParseException sAXParseException) {
            throw new acu(string, sAXParseException.getLineNumber(), sAXParseException.getColumnNumber(), sAXParseException.getMessage(), sAXParseException);
        }
        catch (Exception exception) {
            throw new acf(exception);
        }
        Object object = lrn.aab(document);
        if (object == null) {
            throw new acm("VersionInformation");
        }
        if (!nmk2.aab((nmk)object)) {
            throw new acj(nmk2, (nmk)object);
        }
        object = document.getElementsByTagName(string2);
        return object;
    }

    private boolean ahj(Object[] objectArray) {
        for (int i = 0; i < objectArray.length; ++i) {
            if (objectArray[i] != null) continue;
            return true;
        }
        return false;
    }
}

