// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;

class fpq
extends DefaultTreeCellRenderer {
    private Color gmg = new Color(128, 0, 64);
    private Color gmh = new Color(65, 110, 245);
    private Color gmi = new Color(0, 128, 128);
    private Color gmj = Color.black;
    private Color gmk = Color.black;
    private Font gml = new Font("Helvetica", 1, 14);
    final /* synthetic */ cpx avn;

    public fpq(cpx cpx2) {
        this.avn = cpx2;
        this.setFont(this.gml);
        this.setLeafIcon(null);
        this.setClosedIcon(null);
        this.setOpenIcon(null);
        this.setBackgroundSelectionColor(Color.lightGray);
    }

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl2, boolean bl3, boolean bl4, int n2, boolean bl5) {
        int n3 = ((alq)object).getNodeType();
        if (n3 == 1) {
            if (bl2) {
                this.setTextSelectionColor(this.gmg);
            } else {
                this.setTextNonSelectionColor(this.gmg);
            }
        } else if (n3 == 2) {
            if (bl2) {
                this.setTextSelectionColor(this.gmh);
            } else {
                this.setTextNonSelectionColor(this.gmh);
            }
        } else if (n3 == 3) {
            if (bl2) {
                this.setTextSelectionColor(this.gmi);
            } else {
                this.setTextNonSelectionColor(this.gmi);
            }
        } else if (bl2) {
            this.setTextSelectionColor(this.gmk);
        } else {
            this.setTextNonSelectionColor(this.gmk);
        }
        return super.getTreeCellRendererComponent(jTree, object, bl2, bl3, bl4, n2, bl5);
    }
}

