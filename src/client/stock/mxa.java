// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class mxa
extends AbstractAction {
    final /* synthetic */ mwz bnxd;

    mxa(mwz mwz2, String string) {
        this.bnxd = mwz2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.bnxd.bolh.getSelectionModel().getSelectionPath();
        if (treePath == null || this.bnxd.aac((mys)treePath.getLastPathComponent())) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        String string = JOptionPane.showInputDialog(this.bnxd, "Enter ActionName", "Add Action", 3);
        if (string == null || string.trim().equals("")) {
            return;
        }
        if (this.bnxd.bdwa.aje(string = string.trim())) {
            return;
        }
        mys mys3 = new mys(1, this.bnxd.bdwa.arm(string), string);
        mys2.add(mys3);
        this.bnxd.boli.reload(mys2);
        int n = this.bnxd.bdwa.arm(mys2.getName());
        ngx ngx2 = this.bnxd.bdwa.dxj(n);
        ned ned2 = new ned();
        ned2.setName(string);
        ned2.setType(this.bnxd.bdwa.sgj());
        ned2.bou(true);
        ned2.bov(true);
        ned2.bow(false);
        ned2.aik(0.5);
        ned2.box(false);
        this.bnxd.bdwa.aaa(ngx2, ned2, null);
    }
}

