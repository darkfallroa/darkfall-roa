// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.tree.DefaultMutableTreeNode;
import spenefett.util.SFGamelogicInfo;

class pdj
implements ActionListener {
    final /* synthetic */ JButton bzpl;
    final /* synthetic */ JDialog bzpm;
    final /* synthetic */ pcr bzpn;

    pdj(pcr pcr2, JButton jButton, JDialog jDialog) {
        this.bzpn = pcr2;
        this.bzpl = jButton;
        this.bzpm = jDialog;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        DefaultMutableTreeNode defaultMutableTreeNode;
        int[] nArray = this.bzpn.bzoq.getSelectionRows();
        if (nArray != null && (defaultMutableTreeNode = (DefaultMutableTreeNode)this.bzpn.bzoq.getLastSelectedPathComponent()).isLeaf()) {
            String string = defaultMutableTreeNode.toString();
            if (this.bzpl == this.bzpn.bzmu) {
                this.bzpn.bzmt.setText(string);
            } else {
                this.bzpn.bzmx.setText(string);
            }
            if (this.bzpn.bzot != null) {
                this.bzpn.bzot.ben(SFGamelogicInfo.sbv().arm(string));
            }
            this.bzpm.dispose();
        }
    }
}

