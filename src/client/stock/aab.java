// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class aab {
    private lqo abg;
    private Document abh;

    public boolean aad() {
        return this.aaa(SFDarkfallConfig.bprh + "xml-files/server/persistence/dflauncher df/clientobject.xml");
    }

    public boolean aaa(String string) {
        this.abg = new lqo(string);
        try {
            this.abh = lrq.aan(this.abg);
        }
        catch (acn acn2) {
            acn2.printStackTrace();
        }
        return this.abh != null;
    }

    public void aaa(SFVector3 sFVector3) {
        if (this.abh == null || this.abg == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        this.aaa(this.abh, "SFPosition", sFVector3);
        lrr.aaa(this.abh, this.abg);
    }

    private void aaa(Document document, String string, SFVector3 sFVector3) {
        Node node;
        boolean bl = false;
        if (document != null && (node = lrq.aaa(string, document)) != null) {
            Node node2 = lqq.aax(node);
            lwk lwk2 = new lwk();
            Element element = lwk2.aaa(document, sFVector3);
            node.replaceChild(element, node2);
        }
    }
}

