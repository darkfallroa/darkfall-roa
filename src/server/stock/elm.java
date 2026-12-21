// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class elm {
    private jtz eCX;
    private Document pf;

    public boolean dq() {
        return this.A(hip.igT + "xml-files/worlddata/" + "worlddata_dflauncher.xml");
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

    public void ia(String string) {
        if (this.pf == null || this.eCX == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        Node node = jqv.f("SFWorldData", this.pf);
        if (node == null) {
            assert (false);
            return;
        }
        Node node2 = jqv.f("SFObjectSpace", node);
        if (node2 == null) {
            return;
        }
        Element element = this.pf.createElement("SFObjectSpace");
        node.replaceChild(element, node2);
        cuj cuj2 = new cuj();
        Element element2 = cuj2.a(this.pf, string, "DescriptionFilename");
        element.appendChild(element2);
        gbw.b(this.pf, this.eCX);
    }

    public void auh() {
        if (this.pf == null || this.eCX == null) {
            assert (false) : "Document not parsed, or config is null!";
            return;
        }
        gbw.b(this.pf, this.eCX);
    }
}

