// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.util.SFGUID;

public class lui {
    nhv ajf = nhv.sgx();
    nmk hlo = new nmk(0, 1);
    private SFGUID aimq = null;

    public dwe bie(String string) {
        Document document = null;
        try {
            document = lrq.bfw("xml-files/object/light/" + string);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
            return null;
        }
        return this.aao(document, lqq.bfc(string));
    }

    private dwe aao(Document document, String string) {
        dwe dwe2 = null;
        Node node = lrq.aaa("SFLightManagerSetup", (Node)document);
        if (node != null) {
            nmk nmk2 = lrq.aab(document);
            if (nmk2 != null && nmk2.equals(this.hlo)) {
                lum lum2 = new lum(this.aimq);
                dwe2 = lum2.aga(node);
            } else {
                nhv.aav(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + String.valueOf(nmk2));
            }
        } else {
            nhv.aav(5, this.getClass().getName(), "SFLIGHTMANAGER [" + string + "] is invalid!");
        }
        return dwe2;
    }

    public SFGUID leu() {
        return this.aimq;
    }

    public void bhv(SFGUID sFGUID) {
        this.aimq = sFGUID;
    }
}

