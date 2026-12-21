// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem;

class mzg
extends AbstractAction {
    final /* synthetic */ mzd bofk;

    mzg(mzd mzd2, String string) {
        this.bofk = mzd2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.bofk.bolh.getSelectionModel().getSelectionPath();
        if (treePath == null) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        nhv.aav(0, "SFXMLPaperDollTreeView.DeleteNode", "actionPerformed() Removing node '" + mys2.getName() + "' and its descendants.");
        int n = JOptionPane.showConfirmDialog(this.bofk, "Are you sure you want to remove selected node", "RemoveNode", 0);
        if (n == 1) {
            return;
        }
        mys mys3 = (mys)mys2.getParent();
        switch (mys2.aca()) {
            case 2: 
            case 3: 
            case 22: {
                cpo cpo2 = (cpo)mys3.anl();
                if (cpo2.gsg().length == 1) {
                    return;
                }
                SFMeshItem sFMeshItem = (SFMeshItem)mys2.anl();
                cpo2.aac(sFMeshItem);
                this.bofk.bnxs.aad((SFMeshItem)null);
                break;
            }
            case 8: {
                SFMeshItem sFMeshItem = (SFMeshItem)mys3.anl();
                if (sFMeshItem.grm().length == 1) {
                    return;
                }
                cpj cpj2 = (cpj)mys2.anl();
                sFMeshItem.aab(cpj2);
                this.bofk.bnxs.aad((cpj)null);
                break;
            }
            case 10: 
            case 11: {
                cpp cpp2 = ((cpo)mys2.anl()).gsk();
                this.bofk.bofe.remove(cpp2);
                this.bofk.bnxs.aab(null);
                this.bofk.bnxs.aad((SFMeshItem)null);
                this.bofk.bnxs.aad((cpj)null);
                break;
            }
            default: {
                return;
            }
        }
        this.bofk.boli.removeNodeFromParent(mys2);
    }
}

