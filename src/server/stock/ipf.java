// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class ipf
extends AbstractAction {
    final /* synthetic */ bgy jbi;

    ipf(bgy bgy2, String string) {
        this.jbi = bgy2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.jbi.dSS.getSelectionModel().getSelectionPath();
        if (treePath == null || this.jbi.c((og)treePath.getLastPathComponent())) {
            return;
        }
        og og2 = (og)treePath.getLastPathComponent();
        String string = JOptionPane.showInputDialog(this.jbi, "Enter FunctionName", "Add Function", 3);
        if (string == null || string.trim().equals("")) {
            return;
        }
        if (this.jbi.Oz.contains(string = string.trim())) {
            dkh.c(0, "SFXMLFunctionTreeView.initPopupMenu()", "actionPerformed() Function already exists.");
            return;
        }
        og og3 = new og(6, this.jbi.Oz.getType(string), string);
        og2.add(og3);
        this.jbi.imw.reload(og2);
        int n2 = this.jbi.Oz.getType(og2.getName());
        fcv fcv2 = this.jbi.Oz.pi(n2);
        kwd kwd2 = new kwd();
        kwd2.setName(string);
        kwd2.setType(this.jbi.Oz.awg());
        this.jbi.Oz.a(fcv2, kwd2, null);
    }
}

