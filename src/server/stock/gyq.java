// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;

class gyq
extends DefaultTreeCellRenderer {
    private Color hNP = new Color(50, 190, 100);
    private Color ta = new Color(128, 128, 128);
    private Color hNQ = new Color(255, 128, 0);
    private Color hNR = new Color(128, 128, 128);
    private Color hNS = new Color(155, 55, 60);
    private Color hNT = new Color(65, 110, 245);

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl2, boolean bl3, boolean bl4, int n2, boolean bl5) {
        int n3 = ((og)object).getNodeType();
        switch (n3) {
            case 2: {
                this.setTextSelectionColor(this.hNP);
                this.setTextNonSelectionColor(this.hNP);
                break;
            }
            case 3: {
                this.setTextSelectionColor(this.hNQ);
                this.setTextNonSelectionColor(this.hNQ);
                break;
            }
            case 8: {
                this.setTextSelectionColor(this.hNR);
                this.setTextNonSelectionColor(this.hNR);
                break;
            }
            case 10: 
            case 11: {
                this.setTextSelectionColor(this.hNS);
                this.setTextNonSelectionColor(this.hNS);
                break;
            }
            case 22: {
                this.setTextSelectionColor(this.hNT);
                this.setTextNonSelectionColor(this.hNT);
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

