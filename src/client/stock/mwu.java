// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;

class mwu
extends DefaultTreeCellRenderer {
    private Color bnwl = Color.BLACK;
    private Color bnwq = new Color(128, 128, 128);
    private Color bnwr = new Color(155, 55, 60);
    private Color bnws = new Color(50, 190, 100);
    private Color bnwt = new Color(65, 110, 245);
    private Color bnwu = new Color(255, 128, 0);

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl, boolean bl2, boolean bl3, int n, boolean bl4) {
        int n2 = ((mys)object).aca();
        switch (n2) {
            case 5: {
                this.setTextSelectionColor(this.bnwq);
                this.setTextNonSelectionColor(this.bnwq);
                break;
            }
            case 7: {
                this.setTextSelectionColor(this.bnwr);
                this.setTextNonSelectionColor(this.bnwr);
                break;
            }
            case 12: {
                this.setTextSelectionColor(this.bnws);
                this.setTextNonSelectionColor(this.bnws);
                break;
            }
            case 13: {
                this.setTextSelectionColor(this.bnwt);
                this.setTextNonSelectionColor(this.bnwt);
                break;
            }
            case 14: {
                this.setTextSelectionColor(this.bnwu);
                this.setTextNonSelectionColor(this.bnwu);
                break;
            }
            default: {
                this.setTextSelectionColor(this.bnwl);
                this.setTextNonSelectionColor(this.bnwl);
            }
        }
        super.getTreeCellRendererComponent(jTree, object, bl, bl2, bl3, n, bl4);
        return this;
    }
}

