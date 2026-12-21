// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFVector3;

public class hjv
extends jqv {
    public gqz lQ(String string) {
        gqz gqz2 = null;
        Document document = this.lR(string);
        if (document != null) {
            hhc hhc2 = hjv.t(document);
            if (hhc2 != null && hhc2.getMajor() == 0 && hhc2.getMinor() == 1) {
                NodeList nodeList = document.getElementsByTagName("SFCamera");
                for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                    gqz2 = this.cU(nodeList.item(i2));
                }
            }
        }
        return gqz2;
    }

    public Document lR(String string) {
        Document document = hjv.pL("xml-files/object/specialobject/" + string);
        return document;
    }

    private gqz cU(Node node) {
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        gqz gqz2 = new gqz();
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        float f2 = -1.0f;
        float f3 = -1.0f;
        float f4 = 0.0f;
        int n2 = 0;
        int n3 = 0;
        boolean bl2 = false;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = hjv.dS(node2);
            } else if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = hjv.dS(node2);
            } else if (node2.getNodeName().equals("NearPlane")) {
                f2 = hjv.dL(node2);
            } else if (node2.getNodeName().equals("FarPlane")) {
                f3 = hjv.dL(node2);
            } else if (node2.getNodeName().equals("FieldOfView")) {
                f4 = hjv.dL(node2);
            }
            if (node2.getNodeName().equals("ViewPortWidth")) {
                n2 = hjv.dO(node2);
                continue;
            }
            if (node2.getNodeName().equals("ViewPortHeight")) {
                n3 = hjv.dO(node2);
                continue;
            }
            if (!node2.getNodeName().equals("Active")) continue;
            bl2 = hjv.dQ(node2);
        }
        if (n3 != 0 && n2 != 0 && f4 != 0.0f && f2 != -1.0f && f3 != -1.0f && sFVector3 != null && sFVector32 != null) {
            gqz2.setPosition(sFVector3);
            gqz2.x(sFVector32);
            gqz2.cr(f2);
            gqz2.cs(f3);
            gqz2.ct(f4);
            gqz2.hY(n2);
            gqz2.hZ(n3);
            gqz2.setActive(bl2);
        }
        return gqz2;
    }
}

