// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;

class ose
extends DefaultTreeCellRenderer {
    final /* synthetic */ osa byox;

    public ose(osa osa2) {
        this.byox = osa2;
        this.setOpaque(true);
    }

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl, boolean bl2, boolean bl3, int n, boolean bl4) {
        this.selected = bl;
        if (bl3) {
            this.setText(object.toString());
        } else {
            this.setText("() " + object.toString());
        }
        if (!jTree.isEnabled()) {
            this.setEnabled(false);
            if (bl3) {
                this.setDisabledIcon(this.getLeafIcon());
            } else if (bl2) {
                this.setDisabledIcon(this.getOpenIcon());
            } else {
                this.setDisabledIcon(this.getClosedIcon());
            }
        } else {
            this.setEnabled(true);
            if (bl3) {
                this.setIcon(this.getLeafIcon());
            } else if (bl2) {
                this.setIcon(this.getOpenIcon());
            } else {
                this.setIcon(this.getClosedIcon());
            }
        }
        this.setComponentOrientation(jTree.getComponentOrientation());
        if (bl) {
            this.setBackground(Color.lightGray);
        } else {
            this.setBackground(Color.white);
        }
        if (object instanceof mys) {
            mys mys2 = (mys)object;
            if (mys2.isLeaf()) {
                njb njb2 = (njb)mys2.rwi();
                if (njb2 != null) {
                    if (njb2.sjf()) {
                        this.setForeground(Color.blue);
                    } else {
                        this.setForeground(Color.red);
                    }
                } else {
                    nhv.aav(4, this.getClass().getName(), "getTreeCellRendererComponent() : NodeListItem is null!");
                    this.setForeground(Color.black);
                }
            } else {
                this.setForeground(Color.black);
            }
        }
        return this;
    }
}

