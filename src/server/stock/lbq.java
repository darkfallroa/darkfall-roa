// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class lbq {
    private jtz eCX;
    private Document pf;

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

    public void rp(String string) {
        if (this.pf == null || this.eCX == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        Node node = jqv.f("XML", this.pf);
        if (node == null) assert (false);
        Node node2 = jqv.a("Module", "Name", "Java", node);
        if ((node2 = jqv.f("JavaConfigurationFile", node2)) != null) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            if ((node2 = namedNodeMap.getNamedItem("Value")) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(string);
        }
    }

    public void u(String string, boolean bl2) {
    }

    public void auh() {
        if (this.pf == null || this.eCX == null) {
            assert (false) : "Document not parsed, or config is null!";
            return;
        }
        gbw.b(this.pf, this.eCX);
    }
}

