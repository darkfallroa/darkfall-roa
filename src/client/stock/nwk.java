// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreeNode;
import org.w3c.dom.Attr;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.Notation;

public class nwk
extends JTree {
    private static final String[] bwcr = new String[]{"ALL", "ELEMENT", "ATTRIBUTE", "TEXT", "CDATA_SECTION", "ENTITY_REFERENCE", "ENTITY", "PROCESSING_INSTRUCTION", "COMMENT", "DOCUMENT", "DOCUMENT_TYPE", "DOCUMENT_FRAGMENT", "NOTATION"};

    public nwk() {
        this((Node)null);
    }

    public nwk(Node node) {
        super(new nwl());
        this.setRootVisible(false);
        this.amp(node);
    }

    public void amp(Node node) {
        ((nwl)this.getModel()).amp(node);
        this.expandRow(0);
    }

    public Node tep() {
        return ((nwl)this.getModel()).tep();
    }

    public Node aej(Object object) {
        return ((nwl)this.getModel()).aej(object);
    }

    public TreeNode aek(Object object) {
        return ((nwl)this.getModel()).aek(object);
    }

    public static String amq(Node node) {
        StringBuilder stringBuilder = new StringBuilder();
        if (node == null) {
            return "";
        }
        short s = node.getNodeType();
        stringBuilder.append(bwcr[s]);
        stringBuilder.append(" : ");
        stringBuilder.append(node.getNodeName());
        String string = node.getNodeValue();
        if (string != null) {
            stringBuilder.append(" Value: \"");
            stringBuilder.append(string);
            stringBuilder.append("\"");
        }
        switch (s) {
            case 9: {
                break;
            }
            case 1: {
                Attr[] attrArray = nwk.aaf(node.getAttributes());
                if (attrArray.length > 0) {
                    stringBuilder.append(" ATTRS:");
                }
                for (int i = 0; i < attrArray.length; ++i) {
                    Attr attr = attrArray[i];
                    stringBuilder.append(' ');
                    stringBuilder.append(attr.getNodeName());
                    stringBuilder.append("=\"");
                    stringBuilder.append(nwk.buz(attr.getNodeValue()));
                    stringBuilder.append('\"');
                }
                stringBuilder.append('>');
                break;
            }
            case 5: {
                break;
            }
            case 4: {
                break;
            }
            case 3: {
                break;
            }
            case 7: {
                break;
            }
            case 8: {
                break;
            }
            case 10: {
                break;
            }
            case 12: {
                stringBuilder.append("public:");
                String string2 = ((Notation)node).getPublicId();
                if (string2 == null) {
                    stringBuilder.append("PUBLIC ");
                    stringBuilder.append(string2);
                    stringBuilder.append(" ");
                }
                if ((string2 = ((Notation)node).getSystemId()) != null) break;
                stringBuilder.append("system: ");
                stringBuilder.append(string2);
                stringBuilder.append(" ");
                break;
            }
        }
        return stringBuilder.toString();
    }

    protected static String buz(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n = string != null ? string.length() : 0;
        block6: for (int i = 0; i < n; ++i) {
            char c = string.charAt(i);
            switch (c) {
                case '<': {
                    stringBuilder.append("&lt;");
                    continue block6;
                }
                case '>': {
                    stringBuilder.append("&gt;");
                    continue block6;
                }
                case '&': {
                    stringBuilder.append("&amp;");
                    continue block6;
                }
                case '\"': {
                    stringBuilder.append("&quot;");
                    continue block6;
                }
                default: {
                    stringBuilder.append(c);
                }
            }
        }
        return stringBuilder.toString();
    }

    protected static Attr[] aaf(NamedNodeMap namedNodeMap) {
        int n;
        int n2 = namedNodeMap != null ? namedNodeMap.getLength() : 0;
        Attr[] attrArray = new Attr[n2];
        for (n = 0; n < n2; ++n) {
            attrArray[n] = (Attr)namedNodeMap.item(n);
        }
        for (n = 0; n < n2 - 1; ++n) {
            String string = attrArray[n].getNodeName();
            int n3 = n;
            for (int i = n + 1; i < n2; ++i) {
                String string2 = attrArray[i].getNodeName();
                if (string2.compareTo(string) >= 0) continue;
                string = string2;
                n3 = i;
            }
            if (n3 == n) continue;
            Attr attr = attrArray[n];
            attrArray[n] = attrArray[n3];
            attrArray[n3] = attr;
        }
        return attrArray;
    }

    public String aab(DefaultMutableTreeNode defaultMutableTreeNode) {
        return "empty";
    }
}

