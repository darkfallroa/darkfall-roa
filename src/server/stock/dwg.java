// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class dwg {
    public frs hA(String string) {
        frs frs2 = new frs();
        Document document = jqv.pL("xml-files/object/logicobject/" + string);
        if (document != null) {
            hhc hhc2 = jqv.t(document);
            NodeList nodeList = document.getElementsByTagName("SFLogicObject");
            if ((nodeList == null || nodeList.getLength() == 1) && hhc2 != null && hhc2.getMajor() == 0 && hhc2.getMinor() == 1) {
                String string2 = this.m(document);
                frs2.jB(string2);
                frs2.setObjectDescriptionFilename(string);
            }
        }
        return frs2;
    }

    private String m(Document document) {
        boolean bl2 = false;
        String string = null;
        NodeList nodeList = document.getElementsByTagName("LogicObjectClassName");
        Node node = null;
        if (nodeList.getLength() > 0) {
            node = nodeList.item(0);
            string = jqv.dJ(node);
        }
        return string;
    }
}

