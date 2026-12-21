// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class lst {
    private nhv ajf = nhv.sgx();

    public void bgd(String string) {
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, new nmk(0, 1, 0));
            NodeList nodeList = document.getElementsByTagName("SFXML");
            if (nodeList.getLength() == 0) {
                throw new acm("Node 'SFXML' was not found.");
            }
            Node node = nodeList.item(0);
        }
        catch (acf acf2) {
            throw new acr("Parsing of file '" + string + "' failed.", acf2);
        }
    }

    private void acq(Node node) {
    }
}

