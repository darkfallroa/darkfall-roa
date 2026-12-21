// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class hwm
extends AbstractAction {
    final /* synthetic */ hhn iDy;

    hwm(hhn hhn2, String string) {
        this.iDy = hhn2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.iDy.dSS.getSelectionModel().getSelectionPath();
        if (treePath == null) {
            return;
        }
        og og2 = (og)treePath.getLastPathComponent();
        dkh.c(0, "SFXMLPaperDollTreeView.DeleteNode", "actionPerformed() Removing node '" + og2.getName() + "' and its descendants.");
        int n2 = JOptionPane.showConfirmDialog(this.iDy, "Are you sure you want to remove selected node", "RemoveNode", 0);
        if (n2 == 1) {
            return;
        }
        og og3 = (og)og2.getParent();
        switch (og2.getNodeType()) {
            case 2: 
            case 3: 
            case 22: {
                kzt kzt2 = (kzt)og3.getValue();
                if (kzt2.cjh().length == 1) {
                    return;
                }
                jie jie2 = (jie)og2.getValue();
                kzt2.f(jie2);
                this.iDy.Wu.c((jie)null);
                break;
            }
            case 8: {
                jie jie3 = (jie)og3.getValue();
                if (jie3.bQl().length == 1) {
                    return;
                }
                sd sd2 = (sd)og2.getValue();
                jie3.e(sd2);
                this.iDy.Wu.b((sd)null);
                break;
            }
            case 10: 
            case 11: {
                irl irl2 = ((kzt)og2.getValue()).cjj();
                hhn.c(this.iDy).remove(irl2);
                this.iDy.Wu.c((kzt)null);
                this.iDy.Wu.c((jie)null);
                this.iDy.Wu.b((sd)null);
                break;
            }
            default: {
                return;
            }
        }
        this.iDy.imw.removeNodeFromParent(og2);
    }
}

