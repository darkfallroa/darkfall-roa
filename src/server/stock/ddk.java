// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.AbstractListModel;

class ddk
extends AbstractListModel {
    String[] Yy = new String[]{"Item 1", "Item 2", "Item 3", "Item 4", "Item 5"};
    final /* synthetic */ ghw eoI;

    ddk(ghw ghw2) {
        this.eoI = ghw2;
    }

    @Override
    public int getSize() {
        return this.Yy.length;
    }

    @Override
    public Object getElementAt(int n2) {
        return this.Yy[n2];
    }
}

