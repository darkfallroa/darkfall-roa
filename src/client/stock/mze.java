// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.MutableTreeNode;
import javax.swing.tree.TreePath;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

class mze
extends AbstractAction {
    static final /* synthetic */ boolean bofh;
    final /* synthetic */ mzd bofi;

    mze(mzd mzd2, String string) {
        this.bofi = mzd2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Object object;
        String string;
        TreePath treePath = this.bofi.bolh.getSelectionModel().getSelectionPath();
        if (treePath == null || this.bofi.aac((mys)treePath.getLastPathComponent())) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        int n = -1;
        Object[] objectArray = null;
        switch (mys2.aca()) {
            case 2: 
            case 3: 
            case 22: {
                objectArray = new String[]{"MaterialShaderPairNode"};
                break;
            }
            case 10: 
            case 11: {
                objectArray = new String[]{"AttachedMeshNode", "DummyMeshNode", "SubsetMeshNode"};
                break;
            }
            case 16: {
                string = this.bofi.bnxs.ruv();
                if (string == null || string.trim().equals("")) {
                    nhv.aav(5, "SFXMLPaperDollTreeView.AddNode", "actionPerformed() No resorce has been selected.");
                    return;
                }
                n = this.bofi.ResourceTree.arm(string);
                if (n <= 0) {
                    nhv.aav(5, "SFXMLPaperDollTreeView.AddNode", "actionPerformed() The selected resorce is invalid.");
                    return;
                }
                if (this.bofi.boff) {
                    objectArray = new String[]{"PaperdollNPCNode"};
                    break;
                }
                object = new cpp(n);
                if (this.bofi.bofe.containsKey(object)) {
                    nhv.aav(5, "SFXMLPaperDollTreeView.AddNode", "actionPerformed() The selected resorce already has a paperdollitem.");
                    return;
                }
                objectArray = new String[]{"PaperdollNode"};
                break;
            }
            default: {
                return;
            }
        }
        string = (String)JOptionPane.showInputDialog(this.bofi, "Select NodeType", "Add Node", 3, null, objectArray, "MaterialNode");
        if (string == null) {
            return;
        }
        object = null;
        if (string.equals("AttachedMeshNode")) {
            SFMeshItem sFMeshItem = this.bofi.aaa(SFMeshItem$MeshItemTypes.ATTACHED_MESHITEM);
            cpo cpo2 = (cpo)mys2.anl();
            cpo2.aab(sFMeshItem);
            object = this.bofi.aaf(sFMeshItem);
        } else if (string.equals("DummyMeshNode")) {
            SFMeshItem sFMeshItem = this.bofi.aaa(SFMeshItem$MeshItemTypes.DUMMY_MESHITEM);
            cpo cpo3 = (cpo)mys2.anl();
            cpo3.aab(sFMeshItem);
            object = this.bofi.aaf(sFMeshItem);
        } else if (string.equals("MaterialShaderPairNode")) {
            cpj cpj2 = this.bofi.rwr();
            SFMeshItem sFMeshItem = (SFMeshItem)mys2.anl();
            cpj2.bgu(sFMeshItem.grr());
            sFMeshItem.aaa(cpj2);
            object = this.bofi.aaf(cpj2);
        } else if (string.equals("PaperdollNode")) {
            cpo cpo4 = this.bofi.rws();
            cpo4.aai(n);
            cpp cpp2 = new cpp(cpo4.getResourceType());
            this.bofi.bofe.put(cpp2, cpo4);
            object = this.bofi.aad(cpo4);
        } else if (string.equals("PaperdollNPCNode")) {
            Object[] objectArray2 = SFInventoryConstants.fmy();
            String string2 = (String)JOptionPane.showInputDialog(this.bofi, "Select NPCType", "Add Node", 3, null, objectArray2, "NULL");
            if (string2 == null) {
                return;
            }
            int n2 = SFInventoryConstants.alu(string2);
            if (n2 <= 0) {
                nhv.aav(5, "SFXMLPaperDollTreeView.AddNode", "actionPerformed() NPCName '" + string2 + "' is invalid.");
                return;
            }
            if (!this.bofi.ResourceTree.aak(n, SFResourceConstants.ufd, false)) {
                nhv.aav(5, "SFXMLPaperDollTreeView.AddNode", "actionPerformed() The selected resource is not an npc resource.");
                return;
            }
            cpr cpr2 = new cpr(n, n2);
            if (this.bofi.bofe.containsKey(cpr2)) {
                nhv.aav(5, "SFXMLPaperDollTreeView.AddNode", "actionPerformed() A paperdollitemnpc is already mapped to key: " + String.valueOf(cpr2));
                return;
            }
            cpq cpq2 = this.bofi.rwt();
            cpq2.aai(n);
            cpq2.anf(n2);
            this.bofi.bofe.put(cpr2, cpq2);
            object = this.bofi.aad(cpq2);
        } else if (string.equals("SubsetMeshNode")) {
            SFMeshItem sFMeshItem = this.bofi.aaa(SFMeshItem$MeshItemTypes.SUBSET_MESHITEM);
            cpo cpo5 = (cpo)mys2.anl();
            cpo5.aab(sFMeshItem);
            object = this.bofi.aaf(sFMeshItem);
        }
        if (!bofh && object == null) {
            throw new AssertionError();
        }
        mys2.add((MutableTreeNode)object);
        this.bofi.boli.reload(mys2);
        this.bofi.bolh.getSelectionModel().setSelectionPath(treePath.pathByAddingChild(object));
        switch (((mys)object).aca()) {
            case 2: 
            case 3: 
            case 22: {
                this.bofi.bnxs.aad((SFMeshItem)((mys)object).anl());
                break;
            }
            case 8: {
                this.bofi.bnxs.aad((cpj)((mys)object).anl());
                break;
            }
            case 10: 
            case 11: {
                this.bofi.bnxs.aab((cpo)((mys)object).anl());
                break;
            }
            default: {
                return;
            }
        }
    }

    static {
        bofh = !mzd.class.desiredAssertionStatus();
    }
}

