// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;

class adm
extends DefaultTreeCellRenderer {
    private Color ta = Color.BLACK;
    private Color ajY = new Color(128, 128, 128);
    private Color ajZ = new Color(155, 55, 60);
    private Color aka = new Color(50, 190, 100);
    private Color akb = new Color(65, 110, 245);
    private Color akc = new Color(255, 128, 0);

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl2, boolean bl3, boolean bl4, int n2, boolean bl5) {
        int n3 = ((og)object).getNodeType();
        switch (n3) {
            case 5: {
                this.setTextSelectionColor(this.ajY);
                this.setTextNonSelectionColor(this.ajY);
                break;
            }
            case 7: {
                this.setTextSelectionColor(this.ajZ);
                this.setTextNonSelectionColor(this.ajZ);
                break;
            }
            case 12: {
                this.setTextSelectionColor(this.aka);
                this.setTextNonSelectionColor(this.aka);
                break;
            }
            case 13: {
                this.setTextSelectionColor(this.akb);
                this.setTextNonSelectionColor(this.akb);
                break;
            }
            case 14: {
                this.setTextSelectionColor(this.akc);
                this.setTextNonSelectionColor(this.akc);
                break;
            }
            default: {
                this.setTextSelectionColor(this.ta);
                this.setTextNonSelectionColor(this.ta);
            }
        }
        super.getTreeCellRendererComponent(jTree, object, bl2, bl3, bl4, n2, bl5);
        return this;
    }
}

