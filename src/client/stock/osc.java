// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class osc
implements ActionListener {
    final /* synthetic */ osa byou;

    osc(osa osa2) {
        this.byou = osa2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        mys mys2;
        TreePath treePath = this.byou.bxte.getSelectionPath();
        if (treePath != null && (mys2 = (mys)treePath.getLastPathComponent()) != null) {
            njb njb2 = (njb)mys2.rwi();
            if (njb2 == null) {
                return;
            }
            if (this.byou.byor || mys2.isLeaf()) {
                nhv.aav(0, this.getClass().getSimpleName(), "mouseClicked() : Adding ResourceType = " + njb2.getType());
                String string = njb2.getName();
                this.byou.byop.bst(string);
                if (this.byou.byoq) {
                    if (this.byou.byot) {
                        JOptionPane.showMessageDialog(this.byou, "ResourceType Selected: " + string);
                    }
                    this.byou.dispose();
                }
                nhv.aav(0, this.getClass().getName(), "mouseClicked() : Value is: " + njb2.getDescription());
            }
        }
    }
}

