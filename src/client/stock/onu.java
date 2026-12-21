// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;

class onu
extends DefaultTreeCellRenderer {
    final /* synthetic */ ons bxtr;

    public onu(ons ons2) {
        this.bxtr = ons2;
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
        this.setEnabled(jTree.isEnabled());
        if (!jTree.isEnabled()) {
            if (bl3) {
                this.setDisabledIcon(this.getLeafIcon());
            } else if (bl2) {
                this.setDisabledIcon(this.getOpenIcon());
            } else {
                this.setDisabledIcon(this.getClosedIcon());
            }
        } else if (bl3) {
            this.setIcon(this.getLeafIcon());
        } else if (bl2) {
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
                    this.setForeground(Color.black);
                }
            } else {
                this.setForeground(Color.black);
            }
        }
        return this;
    }
}

