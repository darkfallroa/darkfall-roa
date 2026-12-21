// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;

class mxu
extends DefaultTreeCellRenderer {
    private Color boau = new Color(0, 200, 0);
    private Color bnwl = Color.black;
    final /* synthetic */ mxq boav;

    public mxu(mxq mxq2) {
        this.boav = mxq2;
    }

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl, boolean bl2, boolean bl3, int n, boolean bl4) {
        int n2 = ((mys)object).getType();
        nfl nfl2 = (nfl)this.boav.caw.dxj(n2);
        if (nfl2 != null && nfl2.saw()) {
            this.setTextSelectionColor(this.boau);
            this.setTextNonSelectionColor(this.boau);
        } else {
            this.setTextSelectionColor(this.bnwl);
            this.setTextNonSelectionColor(this.bnwl);
        }
        super.getTreeCellRendererComponent(jTree, object, bl, bl2, bl3, n, bl4);
        return this;
    }
}

