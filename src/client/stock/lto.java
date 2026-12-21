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

public class lto {
    nmk hlo = new nmk(0, 1);
    private final Map bhuy = ner.rzk();
    private final Map bhuz = ner.rzk();
    private final List bhva = ner.rzj();
    private boolean bhvb;
    private String bhvc;

    public void qoa() {
        Document document;
        block3: {
            if (this.bhvb) {
                this.bhvc = "\n--- Results for RandomNames SFFile Parsing ---\n";
            }
            document = null;
            try {
                document = lrq.bfw("xml-files/client/cc_config/cc_names.xml");
            }
            catch (acn acn2) {
                if (!this.bhvb) break block3;
                this.bhvc = this.bhvc + "\n" + String.valueOf(acn2);
                return;
            }
        }
        this.aaj(document, "cc_names.xml");
    }

    private void aaj(Document document, String string) {
        Node node = lrq.aaa("XML", (Node)document);
        if (node == null) assert (false);
        nmk nmk2 = lrq.aab(document);
        if (nmk2.equals(this.hlo)) {
            this.adp(node);
            this.adq(node);
            this.adr(node);
        }
    }

    private void adp(Node node) {
        this.bhuy.clear();
        Node node2 = null;
        node2 = lrq.aaa("Phonemes", node);
        NodeList nodeList = node2.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (!node2.getNodeName().equals("Phoneme")) continue;
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem("Name");
            if (node3 == null) {
                assert (false);
                return;
            }
            String string = node3.getNodeValue();
            List list = lrq.aac("Item", node2);
            ArrayList arrayList = ner.rzj();
            for (Node node4 : list) {
                namedNodeMap = node4.getAttributes();
                node3 = namedNodeMap.getNamedItem("Value");
                if (node3 == null) {
                    assert (false);
                    return;
                }
                String string2 = node3.getNodeValue();
                arrayList.add(new nmc(string2));
            }
            if (arrayList.isEmpty()) continue;
            this.bhuy.put(string, arrayList);
        }
    }

    private void adq(Node node) {
        this.bhuz.clear();
        Node node2 = null;
        node2 = lrq.aaa("Templates", node);
        NodeList nodeList = node2.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (!node2.getNodeName().equals("Template")) continue;
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem("Name");
            if (node3 == null) {
                assert (false);
                return;
            }
            String string = node3.getNodeValue();
            List list = lrq.aac("Part", node2);
            ArrayList arrayList = ner.rzj();
            for (Node node4 : list) {
                ntc ntc2 = new ntc();
                namedNodeMap = node4.getAttributes();
                node3 = namedNodeMap.getNamedItem("Index");
                assert (node3 != null);
                int n = Integer.parseInt(node3.getNodeValue());
                ntc2.dbl(n);
                node3 = namedNodeMap.getNamedItem("Type");
                assert (node3 != null);
                String string2 = node3.getNodeValue();
                ntc2.bum(string2);
                List list2 = (List)this.bhuy.get(string2);
                if (list2 == null) {
                    // empty if block
                }
                node3 = namedNodeMap.getNamedItem("Capital");
                assert (node3 != null);
                ntc2.bqh(Boolean.parseBoolean(node3.getNodeValue()));
                arrayList.add(ntc2);
            }
            if (arrayList.isEmpty()) continue;
            Collections.sort(arrayList);
            ntb ntb2 = new ntb();
            ntb2.setName(string);
            ntb2.afs(arrayList);
            this.bhuz.put(string, ntb2);
        }
    }

    private void adr(Node node) {
        this.bhva.clear();
        Node node2 = null;
        node2 = lrq.aaa("Definitions", node);
        NodeList nodeList = node2.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Object object2;
            node2 = nodeList.item(i);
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
            List list = lrq.aac("Template", node2);
            ArrayList arrayList = ner.rzj();
            for (Object object2 : list) {
                namedNodeMap = object2.getAttributes();
                node3 = namedNodeMap.getNamedItem("Name");
                assert (node3 != null);
                arrayList.add(node3.getNodeValue());
            }
            if (arrayList.isEmpty()) continue;
            nta nta2 = new nta();
            nta2.bul(string);
            nta2.bum(string2);
            object2 = ner.dwb(arrayList.size());
            for (String string3 : arrayList) {
                ntb ntb2 = (ntb)this.bhuz.get(string3);
                if (ntb2 == null) {
                    if (this.bhvb) {
                        this.bhvc = this.bhvc + "\nTemplate for [" + string3 + "] does not exist!";
                    } else assert (false) : "Template for [" + string3 + "] does not exist!";
                }
                object2.add(ntb2);
            }
            nta2.afr((List)object2);
            this.bhva.add(nta2);
        }
    }

    public List qob() {
        return this.bhva;
    }

    public Map qoc() {
        return this.bhuy;
    }

    public String qod() {
        return this.bhvc;
    }

    public void bjc(boolean bl) {
        this.bhvb = bl;
    }
}

