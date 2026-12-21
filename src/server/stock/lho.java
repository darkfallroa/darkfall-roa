// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ActivatableActions;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;

class lho
extends AbstractAction {
    final /* synthetic */ dgu iQD;

    lho(dgu dgu2, String string) {
        this.iQD = dgu2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.iQD.dSS.getSelectionModel().getSelectionPath();
        if (treePath == null || this.iQD.c((og)treePath.getLastPathComponent())) {
            return;
        }
        og og2 = (og)treePath.getLastPathComponent();
        String string = JOptionPane.showInputDialog(this.iQD, "Enter ResourceName", "Add Resource to '" + og2.getName() + "'", 3);
        if (string == null || string.trim().equals("")) {
            return;
        }
        if (this.iQD.ResourceTree.contains(string = string.trim())) {
            dkh.c(2, "SFXMLResourceTreeView", "actionPerformed() Resource already exists.");
            return;
        }
        og og3 = new og(15, this.iQD.ResourceTree.getType(string), string);
        og2.add(og3);
        this.iQD.imw.reload(og2);
        int n2 = this.iQD.ResourceTree.getType(og2.getName());
        fcv fcv2 = this.iQD.ResourceTree.pi(n2);
        cex cex2 = new cex();
        cex2.setName(string);
        cex2.setType(this.iQD.ResourceTree.awg());
        cex2.b(new lzk(32, 32, "gui_icon_generic_32x32.bmp"));
        cex2.o("NULL");
        cex2.a(SFInventoryConstants$ActivatableActions.ACTIVATABLE_ACTION_NONE);
        cex2.eq(false);
        cex2.er(false);
        cex2.a(SFPaperdollConstants$LayerTypes.LAYER_NONE);
        this.iQD.ResourceTree.a(fcv2, cex2, null);
    }
}

