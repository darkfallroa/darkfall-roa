// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;
import spenefett.util.SFDarkfallConfig;

class ozw
extends DefaultTreeCellRenderer {
    final /* synthetic */ ozk bzgv;

    ozw(ozk ozk2) {
        this.bzgv = ozk2;
    }

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl, boolean bl2, boolean bl3, int n, boolean bl4) {
        pbj pbj2;
        DefaultMutableTreeNode defaultMutableTreeNode;
        Component component = super.getTreeCellRendererComponent(jTree, object, bl, bl2, bl3, n, bl4);
        if (component instanceof JLabel && object instanceof DefaultMutableTreeNode && (defaultMutableTreeNode = (DefaultMutableTreeNode)object).getUserObject() != null && defaultMutableTreeNode.getUserObject() instanceof pbj && (pbj2 = (pbj)defaultMutableTreeNode.getUserObject()).tvy() == null) {
            JLabel jLabel = (JLabel)component;
            if (this.bzgv.bzgf == null) {
                this.bzgv.bzgf = new ImageIcon(SFDarkfallConfig.bprh + "worldbuilder/icons/silk/lightning.gif");
            }
            jLabel.setIcon(this.bzgv.bzgf);
        }
        return component;
    }
}

