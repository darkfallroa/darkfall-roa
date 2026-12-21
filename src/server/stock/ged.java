// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.util.SFGUID;

public class ged {
    dkh Ua = dkh.aqz();
    hhc bi = new hhc(0, 1);
    private SFGUID acQ = null;

    public esk km(String string) {
        Document document = null;
        try {
            document = jqv.pK("xml-files/object/light/" + string);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
            return null;
        }
        return this.r(document, kqo.qK(string));
    }

    private esk r(Document document, String string) {
        esk esk2 = null;
        Node node = jqv.f("SFLightManagerSetup", document);
        if (node != null) {
            hhc hhc2 = jqv.t(document);
            if (hhc2 != null && hhc2.equals(this.bi)) {
                hjh hjh2 = new hjh(this.acQ);
                esk2 = hjh2.cO(node);
            } else {
                dkh.c(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + hhc2);
            }
        } else {
            dkh.c(5, this.getClass().getName(), "SFLIGHTMANAGER [" + string + "] is invalid!");
        }
        return esk2;
    }

    public SFGUID rF() {
        return this.acQ;
    }

    public void aH(SFGUID sFGUID) {
        this.acQ = sFGUID;
    }
}

