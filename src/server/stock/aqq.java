// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;

class aqq
extends DefaultTreeCellRenderer {
    final /* synthetic */ inj aPB;

    public aqq(inj inj2) {
        this.aPB = inj2;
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
        if (!jTree.isEnabled()) {
            this.setEnabled(false);
            if (bl4) {
                this.setDisabledIcon(this.getLeafIcon());
            } else if (bl3) {
                this.setDisabledIcon(this.getOpenIcon());
            } else {
                this.setDisabledIcon(this.getClosedIcon());
            }
        } else {
            this.setEnabled(true);
            if (bl4) {
                this.setIcon(this.getLeafIcon());
            } else if (bl3) {
                this.setIcon(this.getOpenIcon());
            } else {
                this.setIcon(this.getClosedIcon());
            }
        }
        this.setComponentOrientation(jTree.getComponentOrientation());
        if (bl2) {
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
                    dkh.c(4, this.getClass().getName(), "getTreeCellRendererComponent() : NodeListItem is null!");
                    this.setForeground(Color.black);
                }
            } else {
                this.setForeground(Color.black);
            }
        }
        return this;
    }
}

