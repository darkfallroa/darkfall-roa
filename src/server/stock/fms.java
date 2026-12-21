// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class fms
extends AbstractAction {
    final /* synthetic */ epf ghL;

    fms(epf epf2, String string) {
        this.ghL = epf2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.ghL.dSS.getSelectionModel().getSelectionPath();
        if (treePath == null || this.ghL.c((og)treePath.getLastPathComponent())) {
            return;
        }
        og og2 = (og)treePath.getLastPathComponent();
        String string = JOptionPane.showInputDialog(this.ghL, "Enter SkillName", "Add Skill to '" + og2.getName() + "'", 3);
        if (string == null || string.trim().equals("")) {
            return;
        }
        if (this.ghL.Xl.contains(string = string.trim())) {
            return;
        }
        og og3 = new og(17, this.ghL.Xl.getType(string), string);
        og2.add(og3);
        this.ghL.imw.reload(og2);
        int n2 = this.ghL.Xl.getType(og2.getName());
        fcv fcv2 = this.ghL.Xl.pi(n2);
        big big2 = new big();
        big2.setName(string);
        big2.setType(this.ghL.Xl.awg());
        big2.cC(false);
        big2.b(new lzk(32, 32, "gui_icon_generic_32x32.bmp"));
        big2.cD(false);
        big2.cE(false);
        this.ghL.Xl.a(fcv2, big2, null);
    }
}

