// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;

class nar
extends DefaultTreeCellRenderer {
    private Color boja = new Color(0, 200, 0);
    private Color bnwl = Color.black;
    final /* synthetic */ nan bojb;

    public nar(nan nan2) {
        this.bojb = nan2;
    }

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl, boolean bl2, boolean bl3, int n, boolean bl4) {
        int n2 = ((mys)object).getType();
        njb njb2 = (njb)this.bojb.ResourceTree.dxj(n2);
        if (njb2.sjf()) {
            this.setTextSelectionColor(this.boja);
            this.setTextNonSelectionColor(this.boja);
        } else {
            this.setTextSelectionColor(this.bnwl);
            this.setTextNonSelectionColor(this.bnwl);
        }
        super.getTreeCellRendererComponent(jTree, object, bl, bl2, bl3, n, bl4);
        return this;
    }
}

