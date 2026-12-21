// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class luh {
    public cgg bid(String string) {
        cgg cgg2 = new cgg();
        Document document = lrq.bfx("xml-files/object/logicobject/" + string);
        if (document != null) {
            nmk nmk2 = lrq.aab(document);
            NodeList nodeList = document.getElementsByTagName("SFLogicObject");
            if ((nodeList == null || nodeList.getLength() == 1) && nmk2 != null && nmk2.smh() == 0 && nmk2.smi() == 1) {
                String string2 = this.aai(document);
                cgg2.ami(string2);
                cgg2.setObjectDescriptionFilename(string);
            }
        }
        return cgg2;
    }

    private String aai(Document document) {
        boolean bl = false;
        String string = null;
        NodeList nodeList = document.getElementsByTagName("LogicObjectClassName");
        Node node = null;
        if (nodeList.getLength() > 0) {
            node = nodeList.item(0);
            string = lrq.aay(node);
        }
        return string;
    }
}

