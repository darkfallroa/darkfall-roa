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

public class dwx
extends JTree {
    private static final String[] eIN = new String[]{"ALL", "ELEMENT", "ATTRIBUTE", "TEXT", "CDATA_SECTION", "ENTITY_REFERENCE", "ENTITY", "PROCESSING_INSTRUCTION", "COMMENT", "DOCUMENT", "DOCUMENT_TYPE", "DOCUMENT_FRAGMENT", "NOTATION"};

    public dwx() {
        this((Node)null);
    }

    public dwx(Node node) {
        super(new jww());
        this.setRootVisible(false);
        this.bg(node);
    }

    public void bg(Node node) {
        ((jww)this.getModel()).bg(node);
        this.expandRow(0);
    }

    public Node getRootNode() {
        return ((jww)this.getModel()).getRootNode();
    }

    public Node getNode(Object object) {
        return ((jww)this.getModel()).getNode(object);
    }

    public TreeNode P(Object object) {
        return ((jww)this.getModel()).P(object);
    }

    public static String toString(Node node) {
        StringBuilder stringBuilder = new StringBuilder();
        if (node == null) {
            return "";
        }
        short s2 = node.getNodeType();
        stringBuilder.append(eIN[s2]);
        stringBuilder.append(" : ");
        stringBuilder.append(node.getNodeName());
        String string = node.getNodeValue();
        if (string != null) {
            stringBuilder.append(" Value: \"");
            stringBuilder.append(string);
            stringBuilder.append("\"");
        }
        switch (s2) {
            case 9: {
                break;
            }
            case 1: {
                Attr[] attrArray = dwx.a(node.getAttributes());
                if (attrArray.length > 0) {
                    stringBuilder.append(" ATTRS:");
                }
                for (int i2 = 0; i2 < attrArray.length; ++i2) {
                    Attr attr = attrArray[i2];
                    stringBuilder.append(' ');
                    stringBuilder.append(attr.getNodeName());
                    stringBuilder.append("=\"");
                    stringBuilder.append(dwx.normalize(attr.getNodeValue()));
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

    protected static String normalize(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = string != null ? string.length() : 0;
        block6: for (int i2 = 0; i2 < n2; ++i2) {
            char c2 = string.charAt(i2);
            switch (c2) {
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
                    stringBuilder.append(c2);
                }
            }
        }
        return stringBuilder.toString();
    }

    protected static Attr[] a(NamedNodeMap namedNodeMap) {
        int n2;
        int n3 = namedNodeMap != null ? namedNodeMap.getLength() : 0;
        Attr[] attrArray = new Attr[n3];
        for (n2 = 0; n2 < n3; ++n2) {
            attrArray[n2] = (Attr)namedNodeMap.item(n2);
        }
        for (n2 = 0; n2 < n3 - 1; ++n2) {
            String string = attrArray[n2].getNodeName();
            int n4 = n2;
            for (int i2 = n2 + 1; i2 < n3; ++i2) {
                String string2 = attrArray[i2].getNodeName();
                if (string2.compareTo(string) >= 0) continue;
                string = string2;
                n4 = i2;
            }
            if (n4 == n2) continue;
            Attr attr = attrArray[n2];
            attrArray[n2] = attrArray[n4];
            attrArray[n4] = attr;
        }
        return attrArray;
    }

    public String a(DefaultMutableTreeNode defaultMutableTreeNode) {
        return "empty";
    }
}

