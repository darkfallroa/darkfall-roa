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

class ibm
extends DefaultTreeCellRenderer {
    final /* synthetic */ jah dB;

    ibm(jah jah2) {
        this.dB = jah2;
    }

    @Override
    public Component getTreeCellRendererComponent(JTree jTree, Object object, boolean bl2, boolean bl3, boolean bl4, int n2, boolean bl5) {
        cl cl2;
        DefaultMutableTreeNode defaultMutableTreeNode;
        Component component = super.getTreeCellRendererComponent(jTree, object, bl2, bl3, bl4, n2, bl5);
        if (component instanceof JLabel && object instanceof DefaultMutableTreeNode && (defaultMutableTreeNode = (DefaultMutableTreeNode)object).getUserObject() != null && defaultMutableTreeNode.getUserObject() instanceof cl && (cl2 = (cl)defaultMutableTreeNode.getUserObject()).aY() == null) {
            JLabel jLabel = (JLabel)component;
            if (jah.d(this.dB) == null) {
                jah.a(this.dB, new ImageIcon(hip.igT + "worldbuilder/icons/" + "silk/lightning.gif"));
            }
            jLabel.setIcon(jah.d(this.dB));
        }
        return component;
    }
}

