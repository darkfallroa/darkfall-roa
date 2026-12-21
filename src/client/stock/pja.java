// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.tree.DefaultMutableTreeNode;

class pja
implements ActionListener {
    final /* synthetic */ pix cahw;

    pja(pix pix2) {
        this.cahw = pix2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int[] nArray;
        if (!this.cahw.cahi.isSelectionEmpty() && (nArray = this.cahw.cahi.getSelectionRows()) != null) {
            DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)this.cahw.cahi.getLastSelectedPathComponent();
            System.out.println("Selected Node :" + String.valueOf(defaultMutableTreeNode.getUserObject()));
            this.cahw.bxb(defaultMutableTreeNode.getUserObject().toString());
        }
    }
}

