// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.tree.TreePath;
import spenefett.util.SFListItemTree;

class ncb
extends AbstractAction {
    final /* synthetic */ nbu bomd;

    ncb(nbu nbu2, String string) {
        this.bomd = nbu2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        TreePath treePath;
        if (this.bomd.bolw == null) {
            this.bomd.bolw = new myt(this.bomd, this.bomd.bnxs.getLocation());
        }
        if (!this.bomd.bolw.isVisible()) {
            this.bomd.bolw.setVisible(true);
        }
        if ((treePath = this.bomd.bolh.getSelectionModel().getSelectionPath()) == null) {
            return;
        }
        mys mys2 = (mys)treePath.getLastPathComponent();
        ngx ngx2 = mys2.rwi();
        SFListItemTree sFListItemTree = mys2.rwj();
        if (ngx2 == null || sFListItemTree == null) {
            return;
        }
        if (this.bomd instanceof mwz) {
            this.bomd.bolw.setTitle("Action ContentDialog");
        } else if (this.bomd instanceof mxq) {
            this.bomd.bolw.setTitle("Effect ContentDialog");
        } else if (this.bomd instanceof myj) {
            this.bomd.bolw.setTitle("Function ContentDialog");
        } else if (this.bomd instanceof nan) {
            this.bomd.bolw.setTitle("Resource ContentDialog");
        } else if (this.bomd instanceof nbh) {
            this.bomd.bolw.setTitle("Skill ContentDialog");
        } else {
            this.bomd.bolw.setTitle("TreeView ContentDialog");
        }
        this.bomd.bolw.aaa(mys2, ngx2, sFListItemTree);
    }
}

