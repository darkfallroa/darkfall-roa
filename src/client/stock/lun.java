// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import spenefett.util.SFGUID;

public class lun {
    nhv ajf = nhv.sgx();

    public void aaz(lqo lqo2) {
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            // empty catch block
        }
        if (document != null) {
            this.aaj(document, lqo2.getName());
        }
    }

    private void aaj(Document document, String string) {
        int n;
        NodeList nodeList = document.getElementsByTagName("SFObjectSpace");
        Object var4_4 = null;
        if (nodeList != null && nodeList.getLength() != 1) {
            return;
        }
        nmk nmk2 = lrq.aab(document);
        if (nmk2.smh() != 0 || nmk2.smi() != 1) {
            return;
        }
        SFGUID sFGUID = null;
        String string2 = "noname";
        nodeList = document.getElementsByTagName("ObjectSpaceGuid");
        for (n = 0; n < nodeList.getLength(); ++n) {
            sFGUID = ngb.sbn().dwy(lrq.abd(nodeList.item(0))).sbi();
        }
        nodeList = document.getElementsByTagName("ObjectSpaceName");
        for (n = 0; n < nodeList.getLength(); ++n) {
            string2 = lrq.aay(nodeList.item(0));
        }
        if (sFGUID == null) {
            return;
        }
        ngb.sbn().dwy(sFGUID.getObjectSpaceGUID()).azw(sFGUID);
    }
}

