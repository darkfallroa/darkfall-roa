// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.MutableTreeNode;
import javax.swing.tree.TreePath;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;

class hwr
extends AbstractAction {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hhn iDy;

    hwr(hhn hhn2, String string) {
        this.iDy = hhn2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Object object;
        String string;
        TreePath treePath = this.iDy.dSS.getSelectionModel().getSelectionPath();
        if (treePath == null || this.iDy.c((og)treePath.getLastPathComponent())) {
            return;
        }
        og og2 = (og)treePath.getLastPathComponent();
        int n2 = -1;
        Object[] objectArray = null;
        switch (og2.getNodeType()) {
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
                string = this.iDy.Wu.aXh();
                if (string == null || string.trim().equals("")) {
                    dkh.c(5, "SFXMLPaperDollTreeView.AddNode", "actionPerformed() No resorce has been selected.");
                    return;
                }
                n2 = hhn.a(this.iDy).getType(string);
                if (n2 <= 0) {
                    dkh.c(5, "SFXMLPaperDollTreeView.AddNode", "actionPerformed() The selected resorce is invalid.");
                    return;
                }
                if (hhn.b(this.iDy)) {
                    objectArray = new String[]{"PaperdollNPCNode"};
                    break;
                }
                object = new irl(n2);
                if (hhn.c(this.iDy).containsKey(object)) {
                    dkh.c(5, "SFXMLPaperDollTreeView.AddNode", "actionPerformed() The selected resorce already has a paperdollitem.");
                    return;
                }
                objectArray = new String[]{"PaperdollNode"};
                break;
            }
            default: {
                return;
            }
        }
        string = (String)JOptionPane.showInputDialog(this.iDy, "Select NodeType", "Add Node", 3, null, objectArray, "MaterialNode");
        if (string == null) {
            return;
        }
        object = null;
        if (string.equals("AttachedMeshNode")) {
            jie jie2 = hhn.a(this.iDy, SFMeshItem$MeshItemTypes.ATTACHED_MESHITEM);
            kzt kzt2 = (kzt)og2.getValue();
            kzt2.e(jie2);
            object = hhn.a(this.iDy, jie2);
        } else if (string.equals("DummyMeshNode")) {
            jie jie3 = hhn.a(this.iDy, SFMeshItem$MeshItemTypes.DUMMY_MESHITEM);
            kzt kzt3 = (kzt)og2.getValue();
            kzt3.e(jie3);
            object = hhn.a(this.iDy, jie3);
        } else if (string.equals("MaterialShaderPairNode")) {
            sd sd2 = hhn.d(this.iDy);
            jie jie4 = (jie)og2.getValue();
            sd2.p(jie4.bQp());
            jie4.d(sd2);
            object = hhn.a(this.iDy, sd2);
        } else if (string.equals("PaperdollNode")) {
            kzt kzt4 = hhn.e(this.iDy);
            kzt4.S(n2);
            irl irl2 = new irl(kzt4.br());
            hhn.c(this.iDy).put(irl2, kzt4);
            object = hhn.a(this.iDy, kzt4);
        } else if (string.equals("PaperdollNPCNode")) {
            Object[] objectArray2 = gsr.bje();
            String string2 = (String)JOptionPane.showInputDialog(this.iDy, "Select NPCType", "Add Node", 3, null, objectArray2, "NULL");
            if (string2 == null) {
                return;
            }
            int n3 = gsr.kN(string2);
            if (n3 <= 0) {
                dkh.c(5, "SFXMLPaperDollTreeView.AddNode", "actionPerformed() NPCName '" + string2 + "' is invalid.");
                return;
            }
            if (!hhn.a(this.iDy).b(n2, lft.kYX, false)) {
                dkh.c(5, "SFXMLPaperDollTreeView.AddNode", "actionPerformed() The selected resource is not an npc resource.");
                return;
            }
            rv rv2 = new rv(n2, n3);
            if (hhn.c(this.iDy).containsKey(rv2)) {
                dkh.c(5, "SFXMLPaperDollTreeView.AddNode", "actionPerformed() A paperdollitemnpc is already mapped to key: " + rv2);
                return;
            }
            foz foz2 = hhn.f(this.iDy);
            foz2.S(n2);
            foz2.tY(n3);
            hhn.c(this.iDy).put(rv2, foz2);
            object = hhn.a(this.iDy, foz2);
        } else if (string.equals("SubsetMeshNode")) {
            jie jie5 = hhn.a(this.iDy, SFMeshItem$MeshItemTypes.SUBSET_MESHITEM);
            kzt kzt5 = (kzt)og2.getValue();
            kzt5.e(jie5);
            object = hhn.a(this.iDy, jie5);
        }
        if (!s && object == null) {
            throw new AssertionError();
        }
        og2.add((MutableTreeNode)object);
        this.iDy.imw.reload(og2);
        this.iDy.dSS.getSelectionModel().setSelectionPath(treePath.pathByAddingChild(object));
        switch (((og)object).getNodeType()) {
            case 2: 
            case 3: 
            case 22: {
                this.iDy.Wu.c((jie)((og)object).getValue());
                break;
            }
            case 8: {
                this.iDy.Wu.b((sd)((og)object).getValue());
                break;
            }
            case 10: 
            case 11: {
                this.iDy.Wu.c((kzt)((og)object).getValue());
                break;
            }
            default: {
                return;
            }
        }
    }

    static {
        s = !hhn.class.desiredAssertionStatus();
    }
}

