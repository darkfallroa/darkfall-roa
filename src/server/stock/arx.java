// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class arx
extends AbstractAction {
    final /* synthetic */ lnr tb;

    arx(lnr lnr2, String string) {
        this.tb = lnr2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.tb.dSS.getSelectionModel().getSelectionPath();
        if (treePath == null || this.tb.c((og)treePath.getLastPathComponent())) {
            return;
        }
        og og2 = (og)treePath.getLastPathComponent();
        String string = JOptionPane.showInputDialog(this.tb, "Enter EffectName", "Add Effect", 3);
        if (string == null || string.trim().equals("")) {
            return;
        }
        if (this.tb.si.contains(string = string.trim())) {
            dkh.c(0, "SFXMLEffectTreeView.initPopupMenu()", "actionPerformed() Effect already exists.");
            return;
        }
        og og3 = new og(4, this.tb.si.getType(string), string);
        og2.add(og3);
        this.tb.imw.reload(og2);
        int n2 = this.tb.si.getType(og2.getName());
        fcv fcv2 = this.tb.si.pi(n2);
        bei bei2 = new bei();
        bei2.setName(string);
        bei2.setType(this.tb.si.awg());
        bei2.hi(4192);
        this.tb.si.a(fcv2, bei2, null);
    }
}

