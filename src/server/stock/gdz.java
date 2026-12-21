// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class gdz
extends AbstractAction {
    final /* synthetic */ cfh hgd;

    gdz(cfh cfh2, String string) {
        this.hgd = cfh2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.hgd.dSS.getSelectionModel().getSelectionPath();
        if (treePath == null || this.hgd.c((og)treePath.getLastPathComponent())) {
            return;
        }
        og og2 = (og)treePath.getLastPathComponent();
        String string = (String)JOptionPane.showInputDialog(this.hgd, "Select ObjectType", "Add ObjectType", 3, null, cfh.a(this.hgd), cfh.a(this.hgd)[0]);
        if (cfh.b(this.hgd).contains(string)) {
            dkh.c(0, "SFXMLObjectTreeView.initPopupMenu()", "actionPerformed() ObjectType already exists.");
            return;
        }
        og og3 = new og(9, kiv.aB(string), string);
        og2.add(og3);
        this.hgd.imw.reload(og2);
        int n2 = cfh.b(this.hgd).getType(og2.getName());
        fcv fcv2 = cfh.b(this.hgd).pi(n2);
        gdj gdj2 = new gdj();
        gdj2.setName(string);
        gdj2.setType(this.hgd.Wu.aB(string));
        cfh.b(this.hgd).a(fcv2, gdj2, null);
    }
}

