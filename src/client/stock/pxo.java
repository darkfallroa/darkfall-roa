// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class pxo {
    nhv ajf = nhv.sgx();
    nmk hlo = new nmk(0, 1);

    public void ugs() {
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/worldbuilder/used_os_guids.xml");
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
            return;
        }
        this.aaj(document, lqo2.getName());
    }

    private void aaj(Document document, String string) {
        Node node = lrq.aaa("SFOSGUIDUsedList", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "Document [" + string + "] is invalid!");
            return;
        }
        nmk nmk2 = lrq.aab(document);
        if (nmk2 == null || !nmk2.equals(this.hlo)) {
            nhv.aav(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + String.valueOf(nmk2));
            return;
        }
        this.amt(node);
    }

    private void amt(Node node) {
        List list = lrq.aac("OSGUID", node);
        for (Node node2 : list) {
            int n = lrq.abd(node2);
            nga nga2 = ngb.sbn().dwy(n);
            SFGUID sFGUID = new SFGUID(ngb.sbn().sbr(), n, 0);
            nga2.azw(sFGUID);
            nhv.aav(0, this.getClass().getSimpleName(), "getGUIDsAndAddThem() : Added Used OSGUID " + String.valueOf(sFGUID));
        }
    }
}

