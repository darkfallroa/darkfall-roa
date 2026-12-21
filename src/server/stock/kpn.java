// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class kpn {
    hhc bi = new hhc(0, 1);
    private Map jSJ = kvs.cgz();
    private Map kGp = kvs.cgz();
    private List jSI = kvs.cgy();
    private boolean kGq;
    private String kGr;

    public void R() {
        Document document;
        block3: {
            if (this.kGq) {
                this.kGr = "\n--- Results for RandomNames SFFile Parsing ---\n";
            }
            document = null;
            try {
                document = jqv.pK("xml-files/client/cc_config/cc_names.xml");
            }
            catch (kfc kfc2) {
                if (!this.kGq) break block3;
                this.kGr = this.kGr + "\n" + kfc2;
                return;
            }
        }
        this.q(document, "cc_names.xml");
    }

    private void q(Document document, String string) {
        Node node = jqv.f("XML", document);
        if (node == null) assert (false);
        hhc hhc2 = jqv.t(document);
        if (hhc2.equals(this.bi)) {
            this.eA(node);
            this.eB(node);
            this.eC(node);
        }
    }

    private void eA(Node node) {
        this.jSJ.clear();
        Node node2 = null;
        node2 = jqv.f("Phonemes", node);
        NodeList nodeList = node2.getChildNodes();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (!node2.getNodeName().equals("Phoneme")) continue;
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem("Name");
            if (node3 == null) {
                assert (false);
                return;
            }
            String string = node3.getNodeValue();
            List list = jqv.h("Item", node2);
            ArrayList arrayList = kvs.cgy();
            for (Node node4 : list) {
                namedNodeMap = node4.getAttributes();
                node3 = namedNodeMap.getNamedItem("Value");
                if (node3 == null) {
                    assert (false);
                    return;
                }
                String string2 = node3.getNodeValue();
                arrayList.add(string2);
            }
            if (arrayList.isEmpty()) continue;
            this.jSJ.put(string, arrayList);
        }
    }

    private void eB(Node node) {
        this.kGp.clear();
        Node node2 = null;
        node2 = jqv.f("Templates", node);
        NodeList nodeList = node2.getChildNodes();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (!node2.getNodeName().equals("Template")) continue;
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem("Name");
            if (node3 == null) {
                assert (false);
                return;
            }
            String string = node3.getNodeValue();
            List list = jqv.h("Part", node2);
            ArrayList arrayList = kvs.cgy();
            for (Node node4 : list) {
                wk wk2 = new wk();
                namedNodeMap = node4.getAttributes();
                node3 = namedNodeMap.getNamedItem("Index");
                assert (node3 != null);
                int n2 = Integer.parseInt(node3.getNodeValue());
                wk2.setIndex(n2);
                node3 = namedNodeMap.getNamedItem("Type");
                assert (node3 != null);
                String string2 = node3.getNodeValue();
                wk2.setType(string2);
                List list2 = (List)this.jSJ.get(string2);
                if (list2 == null) {
                    // empty if block
                }
                node3 = namedNodeMap.getNamedItem("Capital");
                assert (node3 != null);
                wk2.ae(Boolean.parseBoolean(node3.getNodeValue()));
                arrayList.add(wk2);
            }
            if (arrayList.isEmpty()) continue;
            Collections.sort(arrayList);
            kgg kgg2 = new kgg();
            kgg2.setName(string);
            kgg2.be(arrayList);
            this.kGp.put(string, kgg2);
        }
    }

    private void eC(Node node) {
        this.jSI.clear();
        Node node2 = null;
        node2 = jqv.f("Definitions", node);
        NodeList nodeList = node2.getChildNodes();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Object object2;
            node2 = nodeList.item(i2);
            if (!node2.getNodeName().equals("Definition")) continue;
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem("Race");
            if (node3 == null) {
                assert (false);
                return;
            }
            String string = node3.getNodeValue();
            node3 = namedNodeMap.getNamedItem("Type");
            if (node3 == null) {
                assert (false);
                return;
            }
            String string2 = node3.getNodeValue();
            List list = jqv.h("Template", node2);
            ArrayList arrayList = kvs.cgy();
            for (Object object2 : list) {
                namedNodeMap = object2.getAttributes();
                node3 = namedNodeMap.getNamedItem("Name");
                assert (node3 != null);
                arrayList.add(node3.getNodeValue());
            }
            if (arrayList.isEmpty()) continue;
            fne fne2 = new fne();
            fne2.jn(string);
            fne2.setType(string2);
            object2 = kvs.Il(arrayList.size());
            for (String string3 : arrayList) {
                kgg kgg2 = (kgg)this.kGp.get(string3);
                if (kgg2 == null) {
                    if (this.kGq) {
                        this.kGr = this.kGr + "\nTemplate for [" + string3 + "] does not exist!";
                    } else assert (false) : "Template for [" + string3 + "] does not exist!";
                }
                object2.add(kgg2);
            }
            fne2.at((List)object2);
            this.jSI.add(fne2);
        }
    }

    public List cdY() {
        return this.jSI;
    }

    public Map cdZ() {
        return this.jSJ;
    }

    public String cea() {
        return this.kGr;
    }

    public void nY(boolean bl2) {
        this.kGq = bl2;
    }
}

