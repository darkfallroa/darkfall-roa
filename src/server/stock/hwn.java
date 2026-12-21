// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class hwn
extends AbstractAction {
    final /* synthetic */ hhn iDy;

    hwn(hhn hhn2, String string) {
        this.iDy = hhn2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.iDy.dSS.getSelectionModel().getSelectionPath();
        if (treePath == null || this.iDy.c((og)treePath.getLastPathComponent())) {
            return;
        }
        og og2 = (og)treePath.getLastPathComponent();
        switch (og2.getNodeType()) {
            case 2: 
            case 3: 
            case 22: {
                jie jie2 = ((jie)og2.getValue()).bQm();
                og og3 = (og)og2.getParent();
                kzt kzt2 = (kzt)og3.getValue();
                kzt2.e(jie2);
                og og4 = hhn.a(this.iDy, jie2);
                og3.add(og4);
                this.iDy.imw.reload(og3);
                this.iDy.dSS.getSelectionModel().setSelectionPath(treePath.getParentPath().pathByAddingChild(og4));
                this.iDy.Wu.c(jie2);
                break;
            }
            case 8: {
                sd sd2 = ((sd)og2.getValue()).nd();
                og og5 = (og)og2.getParent();
                jie jie3 = (jie)og5.getValue();
                sd2.p(jie3.bQp());
                jie3.d(sd2);
                og og6 = hhn.a(this.iDy, sd2);
                og5.add(og6);
                this.iDy.imw.reload(og5);
                this.iDy.dSS.getSelectionModel().setSelectionPath(treePath.getParentPath().pathByAddingChild(og6));
                this.iDy.Wu.b(sd2);
                break;
            }
            case 10: {
                String string = this.iDy.Wu.aXh();
                if (string == null || string.trim().equals("")) {
                    dkh.c(5, "SFXMLPaperDollTreeView.CreateNodeCopy", "actionPerformed() No resorce has been selected.");
                    return;
                }
                int n2 = hhn.a(this.iDy).getType(string);
                if (n2 <= 0) {
                    dkh.c(5, "SFXMLPaperDollTreeView.CreateNodeCopy", "actionPerformed() The selected resorce is invalid.");
                    return;
                }
                irl irl2 = new irl(n2);
                if (hhn.c(this.iDy).containsKey(irl2)) {
                    dkh.c(5, "SFXMLPaperDollTreeView.CreateNodeCopy", "actionPerformed() The selected resorce already has a paperdollitem.");
                    return;
                }
                kzt kzt3 = ((kzt)og2.getValue()).cji();
                kzt3.S(n2);
                hhn.c(this.iDy).put(irl2, kzt3);
                og og7 = hhn.a(this.iDy, kzt3);
                this.iDy.imx.add(og7);
                this.iDy.imw.reload(this.iDy.imx);
                this.iDy.dSS.getSelectionModel().setSelectionPath(new TreePath(new Object[]{this.iDy.imx, og7}));
                this.iDy.Wu.c((kzt)og7.getValue());
                break;
            }
            case 11: {
                String string = this.iDy.Wu.aXh();
                if (string == null || string.trim().equals("")) {
                    dkh.c(5, "SFXMLPaperDollTreeView.CreateNodeCopy", "actionPerformed() No resorce has been selected.");
                    return;
                }
                int n3 = hhn.a(this.iDy).getType(string);
                if (n3 <= 0) {
                    dkh.c(5, "SFXMLPaperDollTreeView.CreateNodeCopy", "actionPerformed() The selected resorce is invalid.");
                    return;
                }
                if (!hhn.a(this.iDy).isDescendant(n3, lft.kYX)) {
                    dkh.c(5, "SFXMLPaperDollTreeView.CreateNodeCopy", "actionPerformed() The selected resource is not an npc resource.");
                    return;
                }
                Object[] objectArray = gsr.bje();
                String string2 = (String)JOptionPane.showInputDialog(this.iDy, "Select NPCType", "Create NodeCopy", 3, null, objectArray, "NULL");
                if (string2 == null) {
                    return;
                }
                int n4 = gsr.kN(string2);
                if (n4 <= 0) {
                    dkh.c(5, "SFXMLPaperDollTreeView.CreateNodeCopy", "actionPerformed() NPCName '" + string2 + "' is invalid.");
                    return;
                }
                rv rv2 = new rv(n3, n4);
                if (hhn.c(this.iDy).containsKey(rv2)) {
                    dkh.c(5, "SFXMLPaperDollTreeView.CreateNodeCopy", "actionPerformed() A paperdollitemnpc is already mapped to key: " + rv2);
                    return;
                }
                foz foz2 = (foz)((kzt)og2.getValue()).cji();
                foz2.S(n3);
                foz2.tY(n4);
                hhn.c(this.iDy).put(rv2, foz2);
                og og8 = hhn.a(this.iDy, foz2);
                this.iDy.imx.add(og8);
                this.iDy.imw.reload(this.iDy.imx);
                this.iDy.dSS.getSelectionModel().setSelectionPath(new TreePath(new Object[]{this.iDy.imx, og8}));
                this.iDy.Wu.c((kzt)og8.getValue());
                break;
            }
            default: {
                return;
            }
        }
    }
}

