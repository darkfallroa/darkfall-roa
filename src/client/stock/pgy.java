// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.tree.DefaultMutableTreeNode;
import spenefett.util.SFGamelogicInfo;

class pgy
implements ActionListener {
    final /* synthetic */ pgr cace;

    pgy(pgr pgr2) {
        this.cace = pgr2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string;
        DefaultMutableTreeNode defaultMutableTreeNode;
        int[] nArray = this.cace.bysa.getSelectionRows();
        if (nArray != null && (defaultMutableTreeNode = (DefaultMutableTreeNode)this.cace.bysa.getLastSelectedPathComponent()).isLeaf() && !this.cace.btct.containsKey(string = defaultMutableTreeNode.toString())) {
            int n = SFGamelogicInfo.sby().arm(string);
            dex dex2 = new dex(n, 0.0f, 0.0f, 0.0f);
            this.cace.btct.put(string, dex2);
            nlc nlc2 = this.cace.aaa(string, dex2);
            this.cace.caax.put(dex2, nlc2);
        }
    }
}

