// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

class mzf
extends AbstractAction {
    final /* synthetic */ mzd bofj;

    mzf(mzd mzd2, String string) {
        this.bofj = mzd2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.bofj.bolh.getSelectionModel().getSelectionPath();
        if (treePath == null || this.bofj.aac((mys)treePath.getLastPathComponent())) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        switch (mys2.aca()) {
            case 2: 
            case 3: 
            case 22: {
                SFMeshItem sFMeshItem = ((SFMeshItem)mys2.anl()).grn();
                mys mys3 = (mys)mys2.getParent();
                cpo cpo2 = (cpo)mys3.anl();
                cpo2.aab(sFMeshItem);
                mys mys4 = this.bofj.aaf(sFMeshItem);
                mys3.add(mys4);
                this.bofj.boli.reload(mys3);
                this.bofj.bolh.getSelectionModel().setSelectionPath(treePath.getParentPath().pathByAddingChild(mys4));
                this.bofj.bnxs.aad(sFMeshItem);
                break;
            }
            case 8: {
                cpj cpj2 = ((cpj)mys2.anl()).grj();
                mys mys5 = (mys)mys2.getParent();
                SFMeshItem sFMeshItem = (SFMeshItem)mys5.anl();
                cpj2.bgu(sFMeshItem.grr());
                sFMeshItem.aaa(cpj2);
                mys mys6 = this.bofj.aaf(cpj2);
                mys5.add(mys6);
                this.bofj.boli.reload(mys5);
                this.bofj.bolh.getSelectionModel().setSelectionPath(treePath.getParentPath().pathByAddingChild(mys6));
                this.bofj.bnxs.aad(cpj2);
                break;
            }
            case 10: {
                String string = this.bofj.bnxs.ruv();
                if (string == null || string.trim().equals("")) {
                    nhv.aav(5, "SFXMLPaperDollTreeView.CreateNodeCopy", "actionPerformed() No resorce has been selected.");
                    return;
                }
                int n = this.bofj.ResourceTree.arm(string);
                if (n <= 0) {
                    nhv.aav(5, "SFXMLPaperDollTreeView.CreateNodeCopy", "actionPerformed() The selected resorce is invalid.");
                    return;
                }
                cpp cpp2 = new cpp(n);
                if (this.bofj.bofe.containsKey(cpp2)) {
                    nhv.aav(5, "SFXMLPaperDollTreeView.CreateNodeCopy", "actionPerformed() The selected resorce already has a paperdollitem.");
                    return;
                }
                cpo cpo3 = ((cpo)mys2.anl()).gsh();
                cpo3.aai(n);
                this.bofj.bofe.put(cpp2, cpo3);
                mys mys7 = this.bofj.aad(cpo3);
                this.bofj.bolj.add(mys7);
                this.bofj.boli.reload(this.bofj.bolj);
                this.bofj.bolh.getSelectionModel().setSelectionPath(new TreePath(new Object[]{this.bofj.bolj, mys7}));
                this.bofj.bnxs.aab((cpo)mys7.anl());
                break;
            }
            case 11: {
                String string = this.bofj.bnxs.ruv();
                if (string == null || string.trim().equals("")) {
                    nhv.aav(5, "SFXMLPaperDollTreeView.CreateNodeCopy", "actionPerformed() No resorce has been selected.");
                    return;
                }
                int n = this.bofj.ResourceTree.arm(string);
                if (n <= 0) {
                    nhv.aav(5, "SFXMLPaperDollTreeView.CreateNodeCopy", "actionPerformed() The selected resorce is invalid.");
                    return;
                }
                if (!this.bofj.ResourceTree.adz(n, SFResourceConstants.ufd)) {
                    nhv.aav(5, "SFXMLPaperDollTreeView.CreateNodeCopy", "actionPerformed() The selected resource is not an npc resource.");
                    return;
                }
                Object[] objectArray = SFInventoryConstants.fmy();
                String string2 = (String)JOptionPane.showInputDialog(this.bofj, "Select NPCType", "Create NodeCopy", 3, null, objectArray, "NULL");
                if (string2 == null) {
                    return;
                }
                int n2 = SFInventoryConstants.alu(string2);
                if (n2 <= 0) {
                    nhv.aav(5, "SFXMLPaperDollTreeView.CreateNodeCopy", "actionPerformed() NPCName '" + string2 + "' is invalid.");
                    return;
                }
                cpr cpr2 = new cpr(n, n2);
                if (this.bofj.bofe.containsKey(cpr2)) {
                    nhv.aav(5, "SFXMLPaperDollTreeView.CreateNodeCopy", "actionPerformed() A paperdollitemnpc is already mapped to key: " + String.valueOf(cpr2));
                    return;
                }
                cpq cpq2 = (cpq)((cpo)mys2.anl()).gsh();
                cpq2.aai(n);
                cpq2.anf(n2);
                this.bofj.bofe.put(cpr2, cpq2);
                mys mys8 = this.bofj.aad(cpq2);
                this.bofj.bolj.add(mys8);
                this.bofj.boli.reload(this.bofj.bolj);
                this.bofj.bolh.getSelectionModel().setSelectionPath(new TreePath(new Object[]{this.bofj.bolj, mys8}));
                this.bofj.bnxs.aab((cpo)mys8.anl());
                break;
            }
            default: {
                return;
            }
        }
    }
}

