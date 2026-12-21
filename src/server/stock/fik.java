// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class fik {
    public static final String gdr = "gamelogic_test_spawnpoint01.xml";
    private jtz eCX;
    private Document pf;

    public boolean aPe() {
        return this.iT(hip.igT + "xml-files/object/spawnpoint/" + "/" + gdr);
    }

    public boolean iT(String string) {
        this.eCX = new jtz(string);
        try {
            this.pf = jqv.al(this.eCX);
        }
        catch (kfc kfc2) {
            kfc2.printStackTrace();
        }
        return this.pf != null;
    }

    public void iU(String string) {
        if (this.pf == null || this.eCX == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        cuj cuj2 = new cuj();
        Node node = jqv.c("SFResourceName", this.pf);
        if (node != null) {
            node = jqv.f("SFString", node);
            assert (node != null);
            NamedNodeMap namedNodeMap = node.getAttributes();
            if ((node = namedNodeMap.getNamedItem("Value")) == null) {
                assert (false);
                return;
            }
            node.setNodeValue(string);
        }
        gbw.b(this.pf, this.eCX);
    }
}

