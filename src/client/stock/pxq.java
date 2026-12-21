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

public class pxq {
    private Map cbtc = ner.rzk();
    private int cbtd = 0;
    private double cbti = 0.0;
    private SFVector3 cbtj = new SFVector3();
    private boolean cbtk = false;

    private SFGUID eec(int n) {
        return ngb.sbn().dwy(n).sbi();
    }

    public List aaa(lqo[] lqoArray, double d, SFVector3 sFVector3) {
        this.cbtj = sFVector3;
        ArrayList arrayList = ner.rzj();
        this.cbti = d;
        nhv.aav(0, this.getClass().getName(), "Starting Multiplying Coords");
        for (int i = 0; i < lqoArray.length; ++i) {
            arrayList.addAll(this.acr(lqoArray[i]));
        }
        nhv.aav(0, this.getClass().getName(), "Finished Multiplying Coords. Found [" + this.cbtd + "] OSGUID Conflicts");
        return arrayList;
    }

    private List acr(lqo lqo2) {
        ArrayList arrayList = ner.rzj();
        assert (this.cbti > 0.0) : "Cannot multiply with null or less!";
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
        }
        if (document != null) {
            SFGUID sFGUID = this.aar(document);
            if (sFGUID != null) {
                nhv.aav(0, this.getClass().getName(), "Adding OSGUID " + String.valueOf(sFGUID) + " and file [" + String.valueOf(lqo2) + "] to Map");
                int n = sFGUID.getObjectSpaceGUID();
                while (this.cbtc.containsKey(sFGUID)) {
                    sFGUID = this.eec(++n);
                    nhv.aav(0, this.getClass().getName(), "Found DUPE for: OSGUID " + String.valueOf(sFGUID) + " and file [" + String.valueOf(lqo2) + "] to Map");
                    ++this.cbtd;
                }
                this.cbtc.put(sFGUID, lqo2);
                if (this.cbtd > 0) {
                    this.aad(document, sFGUID);
                }
                this.aab(document, arrayList, "Position");
                this.aab(document, arrayList, "TargetPosition");
                this.aab(document, arrayList, "SourcePosition");
                this.aaa(lqo2, document);
            } else {
                nhv.aav(5, this.getClass().getName(), "Not ObjectSpace Processing file[" + String.valueOf(lqo2) + "] anyway. Rescaling but not moving positions");
                this.aab(document, arrayList, "Position");
                this.aab(document, arrayList, "TargetPosition");
                this.aab(document, arrayList, "SourcePosition");
                this.aaa(lqo2, document);
            }
        } else {
            nhv.aav(5, this.getClass().getName(), "Could not parse SFFile[" + String.valueOf(lqo2) + "]. Document returned was NULL");
        }
        return arrayList;
    }

    private void aab(Document document, List list, String string) {
        Node node;
        Object object;
        NodeList nodeList = document.getElementsByTagName(string);
        if (nodeList != null && nodeList.getLength() != 0) {
            object = null;
            node = null;
            double d = 0.0;
            Node node2 = null;
            double d2 = this.cbtj.x;
            double d3 = this.cbtj.y;
            double d4 = this.cbtj.z;
            double d5 = 0.0;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                object = nodeList.item(i);
                node2 = lrq.aaa("SFVector3", (Node)object);
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("X");
                d5 = d = (double)Float.parseFloat(node.getNodeValue());
                d += d2;
                node.setNodeValue(Float.toString((float)(d *= this.cbti)));
                node = namedNodeMap.getNamedItem("Y");
                d = Float.parseFloat(node.getNodeValue());
                d += d3;
                node.setNodeValue(Float.toString((float)(d *= this.cbti)));
                node = namedNodeMap.getNamedItem("Z");
                d5 = d = (double)Float.parseFloat(node.getNodeValue());
                d += d4;
                node.setNodeValue(Float.toString((float)(d *= this.cbti)));
            }
        }
        if ((object = document.getElementsByTagName("SFWorldMeshObject")) != null && object.getLength() != 0) {
            node = null;
            duw duw2 = null;
            int n = object.getLength();
            for (int i = 0; i < n; ++i) {
                node = object.item(i);
                lum lum2 = new lum(net.bowf);
                duw2 = lum2.aer(node);
                list.add(duw2);
            }
        }
    }

    private void aad(Document document, SFGUID sFGUID) {
        boolean bl = false;
        if (document != null) {
            Node node = lrq.aaa("ObjectSpaceGuid", document);
            if (node != null) {
                node = this.aau(node);
                node.setNodeValue(Integer.toString(sFGUID.getObjectSpaceGUID()));
            } else {
                nhv.aav(0, this.getClass().getName(), "No ObjectSpaceGuid node found");
            }
        }
    }

    public Node aau(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFInteger")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
            nhv.brk("SFXMLFileParser: Did not find SFInteger Node for: " + node.getNodeName() + " !");
        }
        return null;
    }

    private SFGUID aar(Document document) {
        SFGUID sFGUID = null;
        int n = 0;
        if (document != null) {
            Node node = lrq.aaa("ObjectSpaceGuid", document);
            if (node != null) {
                n = lrq.abd(node);
                sFGUID = this.eec(n);
            } else {
                nhv.aav(0, this.getClass().getName(), "No ObjectSpaceGuid node found");
            }
        }
        return sFGUID;
    }

    private void aaa(lqo lqo2, Document document) {
        if (!this.cbtk) {
            boolean bl;
            String string = lqo2.getParent();
            String string2 = lqo2.getName();
            Object object = string + "/wb-scaled/";
            lqo lqo3 = new lqo((String)object);
            if (!lqo3.exists() && !(bl = lqo3.mkdir())) {
                nhv.aav(5, "spenefett.io.xml.SFXMLFileWriter", "BackupTheOldFile() : Could not make backup directory [" + String.valueOf(lqo3) + "] !");
                object = string;
            }
            lqo2 = new lqo((String)object + string2);
        }
        lrr.aaa(document, lqo2);
    }

    public void bsm(boolean bl) {
        this.cbtk = bl;
    }
}

