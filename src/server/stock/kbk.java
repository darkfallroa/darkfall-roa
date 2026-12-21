// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import spenefett.util.SFGUID;

public class kbk {
    dkh Ua = dkh.aqz();

    public void an(jtz jtz2) {
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            // empty catch block
        }
        if (document != null) {
            this.q(document, jtz2.getName());
        }
    }

    private void q(Document document, String string) {
        int n2;
        NodeList nodeList = document.getElementsByTagName("SFObjectSpace");
        Object var4_4 = null;
        if (nodeList != null && nodeList.getLength() != 1) {
            return;
        }
        hhc hhc2 = jqv.t(document);
        if (hhc2.getMajor() != 0 || hhc2.getMinor() != 1) {
            return;
        }
        SFGUID sFGUID = null;
        String string2 = "noname";
        nodeList = document.getElementsByTagName("ObjectSpaceGuid");
        for (n2 = 0; n2 < nodeList.getLength(); ++n2) {
            sFGUID = lp.hR().aO(jqv.dO(nodeList.item(0))).aVQ();
        }
        nodeList = document.getElementsByTagName("ObjectSpaceName");
        for (n2 = 0; n2 < nodeList.getLength(); ++n2) {
            string2 = jqv.dJ(nodeList.item(0));
        }
        if (sFGUID == null) {
            return;
        }
        lp.hR().aO(sFGUID.getObjectSpaceGUID()).ho(sFGUID);
    }
}

