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

class nao
extends AbstractAction {
    final /* synthetic */ nan boix;

    nao(nan nan2, String string) {
        this.boix = nan2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.boix.bolh.getSelectionModel().getSelectionPath();
        if (treePath == null || this.boix.aac((mys)treePath.getLastPathComponent())) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        String string = JOptionPane.showInputDialog(this.boix, "Enter ResourceName", "Add Resource to '" + mys2.getName() + "'", 3);
        if (string == null || string.trim().equals("")) {
            return;
        }
        if (this.boix.ResourceTree.aje(string = string.trim())) {
            nhv.aav(2, "SFXMLResourceTreeView", "actionPerformed() Resource already exists.");
            return;
        }
        mys mys3 = new mys(15, this.boix.ResourceTree.arm(string), string);
        mys2.add(mys3);
        this.boix.boli.reload(mys2);
        int n = this.boix.ResourceTree.arm(mys2.getName());
        ngx ngx2 = this.boix.ResourceTree.dxj(n);
        njb njb2 = new njb();
        njb2.setName(string);
        njb2.setType(this.boix.ResourceTree.sgj());
        njb2.aaa(new nkh(32, 32, "gui_icon_generic_32x32.bmp"));
        njb2.ata("NULL");
        njb2.aaa(SFInventoryConstants$ActivatableActions.ACTIVATABLE_ACTION_NONE);
        njb2.bph(false);
        njb2.bpi(false);
        njb2.aac(SFPaperdollConstants$LayerTypes.LAYER_NONE);
        this.boix.ResourceTree.aaa(ngx2, njb2, null);
    }
}

