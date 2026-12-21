// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class lrv {
    public String bga(String string) {
        if (!lqq.bff(string)) {
            string = lqq.bfg(string);
        }
        assert (string != null);
        return this.bgb(string);
    }

    public String bgb(String string) {
        if (!lqq.bff(string)) assert (false);
        String string2 = lqq.bfe(string);
        String string3 = null;
        if (lqq.bey(string) && this.bgc(string)) {
            Document document = null;
            try {
                document = lrq.bfw(string);
            }
            catch (acn acn2) {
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

    public boolean bgc(String string) {
        return string.toLowerCase().endsWith(".xml");
    }

    public int agj(String string) {
        if (!lqq.bff(string)) assert (false);
        int n = 0;
        if (lqq.bey(string) && this.bgc(string)) {
            Document document = null;
            try {
                document = lrq.bfw(string);
            }
            catch (acn acn2) {
                return n;
            }
            if (document != null) {
                NodeList nodeList = document.getElementsByTagName("ObjectType");
                if (nodeList == null) {
                    return 0;
                }
                String string2 = lrq.aay(nodeList.item(0));
                for (int i = 0; i < bbi.hxo.length; ++i) {
                    if (!string2.equals(bbi.hxo[i])) continue;
                    return i;
                }
                return 0;
            }
            n = 0;
        }
        return n;
    }
}

