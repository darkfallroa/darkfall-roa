// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.Action;
import javax.swing.JPopupMenu;
import javax.swing.JSeparator;
import javax.swing.tree.DefaultTreeModel;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class myv
extends nbu {
    private Action bodx;
    SFListItemTree nhu = SFGamelogicInfo.sbx();
    String[] body = new String[0];

    public myv(mxm mxm2) {
        super(mxm2);
    }

    public String[] rvg() {
        return this.body;
    }

    @Override
    protected DefaultTreeModel rul() {
        ngx ngx2 = this.nhu.sgl();
        if (ngx2 == null) {
            nhv.aav(5, "SFXMLObjectTreeView", "createTreeModel() RootNode is null.");
            return new DefaultTreeModel(new mys(16, 0, "RootNode"));
        }
        ArrayList arrayList = ner.rzj();
        arrayList.add(ngx2.getName());
        this.bolj = new mys(16, 0, ngx2.getName());
        DefaultTreeModel defaultTreeModel = new DefaultTreeModel(this.bolj);
        this.aaa(ngx2, this.bolj, arrayList);
        Collections.sort(arrayList);
        this.body = arrayList.toArray(new String[arrayList.size()]);
        return defaultTreeModel;
    }

    private void aaa(ngx ngx2, mys mys2, List list) {
        ngx ngx3 = this.nhu.aag(ngx2);
        mys mys3 = null;
        while (ngx3 != null) {
            mys3 = new mys(9, ngx3.getType(), ngx3.getName());
            mys2.add(mys3);
            list.add(ngx3.getName());
            this.aaa(ngx3, mys3, list);
            ngx3 = this.nhu.aah(ngx3);
        }
    }

    @Override
    protected JPopupMenu rum() {
        JPopupMenu jPopupMenu = super.rum();
        jPopupMenu.add(new JSeparator());
        this.bols = new myw(this, "Add Object");
        this.bolt = new myx(this, "Delete Object");
        this.bodx = new myy(this, "Save ObjectTree");
        jPopupMenu.add(this.bols);
        jPopupMenu.add(this.bodx);
        jPopupMenu.addSeparator();
        jPopupMenu.add(this.bolt);
        return jPopupMenu;
    }
}

