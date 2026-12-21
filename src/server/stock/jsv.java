// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.util.SFGUID;

public class jsv {
    dkh Ua = dkh.aqz();
    hhc bi = new hhc(0, 1);

    public void bUl() {
        jtz jtz2 = new jtz(hip.igT + "xml-files/worldbuilder/used_os_guids.xml");
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
            return;
        }
        this.q(document, jtz2.getName());
    }

    private void q(Document document, String string) {
        Node node = jqv.f("SFOSGUIDUsedList", document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "Document [" + string + "] is invalid!");
            return;
        }
        hhc hhc2 = jqv.t(document);
        if (hhc2 == null || !hhc2.equals(this.bi)) {
            dkh.c(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + hhc2);
            return;
        }
        this.eg(node);
    }

    private void eg(Node node) {
        List list = jqv.h("OSGUID", node);
        for (Node node2 : list) {
            int n2 = jqv.dO(node2);
            fro fro2 = lp.hR().aO(n2);
            SFGUID sFGUID = new SFGUID(lp.hR().getNodeID(), n2, 0);
            fro2.ho(sFGUID);
            dkh.c(0, this.getClass().getSimpleName(), "getGUIDsAndAddThem() : Added Used OSGUID " + sFGUID);
        }
    }
}

