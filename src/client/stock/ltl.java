// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFVector3;

public class ltl
extends lrq {
    public dpv bhm(String string) {
        dpv dpv2 = null;
        Document document = this.bhn(string);
        if (document != null) {
            nmk nmk2 = ltl.aab(document);
            if (nmk2 != null && nmk2.smh() == 0 && nmk2.smi() == 1) {
                NodeList nodeList = document.getElementsByTagName("SFCamera");
                for (int i = 0; i < nodeList.getLength(); ++i) {
                    dpv2 = this.adm(nodeList.item(i));
                }
            }
        }
        return dpv2;
    }

    public Document bhn(String string) {
        Document document = ltl.bfx("xml-files/object/specialobject/" + string);
        return document;
    }

    private dpv adm(Node node) {
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        dpv dpv2 = new dpv();
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        float f = -1.0f;
        float f2 = -1.0f;
        float f3 = 0.0f;
        int n = 0;
        int n2 = 0;
        boolean bl = false;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("Position")) {
                sFVector3 = ltl.abh(node2);
            } else if (node2.getNodeName().equals("Rotation")) {
                sFVector32 = ltl.abh(node2);
            } else if (node2.getNodeName().equals("NearPlane")) {
                f = ltl.aba(node2);
            } else if (node2.getNodeName().equals("FarPlane")) {
                f2 = ltl.aba(node2);
            } else if (node2.getNodeName().equals("FieldOfView")) {
                f3 = ltl.aba(node2);
            }
            if (node2.getNodeName().equals("ViewPortWidth")) {
                n = ltl.abd(node2);
                continue;
            }
            if (node2.getNodeName().equals("ViewPortHeight")) {
                n2 = ltl.abd(node2);
                continue;
            }
            if (!node2.getNodeName().equals("Active")) continue;
            bl = ltl.abf(node2);
        }
        if (n2 != 0 && n != 0 && f3 != 0.0f && f != -1.0f && f2 != -1.0f && sFVector3 != null && sFVector32 != null) {
            dpv2.setPosition(sFVector3);
            dpv2.aab(sFVector32);
            dpv2.aod(f);
            dpv2.aoe(f2);
            dpv2.aof(f3);
            dpv2.ccr(n);
            dpv2.ccs(n2);
            dpv2.setActive(bl);
        }
        return dpv2;
    }
}

