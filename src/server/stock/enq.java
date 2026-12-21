// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

public class enq {
    private static final hhc ftJ = new hhc(0, 0);
    private static final aej aP = new aej("MB");
    private cze axp = cze.ams();

    public void a(String string, String string2, lkq lkq2) {
        byte[] byArray = this.axp.readConfigurationFile(string);
        if (byArray == null) {
            throw new iyg("Could not read configuration file '" + string + "'");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        InputSource inputSource = new InputSource(byteArrayInputStream);
        Document document = jqv.a(inputSource);
        assert (document != null);
        Node node = this.n(document, string2);
        assert (node != null);
        this.b(document, ftJ);
        this.a(node, lkq2);
    }

    private void a(Node node, lkq lkq2) {
        NodeList nodeList = node.getChildNodes();
        int n2 = nodeList.getLength();
        block14: for (int i2 = 0; i2 < n2; ++i2) {
            Node node2 = nodeList.item(i2);
            short s2 = node2.getNodeType();
            switch (s2) {
                case 3: {
                    continue block14;
                }
                case 1: {
                    break;
                }
                case 8: {
                    continue block14;
                }
                case 2: {
                    assert (false);
                    continue block14;
                }
                case 4: {
                    assert (false);
                    continue block14;
                }
                case 5: {
                    assert (false);
                    continue block14;
                }
                case 6: {
                    assert (false);
                    continue block14;
                }
                case 7: {
                    assert (false);
                    continue block14;
                }
                case 9: {
                    assert (false);
                    continue block14;
                }
                case 10: {
                    assert (false);
                    continue block14;
                }
                case 11: {
                    assert (false);
                    continue block14;
                }
                case 12: {
                    assert (false);
                    continue block14;
                }
                default: {
                    assert (false);
                    continue block14;
                }
            }
            String string = node2.getNodeName();
            if (string.equalsIgnoreCase("VersionInformation")) continue;
            lkq lkq3 = new lkq(string);
            lkq2.add(lkq3);
            this.b(node2, lkq3);
            this.a(node2, lkq3);
        }
    }

    private void b(Node node, lkq lkq2) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        block3: for (int i2 = 0; i2 < namedNodeMap.getLength(); ++i2) {
            lkq lkq3;
            Node node2 = namedNodeMap.item(i2);
            short s2 = node2.getNodeType();
            switch (s2) {
                case 2: {
                    break;
                }
                default: {
                    assert (false);
                    continue block3;
                }
            }
            String string = node2.getNodeName();
            String string2 = node2.getNodeValue();
            if (string.equals("Value") && namedNodeMap.getLength() == 1) {
                lkq3 = new lkq(string2);
                lkq2.add(lkq3);
                continue;
            }
            lkq3 = new lkq(string);
            lkq lkq4 = new lkq(string2);
            lkq2.add(lkq3);
            lkq3.add(lkq4);
        }
    }

    private void b(Document document, hhc hhc2) {
        NodeList nodeList = document.getElementsByTagName("VersionInformation");
        if (nodeList == null || nodeList.getLength() == 0) {
            throw new ely("VersionInformation");
        }
        if (nodeList.getLength() > 1) {
            throw new kfc("multiple version nodes");
        }
        hhc hhc3 = jqv.dY(nodeList.item(0));
        assert (hhc3 != null);
        if (!hhc2.b(hhc3)) {
            throw new iws(hhc2, hhc3);
        }
    }

    private Node n(Document document, String string) {
        Node node = null;
        NodeList nodeList = document.getChildNodes();
        block14: for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Node node2 = nodeList.item(i2);
            short s2 = node2.getNodeType();
            switch (s2) {
                case 8: {
                    continue block14;
                }
                case 1: {
                    break;
                }
                case 2: {
                    assert (false);
                    continue block14;
                }
                case 3: {
                    assert (false);
                    continue block14;
                }
                case 4: {
                    assert (false);
                    continue block14;
                }
                case 5: {
                    assert (false);
                    continue block14;
                }
                case 6: {
                    assert (false);
                    continue block14;
                }
                case 7: {
                    assert (false);
                    continue block14;
                }
                case 9: {
                    assert (false);
                    continue block14;
                }
                case 10: {
                    assert (false);
                    continue block14;
                }
                case 11: {
                    assert (false);
                    continue block14;
                }
                case 12: {
                    assert (false);
                    continue block14;
                }
                default: {
                    assert (false);
                    continue block14;
                }
            }
            if (!node2.getNodeName().equalsIgnoreCase(string)) continue;
            if (node != null) {
                aP.error("multiple root nodes!");
            }
            node = node2;
        }
        if (node == null) {
            throw new ely(string);
        }
        return node;
    }
}

