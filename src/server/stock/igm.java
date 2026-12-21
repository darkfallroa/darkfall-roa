// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;

class igm
extends DefaultTreeCellRenderer {
    private Color iQC = new Color(0, 200, 0);
    private Color ta = Color.black;
    final /* synthetic */ dgu iQD;

    public igm(dgu dgu2) {
        this.iQD = dgu2;
    }

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl2, boolean bl3, boolean bl4, int n2, boolean bl5) {
        int n3 = ((og)object).getType();
        cex cex2 = (cex)this.iQD.ResourceTree.pi(n3);
        if (cex2.acY()) {
            this.setTextSelectionColor(this.iQC);
            this.setTextNonSelectionColor(this.iQC);
        } else {
            this.setTextSelectionColor(this.ta);
            this.setTextNonSelectionColor(this.ta);
        }
        super.getTreeCellRendererComponent(jTree, object, bl2, bl3, bl4, n2, bl5);
        return this;
    }
}

