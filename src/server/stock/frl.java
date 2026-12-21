// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class frl {
    private dkh Ua = dkh.aqz();

    public void do(String string) {
        try {
            Document document = jqv.pK(string);
            jqv.c(document, new hhc(0, 1, 0));
            NodeList nodeList = document.getElementsByTagName("SFXML");
            if (nodeList.getLength() == 0) {
                throw new ely("Node 'SFXML' was not found.");
            }
            Node node = nodeList.item(0);
        }
        catch (iyg iyg2) {
            throw new haf("Parsing of file '" + string + "' failed.", iyg2);
        }
    }

    private void bw(Node node) {
    }
}

