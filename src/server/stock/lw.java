// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;

class lw
extends DefaultTreeCellRenderer {
    private Color sZ = new Color(0, 200, 0);
    private Color ta = Color.black;
    final /* synthetic */ lnr tb;

    public lw(lnr lnr2) {
        this.tb = lnr2;
    }

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl2, boolean bl3, boolean bl4, int n2, boolean bl5) {
        int n3 = ((og)object).getType();
        bei bei2 = (bei)this.tb.si.pi(n3);
        if (bei2 != null && bei2.Kn()) {
            this.setTextSelectionColor(this.sZ);
            this.setTextNonSelectionColor(this.sZ);
        } else {
            this.setTextSelectionColor(this.ta);
            this.setTextNonSelectionColor(this.ta);
        }
        super.getTreeCellRendererComponent(jTree, object, bl2, bl3, bl4, n2, bl5);
        return this;
    }
}

