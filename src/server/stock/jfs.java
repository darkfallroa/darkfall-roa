// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.util.SFVector3;

public class jfs {
    private jtz eCX;
    private Document pf;

    public boolean dq() {
        return this.A(hip.igT + "xml-files/server/persistence/" + "dflauncher" + "/" + "clientobject.xml");
    }

    public boolean A(String string) {
        this.eCX = new jtz(string);
        try {
            this.pf = jqv.al(this.eCX);
        }
        catch (kfc kfc2) {
            kfc2.printStackTrace();
        }
        return this.pf != null;
    }

    public void cz(SFVector3 sFVector3) {
        if (this.pf == null || this.eCX == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        this.a(this.pf, "SFDefaultPosition", sFVector3);
        gbw.b(this.pf, this.eCX);
    }

    private void a(Document document, String string, SFVector3 sFVector3) {
        Node node;
        boolean bl2 = false;
        if (document != null && (node = jqv.c(string, document)) != null) {
            Node node2 = kqo.aJ(node);
            krm krm2 = new krm();
            Element element = krm2.a(document, sFVector3);
            node.replaceChild(element, node2);
        }
    }
}

