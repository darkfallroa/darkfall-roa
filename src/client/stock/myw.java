// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class myw
extends AbstractAction {
    final /* synthetic */ myv bodz;

    myw(myv myv2, String string) {
        this.bodz = myv2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.bodz.bolh.getSelectionModel().getSelectionPath();
        if (treePath == null || this.bodz.aac((mys)treePath.getLastPathComponent())) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        String string = (String)JOptionPane.showInputDialog(this.bodz, "Select ObjectType", "Add ObjectType", 3, null, this.bodz.body, this.bodz.body[0]);
        if (this.bodz.nhu.aje(string)) {
            nhv.aav(0, "SFXMLObjectTreeView.initPopupMenu()", "actionPerformed() ObjectType already exists.");
            return;
        }
        mys mys3 = new mys(9, bbi.agj(string), string);
        mys2.add(mys3);
        this.bodz.boli.reload(mys2);
        int n = this.bodz.nhu.arm(mys2.getName());
        ngx ngx2 = this.bodz.nhu.dxj(n);
        nht nht2 = new nht();
        nht2.setName(string);
        nht2.setType(this.bodz.bnxs.agj(string));
        this.bodz.nhu.aaa(ngx2, nht2, null);
    }
}

