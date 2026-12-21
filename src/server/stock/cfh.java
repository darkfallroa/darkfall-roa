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

public class cfh
extends hjq {
    private Action dCk;
    private dux cqV = hsj.bvI();
    private String[] dCl = new String[0];

    public cfh(fwq fwq2) {
        super(fwq2);
    }

    public String[] adf() {
        return this.dCl;
    }

    @Override
    protected DefaultTreeModel Mb() {
        fcv fcv2 = this.cqV.awh();
        if (fcv2 == null) {
            dkh.c(5, "SFXMLObjectTreeView", "createTreeModel() RootNode is null.");
            return new DefaultTreeModel(new og(16, 0, "RootNode"));
        }
        ArrayList arrayList = kvs.cgy();
        arrayList.add(fcv2.getName());
        this.imx = new og(16, 0, fcv2.getName());
        DefaultTreeModel defaultTreeModel = new DefaultTreeModel(this.imx);
        this.a(fcv2, this.imx, arrayList);
        Collections.sort(arrayList);
        this.dCl = arrayList.toArray(new String[arrayList.size()]);
        return defaultTreeModel;
    }

    private void a(fcv fcv2, og og2, List list) {
        fcv fcv3 = this.cqV.d(fcv2);
        og og3 = null;
        while (fcv3 != null) {
            og3 = new og(9, fcv3.getType(), fcv3.getName());
            og2.add(og3);
            list.add(fcv3.getName());
            this.a(fcv3, og3, list);
            fcv3 = this.cqV.e(fcv3);
        }
    }

    @Override
    protected JPopupMenu Mc() {
        JPopupMenu jPopupMenu = super.Mc();
        jPopupMenu.add(new JSeparator());
        this.imC = new gdz(this, "Add Object");
        this.imD = new gdu(this, "Delete Object");
        this.dCk = new gdv(this, "Save ObjectTree");
        jPopupMenu.add(this.imC);
        jPopupMenu.add(this.dCk);
        jPopupMenu.addSeparator();
        jPopupMenu.add(this.imD);
        return jPopupMenu;
    }

    static /* synthetic */ String[] a(cfh cfh2) {
        return cfh2.dCl;
    }

    static /* synthetic */ dux b(cfh cfh2) {
        return cfh2.cqV;
    }
}

