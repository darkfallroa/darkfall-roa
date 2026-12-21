// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;

class lan
extends DefaultTreeCellRenderer {
    final /* synthetic */ hqk jKB;

    public lan(hqk hqk2) {
        this.jKB = hqk2;
        this.setOpaque(true);
    }

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl2, boolean bl3, boolean bl4, int n2, boolean bl5) {
        this.selected = bl2;
        if (bl4) {
            this.setText(object.toString());
        } else {
            this.setText("() " + object.toString());
        }
        this.setEnabled(jTree.isEnabled());
        if (!jTree.isEnabled()) {
            if (bl4) {
                this.setDisabledIcon(this.getLeafIcon());
            } else if (bl3) {
                this.setDisabledIcon(this.getOpenIcon());
            } else {
                this.setDisabledIcon(this.getClosedIcon());
            }
        } else if (bl4) {
            this.setIcon(this.getLeafIcon());
        } else if (bl3) {
            this.setIcon(this.getOpenIcon());
        } else {
            this.setIcon(this.getClosedIcon());
        }
        this.setComponentOrientation(jTree.getComponentOrientation());
        if (this.selected) {
            this.setBackground(Color.lightGray);
        } else {
            this.setBackground(Color.white);
        }
        if (object instanceof og) {
            og og2 = (og)object;
            if (og2.isLeaf()) {
                cex cex2 = (cex)og2.lj();
                if (cex2 != null) {
                    if (cex2.acY()) {
                        this.setForeground(Color.blue);
                    } else {
                        this.setForeground(Color.red);
                    }
                } else {
                    this.setForeground(Color.black);
                }
            } else {
                this.setForeground(Color.black);
            }
        }
        return this;
    }
}

