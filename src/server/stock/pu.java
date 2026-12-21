// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class pu {
    public String ay(String string) {
        if (!kqo.qN(string)) {
            string = kqo.qO(string);
        }
        assert (string != null);
        return this.az(string);
    }

    public String az(String string) {
        if (!kqo.qN(string)) assert (false);
        String string2 = kqo.qM(string);
        String string3 = null;
        if (kqo.qG(string) && this.aA(string)) {
            Document document = null;
            try {
                document = jqv.pK(string);
            }
            catch (kfc kfc2) {
                // empty catch block
            }
            if (document != null) {
                Element element = document.getDocumentElement();
                string3 = element.getNodeName();
            } else {
                string3 = "Not XML SFFile";
            }
        }
        return string3;
    }

    public boolean aA(String string) {
        return string.toLowerCase().endsWith(".xml");
    }

    public int aB(String string) {
        if (!kqo.qN(string)) assert (false);
        int n2 = 0;
        if (kqo.qG(string) && this.aA(string)) {
            Document document = null;
            try {
                document = jqv.pK(string);
            }
            catch (kfc kfc2) {
                return n2;
            }
            if (document != null) {
                NodeList nodeList = document.getElementsByTagName("ObjectType");
                if (nodeList == null) {
                    return 0;
                }
                String string2 = jqv.dJ(nodeList.item(0));
                for (int i2 = 0; i2 < kiv.kxa.length; ++i2) {
                    if (!string2.equals(kiv.kxa[i2])) continue;
                    return i2;
                }
                return 0;
            }
            n2 = 0;
        }
        return n2;
    }
}

