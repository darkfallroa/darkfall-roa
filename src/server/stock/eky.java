// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class eky {
    private Map dGv = kvs.cgz();
    private int dGx = 0;
    private double fqC = 0.0;
    private SFVector3 fqD = new SFVector3();
    private boolean fqE = false;

    private SFGUID qB(int n2) {
        return lp.hR().aO(n2).aVQ();
    }

    public List a(jtz[] jtzArray, double d2, SFVector3 sFVector3) {
        this.fqD = sFVector3;
        ArrayList arrayList = kvs.cgy();
        this.fqC = d2;
        dkh.c(0, this.getClass().getName(), "Starting Multiplying Coords");
        for (int i2 = 0; i2 < jtzArray.length; ++i2) {
            arrayList.addAll(this.S(jtzArray[i2]));
        }
        dkh.c(0, this.getClass().getName(), "Finished Multiplying Coords. Found [" + this.dGx + "] OSGUID Conflicts");
        return arrayList;
    }

    private List S(jtz jtz2) {
        ArrayList arrayList = kvs.cgy();
        assert (this.fqC > 0.0) : "Cannot multiply with null or less!";
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
        }
        if (document != null) {
            SFGUID sFGUID = this.n(document);
            if (sFGUID != null) {
                dkh.c(0, this.getClass().getName(), "Adding OSGUID " + sFGUID + " and file [" + jtz2 + "] to Map");
                int n2 = sFGUID.getObjectSpaceGUID();
                while (this.dGv.containsKey(sFGUID)) {
                    sFGUID = this.qB(++n2);
                    dkh.c(0, this.getClass().getName(), "Found DUPE for: OSGUID " + sFGUID + " and file [" + jtz2 + "] to Map");
                    ++this.dGx;
                }
                this.dGv.put(sFGUID, jtz2);
                if (this.dGx > 0) {
                    this.d(document, sFGUID);
                }
                this.a(document, arrayList, "Position");
                this.a(document, arrayList, "TargetPosition");
                this.a(document, arrayList, "SourcePosition");
                this.a(jtz2, document);
            } else {
                dkh.c(5, this.getClass().getName(), "Not ObjectSpace Processing file[" + jtz2 + "] anyway. Rescaling but not moving positions");
                this.a(document, arrayList, "Position");
                this.a(document, arrayList, "TargetPosition");
                this.a(document, arrayList, "SourcePosition");
                this.a(jtz2, document);
            }
        } else {
            dkh.c(5, this.getClass().getName(), "Could not parse SFFile[" + jtz2 + "]. Document returned was NULL");
        }
        return arrayList;
    }

    private void a(Document document, List list, String string) {
        Node node;
        Object object;
        NodeList nodeList = document.getElementsByTagName(string);
        if (nodeList != null && nodeList.getLength() != 0) {
            object = null;
            node = null;
            double d2 = 0.0;
            Node node2 = null;
            double d3 = this.fqD.x;
            double d4 = this.fqD.y;
            double d5 = this.fqD.z;
            double d6 = 0.0;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                object = nodeList.item(i2);
                node2 = jqv.f("SFVector3", (Node)object);
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("X");
                d6 = d2 = (double)Float.parseFloat(node.getNodeValue());
                d2 += d3;
                node.setNodeValue(Float.toString((float)(d2 *= this.fqC)));
                node = namedNodeMap.getNamedItem("Y");
                d2 = Float.parseFloat(node.getNodeValue());
                d2 += d4;
                node.setNodeValue(Float.toString((float)(d2 *= this.fqC)));
                node = namedNodeMap.getNamedItem("Z");
                d6 = d2 = (double)Float.parseFloat(node.getNodeValue());
                d2 += d5;
                node.setNodeValue(Float.toString((float)(d2 *= this.fqC)));
            }
        }
        if ((object = document.getElementsByTagName("SFWorldMeshObject")) != null && object.getLength() != 0) {
            node = null;
            izh izh2 = null;
            int n3 = object.getLength();
            for (int i3 = 0; i3 < n3; ++i3) {
                node = object.item(i3);
                hjh hjh2 = new hjh(bvd.cUO);
                izh2 = hjh2.ch(node);
                list.add(izh2);
            }
        }
    }

    private void d(Document document, SFGUID sFGUID) {
        boolean bl2 = false;
        if (document != null) {
            Node node = jqv.c("ObjectSpaceGuid", document);
            if (node != null) {
                node = this.bm(node);
                node.setNodeValue(Integer.toString(sFGUID.getObjectSpaceGUID()));
            } else {
                dkh.c(0, this.getClass().getName(), "No ObjectSpaceGuid node found");
            }
        }
    }

    public Node bm(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFInteger")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
            dkh.print("SFXMLFileParser: Did not find SFInteger Node for: " + node.getNodeName() + " !");
        }
        return null;
    }

    private SFGUID n(Document document) {
        SFGUID sFGUID = null;
        int n2 = 0;
        if (document != null) {
            Node node = jqv.c("ObjectSpaceGuid", document);
            if (node != null) {
                n2 = jqv.dO(node);
                sFGUID = this.qB(n2);
            } else {
                dkh.c(0, this.getClass().getName(), "No ObjectSpaceGuid node found");
            }
        }
        return sFGUID;
    }

    private void a(jtz jtz2, Document document) {
        if (!this.fqE) {
            boolean bl2;
            String string = jtz2.getParent();
            String string2 = jtz2.getName();
            String string3 = string + "/" + "wb-scaled/";
            jtz jtz3 = new jtz(string3);
            if (!jtz3.exists() && !(bl2 = jtz3.mkdir())) {
                dkh.c(5, "spenefett.io.xml.SFXMLFileWriter", "BackupTheOldFile() : Could not make backup directory [" + jtz3 + "] !");
                string3 = string;
            }
            jtz2 = new jtz(string3 + string2);
        }
        gbw.b(document, jtz2);
    }

    public void hn(boolean bl2) {
        this.fqE = bl2;
    }
}

