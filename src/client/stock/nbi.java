// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

class nbi
extends AbstractAction {
    final /* synthetic */ nbh bokg;

    nbi(nbh nbh2, String string) {
        this.bokg = nbh2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath = this.bokg.bolh.getSelectionModel().getSelectionPath();
        if (treePath == null || this.bokg.aac((mys)treePath.getLastPathComponent())) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        String string = JOptionPane.showInputDialog(this.bokg, "Enter SkillName", "Add Skill to '" + mys2.getName() + "'", 3);
        if (string == null || string.trim().equals("")) {
            return;
        }
        if (this.bokg.kps.aje(string = string.trim())) {
            return;
        }
        mys mys3 = new mys(17, this.bokg.kps.arm(string), string);
        mys2.add(mys3);
        this.bokg.boli.reload(mys2);
        int n = this.bokg.kps.arm(mys2.getName());
        ngx ngx2 = this.bokg.kps.dxj(n);
        njq njq2 = new njq();
        njq2.setName(string);
        njq2.setType(this.bokg.kps.sgj());
        njq2.bpj(false);
        njq2.aaa(new nkh(32, 32, "gui_icon_generic_32x32.bmp"));
        njq2.bpk(false);
        njq2.bpl(false);
        this.bokg.kps.aaa(ngx2, njq2, null);
    }
}

