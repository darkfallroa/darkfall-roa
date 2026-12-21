// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.helpers.DefaultHandler;

public class lrt {
    private static final nmk benz = new nmk(0, 0);
    private static final nhw beoa = new nhw("MB");
    private nsf agw = nsf.sum();
    SAXParserFactory beob = SAXParserFactory.newInstance();

    public void aaa(String string, nkg nkg2) {
        byte[] byArray = this.agw.readConfigurationFile(string);
        if (byArray == null) {
            throw new acf("Could not read configuration file '" + string + "'");
        }
        this.aaa(byArray, nkg2);
    }

    public void aaa(byte[] byArray, nkg nkg2) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        InputSource inputSource = new InputSource(byteArrayInputStream);
        SAXParser sAXParser = this.beob.newSAXParser();
        lro lro2 = new lro(nkg2);
        sAXParser.parse(inputSource, (DefaultHandler)lro2);
    }

    public void aab(String string, nkg nkg2) {
        byte[] byArray = Files.readAllBytes(Paths.get(string, new String[0]));
        this.aaa(byArray, nkg2);
    }

    public void aaa(String string, String string2, nkg nkg2) {
        byte[] byArray = this.agw.readConfigurationFile(string);
        if (byArray == null) {
            throw new acf("Could not read configuration file '" + string + "'");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        InputSource inputSource = new InputSource(byteArrayInputStream);
        Document document = lrq.aaa(inputSource);
        assert (document != null);
        Node node = this.aad(document, string2);
        assert (node != null);
        this.aac(document, benz);
        this.aaa(node, nkg2);
    }

    private void aaa(Node node, nkg nkg2) {
        NodeList nodeList = node.getChildNodes();
        int n = nodeList.getLength();
        block14: for (int i = 0; i < n; ++i) {
            Node node2 = nodeList.item(i);
            short s = node2.getNodeType();
            switch (s) {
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
            nkg nkg3 = new nkg(string);
            nkg2.add(nkg3);
            this.aab(node2, nkg3);
            this.aaa(node2, nkg3);
        }
    }

    private void aab(Node node, nkg nkg2) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        block3: for (int i = 0; i < namedNodeMap.getLength(); ++i) {
            nkg nkg3;
            namedNodeMap.item(i);
            Node node2 = namedNodeMap.item(i);
            short s = node2.getNodeType();
            switch (s) {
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
                nkg3 = new nkg(string2);
                nkg2.add(nkg3);
                continue;
            }
            nkg3 = new nkg(string);
            nkg nkg4 = new nkg(string2);
            nkg2.add(nkg3);
            nkg3.add(nkg4);
        }
    }

    private void aac(Document document, nmk nmk2) {
        NodeList nodeList = document.getElementsByTagName("VersionInformation");
        if (nodeList == null || nodeList.getLength() == 0) {
            throw new acm("VersionInformation");
        }
        if (nodeList.getLength() > 1) {
            throw new acn("multiple version nodes");
        }
        nmk nmk3 = lrq.abn(nodeList.item(0));
        assert (nmk3 != null);
        if (!nmk2.aab(nmk3)) {
            throw new acj(nmk2, nmk3);
        }
    }

    private Node aad(Document document, String string) {
        Node node = null;
        NodeList nodeList = document.getChildNodes();
        block14: for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node2 = nodeList.item(i);
            short s = node2.getNodeType();
            switch (s) {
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
                beoa.bro("multiple root nodes!");
            }
            node = node2;
        }
        if (node == null) {
            throw new acm(string);
        }
        return node;
    }
}

