// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;

class mwt
extends DefaultTreeCellRenderer {
    private Color bnwk = new Color(50, 190, 100);
    private Color bnwl = new Color(128, 128, 128);
    private Color bnwm = new Color(255, 128, 0);
    private Color bnwn = new Color(128, 128, 128);
    private Color bnwo = new Color(155, 55, 60);
    private Color bnwp = new Color(65, 110, 245);

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl, boolean bl2, boolean bl3, int n, boolean bl4) {
        int n2 = ((mys)object).aca();
        switch (n2) {
            case 2: {
                this.setTextSelectionColor(this.bnwk);
                this.setTextNonSelectionColor(this.bnwk);
                break;
            }
            case 3: {
                this.setTextSelectionColor(this.bnwm);
                this.setTextNonSelectionColor(this.bnwm);
                break;
            }
            case 8: {
                this.setTextSelectionColor(this.bnwn);
                this.setTextNonSelectionColor(this.bnwn);
                break;
            }
            case 10: 
            case 11: {
                this.setTextSelectionColor(this.bnwo);
                this.setTextNonSelectionColor(this.bnwo);
                break;
            }
            case 22: {
                this.setTextSelectionColor(this.bnwp);
                this.setTextNonSelectionColor(this.bnwp);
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

