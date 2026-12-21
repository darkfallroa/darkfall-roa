// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class myk
extends AbstractAction {
    final /* synthetic */ myj boce;

    myk(myj myj2, String string) {
        this.boce = myj2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.boce.bolh.getSelectionModel().getSelectionPath();
        if (treePath == null || this.boce.aac((mys)treePath.getLastPathComponent())) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        String string = JOptionPane.showInputDialog(this.boce, "Enter FunctionName", "Add Function", 3);
        if (string == null || string.trim().equals("")) {
            return;
        }
        if (this.boce.nht.aje(string = string.trim())) {
            nhv.aav(0, "SFXMLFunctionTreeView.initPopupMenu()", "actionPerformed() Function already exists.");
            return;
        }
        mys mys3 = new mys(6, this.boce.nht.arm(string), string);
        mys2.add(mys3);
        this.boce.boli.reload(mys2);
        int n = this.boce.nht.arm(mys2.getName());
        ngx ngx2 = this.boce.nht.dxj(n);
        nfy nfy2 = new nfy();
        nfy2.setName(string);
        nfy2.setType(this.boce.nht.sgj());
        this.boce.nht.aaa(ngx2, nfy2, null);
    }
}

