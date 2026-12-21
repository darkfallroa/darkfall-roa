// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class mxr
extends AbstractAction {
    final /* synthetic */ mxq boar;

    mxr(mxq mxq2, String string) {
        this.boar = mxq2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.boar.bolh.getSelectionModel().getSelectionPath();
        if (treePath == null || this.boar.aac((mys)treePath.getLastPathComponent())) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        String string = JOptionPane.showInputDialog(this.boar, "Enter EffectName", "Add Effect", 3);
        if (string == null || string.trim().equals("")) {
            return;
        }
        if (this.boar.caw.aje(string = string.trim())) {
            nhv.aav(0, "SFXMLEffectTreeView.initPopupMenu()", "actionPerformed() Effect already exists.");
            return;
        }
        mys mys3 = new mys(4, this.boar.caw.arm(string), string);
        mys2.add(mys3);
        this.boar.boli.reload(mys2);
        int n = this.boar.caw.arm(mys2.getName());
        ngx ngx2 = this.boar.caw.dxj(n);
        nfl nfl2 = new nfl();
        nfl2.setName(string);
        nfl2.setType(this.boar.caw.sgj());
        nfl2.dwu(4192);
        this.boar.caw.aaa(ngx2, nfl2, null);
    }
}

